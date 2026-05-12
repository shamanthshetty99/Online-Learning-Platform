package com.learnforge.controller;

import com.learnforge.model.Progress;
import com.learnforge.service.ProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/progress")
@CrossOrigin(origins = "*")
public class ProgressController {

    @Autowired private ProgressService progressService;

    /** POST /api/progress  — mark lesson complete/incomplete */
    @PostMapping
    public ResponseEntity<Progress> update(@RequestBody Progress p) {
        return ResponseEntity.ok(progressService.update(p));
    }

    /** GET /api/progress/{courseId}?userId=1 */
    @GetMapping("/{courseId}")
    public ResponseEntity<List<Progress>> getForCourse(
            @PathVariable Long courseId, @RequestParam Long userId) {
        return ResponseEntity.ok(progressService.getProgress(userId, courseId));
    }
}
