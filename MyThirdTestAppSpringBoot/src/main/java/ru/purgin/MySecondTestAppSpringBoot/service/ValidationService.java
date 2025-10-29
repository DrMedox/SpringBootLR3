package ru.purgin.MySecondTestAppSpringBoot.service;

import org.springframework.validation.BindingResult;
import ru.purgin.MySecondTestAppSpringBoot.exception.ValidationFailedException;

public interface ValidationService {
    void isValid(BindingResult bindingResult) throws ValidationFailedException;
}
