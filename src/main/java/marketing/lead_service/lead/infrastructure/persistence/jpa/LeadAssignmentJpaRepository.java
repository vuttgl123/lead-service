package marketing.lead_service.lead.infrastructure.persistence.jpa;

import marketing.lead_service.lead.infrastructure.persistence.entity.LeadAssignmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface LeadAssignmentJpaRepository extends JpaRepository<LeadAssignmentEntity, Long> {

    List<LeadAssignmentEntity> findByLeadId(String leadId);

    @Query("SELECT a FROM LeadAssignmentEntity a WHERE a.leadId = :leadId AND a.unassignedAt IS NULL ORDER BY a.assignedAt DESC")
    Optional<LeadAssignmentEntity> findActiveByLeadId(@Param("leadId") String leadId);

    @Query("SELECT a FROM LeadAssignmentEntity a WHERE a.assigneeId = :assigneeId AND a.unassignedAt IS NULL")
    List<LeadAssignmentEntity> findActiveByAssigneeId(@Param("assigneeId") String assigneeId);

    List<LeadAssignmentEntity> findByAssigneeId(String assigneeId);
}