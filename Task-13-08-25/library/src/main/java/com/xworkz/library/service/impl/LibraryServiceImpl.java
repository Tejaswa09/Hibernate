package com.xworkz.library.service.impl;

import com.xworkz.library.entity.LibraryEntity;
import com.xworkz.library.repo.LibraryRepo;
import com.xworkz.library.repo.impl.LibraryRepoImpl;
import com.xworkz.library.service.LibraryService;

public class LibraryServiceImpl implements LibraryService {

    LibraryRepo repo;
    public LibraryServiceImpl(){
        repo=new LibraryRepoImpl();

    }
    @Override
    public boolean validateAndSave(LibraryEntity entity) {
        if(repo.save(entity)) return true;
        return false;
    }

    @Override
    public LibraryEntity validateAndReturn(int i) {
        return repo.getById(i);
    }

    @Override
    public LibraryEntity validateAndGetByBook(String bookName) {
        return repo.getByName(bookName);
    }

    @Override
    public boolean validateAndUpdateAuthorById(int id,String author) {

        return repo.updateById(id,author);
    }

    @Override
    public boolean validateAndDeleteById(int id) {
        return repo.deleteById(id);
    }
}
