package com.learnforge.service;

import com.learnforge.model.Course;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * In-memory Course service.
 * Swap this with a JPA repository when connecting to MySQL.
 */
@Service
public class CourseService {

    private final List<Course> store = new ArrayList<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    // ── Queries ────────────────────────────────────────────────────────
    public List<Course> getCourses(String category, String difficulty, String search) {
        return store.stream()
            .filter(c -> category   == null || c.getCategory().equalsIgnoreCase(category))
            .filter(c -> difficulty == null || c.getDifficulty().equalsIgnoreCase(difficulty))
            .filter(c -> search     == null ||
                    c.getTitle().toLowerCase().contains(search.toLowerCase()) ||
                    c.getDescription().toLowerCase().contains(search.toLowerCase()))
            .collect(Collectors.toList());
    }

    public Optional<Course> findById(Long id) {
        return store.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public Course getById(Long id) {
        return findById(id).orElse(null);
    }

    // ── Create ─────────────────────────────────────────────────────────
    public Course create(Course c) {
        // Use provided ID if set (seeded data), otherwise auto-assign
        if (c.getId() == null) {
            c.setId(idSeq.getAndIncrement());
        } else {
            idSeq.set(Math.max(idSeq.get(), c.getId() + 1));
        }
        store.add(c);
        return c;
    }

    // ── Update ─────────────────────────────────────────────────────────
    public Course update(Long id, Course updated) {
        return findById(id).map(existing -> {
            existing.setTitle(updated.getTitle());
            existing.setDescription(updated.getDescription());
            existing.setFullDesc(updated.getFullDesc());
            existing.setCategory(updated.getCategory());
            existing.setDifficulty(updated.getDifficulty());
            existing.setInstructor(updated.getInstructor());
            existing.setDuration(updated.getDuration());
            existing.setIcon(updated.getIcon());
            if (updated.getLessons() != null) existing.setLessons(updated.getLessons());
            return existing;
        }).orElse(null);
    }

    // ── Delete ─────────────────────────────────────────────────────────
    public boolean delete(Long id) {
        return store.removeIf(c -> c.getId().equals(id));
    }
}
