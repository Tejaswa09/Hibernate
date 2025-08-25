package com.xworkz.chatapp.repo.impl;

import com.xworkz.chatapp.entity.ChatEntity;
import com.xworkz.chatapp.repo.ChatRepo;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import java.util.Collections;
import java.util.List;

public class ChatRepoImpl implements ChatRepo {
    @Override
    public boolean Save(ChatEntity entity) {
        System.out.println("in the repo impl");
        EntityManagerFactory managerFactory = Persistence.createEntityManagerFactory("com.xworkz");
        EntityManager entityManager = managerFactory.createEntityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(entity); // it is equal to save() in hibernater
        entityManager.getTransaction().commit();
        System.out.println("end repo");
        return true;
    }

    @Override
    public void updateById(int id, String chatName) {
       EntityManagerFactory managerFactory= Persistence.createEntityManagerFactory("com.xworkz");
       EntityManager entityManager=managerFactory.createEntityManager();
       ChatEntity entity=entityManager.find(ChatEntity.class,id);
       if(entity != null){
           entityManager.getTransaction().begin();
           entity.setChatName(chatName);
           entityManager.getTransaction().commit();
       }
    }

    @Override
    public Object[] fetchChatPriceAndQuantityByChatName(String chatName) {
        EntityManagerFactory managerFactory=Persistence.createEntityManagerFactory("com.xworkz");
       EntityManager entityManager= managerFactory.createEntityManager();
       Query query=entityManager.createQuery("select price,chatQuantity from ChatEntity where chatName =:cName ");
       query.setParameter( "cName",chatName );
       return (Object[]) query.getSingleResult();
    }

    @Override
    public List<Object[]> fetchChatNameAndChatPriceByQuantity(int quantity) {
        EntityManagerFactory managerFactory=Persistence.createEntityManagerFactory("com.xworkz");
        EntityManager manager=managerFactory.createEntityManager();
        Query query = manager.createQuery("select chatName , price from ChatEntity where chatQuantity =:qty");
        query.setParameter("qty", quantity);
        return query.getResultList();
    }

    @Override
    public String fetchChatNameByPrice(double price) {
        EntityManagerFactory managerFactory=Persistence.createEntityManagerFactory("com.xworkz");
        EntityManager manager = managerFactory.createEntityManager();
        Query query=manager.createQuery("select chatName from ChatEntity where price = :price");
        query.setParameter("price",price);
        return String.valueOf(query.getResultList());
    }

    @Override
    public List<ChatEntity> fetchAllChats() {
       EntityManagerFactory managerFactory =Persistence.createEntityManagerFactory("com.xworkz");
       EntityManager manager=managerFactory.createEntityManager();
       Query query=manager.createQuery("select e from ChatEntity e");
        return query.getResultList();
    }
}
