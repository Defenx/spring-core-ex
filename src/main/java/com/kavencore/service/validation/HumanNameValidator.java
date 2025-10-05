package com.kavencore.service.validation;

import com.kavencore.dto.Human;
import org.springframework.stereotype.Component;

@Component
public class HumanNameValidator implements HumanValidator  {

    @Override
    public void validate(Human human) {
        if (human.getName() == null || human.getName().isBlank()) {
            throw new IllegalStateException();
        }
    }
}
