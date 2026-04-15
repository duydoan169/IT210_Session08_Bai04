package org.example.Annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.dto.RegisterRequestDto;

import java.util.Objects;

public class PasswordMatchesValidator implements ConstraintValidator<PasswordMatches,Object> {


    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        RegisterRequestDto user = (RegisterRequestDto) value;

        String password = user.getPassword();
        String confirmPassword = user.getConfirmPassword();
        return Objects.equals(password, confirmPassword);
    }
}
