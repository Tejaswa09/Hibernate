package com.xworkz.library.repo.impl;

import com.xworkz.library.entity.LibraryEntity;
import com.xworkz.library.repo.LibraryRepo;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class LibraryRepoImpl implements LibraryRepo {
    @Override
    public boolean save(LibraryEntity entity) {

        Configuration configuration = new Configuration();

        configuration.configure();

        configuration.addAnnotatedClass(LibraryEntity.class);

        SessionFactory sessionFactory=configuration.buildSessionFactory();

        Session session =sessionFactory.openSession();

        Transaction transaction =session.beginTransaction();

        session.save(entity);

        transaction.commit();

        return true;
    }

    @Override
    public LibraryEntity getById(int i) {
        LibraryEntity value = null;

        Configuration configuration = new Configuration();

        configuration.configure();

        configuration.addAnnotatedClass(LibraryEntity.class);

        SessionFactory sessionFactory=configuration.buildSessionFactory();

       Session session= sessionFactory.openSession();

       value= session.get(LibraryEntity.class ,i);

        return value;
    }

    @Override
    public LibraryEntity getByName(String bookName) {


        Configuration configuration =new Configuration();

        configuration.configure();

        configuration.addAnnotatedClass(LibraryEntity.class);

        SessionFactory sessionFactory =configuration.buildSessionFactory();

        Session session=sessionFactory.openSession();

        return session.get(LibraryEntity.class,bookName);
    }

    @Override
    public boolean updateById(int id,String author) {
        boolean isUpdated = false;

        Configuration configuration = new Configuration();

        configuration.addAnnotatedClass(LibraryEntity.class);

        configuration.configure();

        SessionFactory sessionFactory=configuration.buildSessionFactory();

       Session session= sessionFactory.openSession();

       Transaction transaction = session.beginTransaction();

       LibraryEntity book =session.get(LibraryEntity.class,id);

       if(book != null){
           book.setBookAuthor(author);

           session.update(book);

           transaction.commit();

           isUpdated = true;

       }
    return isUpdated;
    }

    @Override
    public boolean deleteById(int id) {
        boolean isDeleted = false;

        Configuration configuration = new Configuration();

        configuration.addAnnotatedClass(LibraryEntity.class);

        configuration.configure();

        SessionFactory sessionFactory=configuration.buildSessionFactory();

        Session session= sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();

        LibraryEntity book =session.get(LibraryEntity.class,id);

        if(book != null){


            session.delete(book);

            transaction.commit();

            isDeleted = true;

        }
        return isDeleted;
    }
}
