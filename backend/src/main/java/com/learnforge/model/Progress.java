package com.learnforge.model;

import java.time.LocalDateTime;

public class Progress {
    private Long id;
    private Long userId;
    private Long courseId;
    private String lessonId;
    private boolean completed;
    private LocalDateTime updatedAt;

    public Long getId(){return id;}public void setId(Long id){this.id=id;}
    public Long getUserId(){return userId;}public void setUserId(Long u){this.userId=u;}
    public Long getCourseId(){return courseId;}public void setCourseId(Long c){this.courseId=c;}
    public String getLessonId(){return lessonId;}public void setLessonId(String l){this.lessonId=l;}
    public boolean isCompleted(){return completed;}public void setCompleted(boolean c){this.completed=c;}
    public LocalDateTime getUpdatedAt(){return updatedAt;}public void setUpdatedAt(LocalDateTime u){this.updatedAt=u;}
}
