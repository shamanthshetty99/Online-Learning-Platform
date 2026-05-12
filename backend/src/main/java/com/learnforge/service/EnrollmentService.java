package com.learnforge.service;

import com.learnforge.model.Enrollment;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EnrollmentService {
    private final List<Enrollment> store = new ArrayList<>();

    public boolean isEnrolled(Long userId, Long courseId) {
        return store.stream().anyMatch(e -> e.getUserId().equals(userId) && e.getCourseId().equals(courseId));
    }

    public Enrollment enroll(Long userId, Long courseId) {
        Enrollment e = new Enrollment();
        e.setId((long)(store.size() + 1));
        e.setUserId(userId); e.setCourseId(courseId);
        e.setEnrolledAt(LocalDateTime.now());
        store.add(e); return e;
    }

    public List<Enrollment> getByUser(Long userId) {
        return store.stream().filter(e -> e.getUserId().equals(userId)).collect(Collectors.toList());
    }
}
