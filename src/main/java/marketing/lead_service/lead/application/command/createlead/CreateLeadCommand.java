package marketing.lead_service.lead.application.command.createlead;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import marketing.lead_service.shared.application.Command;

import java.util.Map;

public record CreateLeadCommand(
        @Size(max = 150) String fullName,
        @Email @Size(max = 254) String email,
        @Size(max = 30) String phone,
        @Size(max = 5) String countryCode,

        @Size(max = 26) String visitorId,
        @Size(max = 26) String sessionId,

        @Size(max = 100) String formId,
        @Size(max = 500) String pageUrl,
        @Size(max = 500) String referrerUrl,

        Map<String, Object> fields
) implements Command {
    public boolean hasEmail() { return email != null && !email.isBlank(); }
    public boolean hasPhone() { return phone != null && !phone.isBlank(); }
}
