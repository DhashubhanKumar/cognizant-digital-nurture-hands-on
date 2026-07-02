package com.bookstore.controller;

import com.bookstore.model.Novel;
import com.bookstore.service.NovelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/novels")
public class NovelController {

    @Autowired
    private NovelService novelService;

    @GetMapping
    public ResponseEntity<List<Novel>> listAll() {
        return ResponseEntity.ok(novelService.fetchAllNovels());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Novel> getById(@PathVariable Long id) {
        return ResponseEntity.ok(novelService.fetchNovelById(id));
    }

    @PostMapping
    public ResponseEntity<Novel> addNovel(@RequestBody Novel novel) {
        Novel saved = novelService.createNovel(novel);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNovel(@PathVariable Long id) {
        novelService.removeNovel(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/byauthor")
    public ResponseEntity<List<Novel>> byAuthor(@RequestParam String author) {
        return ResponseEntity.ok(novelService.findNovelsByAuthor(author));
    }

    @GetMapping("/bygenre")
    public ResponseEntity<List<Novel>> byGenre(@RequestParam String genre) {
        return ResponseEntity.ok(novelService.findNovelsByGenre(genre));
    }
}
