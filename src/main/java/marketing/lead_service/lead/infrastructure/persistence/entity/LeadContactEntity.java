package marketing.lead_service.lead.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "lead_contacts", indexes = {
        @Index(name = "idx_contacts_lead", columnList = "lead_id"),
        @Index(name = "idx_contacts_email_norm", columnList = "email_normalized"),
        @Index(name = "idx_contacts_phone_e164", columnList = "phone_e164")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadContactEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contact_id")
    private Long contactId;

    @Column(name = "lead_id", length = 26, nullable = false)
    private String leadId;

    @Column(name = "full_name", length = 150)
    private String fullName;

    @Column(name = "email", length = 254)
    private String email;

    @Column(name = "phone", length = 30)
    private String phone;

    @Column(name = "country_code", length = 5)
    private String countryCode;

    @Column(name = "company", length = 200)
    private String company;

    @Column(name = "job_title", length = 100)
    private String jobTitle;

    @Column(name = "email_normalized", length = 254)
    private String emailNormalized;

    @Column(name = "phone_e164", length = 30)
    private String phoneE164;

    @Column(name = "is_primary", nullable = false)
    private Boolean isPrimary;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }
}