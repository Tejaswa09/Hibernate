package com.xworkz.chatapp.service;

import com.xworkz.chatapp.entity.ChatEntity;

import java.util.List;

public interface ChatService {
    boolean validateAndSave(ChatEntity entity);

    void validateAndUpdate(int id, String chatName);

    Object[] validateAndFetchChatPriceAndQuantityByChatName(String chatName);

    List<Object[]> fetchChatNameAndChatPriceByQuantity(int quantity);

    String fetchChatNameByPrice(double price);

         List<ChatEntity>   fetchAllChats();
}
