package marketing.lead_service.lead.infrastructure.persistence.jpa;

import lombok.RequiredArgsConstructor;
import marketing.lead_service.lead.domain.model.assignment.LeadAssignment;
import marketing.lead_service.lead.domain.model.assignment.LeadAssignmentRepository;
import marketing.lead_service.lead.domain.model.lead.LeadId;
import marketing.lead_service.lead.infrastructure.persistence.mapper.LeadAssignmentMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LeadAssignmentRepositoryAdapter implements LeadAssignmentRepository {

    private final LeadAssignmentJpaRepository jpaRepository;
    private final LeadAssignmentMapper mapper;

    @Override
    public LeadAssignment save(LeadAssignment assignment) {
        var entity = mapper.toEntity(assignment);
        var saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<LeadAssignment> findById(Long assignmentId) {
        return jpaRepository.findById(assignmentId)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<LeadAssignment> findActiveByLeadId(LeadId leadId) {
        return jpaRepository.findActiveByLeadId(leadId.getValue())
                .map(mapper::toDomain);
    }

    @Override
    public List<LeadAssignment> findAllByLeadId(LeadId leadId) {
        return jpaRepository.findByLeadId(leadId.getValue()).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<LeadAssignment> findActiveByAssigneeId(String assigneeId) {
        return jpaRepository.findActiveByAssigneeId(assigneeId).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<LeadAssignment> findAllByAssigneeId(String assigneeId) {
        return jpaRepository.findByAssigneeId(assigneeId).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void delete(LeadAssignment assignment) {
        jpaRepository.deleteById(assignment.getId());
    }
}