package marketing.lead_service.lead.inter.rest.mapper;

import marketing.lead_service.lead.application.command.createlead.CreateLeadCommand;
import marketing.lead_service.lead.inter.rest.dto.CreateLeadRequest;
import org.springframework.stereotype.Component;

@Component
public class CreateLeadRequestMapper {
    public CreateLeadCommand toCommand(CreateLeadRequest r) {
        return new CreateLeadCommand(
                r.getFullName(),
                r.getEmail(),
                r.getPhone(),
                r.getCountryCode(),
                r.getVisitorId(),
                r.getSessionId(),
                r.getFormId(),
                r.getPageUrl(),
                r.getReferrerUrl(),
                r.getFields()
        );
    }
}
