package marketing.lead_service.lead.domain.model.lead;

import lombok.Getter;
import marketing.lead_service.shared.domain.AbstractValueObject;
import marketing.lead_service.shared.infrastructure.id.UlidGenerator;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;
import java.time.Clock;

@Getter
public class LeadId extends AbstractValueObject implements Serializable {

    @NotBlank
    @Getter
    private final String value;

    private static final UlidGenerator ID_GENERATOR = new UlidGenerator(Clock.systemUTC());

    private LeadId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("LeadId cannot be null or empty");
        }
        this.value = value;
    }

    public static LeadId of(String value) {
        return new LeadId(value);
    }

    public static LeadId generate() {
        return new LeadId(ID_GENERATOR.newId());
    }

    @Override
    protected boolean equalsByValue(AbstractValueObject other) {
        return other instanceof LeadId leadId && this.value.equals(leadId.value);
    }

    @Override
    protected int hashCodeByValue() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return value;
    }
}