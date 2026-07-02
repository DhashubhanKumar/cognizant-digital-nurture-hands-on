package com.bookstore.repository;

import com.bookstore.model.Novel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NovelRepository extends JpaRepository<Novel, Long> {
    List<Novel> findByAuthor(String author);
    List<Novel> findByGenre(String genre);
}
