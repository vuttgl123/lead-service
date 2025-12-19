package marketing.lead_service.lead.domain.model.lead;

import lombok.Getter;
import marketing.lead_service.shared.domain.AbstractValueObject;
import marketing.lead_service.lead.domain.model.contact.LeadContact;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@Getter
public class LeadKey extends AbstractValueObject implements Serializable {

    @NotBlank
    private final String value;

    private LeadKey(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("LeadKey cannot be null or empty");
        }
        this.value = value;
    }

    public static LeadKey of(String value) {
        return new LeadKey(value);
    }

    public static LeadKey from(LeadContact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("LeadContact cannot be null");
        }

        String normalizedKey = normalizeContact(
                contact.getEmail(),
                contact.getPhone()
        );

        return new LeadKey(hashSHA256(normalizedKey));
    }

    public static LeadKey from(String email, String phone) {
        String normalizedKey = normalizeContact(email, phone);
        return new LeadKey(hashSHA256(normalizedKey));
    }

    private static String normalizeContact(String email, String phone) {
        StringBuilder sb = new StringBuilder();

        if (email != null && !email.isBlank()) {
            sb.append(email.trim().toLowerCase());
        }

        if (phone != null && !phone.isBlank()) {
            String cleanPhone = phone.replaceAll("[^0-9+]", "");
            if (sb.length() > 0) {
                sb.append("|");
            }
            sb.append(cleanPhone);
        }

        if (sb.length() == 0) {
            throw new IllegalArgumentException("Either email or phone must be provided");
        }

        return sb.toString();
    }

    private static String hashSHA256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));

            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not available", e);
        }
    }

    @Override
    protected boolean equalsByValue(AbstractValueObject other) {
        return other instanceof LeadKey leadKey && this.value.equals(leadKey.value);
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