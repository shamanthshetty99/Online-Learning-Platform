package com.learnforge.controller;

import com.learnforge.model.Enrollment;
import com.learnforge.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class EnrollmentController {

    @Autowired private EnrollmentService enrollmentService;

    /** POST /api/enroll  body: { userId, courseId } */
    @PostMapping("/enroll")
    public ResponseEntity<?> enroll(@RequestBody EnrollRequest req) {
        if (enrollmentService.isEnrolled(req.getUserId(), req.getCourseId()))
            return ResponseEntity.badRequest().body("Already enrolled");
        return ResponseEntity.ok(enrollmentService.enroll(req.getUserId(), req.getCourseId()));
    }

    /** GET /api/my-courses?userId=1 */
    @GetMapping("/my-courses")
    public ResponseEntity<List<Enrollment>> myCourses(@RequestParam Long userId) {
        return ResponseEntity.ok(enrollmentService.getByUser(userId));
    }

    static class EnrollRequest {
        private Long userId, courseId;
        public Long getUserId(){return userId;}public void setUserId(Long u){this.userId=u;}
        public Long getCourseId(){return courseId;}public void setCourseId(Long c){this.courseId=c;}
    }
}
