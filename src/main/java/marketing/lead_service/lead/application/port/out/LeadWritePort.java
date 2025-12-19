package marketing.lead_service.lead.application.port.out;

import marketing.lead_service.lead.domain.model.lead.Lead;

import java.util.Optional;

public interface LeadWritePort {
    Optional<Lead> findByLeadKey(String leadKey);
    Lead save(Lead lead);
}
