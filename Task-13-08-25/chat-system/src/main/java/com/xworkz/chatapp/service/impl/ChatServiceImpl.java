package com.xworkz.chatapp.service.impl;

import com.xworkz.chatapp.entity.ChatEntity;
import com.xworkz.chatapp.repo.ChatRepo;
import com.xworkz.chatapp.repo.impl.ChatRepoImpl;
import com.xworkz.chatapp.service.ChatService;

import java.util.Collections;
import java.util.List;

public class ChatServiceImpl implements ChatService {
    ChatRepo repo;
    public ChatServiceImpl(){
        repo = new ChatRepoImpl();
    }
    @Override
    public boolean validateAndSave(ChatEntity entity) {
        System.out.println("in the service impl");
        return repo.Save(entity);
    }

    @Override
    public void validateAndUpdate(int id, String chatName) {
        repo.updateById(id,chatName);
    }

    @Override
    public Object[] validateAndFetchChatPriceAndQuantityByChatName(String chatName) {
        return repo.fetchChatPriceAndQuantityByChatName(chatName);
    }

    @Override
    public List<Object[]> fetchChatNameAndChatPriceByQuantity(int quantity) {
        return repo.fetchChatNameAndChatPriceByQuantity(quantity);
    }

    @Override
    public String fetchChatNameByPrice(double price) {
        return repo.fetchChatNameByPrice(price);
    }

    @Override
    public List<ChatEntity> fetchAllChats() {
        return repo.fetchAllChats();
    }
}
