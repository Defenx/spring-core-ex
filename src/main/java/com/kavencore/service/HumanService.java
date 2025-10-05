package com.kavencore.service;

import com.kavencore.dao.HumanDao;
import com.kavencore.dto.Human;
import com.kavencore.service.validation.ValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class HumanService {

    private final HumanDao humanDao;
    private final ValidationService validationService;

    public void createHuman(Human human) {
        validationService.validateHuman(human);
        humanDao.save(human);
    }
}
