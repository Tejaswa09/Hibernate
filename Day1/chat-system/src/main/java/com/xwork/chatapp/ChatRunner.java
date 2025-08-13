package com.xwork.chatapp;

import com.xwork.chatapp.entity.ChatEntity;
import com.xwork.chatapp.service.ChatService;
import com.xwork.chatapp.service.impl.ChatServiceImpl;

public class ChatRunner {
    public static void main(String[] args) {
        ChatEntity entity = new ChatEntity();

        entity.setChatId(2);
        entity.setChatName("Samosa Chat");
        entity.setQuantity(50);
        entity.setChatPrice(40);

        ChatService service = new ChatServiceImpl();
        service.createChat(entity);
    }
}
