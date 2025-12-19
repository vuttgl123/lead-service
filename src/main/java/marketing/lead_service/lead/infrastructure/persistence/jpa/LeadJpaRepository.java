package marketing.lead_service.lead.infrastructure.persistence.jpa;

import marketing.lead_service.lead.infrastructure.persistence.entity.LeadEntity;
import marketing.lead_service.lead.infrastructure.persistence.entity.LeadStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface LeadJpaRepository extends JpaRepository<LeadEntity, String> {

    Optional<LeadEntity> findByLeadKey(String leadKey);

    List<LeadEntity> findByVisitorId(String visitorId);

    List<LeadEntity> findByJourneyId(String journeyId);

    List<LeadEntity> findByStatus(LeadStatusEnum status);

    List<LeadEntity> findByStatusIn(List<LeadStatusEnum> statuses);

    boolean existsByLeadKey(String leadKey);

    long countByStatus(LeadStatusEnum status);

    @Query("SELECT l FROM LeadEntity l WHERE l.sessionId = :sessionId ORDER BY l.createdAt DESC")
    List<LeadEntity> findBySessionIdOrderByCreatedAtDesc(@Param("sessionId") String sessionId);
}