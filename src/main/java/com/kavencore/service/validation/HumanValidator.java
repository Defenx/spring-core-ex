package com.kavencore.service.validation;

import com.kavencore.dto.Human;
import org.springframework.core.Ordered;

import java.util.List;

public interface HumanValidator extends Ordered {

    List<Class<?>> VALIDATOR_ORDER = List.of(
            HumanAgeValidator.class,
            HumanNameValidator.class
    );

    void validate(Human human);

    @Override
    default int getOrder() {
        int order = VALIDATOR_ORDER.indexOf(this.getClass());

        if (order == -1) {
            throw new IllegalStateException("Порядок применения валидатора " + this.getClass() + " не определена");
        }

        return order;
    }
}
