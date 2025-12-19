package marketing.lead_service.lead.infrastructure.persistence.mapper;

import marketing.lead_service.lead.domain.model.contact.LeadContact;
import marketing.lead_service.lead.domain.model.lead.LeadId;
import marketing.lead_service.lead.infrastructure.persistence.entity.LeadContactEntity;
import org.springframework.stereotype.Component;

@Component
public class LeadContactMapper {

    public LeadContactEntity toEntity(LeadContact contact) {
        return LeadContactEntity.builder()
                .contactId(contact.getId())
                .leadId(contact.getLeadId().getValue())
                .fullName(contact.getFullName())
                .email(contact.getEmail())
                .phone(contact.getPhone())
                .countryCode(contact.getCountryCode())
                .company(contact.getCompany())
                .jobTitle(contact.getJobTitle())
                .emailNormalized(contact.getEmailNormalized())
                .phoneE164(contact.getPhoneE164())
                .isPrimary(contact.isPrimary())
                .createdAt(contact.getCreatedAt())
                .build();
    }

    public LeadContact toDomain(LeadContactEntity entity) {
        return LeadContact.reconstitute(
                entity.getContactId(),
                LeadId.of(entity.getLeadId()),
                entity.getFullName(),
                entity.getEmail(),
                entity.getPhone(),
                entity.getCountryCode(),
                entity.getCompany(),
                entity.getJobTitle(),
                entity.getEmailNormalized(),
                entity.getPhoneE164(),
                entity.getIsPrimary(),
                entity.getCreatedAt()
        );
    }
}