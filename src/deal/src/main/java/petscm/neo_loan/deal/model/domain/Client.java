package petscm.neo_loan.deal.model.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import petscm.neo_loan.deal.usecase.validate.Adult;

@Entity
@Table(name = "clients")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "birth_date", nullable = false)
    @Adult(18)
    private Instant birthDate;

    @Column(name = "email")
    @Pattern(regexp = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,4}", message = "Invalid email")
    private String email;

    @Column(name = "gender", nullable = false)
    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name = "marital_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private Marital marital;

    @Column(name = "dependent_amount")
    private Integer dependentAmount;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "passport_id", columnDefinition = "jsonb")
    private Passport passport;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "employment_id", columnDefinition = "jsonb")
    private Employment employment;

    @Column(name = "account_number", nullable = false)
    private String accountNumber;

    @Getter
    enum Gender {
        MALE("MALE"),
        FEMALE("FEMALE"),
        OTHER("OTHER");

        private final String gender;

        Gender(String gender) {
            this.gender = gender;
        }
    }

    @Getter
    enum Marital {
        SINGLE("SINGLE"),
        MARRIED("MARRIED"),
        DIVORCED("DIVORCED"),
        WIDOWED("WIDOWED");

        private final String marital;

        Marital(String marital) {
            this.marital = marital;
        }
    }

    static class Passport {
        private String series;
        private String number;
        private String issueBranch;
        private Instant issueDate;
    }

    @Getter @Setter
    @NoArgsConstructor @AllArgsConstructor
    static class Employment {
        private String employerInn;
        private BigDecimal salary;
        private Integer workExperienceTotal;
        private Integer workExperienceCurrent;
        private EmploymentStatus status;
        private EmploymentPosition position;

        @Getter
        enum EmploymentStatus {
            UNEMPLOYED("UNEMPLOYED"),
            SELF_EMPLOYED("SELF_EMPLOYED"),
            EMPLOYED("EMPLOYED"),
            BUSINESS_OWNER("BUSINESS_OWNER");

            private final String employmentStatus;

            EmploymentStatus(String employmentStatus) {
                this.employmentStatus = employmentStatus;
            }
        }

        @Getter
        enum EmploymentPosition {
            WORKER("WORKER"),
            MID_MANAGER("MID_MANAGER"),
            TOP_MANAGER("TOP_MANAGER"),
            OWNER("OWNER");

            private final String employmentPosition;

            EmploymentPosition(String employmentPosition) {
                this.employmentPosition = employmentPosition;
            }
        }
    }

}