package com.xworkz.chatapp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "chat_table")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class ChatEntity {
    @Column(name = "chat_Id")
    @Id
    private int id;

    @Column(name = "chat_Name")
    private String chatName;

    @Column(name = "chat_Price")
    private double price;

    @Column(name = "quantity")
    private int chatQuantity;
}
