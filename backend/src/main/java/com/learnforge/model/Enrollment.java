package com.learnforge.model;

import java.time.LocalDateTime;

public class Enrollment {
    private Long id;
    private Long userId;
    private Long courseId;
    private LocalDateTime enrolledAt;

    public Long getId(){return id;}public void setId(Long id){this.id=id;}
    public Long getUserId(){return userId;}public void setUserId(Long u){this.userId=u;}
    public Long getCourseId(){return courseId;}public void setCourseId(Long c){this.courseId=c;}
    public LocalDateTime getEnrolledAt(){return enrolledAt;}public void setEnrolledAt(LocalDateTime e){this.enrolledAt=e;}
}
