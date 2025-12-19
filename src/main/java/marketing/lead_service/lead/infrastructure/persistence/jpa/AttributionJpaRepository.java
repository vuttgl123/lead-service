package marketing.lead_service.lead.infrastructure.persistence.jpa;

import marketing.lead_service.lead.infrastructure.persistence.entity.AttributionEntity;
import marketing.lead_service.lead.infrastructure.persistence.entity.TouchTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AttributionJpaRepository extends JpaRepository<AttributionEntity, Long> {

    List<AttributionEntity> findByLeadId(String leadId);

    @Query("SELECT a FROM AttributionEntity a WHERE a.leadId = :leadId AND a.touchType = :touchType")
    Optional<AttributionEntity> findByLeadIdAndTouchType(
            @Param("leadId") String leadId,
            @Param("touchType") TouchTypeEnum touchType
    );

    List<AttributionEntity> findByUtmCampaign(String utmCampaign);

    List<AttributionEntity> findByUtmSource(String utmSource);
}