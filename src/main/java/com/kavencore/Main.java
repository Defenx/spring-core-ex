package com.kavencore;

import com.kavencore.dto.Human;
import com.kavencore.service.HumanService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(
                "com.kavencore"
        );

        HumanService humanService = context.getBean(HumanService.class);

        Human human = Human.builder().age(25).name("Valera").build();

        humanService.createHuman(human);

    }



}
