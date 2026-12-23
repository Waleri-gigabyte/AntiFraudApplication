package antifraud.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CardNumberValidator implements ConstraintValidator<ValidCardNumber, String> {

    @Override
    public boolean isValid(
            String value,
            ConstraintValidatorContext context
    ) {
        if (value == null) return false;
        if (!value.matches("[0-9]{16}")) return false;
        int sum = 0;
        for (int i = 0; i < value.length(); i++){
            int digits = Character.getNumericValue(value.charAt(i));
            if ((i + 1) % 2 != 0){
                digits *= 2;
                if (digits > 9) digits -=9;
            }
            sum += digits;
        }

        return sum % 10 == 0;
    }
}
