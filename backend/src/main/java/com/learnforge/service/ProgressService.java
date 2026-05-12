package com.learnforge.service;

import com.learnforge.model.Progress;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProgressService {
    private final List<Progress> store = new ArrayList<>();

    public Progress update(Progress p) {
        Progress existing = store.stream()
            .filter(x -> x.getUserId().equals(p.getUserId()) && x.getLessonId().equals(p.getLessonId()))
            .findFirst().orElse(null);
        if (existing != null) {
            existing.setCompleted(p.isCompleted());
            existing.setUpdatedAt(LocalDateTime.now());
            return existing;
        }
        p.setId((long)(store.size() + 1));
        p.setUpdatedAt(LocalDateTime.now());
        store.add(p); return p;
    }

    public List<Progress> getProgress(Long userId, Long courseId) {
        return store.stream()
            .filter(p -> p.getUserId().equals(userId) && p.getCourseId().equals(courseId))
            .collect(Collectors.toList());
    }
}
