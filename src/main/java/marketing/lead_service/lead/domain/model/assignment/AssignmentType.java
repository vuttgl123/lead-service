package marketing.lead_service.lead.domain.model.assignment;

public enum AssignmentType {
    MANUAL,
    AUTO_RULE,
    ROUND_ROBIN,
    LEAD_SCORE,
    TERRITORY;

    public boolean isAutomated() {
        return this != MANUAL;
    }
}
