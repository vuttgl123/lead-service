package marketing.lead_service.lead.application.command.createlead;

import marketing.lead_service.shared.application.Result;

public record CreateLeadResult(
        String leadId,
        boolean isDuplicate
) implements Result {}
