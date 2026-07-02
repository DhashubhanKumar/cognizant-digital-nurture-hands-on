package com.bookstore.service;

import com.bookstore.model.Novel;
import com.bookstore.repository.NovelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class NovelService {

    private final NovelRepository novelRepository;

    @Autowired
    public NovelService(NovelRepository novelRepository) {
        this.novelRepository = novelRepository;
    }

    public List<Novel> fetchAllNovels() {
        return novelRepository.findAll();
    }

    public Novel fetchNovelById(Long id) {
        Optional<Novel> result = novelRepository.findById(id);
        return result.orElseThrow(() -> new RuntimeException("Novel not found for id: " + id));
    }

    public Novel createNovel(Novel novel) {
        return novelRepository.save(novel);
    }

    public void removeNovel(Long id) {
        novelRepository.deleteById(id);
    }

    public List<Novel> findNovelsByAuthor(String author) {
        return novelRepository.findByAuthor(author);
    }

    public List<Novel> findNovelsByGenre(String genre) {
        return novelRepository.findByGenre(genre);
    }
}
