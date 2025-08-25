package com.xworkz.chatapp;

import com.xworkz.chatapp.entity.ChatEntity;
import com.xworkz.chatapp.service.ChatService;
import com.xworkz.chatapp.service.impl.ChatServiceImpl;

import java.util.List;
import java.util.stream.Stream;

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

       //service.validateAndUpdate(3,"Pani Puri");

//       Object[] priceAndQuantity= service.validateAndFetchChatPriceAndQuantityByChatName("Pani Puri");
//        Stream.of(priceAndQuantity).forEach(System.out::println);

//        List<Object[]> chatNameAndChatPrice = service.fetchChatNameAndChatPriceByQuantity(50);
//        chatNameAndChatPrice.stream().forEach(
//                objects -> Stream.of(objects).forEach(System.out::println)
//        );

        //System.out.println(service.fetchChatNameByPrice(40));

        System.out.println("GetAllDetails");
        service.fetchAllChats().stream().forEach(
                chatEntity -> Stream.of(chatEntity).forEach(System.out::println)
        );
    }


}
