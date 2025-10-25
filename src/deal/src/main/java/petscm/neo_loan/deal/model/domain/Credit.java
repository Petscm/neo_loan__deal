package petscm.neo_loan.deal.model.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcType;
import org.hibernate.type.descriptor.jdbc.JsonJdbcType;

import java.math.BigDecimal;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "credits")
public class Credit {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private BigDecimal amount;
    
    @Column(nullable = false)
    private Integer term;
    
    @Column(name = "monthly_payment")
    private BigDecimal monthlyPayment;
    
    @Column(nullable = false)
    private BigDecimal rate;
    
    @Column(nullable = false)
    private BigDecimal psk;
    
    @Column(name = "payment_schedule", columnDefinition = "jsonb")
    @JdbcType(JsonJdbcType.class)
    private String paymentSchedule;
    
    @Column(name = "salary_client", nullable = false)
    private Boolean salaryClient = false;
    
    @Column(name = "insurance_enabled", nullable = false)
    private Boolean insuranceEnabled = false;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "credit_status", nullable = false)
    private CreditStatus creditStatus = CreditStatus.CALCULATED;
    
    enum CreditStatus {
        CALCULATED("CALCULATED"),
        ISSUED("ISSUED");

        private final String value;

        CreditStatus(String value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return value;
        }
    }
}