package marketing.lead_service.lead.inter.rest.dto;

public record CreateLeadResponse(
        String leadId,
        boolean duplicate
) {}
