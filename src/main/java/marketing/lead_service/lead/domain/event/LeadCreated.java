package marketing.lead_service.lead.domain.event;

import lombok.Getter;
import lombok.ToString;
import marketing.lead_service.shared.domain.DomainEvent;

import java.time.Instant;

@Getter
@ToString
public class LeadCreated implements DomainEvent {

    private final String leadId;
    private final String leadKey;
    private final String email;
    private final String phone;
    private final String fullName;
    private final String sourceType;
    private final String visitorId;
    private final String sessionId;
    private final String journeyId;
    private final Instant occurredAt;

    public LeadCreated(
            String leadId,
            String leadKey,
            String email,
            String phone,
            String fullName,
            String sourceType,
            String visitorId,
            String sessionId,
            String journeyId,
            Instant occurredAt
    ) {
        this.leadId = leadId;
        this.leadKey = leadKey;
        this.email = email;
        this.phone = phone;
        this.fullName = fullName;
        this.sourceType = sourceType;
        this.visitorId = visitorId;
        this.sessionId = sessionId;
        this.journeyId = journeyId;
        this.occurredAt = occurredAt;
    }


    @Override
    public Instant occurredAt() {
        return occurredAt;
    }

    @Override
    public String eventType() {
        return "LEAD_CREATED";
    }

    @Override
    public String aggregateId() {
        return String.valueOf(leadId);
    }
}
