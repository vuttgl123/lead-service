package marketing.lead_service.lead.domain.model.lead;

public enum SourceType {
    WEB_FORM("web_form"),
    CHAT("chat"),
    PHONE("phone"),
    EMAIL("email"),
    MANUAL("manual"),
    API("api"),
    IMPORT("import");

    private final String value;

    SourceType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static SourceType fromValue(String value) {
        for (SourceType type : values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown SourceType: " + value);
    }

    public boolean isAutomated() {
        return this == WEB_FORM || this == CHAT || this == API;
    }

    public boolean requiresManualEntry() {
        return this == MANUAL || this == IMPORT || this == PHONE || this == EMAIL;
    }
}

