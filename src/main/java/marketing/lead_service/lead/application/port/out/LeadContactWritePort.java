package marketing.lead_service.lead.application.port.out;

public interface LeadContactWritePort {
    void savePrimaryContact(
            String leadId,
            String fullName,
            String email,
            String phone,
            String countryCode,
            String emailNormalized,
            String phoneE164
    );
}
