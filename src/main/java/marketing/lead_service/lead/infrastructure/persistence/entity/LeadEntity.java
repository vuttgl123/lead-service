package marketing.lead_service.lead.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;


import java.time.Instant;

@Entity
@Table(name = "leads")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE leads SET deleted_at = NOW() WHERE lead_id = ?")
public class LeadEntity {

    @Id
    @Column(name = "lead_id", length = 26, nullable = false)
    private String leadId;

    @Column(name = "lead_key", length = 64, nullable = false, unique = true)
    private String leadKey;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private LeadStatusEnum status;

    @Enumerated(EnumType.STRING)
    @Column(name = "source_type", nullable = false, length = 20)
    private SourceTypeEnum sourceType;

    @Column(name = "quality_score")
    private Integer qualityScore;

    @Column(name = "notes", length = 1000)
    private String notes;

    @Column(name = "visitor_id", length = 26)
    private String visitorId;

    @Column(name = "session_id", length = 26)
    private String sessionId;

    @Column(name = "journey_id", length = 26)
    private String journeyId;

    @Column(name = "first_touch_at")
    private Instant firstTouchAt;

    @Column(name = "last_touch_at")
    private Instant lastTouchAt;

    @Column(name = "conversion_at")
    private Instant conversionAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    @Column(name = "created_by", length = 100)
    private String createdBy;

    @Column(name = "modified_by", length = 100)
    private String modifiedBy;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}