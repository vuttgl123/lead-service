package marketing.lead_service.lead.infrastructure.persistence.jpa;

import lombok.RequiredArgsConstructor;
import marketing.lead_service.lead.application.port.out.LeadSubmissionWritePort;
import marketing.lead_service.lead.infrastructure.persistence.entity.LeadSubmissionEntity;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class LeadSubmissionWritePortAdapter implements LeadSubmissionWritePort {



}
