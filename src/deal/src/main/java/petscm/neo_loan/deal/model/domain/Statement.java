package petscm.neo_loan.deal.model.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.data.annotation.CreatedDate;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "statements")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Statement {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "client_id")
    private Client client;

    @Column(name = "credit_id", nullable = false)
    private String creditId;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    @CreatedDate
    private Instant createdAt;

    @Column(name = "signed_at")
    private Instant signedAt;


    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "status_history", columnDefinition = "jsonb")
    private List<StatusHistory> statusHistory;

    @Getter
    public enum ApplicationStatus {
        PREAPPROVAL("PREAPPROVAL"),
        APPROVED("APPROVED"),
        CC_DENIED("CC_DENIED"),
        CC_APPROVED("CC_APPROVED"),
        PREPARE_DOCUMENTS("PREPARE_DOCUMENTS"),
        DOCUMENT_CREATED("DOCUMENT_CREATED"),
        CLIENT_DENIED("CLIENT_DENIED"),
        DOCUMENT_SIGNED("DOCUMENT_SIGNED"),
        CREDIT_ISSUED("CREDIT_ISSUED"),
        CREDIT_CLOSED("CREDIT_CLOSED");

        private final String value;

        ApplicationStatus(String value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return this.value;
        }
    }

    static class StatusHistory {
        private String status;
        private Instant time;
        private ChangeType changeType;

        @Getter
        enum ChangeType {
            AUTOMATIC("AUTOMATIC"),
            MANUAL("MANUAL");

            private final String value;

            ChangeType(String value) {
                this.value = value;
            }

            @Override
            public String toString() {
                return this.value;
            }
        }
    }
}
