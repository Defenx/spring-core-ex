package com.kavencore.dao;

import com.kavencore.dto.Human;
import lombok.SneakyThrows;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class HumanDao {


    private final SessionFactory sessionFactory;

    public HumanDao(@Qualifier("sessionFactoryFirstDb") SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @SneakyThrows
    public void save(Human human) {
        sessionFactory.inTransaction(session -> {
            session.persist(human);
        });
    }
}
