package com.kavencore.service.validation;

import com.kavencore.dto.Human;
import org.springframework.stereotype.Component;

@Component
public class HumanAgeValidator implements HumanValidator {

    @Override
    public void validate(Human human) {
        if (human.getAge() == null || human.getAge() < 0) {
            throw new IllegalStateException();
        }
    }
}
