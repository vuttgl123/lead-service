package marketing.lead_service.lead.infrastructure.persistence.jpa;

import marketing.lead_service.lead.infrastructure.persistence.entity.LeadSubmissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeadSubmissionJpaRepository extends JpaRepository<LeadSubmissionEntity, Long> {
}
