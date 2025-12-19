package marketing.lead_service.lead.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "lead_attribution_snapshots",
        uniqueConstraints = @UniqueConstraint(name = "uk_attr_lead_touch", columnNames = {"lead_id", "touch_type"}),
        indexes = {
                @Index(name = "idx_attr_campaign_time", columnList = "utm_campaign, captured_at")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttributionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attr_id")
    private Long attrId;

    @Column(name = "lead_id", length = 26, nullable = false)
    private String leadId;

    @Enumerated(EnumType.STRING)
    @Column(name = "touch_type", nullable = false, length = 10)
    private TouchTypeEnum touchType;

    @Column(name = "utm_source", length = 100)
    private String utmSource;

    @Column(name = "utm_medium", length = 100)
    private String utmMedium;

    @Column(name = "utm_campaign", length = 150)
    private String utmCampaign;

    @Column(name = "utm_content", length = 150)
    private String utmContent;

    @Column(name = "utm_term", length = 150)
    private String utmTerm;

    @Column(name = "click_id", length = 200)
    private String clickId;

    @Column(name = "gclid", length = 200)
    private String gclid;

    @Column(name = "fbclid", length = 200)
    private String fbclid;

    @Column(name = "landing_page", length = 500)
    private String landingPage;

    @Column(name = "referrer_domain", length = 255)
    private String referrerDomain;

    @Column(name = "captured_at", nullable = false, updatable = false)
    private Instant capturedAt;

    @PrePersist
    protected void onCreate() {
        capturedAt = Instant.now();
    }
}