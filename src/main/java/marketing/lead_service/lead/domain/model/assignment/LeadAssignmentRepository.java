package marketing.lead_service.lead.domain.model.assignment;

import marketing.lead_service.lead.domain.model.lead.LeadId;

import java.util.List;
import java.util.Optional;

public interface LeadAssignmentRepository {

    LeadAssignment save(LeadAssignment assignment);

    Optional<LeadAssignment> findById(Long assignmentId);

    Optional<LeadAssignment> findActiveByLeadId(LeadId leadId);

    List<LeadAssignment> findAllByLeadId(LeadId leadId);

    List<LeadAssignment> findActiveByAssigneeId(String assigneeId);

    List<LeadAssignment> findAllByAssigneeId(String assigneeId);

    void delete(LeadAssignment assignment);
}