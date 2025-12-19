package marketing.lead_service.lead.domain.model.assignment;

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
public class LeadAssignment extends Entity<Long> {

    @NotNull
    private LeadId leadId;

    @NotBlank
    @Size(max = 100)
    private String assigneeId;

    @Size(max = 100)
    private String assignedBy;

    @NotNull
    private AssignmentType assignmentType;

    @NotNull
    private Instant assignedAt;

    private Instant unassignedAt;

    private LeadAssignment() {
        super();
    }

    public static LeadAssignment reconstitute(
            Long assignmentId,
            LeadId leadId,
            String assigneeId,
            String assignedBy,
            AssignmentType assignmentType,
            Instant assignedAt,
            Instant unassignedAt
    ) {
        var assignment = new LeadAssignment();
        assignment.setId(assignmentId);
        assignment.leadId = leadId;
        assignment.assigneeId = assigneeId;
        assignment.assignedBy = assignedBy;
        assignment.assignmentType = assignmentType;
        assignment.assignedAt = assignedAt;
        assignment.unassignedAt = unassignedAt;
        return assignment;
    }

    public static LeadAssignment create(
            LeadId leadId,
            String assigneeId,
            String assignedBy,
            AssignmentType assignmentType
    ) {
        if (assigneeId == null || assigneeId.isBlank()) {
            throw new IllegalArgumentException("Assignee ID cannot be empty");
        }

        var assignment = new LeadAssignment();
        assignment.leadId = leadId;
        assignment.assigneeId = assigneeId;
        assignment.assignedBy = assignedBy;
        assignment.assignmentType = assignmentType;
        assignment.assignedAt = Instant.now();

        return assignment;
    }

    public static LeadAssignment createManual(
            LeadId leadId,
            String assigneeId,
            String assignedBy
    ) {
        return create(leadId, assigneeId, assignedBy, AssignmentType.MANUAL);
    }

    public static LeadAssignment createAutomatic(
            LeadId leadId,
            String assigneeId,
            AssignmentType assignmentType
    ) {
        return create(leadId, assigneeId, "SYSTEM", assignmentType);
    }

    public void unassign() {
        if (this.unassignedAt != null) {
            throw new IllegalStateException("Assignment already unassigned");
        }
        this.unassignedAt = Instant.now();
        markAsModified();
    }

    public boolean isActive() {
        return this.unassignedAt == null;
    }

    public boolean isUnassigned() {
        return this.unassignedAt != null;
    }

    public boolean isManual() {
        return this.assignmentType == AssignmentType.MANUAL;
    }

    public boolean isAutomatic() {
        return this.assignmentType.isAutomated();
    }
}