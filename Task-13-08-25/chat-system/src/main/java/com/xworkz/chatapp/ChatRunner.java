package com.xworkz.chatapp;

import com.xworkz.chatapp.entity.ChatEntity;
import com.xworkz.chatapp.service.ChatService;
import com.xworkz.chatapp.service.impl.ChatServiceImpl;

public class ChatRunner {
    public static void main(String[] args) {
        ChatService service = new ChatServiceImpl();

//       ChatEntity entity = new ChatEntity();
//        entity.setId(3);
//        entity.setChatName("Kachori");
//        entity.setChatQuantity(50);
//        entity.setPrice(30);
//
//        service.validateAndSave(entity);

        service.validateAndUpdate()
    }


}
