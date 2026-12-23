package antifraud.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;

public class IpValidator implements ConstraintValidator <ValidIp, String> {

    @Override
    public boolean isValid(String value,
                           ConstraintValidatorContext context
    ) {
        if (value == null) return false;
        String[] parts = value.split("\\.",-1);
        if (parts.length != 4) return false;
        return  Arrays.stream(parts)
                .allMatch(n -> n.matches("[0-9]{1,3}")
                        && Integer.parseInt(n) <= 255);
    }
}
