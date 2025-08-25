package com.xworkz.library;

import com.xworkz.library.entity.LibraryEntity;
import com.xworkz.library.service.LibraryService;
import com.xworkz.library.service.impl.LibraryServiceImpl;

public class LibraryRunner {
    public static void main(String[] args) {
        LibraryEntity entity = new LibraryEntity();

        entity.setBookId(1);
        entity.setBookName("Atomic Habit");
        entity.setBookAuthor("James Clear");

        LibraryService service = new LibraryServiceImpl();

        //service.validateAndSave(entity);

        LibraryEntity getById = service.validateAndReturn(1);

        System.out.println(getById);

//        LibraryEntity getByBookName=service.validateAndGetByBook("Atomic Habit");
//
//        System.out.println(getByBookName);

        System.out.println(service.validateAndUpdateAuthorById(1,"Tejaswa D"));

        System.out.println(service.validateAndDeleteById(1));
    }
}
