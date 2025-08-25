package com.xworkz.chatapp.repo;

import com.xworkz.chatapp.entity.ChatEntity;

import java.util.List;

public interface ChatRepo {
    boolean Save(ChatEntity entity);

    void updateById(int id, String chatName);

    Object[] fetchChatPriceAndQuantityByChatName(String chatName);

    List<Object[]> fetchChatNameAndChatPriceByQuantity(int quantity);

    String fetchChatNameByPrice(double price);

    List<ChatEntity> fetchAllChats();
}
