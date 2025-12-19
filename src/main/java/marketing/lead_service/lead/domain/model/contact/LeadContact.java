package marketing.lead_service.lead.domain.model.contact;

import lombok.*;
import lombok.experimental.Accessors;
import marketing.lead_service.lead.domain.model.assignment.AssignmentType;
import marketing.lead_service.lead.domain.model.assignment.LeadAssignment;
import marketing.lead_service.shared.domain.Entity;
import marketing.lead_service.lead.domain.model.lead.LeadId;

import jakarta.validation.constraints.*;

import java.time.Instant;

@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class LeadContact extends Entity<Long> {

    @NotNull
    private LeadId leadId;

    @Size(max = 150)
    private String fullName;

    @Email
    @Size(max = 254)
    private String email;

    @Size(max = 30)
    private String phone;

    @Size(max = 5)
    private String countryCode;

    @Size(max = 200)
    private String company;

    @Size(max = 100)
    private String jobTitle;

    private String emailNormalized;
    private String phoneE164;

    private boolean primary;

    private LeadContact() {
        super();
    }

    public static LeadContact reconstitute(
            Long contactId,
            LeadId leadId,
            String fullName,
            String email,
            String phone,
            String countryCode,
            String company,
            String jobTitle,
            String emailNormalized,
            String phoneE164,
            boolean primary,
            Instant createdAt
    ) {
        var contact = new LeadContact();

        contact.setId(contactId);
        contact.leadId = leadId;
        contact.fullName = fullName;
        contact.email = email;
        contact.phone = phone;
        contact.countryCode = countryCode;
        contact.company = company;
        contact.jobTitle = jobTitle;
        contact.emailNormalized = emailNormalized;
        contact.phoneE164 = phoneE164;
        contact.primary = primary;

        contact.setCreatedAt(createdAt);

        return contact;
    }

    public static LeadContact create(
            LeadId leadId,
            String fullName,
            String email,
            String phone,
            String countryCode,
            String company,
            String jobTitle,
            boolean primary
    ) {
        var contact = new LeadContact();
        contact.leadId = leadId;
        contact.fullName = fullName;
        contact.email = email;
        contact.phone = phone;
        contact.countryCode = countryCode;
        contact.company = company;
        contact.jobTitle = jobTitle;
        contact.primary = primary;

        contact.emailNormalized = normalizeEmail(email);
        contact.phoneE164 = normalizePhone(phone);

        return contact;
    }

    public static LeadContact createPrimary(
            LeadId leadId,
            String fullName,
            String email,
            String phone
    ) {
        return create(leadId, fullName, email, phone, null, null, null, true);
    }

    public void updateContact(
            String fullName,
            String email,
            String phone,
            String company,
            String jobTitle
    ) {
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.company = company;
        this.jobTitle = jobTitle;

        this.emailNormalized = normalizeEmail(email);
        this.phoneE164 = normalizePhone(phone);

        markAsModified();
    }

    public void markAsPrimary() {
        this.primary = true;
        markAsModified();
    }

    public void markAsSecondary() {
        this.primary = false;
        markAsModified();
    }

    public boolean hasValidContact() {
        return (email != null && !email.isBlank()) ||
                (phone != null && !phone.isBlank());
    }

    public boolean hasEmail() {
        return email != null && !email.isBlank();
    }

    public boolean hasPhone() {
        return phone != null && !phone.isBlank();
    }

    private static String normalizeEmail(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }
        return email.trim().toLowerCase();
    }

    private static String normalizePhone(String phone) {
        if (phone == null || phone.isBlank()) {
            return null;
        }
        String cleaned = phone.replaceAll("[^0-9+]", "");
        if (cleaned.startsWith("+")) {
            return cleaned;
        }
        return cleaned;
    }
}