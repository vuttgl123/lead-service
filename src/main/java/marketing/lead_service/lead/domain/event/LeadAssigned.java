package marketing.lead_service.lead.domain.event;

import lombok.Getter;
import lombok.ToString;
import marketing.lead_service.shared.domain.DomainEvent;

import java.time.Instant;

@Getter
@ToString
public class LeadAssigned implements DomainEvent {

    public static final String TYPE = "LEAD_ASSIGNED";

    private final String leadId;
    private final String assigneeId;
    private final String assignedBy;
    private final String assignmentType;
    private final Instant occurredAt;

    public LeadAssigned(
            String leadId,
            String assigneeId,
            String assignedBy,
            String assignmentType,
            Instant occurredAt
    ) {
        this.leadId = leadId;
        this.assigneeId = assigneeId;
        this.assignedBy = assignedBy;
        this.assignmentType = assignmentType;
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
