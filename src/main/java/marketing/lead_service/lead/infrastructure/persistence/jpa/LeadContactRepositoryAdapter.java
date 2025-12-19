package marketing.lead_service.lead.infrastructure.persistence.jpa;

import lombok.RequiredArgsConstructor;
import marketing.lead_service.lead.domain.model.contact.LeadContact;
import marketing.lead_service.lead.domain.model.contact.LeadContactRepository;
import marketing.lead_service.lead.domain.model.lead.LeadId;
import marketing.lead_service.lead.infrastructure.persistence.mapper.LeadContactMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LeadContactRepositoryAdapter implements LeadContactRepository {

    private final LeadContactJpaRepository jpaRepository;
    private final LeadContactMapper mapper;

    @Override
    public LeadContact save(LeadContact contact) {
        var entity = mapper.toEntity(contact);
        var saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<LeadContact> findById(Long contactId) {
        return jpaRepository.findById(contactId)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<LeadContact> findPrimaryByLeadId(LeadId leadId) {
        return jpaRepository.findPrimaryByLeadId(leadId.getValue())
                .map(mapper::toDomain);
    }

    @Override
    public List<LeadContact> findAllByLeadId(LeadId leadId) {
        return jpaRepository.findByLeadId(leadId.getValue()).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<LeadContact> findByEmailNormalized(String emailNormalized) {
        return jpaRepository.findByEmailNormalized(emailNormalized).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<LeadContact> findByPhoneE164(String phoneE164) {
        return jpaRepository.findByPhoneE164(phoneE164).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void delete(LeadContact contact) {
        jpaRepository.deleteById(contact.getId());
    }
}