package marketing.lead_service.lead.application.command.createlead;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import marketing.lead_service.lead.application.port.out.LeadContactWritePort;
import marketing.lead_service.lead.application.port.out.LeadSubmissionWritePort;
import marketing.lead_service.lead.application.port.out.LeadWritePort;
import marketing.lead_service.lead.domain.model.lead.Lead;
import marketing.lead_service.lead.domain.model.lead.LeadSourceType;
import marketing.lead_service.lead.domain.model.lead.LeadStatus;

import marketing.lead_service.shared.application.CommandHandler;
import marketing.lead_service.shared.infrastructure.id.UlidGenerator;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CreateLeadHandler implements CommandHandler<CreateLeadCommand, CreateLeadResult> {


    @Override
    public CreateLeadResult handle(CreateLeadCommand command) {
        return null;
    }
}
