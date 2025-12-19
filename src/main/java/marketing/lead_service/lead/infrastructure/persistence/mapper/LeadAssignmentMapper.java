package marketing.lead_service.lead.infrastructure.persistence.mapper;

import marketing.lead_service.lead.domain.model.assignment.AssignmentType;
import marketing.lead_service.lead.domain.model.assignment.LeadAssignment;
import marketing.lead_service.lead.domain.model.lead.LeadId;
import marketing.lead_service.lead.infrastructure.persistence.entity.AssignmentTypeEnum;
import marketing.lead_service.lead.infrastructure.persistence.entity.LeadAssignmentEntity;
import org.springframework.stereotype.Component;

@Component
public class LeadAssignmentMapper {

    public LeadAssignmentEntity toEntity(LeadAssignment assignment) {
        return LeadAssignmentEntity.builder()
                .assignmentId(assignment.getId())
                .leadId(assignment.getLeadId().getValue())
                .assigneeId(assignment.getAssigneeId())
                .assignedBy(assignment.getAssignedBy())
                .assignmentType(toAssignmentTypeEnum(assignment.getAssignmentType()))
                .assignedAt(assignment.getAssignedAt())
                .unassignedAt(assignment.getUnassignedAt())
                .build();
    }

    public LeadAssignment toDomain(LeadAssignmentEntity entity) {
        return LeadAssignment.reconstitute(
                entity.getAssignmentId(),
                LeadId.of(entity.getLeadId()),
                entity.getAssigneeId(),
                entity.getAssignedBy(),
                toAssignmentType(entity.getAssignmentType()),
                entity.getAssignedAt(),
                entity.getUnassignedAt()
        );
    }

    private AssignmentTypeEnum toAssignmentTypeEnum(AssignmentType type) {
        return AssignmentTypeEnum.valueOf(type.name());
    }

    private AssignmentType toAssignmentType(AssignmentTypeEnum typeEnum) {
        return AssignmentType.valueOf(typeEnum.name());
    }
}