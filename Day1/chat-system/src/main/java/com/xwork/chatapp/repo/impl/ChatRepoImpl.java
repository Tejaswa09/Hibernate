package com.xwork.chatapp.repo.impl;

import com.xwork.chatapp.entity.ChatEntity;
import com.xwork.chatapp.repo.ChatRepo;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ChatRepoImpl implements ChatRepo {
    @Override
    public void save(ChatEntity entity) {
        Configuration configuration = new Configuration();

        configuration.configure();

        configuration.addAnnotatedClass(ChatEntity.class);

        SessionFactory sessionFactory = configuration.buildSessionFactory();

        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();

        session.save(entity);

        transaction.commit();

    }
}
