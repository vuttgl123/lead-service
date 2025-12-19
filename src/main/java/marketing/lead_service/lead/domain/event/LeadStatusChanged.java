package marketing.lead_service.lead.domain.event;

import lombok.Getter;
import lombok.ToString;
import marketing.lead_service.shared.domain.DomainEvent;

import java.time.Instant;

@Getter
@ToString
public class LeadStatusChanged implements DomainEvent {

    public static final String TYPE = "LEAD_STATUS_CHANGED";

    private final String leadId;
    private final String oldStatus;
    private final String newStatus;
    private final String reason;
    private final String changedBy;
    private final Instant occurredAt;

    public LeadStatusChanged(
            String leadId,
            String oldStatus,
            String newStatus,
            String reason,
            String changedBy,
            Instant occurredAt
    ) {
        this.leadId = leadId;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.reason = reason;
        this.changedBy = changedBy;
        this.occurredAt = occurredAt != null ? occurredAt : Instant.now();
    }


    @Override
    public Instant occurredAt() {
        return occurredAt;
    }

    @Override
    public String eventType() {
        return TYPE;
    }

    @Override
    public String aggregateId() {
        return String.valueOf(leadId);
    }
}
