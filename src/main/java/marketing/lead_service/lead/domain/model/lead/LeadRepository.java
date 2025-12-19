package marketing.lead_service.lead.domain.model.lead;

import java.util.List;
import java.util.Optional;

public interface LeadRepository {

    Lead save(Lead lead);

    Optional<Lead> findById(LeadId leadId);

    Optional<Lead> findByIdWithContact(LeadId leadId);

    Optional<Lead> findByLeadKey(LeadKey leadKey);

    List<Lead> findByVisitorId(String visitorId);

    List<Lead> findByJourneyId(String journeyId);

    List<Lead> findByStatus(LeadStatus status);

    List<Lead> findByStatusIn(List<LeadStatus> statuses);

    boolean existsByLeadKey(LeadKey leadKey);

    void delete(Lead lead);

    long countByStatus(LeadStatus status);
}
