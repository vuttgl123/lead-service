package marketing.lead_service.lead.infrastructure.persistence.mapper;

import marketing.lead_service.lead.domain.model.lead.*;
import marketing.lead_service.lead.infrastructure.persistence.entity.*;
import org.springframework.stereotype.Component;

@Component
public class LeadMapper {

    public LeadEntity toEntity(Lead lead) {
        return LeadEntity.builder()
                .leadId(lead.getLeadId().getValue())
                .leadKey(lead.getLeadKey().getValue())
                .status(toStatusEnum(lead.getStatus()))
                .sourceType(toSourceTypeEnum(lead.getSourceType()))
                .qualityScore(lead.getQualityScore())
                .notes(lead.getNotes())
                .visitorId(lead.getVisitorId())
                .sessionId(lead.getSessionId())
                .journeyId(lead.getJourneyId())
                .firstTouchAt(lead.getFirstTouchAt())
                .lastTouchAt(lead.getLastTouchAt())
                .conversionAt(lead.getConversionAt())
                .createdAt(lead.getCreatedAt())
                .updatedAt(lead.getUpdatedAt())
                .deletedAt(lead.getDeletedAt())
                .createdBy(lead.getCreatedBy())
                .modifiedBy(lead.getModifiedBy())
                .build();
    }

    public Lead toDomain(LeadEntity entity) {
        return Lead.reconstitute(
                LeadId.of(entity.getLeadId()),
                LeadKey.of(entity.getLeadKey()),
                toStatus(entity.getStatus()),
                toSourceType(entity.getSourceType()),
                entity.getQualityScore(),
                entity.getNotes(),
                entity.getVisitorId(),
                entity.getSessionId(),
                entity.getJourneyId(),
                entity.getFirstTouchAt(),
                entity.getLastTouchAt(),
                entity.getConversionAt(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.getDeletedAt(),
                entity.getCreatedBy(),
                entity.getModifiedBy()
        );
    }

    private LeadStatusEnum toStatusEnum(LeadStatus status) {
        return LeadStatusEnum.valueOf(status.name());
    }

    private LeadStatus toStatus(LeadStatusEnum statusEnum) {
        return LeadStatus.valueOf(statusEnum.name());
    }

    private SourceTypeEnum toSourceTypeEnum(SourceType sourceType) {
        return SourceTypeEnum.valueOf(sourceType.name());
    }

    private SourceType toSourceType(SourceTypeEnum sourceTypeEnum) {
        return SourceType.valueOf(sourceTypeEnum.name());
    }
}
