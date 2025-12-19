package marketing.lead_service.lead.inter.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import marketing.lead_service.lead.application.command.createlead.CreateLeadCommand;
import marketing.lead_service.lead.application.command.createlead.CreateLeadHandler;
import marketing.lead_service.lead.application.command.createlead.CreateLeadResult;
import marketing.lead_service.lead.inter.rest.dto.CreateLeadRequest;
import marketing.lead_service.lead.inter.rest.dto.CreateLeadResponse;
import marketing.lead_service.lead.inter.rest.mapper.CreateLeadRequestMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/leads")
public class LeadController {

    private final CreateLeadHandler createLeadHandler;
    private final CreateLeadRequestMapper mapper;

    @PostMapping
    public ResponseEntity<CreateLeadResponse> create(@Valid @RequestBody CreateLeadRequest request) {
        CreateLeadCommand cmd = mapper.toCommand(request);
        CreateLeadResult result = createLeadHandler.handle(cmd);

        return ResponseEntity.ok(new CreateLeadResponse(result.leadId(), result.isDuplicate()));
    }
}
