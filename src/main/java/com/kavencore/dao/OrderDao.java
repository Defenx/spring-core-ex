package com.kavencore.dao;

import com.kavencore.dto.Order;
import lombok.SneakyThrows;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderDao {

    private final SessionFactory sessionFactory;

    public OrderDao(@Qualifier("sessionFactorySecondDb") SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @SneakyThrows
    public void save(Order order) {
        sessionFactory.inTransaction(session -> {
            session.persist(order);
        });
    }
}
