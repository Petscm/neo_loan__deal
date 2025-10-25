package petscm.neo_loan.deal.usecase.validate;

import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;

import java.lang.annotation.*;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = Adult.AdultAgeValidator.class)
@Documented
public @interface Adult {
    String message() default "Client must be over 18 years old";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    int value();

    class AdultAgeValidator implements ConstraintValidator<Adult, Instant> {
        private int minAge;

        @Override
        public void initialize(Adult constraintAnnotation) {
            this.minAge = constraintAnnotation.value();
        }

        @Override
        public boolean isValid(Instant birthDate, ConstraintValidatorContext context) {
            var now = LocalDate.now();
            var birthDateCompared = birthDate.atZone(ZoneId.systemDefault())
                    .toLocalDate().plusYears(minAge);
            return birthDateCompared.isBefore(now);
        }
    }
}
