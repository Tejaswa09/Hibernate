package com.xworkz.library.service;

import com.xworkz.library.entity.LibraryEntity;

public interface LibraryService {
    boolean validateAndSave(LibraryEntity entity);

    LibraryEntity validateAndReturn(int i);

    LibraryEntity validateAndGetByBook(String bookName);

    boolean validateAndUpdateAuthorById(int id,String author);

    boolean validateAndDeleteById(int id);
}
