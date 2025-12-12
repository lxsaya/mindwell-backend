package com.example.auth.security;

import com.example.auth.security.dto.RegisterRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class PasswordMatchesValidator implements ConstraintValidator<ValidPassword, RegisterRequest> {

    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$");

    @Override
    public boolean isValid(RegisterRequest request, ConstraintValidatorContext context) {
        boolean valid = true;

        context.disableDefaultConstraintViolation();

//        if (!request.password().equals(request.passwordRepeat())) {
//            context.buildConstraintViolationWithTemplate("Пароли не совпадают")
//                    .addPropertyNode("passwordRepeat").addConstraintViolation();
//            valid = false;
//        }

        if (!PASSWORD_PATTERN.matcher(request.password()).matches()) {
            context.buildConstraintViolationWithTemplate("Пароль должен быть не короче 8 символов и содержать буквы и цифры")
                    .addPropertyNode("password").addConstraintViolation();
            valid = false;
        }

        return valid;
    }
}
