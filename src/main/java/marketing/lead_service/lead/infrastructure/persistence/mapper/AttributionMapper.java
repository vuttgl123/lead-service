package marketing.lead_service.lead.infrastructure.persistence.mapper;

import marketing.lead_service.lead.domain.model.attribution.AttributionSnapshot;
import marketing.lead_service.lead.domain.model.attribution.TouchType;
import marketing.lead_service.lead.domain.model.lead.LeadId;
import marketing.lead_service.lead.infrastructure.persistence.entity.AttributionEntity;
import marketing.lead_service.lead.infrastructure.persistence.entity.TouchTypeEnum;
import org.springframework.stereotype.Component;

@Component
public class AttributionMapper {

    public AttributionEntity toEntity(AttributionSnapshot snapshot) {
        return AttributionEntity.builder()
                .attrId(snapshot.getId())
                .leadId(snapshot.getLeadId().getValue())
                .touchType(toTouchTypeEnum(snapshot.getTouchType()))
                .utmSource(snapshot.getUtmSource())
                .utmMedium(snapshot.getUtmMedium())
                .utmCampaign(snapshot.getUtmCampaign())
                .utmContent(snapshot.getUtmContent())
                .utmTerm(snapshot.getUtmTerm())
                .clickId(snapshot.getClickId())
                .gclid(snapshot.getGclid())
                .fbclid(snapshot.getFbclid())
                .landingPage(snapshot.getLandingPage())
                .referrerDomain(snapshot.getReferrerDomain())
                .capturedAt(snapshot.getCreatedAt())
                .build();
    }

    public AttributionSnapshot toDomain(AttributionEntity entity) {
        return AttributionSnapshot.reconstitute(
                entity.getAttrId(),
                LeadId.of(entity.getLeadId()),
                toTouchType(entity.getTouchType()),
                entity.getUtmSource(),
                entity.getUtmMedium(),
                entity.getUtmCampaign(),
                entity.getUtmContent(),
                entity.getUtmTerm(),
                entity.getClickId(),
                entity.getGclid(),
                entity.getFbclid(),
                entity.getLandingPage(),
                entity.getReferrerDomain(),
                entity.getCapturedAt()
        );
    }

    private TouchTypeEnum toTouchTypeEnum(TouchType type) {
        return TouchTypeEnum.valueOf(type.name());
    }

    private TouchType toTouchType(TouchTypeEnum typeEnum) {
        return TouchType.valueOf(typeEnum.name());
    }
}