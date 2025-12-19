package marketing.lead_service.lead.infrastructure.persistence.jpa;

import lombok.RequiredArgsConstructor;
import marketing.lead_service.lead.domain.model.lead.*;
import marketing.lead_service.lead.infrastructure.persistence.entity.LeadStatusEnum;
import marketing.lead_service.lead.infrastructure.persistence.mapper.LeadMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LeadRepositoryAdapter implements LeadRepository {

    private final LeadJpaRepository jpaRepository;
    private final LeadMapper mapper;

    @Override
    public Lead save(Lead lead) {
        var entity = mapper.toEntity(lead);
        var saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Lead> findById(LeadId leadId) {
        return jpaRepository.findById(leadId.getValue())
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Lead> findByIdWithContact(LeadId leadId) {
        return findById(leadId);
    }

    @Override
    public Optional<Lead> findByLeadKey(LeadKey leadKey) {
        return jpaRepository.findByLeadKey(leadKey.getValue())
                .map(mapper::toDomain);
    }

    @Override
    public List<Lead> findByVisitorId(String visitorId) {
        return jpaRepository.findByVisitorId(visitorId).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Lead> findByJourneyId(String journeyId) {
        return jpaRepository.findByJourneyId(journeyId).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Lead> findByStatus(LeadStatus status) {
        return jpaRepository.findByStatus(LeadStatusEnum.valueOf(status.name())).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Lead> findByStatusIn(List<LeadStatus> statuses) {
        var statusEnums = statuses.stream()
                .map(s -> LeadStatusEnum.valueOf(s.name()))
                .toList();
        return jpaRepository.findByStatusIn(statusEnums).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsByLeadKey(LeadKey leadKey) {
        return jpaRepository.existsByLeadKey(leadKey.getValue());
    }

    @Override
    public void delete(Lead lead) {
        jpaRepository.deleteById(lead.getLeadId().getValue());
    }

    @Override
    public long countByStatus(LeadStatus status) {
        return jpaRepository.countByStatus(LeadStatusEnum.valueOf(status.name()));
    }
}