package marketing.lead_service.lead.inter.rest.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateLeadRequest {

    @Size(max = 150)
    private String fullName;

    @Email
    @Size(max = 254)
    private String email;

    @Size(max = 30)
    private String phone;

    @Size(max = 5)
    private String countryCode;

    @Size(max = 26)
    private String visitorId;

    @Size(max = 26)
    private String sessionId;

    @Size(max = 100)
    private String formId;

    @Size(max = 500)
    private String pageUrl;

    @Size(max = 500)
    private String referrerUrl;

    private Map<String, Object> fields;
}
