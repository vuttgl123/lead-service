package marketing.lead_service.lead.infrastructure.persistence.jpa;

import marketing.lead_service.lead.infrastructure.persistence.entity.LeadContactEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface LeadContactJpaRepository extends JpaRepository<LeadContactEntity, Long> {

    List<LeadContactEntity> findByLeadId(String leadId);

    @Query("SELECT c FROM LeadContactEntity c WHERE c.leadId = :leadId AND c.isPrimary = true")
    Optional<LeadContactEntity> findPrimaryByLeadId(@Param("leadId") String leadId);

    List<LeadContactEntity> findByEmailNormalized(String emailNormalized);

    List<LeadContactEntity> findByPhoneE164(String phoneE164);
}