package com.xwork.chatapp.service.impl;


import com.xwork.chatapp.entity.ChatEntity;
import com.xwork.chatapp.repo.ChatRepo;
import com.xwork.chatapp.repo.impl.ChatRepoImpl;
import com.xwork.chatapp.service.ChatService;

public class ChatServiceImpl implements ChatService {
    ChatRepo repo;

    public ChatServiceImpl(){
        repo = new ChatRepoImpl();
    }

    @Override
    public void createChat(ChatEntity entity) {
        repo.save(entity);
    }
}
