package marketing.lead_service.lead.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "lead_assignments", indexes = {
        @Index(name = "idx_assign_lead_time", columnList = "lead_id, assigned_at"),
        @Index(name = "idx_assign_assignee_active", columnList = "assignee_id, unassigned_at, assigned_at")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadAssignmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assignment_id")
    private Long assignmentId;

    @Column(name = "lead_id", length = 26, nullable = false)
    private String leadId;

    @Column(name = "assignee_id", length = 100, nullable = false)
    private String assigneeId;

    @Column(name = "assigned_by", length = 100)
    private String assignedBy;

    @Enumerated(EnumType.STRING)
    @Column(name = "assignment_type", nullable = false, length = 20)
    private AssignmentTypeEnum assignmentType;

    @Column(name = "assigned_at", nullable = false)
    private Instant assignedAt;

    @Column(name = "unassigned_at")
    private Instant unassignedAt;

    @PrePersist
    protected void onCreate() {
        assignedAt = Instant.now();
    }
}