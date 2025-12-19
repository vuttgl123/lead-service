package marketing.lead_service.lead.infrastructure.persistence.jpa;

import lombok.RequiredArgsConstructor;
import marketing.lead_service.lead.domain.model.attribution.AttributionRepository;
import marketing.lead_service.lead.domain.model.attribution.AttributionSnapshot;
import marketing.lead_service.lead.domain.model.attribution.TouchType;
import marketing.lead_service.lead.domain.model.lead.LeadId;
import marketing.lead_service.lead.infrastructure.persistence.entity.TouchTypeEnum;
import marketing.lead_service.lead.infrastructure.persistence.mapper.AttributionMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AttributionRepositoryAdapter implements AttributionRepository {

    private final AttributionJpaRepository jpaRepository;
    private final AttributionMapper mapper;

    @Override
    public AttributionSnapshot save(AttributionSnapshot snapshot) {
        var entity = mapper.toEntity(snapshot);
        var saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<AttributionSnapshot> findById(Long attrId) {
        return jpaRepository.findById(attrId)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<AttributionSnapshot> findByLeadIdAndTouchType(LeadId leadId, TouchType touchType) {
        return jpaRepository.findByLeadIdAndTouchType(
                leadId.getValue(),
                TouchTypeEnum.valueOf(touchType.name())
        ).map(mapper::toDomain);
    }

    @Override
    public List<AttributionSnapshot> findAllByLeadId(LeadId leadId) {
        return jpaRepository.findByLeadId(leadId.getValue()).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<AttributionSnapshot> findByUtmCampaign(String utmCampaign) {
        return jpaRepository.findByUtmCampaign(utmCampaign).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<AttributionSnapshot> findByUtmSource(String utmSource) {
        return jpaRepository.findByUtmSource(utmSource).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void delete(AttributionSnapshot snapshot) {
        jpaRepository.deleteById(snapshot.getId());
    }
}