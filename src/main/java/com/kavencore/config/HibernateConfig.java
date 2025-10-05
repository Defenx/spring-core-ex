package com.kavencore.config;

import com.kavencore.dto.Human;
import com.kavencore.dto.Order;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.AvailableSettings;
import org.hibernate.tool.schema.Action;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

@Configuration
@PropertySource("classpath:/application.properties")
public class HibernateConfig {

    @Autowired
    private Environment env;

    @Bean
    @SuppressWarnings("all")
    public SessionFactory sessionFactoryFirstDb() {
        return new org.hibernate.cfg.Configuration()
                .addAnnotatedClass(Human.class)
                .setProperty(AvailableSettings.JAKARTA_JDBC_URL, env.getProperty("DB_URL", env.getProperty("db.url")))
                .setProperty(AvailableSettings.JAKARTA_JDBC_USER, env.getProperty("DB_USER", env.getProperty("db.user")))
                .setProperty(AvailableSettings.JAKARTA_JDBC_PASSWORD, env.getProperty("DB_PASSWORD", env.getProperty("db.password")))
                .setProperty(AvailableSettings.JAKARTA_HBM2DDL_DATABASE_ACTION, Action.UPDATE)
                .setProperty(AvailableSettings.SHOW_SQL, true)
                .setProperty(AvailableSettings.FORMAT_SQL, true)
                .setProperty(AvailableSettings.HIGHLIGHT_SQL, true)
                .buildSessionFactory();
    }

    @Bean
    @SuppressWarnings("all")
    public SessionFactory sessionFactorySecondDb() {
        return new org.hibernate.cfg.Configuration()
                .addAnnotatedClass(Order.class)
                .setProperty(AvailableSettings.JAKARTA_JDBC_URL, env.getProperty("DB2_URL", env.getProperty("db2.url")))
                .setProperty(AvailableSettings.JAKARTA_JDBC_USER, env.getProperty("DB2_USER", env.getProperty("db2.user")))
                .setProperty(AvailableSettings.JAKARTA_JDBC_PASSWORD, env.getProperty("DB2_PASSWORD", env.getProperty("db2.password")))
                .setProperty(AvailableSettings.JAKARTA_HBM2DDL_DATABASE_ACTION, Action.UPDATE)
                .setProperty(AvailableSettings.SHOW_SQL, true)
                .setProperty(AvailableSettings.FORMAT_SQL, true)
                .setProperty(AvailableSettings.HIGHLIGHT_SQL, true)
                .buildSessionFactory();
    }
}
