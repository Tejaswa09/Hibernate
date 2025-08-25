package com.xworkz.library.repo;

import com.xworkz.library.entity.LibraryEntity;

public interface LibraryRepo {
    boolean save(LibraryEntity entity);

    LibraryEntity getById(int i);

    LibraryEntity getByName(String bookName);

    boolean updateById(int id,String author);

    boolean deleteById(int id);
}
