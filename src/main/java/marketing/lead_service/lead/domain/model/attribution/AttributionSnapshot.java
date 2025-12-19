package marketing.lead_service.lead.domain.model.attribution;

import lombok.*;
import lombok.experimental.Accessors;
import marketing.lead_service.shared.domain.Entity;
import marketing.lead_service.lead.domain.model.lead.LeadId;

import jakarta.validation.constraints.*;

import java.time.Instant;

@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class AttributionSnapshot extends Entity<Long> {

    @NotNull
    private LeadId leadId;

    @NotNull
    private TouchType touchType;

    @Size(max = 100)
    private String utmSource;

    @Size(max = 100)
    private String utmMedium;

    @Size(max = 150)
    private String utmCampaign;

    @Size(max = 150)
    private String utmContent;

    @Size(max = 150)
    private String utmTerm;

    @Size(max = 200)
    private String clickId;

    @Size(max = 200)
    private String gclid;

    @Size(max = 200)
    private String fbclid;

    @Size(max = 500)
    private String landingPage;

    @Size(max = 255)
    private String referrerDomain;

    private AttributionSnapshot() {
        super();
    }

    public static AttributionSnapshot reconstitute(
            Long attrId,
            LeadId leadId,
            TouchType touchType,
            String utmSource,
            String utmMedium,
            String utmCampaign,
            String utmContent,
            String utmTerm,
            String clickId,
            String gclid,
            String fbclid,
            String landingPage,
            String referrerDomain,
            Instant capturedAt
    ) {
        var snapshot = new AttributionSnapshot();
        snapshot.setId(attrId);
        snapshot.leadId = leadId;
        snapshot.touchType = touchType;
        snapshot.utmSource = utmSource;
        snapshot.utmMedium = utmMedium;
        snapshot.utmCampaign = utmCampaign;
        snapshot.utmContent = utmContent;
        snapshot.utmTerm = utmTerm;
        snapshot.clickId = clickId;
        snapshot.gclid = gclid;
        snapshot.fbclid = fbclid;
        snapshot.landingPage = landingPage;
        snapshot.referrerDomain = referrerDomain;
        snapshot.setCreatedAt(capturedAt);
        return snapshot;
    }

    public static AttributionSnapshot create(
            LeadId leadId,
            TouchType touchType,
            String utmSource,
            String utmMedium,
            String utmCampaign,
            String utmContent,
            String utmTerm,
            String clickId,
            String gclid,
            String fbclid,
            String landingPage,
            String referrerDomain
    ) {
        var snapshot = new AttributionSnapshot();
        snapshot.leadId = leadId;
        snapshot.touchType = touchType;
        snapshot.utmSource = utmSource;
        snapshot.utmMedium = utmMedium;
        snapshot.utmCampaign = utmCampaign;
        snapshot.utmContent = utmContent;
        snapshot.utmTerm = utmTerm;
        snapshot.clickId = clickId;
        snapshot.gclid = gclid;
        snapshot.fbclid = fbclid;
        snapshot.landingPage = landingPage;
        snapshot.referrerDomain = referrerDomain;

        return snapshot;
    }

    public static AttributionSnapshot createFirstTouch(
            LeadId leadId,
            String utmSource,
            String utmMedium,
            String utmCampaign,
            String landingPage
    ) {
        return create(
                leadId,
                TouchType.FIRST,
                utmSource,
                utmMedium,
                utmCampaign,
                null,
                null,
                null,
                null,
                null,
                landingPage,
                null
        );
    }

    public static AttributionSnapshot createLastTouch(
            LeadId leadId,
            String utmSource,
            String utmMedium,
            String utmCampaign,
            String landingPage
    ) {
        return create(
                leadId,
                TouchType.LAST,
                utmSource,
                utmMedium,
                utmCampaign,
                null,
                null,
                null,
                null,
                null,
                landingPage,
                null
        );
    }

    public boolean hasUtmParameters() {
        return utmSource != null || utmMedium != null || utmCampaign != null;
    }

    public boolean hasPaidClickId() {
        return gclid != null || fbclid != null || clickId != null;
    }

    public boolean isFirstTouch() {
        return touchType == TouchType.FIRST;
    }

    public boolean isLastTouch() {
        return touchType == TouchType.LAST;
    }

    public String getChannel() {
        if (gclid != null) return "google_ads";
        if (fbclid != null) return "facebook_ads";
        if (utmMedium != null) {
            return switch (utmMedium.toLowerCase()) {
                case "cpc", "ppc" -> "paid_search";
                case "display" -> "display_ads";
                case "social" -> "social";
                case "email" -> "email";
                case "referral" -> "referral";
                default -> "other";
            };
        }
        if (referrerDomain != null && !referrerDomain.isBlank()) {
            return "referral";
        }
        return "direct";
    }
}
