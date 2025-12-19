package marketing.lead_service.lead.domain.model.lead;

public enum LeadStatus {
    NEW,
    CONTACTED,
    QUALIFIED,
    DISQUALIFIED,
    WON,
    LOST;

    public boolean isActive() {
        return this == NEW || this == CONTACTED || this == QUALIFIED;
    }

    public boolean isClosed() {
        return this == WON || this == LOST || this == DISQUALIFIED;
    }

    public boolean canBeReactivated() {
        return this == DISQUALIFIED;
    }
}