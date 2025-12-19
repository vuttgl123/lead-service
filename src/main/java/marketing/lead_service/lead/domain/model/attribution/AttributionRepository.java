package marketing.lead_service.lead.domain.model.attribution;

import marketing.lead_service.lead.domain.model.lead.LeadId;

import java.util.List;
import java.util.Optional;

public interface AttributionRepository {

    AttributionSnapshot save(AttributionSnapshot snapshot);

    Optional<AttributionSnapshot> findById(Long attrId);

    Optional<AttributionSnapshot> findByLeadIdAndTouchType(LeadId leadId, TouchType touchType);

    List<AttributionSnapshot> findAllByLeadId(LeadId leadId);

    List<AttributionSnapshot> findByUtmCampaign(String utmCampaign);

    List<AttributionSnapshot> findByUtmSource(String utmSource);

    void delete(AttributionSnapshot snapshot);
}