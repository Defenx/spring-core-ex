package com.kavencore.service.validation;

import com.kavencore.dto.Human;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ValidationService {

    private final List<HumanValidator> validators;

    public void validateHuman(Human human) {
        validators.forEach(humanValidator -> humanValidator.validate(human));
    }

}
