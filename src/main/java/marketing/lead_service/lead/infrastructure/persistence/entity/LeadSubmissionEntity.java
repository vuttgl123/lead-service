package marketing.lead_service.lead.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "lead_submissions",
        indexes = {
                @Index(name = "idx_submissions_lead_time", columnList = "lead_id, submitted_at")
        }
)
public class LeadSubmissionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "submission_id", nullable = false)
    private Long submissionId;

    @Column(name = "lead_id", length = 26, nullable = false)
    private String leadId;

//    @Enumerated(EnumType.STRING)
//    @Column(name = "channel", nullable = false)
//    private SubmissionChannel channel;

    @Column(name = "form_id", length = 100)
    private String formId;

    @Column(name = "page_url", length = 500)
    private String pageUrl;

    @Column(name = "referrer_url", length = 500)
    private String referrerUrl;

    @Lob
    @Column(name = "payload", nullable = false, columnDefinition = "json")
    private String payloadJson;

    @Column(name = "submitted_at", nullable = false)
    private LocalDateTime submittedAt;
}
