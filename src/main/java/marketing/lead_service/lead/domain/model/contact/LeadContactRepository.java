package marketing.lead_service.lead.domain.model.contact;

import marketing.lead_service.lead.domain.model.lead.LeadId;

import java.util.List;
import java.util.Optional;

public interface LeadContactRepository {

    LeadContact save(LeadContact contact);

    Optional<LeadContact> findById(Long contactId);

    Optional<LeadContact> findPrimaryByLeadId(LeadId leadId);

    List<LeadContact> findAllByLeadId(LeadId leadId);

    List<LeadContact> findByEmailNormalized(String emailNormalized);

    List<LeadContact> findByPhoneE164(String phoneE164);

    void delete(LeadContact contact);
}
