package marketing.lead_service.lead.domain.model.lead;

import lombok.*;
import lombok.experimental.Accessors;
import marketing.lead_service.lead.domain.model.assignment.AssignmentType;
import marketing.lead_service.shared.domain.AggregateRoot;
import marketing.lead_service.shared.domain.SoftDeletable;
import marketing.lead_service.shared.domain.Auditable;
import marketing.lead_service.lead.domain.event.*;
import marketing.lead_service.lead.domain.model.contact.LeadContact;
import marketing.lead_service.lead.domain.model.assignment.LeadAssignment;

import jakarta.validation.constraints.*;

import java.time.Instant;
import java.util.*;

@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
@Accessors(chain = true)
public class Lead extends AggregateRoot implements SoftDeletable, Auditable<String> {

    @EqualsAndHashCode.Include
    @NotNull
    private LeadId leadId;

    @NotNull
    private LeadKey leadKey;

    @NotNull
    private LeadStatus status;

    @NotNull
    private SourceType sourceType;

    @Min(0) @Max(100)
    private Integer qualityScore;

    @Size(max = 1000)
    private String notes;

    private String visitorId;
    private String sessionId;
    private String journeyId;

    private Instant firstTouchAt;
    private Instant lastTouchAt;
    private Instant conversionAt;

    @NotNull
    private Instant createdAt;

    @NotNull
    private Instant updatedAt;

    private Instant deletedAt;

    private String createdBy;
    private String modifiedBy;

    @Setter
    private transient LeadContact primaryContact;

    @Setter
    private transient LeadAssignment currentAssignment;

    private Lead() {}

    public static Lead reconstitute(
            LeadId leadId,
            LeadKey leadKey,
            LeadStatus status,
            SourceType sourceType,
            Integer qualityScore,
            String notes,
            String visitorId,
            String sessionId,
            String journeyId,
            Instant firstTouchAt,
            Instant lastTouchAt,
            Instant conversionAt,
            Instant createdAt,
            Instant updatedAt,
            Instant deletedAt,
            String createdBy,
            String modifiedBy
    ) {
        var lead = new Lead();
        lead.leadId = leadId;
        lead.leadKey = leadKey;
        lead.status = status;
        lead.sourceType = sourceType;
        lead.qualityScore = qualityScore;
        lead.notes = notes;
        lead.visitorId = visitorId;
        lead.sessionId = sessionId;
        lead.journeyId = journeyId;
        lead.firstTouchAt = firstTouchAt;
        lead.lastTouchAt = lastTouchAt;
        lead.conversionAt = conversionAt;
        lead.createdAt = createdAt;
        lead.updatedAt = updatedAt;
        lead.deletedAt = deletedAt;
        lead.createdBy = createdBy;
        lead.modifiedBy = modifiedBy;
        return lead;
    }

    public static Lead createFromSubmission(
            LeadContact contact,
            SourceType sourceType,
            String visitorId,
            String sessionId,
            String journeyId,
            Instant firstTouchAt,
            Instant lastTouchAt
    ) {
        if (contact == null || !contact.hasValidContact()) {
            throw new IllegalArgumentException("Lead must have valid contact info (email or phone)");
        }

        var lead = new Lead();
        lead.leadId = LeadId.generate();
        lead.leadKey = LeadKey.from(contact);
        lead.status = LeadStatus.NEW;
        lead.sourceType = sourceType;
        lead.qualityScore = 0;

        lead.visitorId = visitorId;
        lead.sessionId = sessionId;
        lead.journeyId = journeyId;

        lead.firstTouchAt = firstTouchAt;
        lead.lastTouchAt = lastTouchAt;
        lead.conversionAt = Instant.now();

        lead.createdAt = Instant.now();
        lead.updatedAt = Instant.now();
        lead.primaryContact = contact;

        lead.registerEvent(new LeadCreated(
                lead.leadId.getValue(),
                lead.leadKey.getValue(),
                contact.getEmail(),
                contact.getPhone(),
                contact.getFullName(),
                lead.sourceType.name(),
                lead.visitorId,
                lead.sessionId,
                lead.journeyId,
                lead.conversionAt
        ));

        return lead;
    }

    public void updateStatus(LeadStatus newStatus, String reason, String changedBy) {
        if (this.status == newStatus) {
            return;
        }

        if (!isValidStatusTransition(this.status, newStatus)) {
            throw new IllegalStateException(
                    String.format("Invalid status transition from %s to %s", this.status, newStatus)
            );
        }

        var oldStatus = this.status;
        this.status = newStatus;
        this.updatedAt = Instant.now();

        registerEvent(new LeadStatusChanged(
                this.leadId.getValue(),
                oldStatus.name(),
                newStatus.name(),
                reason,
                changedBy,
                this.updatedAt
        ));
    }

    public void assignTo(String assigneeId, String assignedBy, AssignmentType assignmentType) {
        if (assigneeId == null || assigneeId.isBlank()) {
            throw new IllegalArgumentException("Assignee ID cannot be empty");
        }

        this.updatedAt = Instant.now();

        registerEvent(new LeadAssigned(
                this.leadId.getValue(),
                assigneeId,
                assignedBy,
                assignmentType.name(),
                this.updatedAt
        ));
    }

    public void updateQualityScore(Integer newScore) {
        if (newScore != null && (newScore < 0 || newScore > 100)) {
            throw new IllegalArgumentException("Quality score must be between 0 and 100");
        }

        this.qualityScore = newScore;
        this.updatedAt = Instant.now();
    }

    public void addNotes(String additionalNotes) {
        if (additionalNotes == null || additionalNotes.isBlank()) {
            return;
        }

        if (this.notes == null) {
            this.notes = additionalNotes;
        } else {
            this.notes = this.notes + "\n---\n" + additionalNotes;
        }

        if (this.notes.length() > 1000) {
            this.notes = this.notes.substring(0, 1000);
        }

        this.updatedAt = Instant.now();
    }

    public void markAsDeleted() {
        this.deletedAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public void restore() {
        this.deletedAt = null;
        this.updatedAt = Instant.now();
    }

    @Override
    public boolean isDeleted() {
        return this.deletedAt != null;
    }

    @Override
    public String getCreatedBy() {
        return this.createdBy;
    }

    @Override
    public String getModifiedBy() {
        return this.modifiedBy;
    }

    @Override
    public void setModifiedBy(String userId) {
        this.modifiedBy = userId;
    }

    private boolean isValidStatusTransition(LeadStatus from, LeadStatus to) {
        return switch (from) {
            case NEW -> to == LeadStatus.CONTACTED || to == LeadStatus.DISQUALIFIED;
            case CONTACTED -> to == LeadStatus.QUALIFIED || to == LeadStatus.DISQUALIFIED;
            case QUALIFIED -> to == LeadStatus.WON || to == LeadStatus.LOST;
            case DISQUALIFIED -> to == LeadStatus.NEW;
            case WON, LOST -> false;
        };
    }

    public boolean isNew() {
        return this.status == LeadStatus.NEW;
    }

    public boolean isQualified() {
        return this.status == LeadStatus.QUALIFIED;
    }

    public boolean isConverted() {
        return this.status == LeadStatus.WON;
    }

    public boolean hasHighQuality() {
        return this.qualityScore != null && this.qualityScore >= 70;
    }

    public boolean hasTracking() {
        return this.visitorId != null || this.sessionId != null || this.journeyId != null;
    }
}