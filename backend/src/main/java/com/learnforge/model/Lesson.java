package com.learnforge.model;

public class Lesson {
    private String id;
    private Long courseId;
    private String title;
    private String duration;
    private String youtubeId;   // YouTube video ID for embedded player
    private int sortOrder;

    public String getId(){return id;}public void setId(String id){this.id=id;}
    public Long getCourseId(){return courseId;}public void setCourseId(Long c){this.courseId=c;}
    public String getTitle(){return title;}public void setTitle(String t){this.title=t;}
    public String getDuration(){return duration;}public void setDuration(String d){this.duration=d;}
    public String getYoutubeId(){return youtubeId;}public void setYoutubeId(String y){this.youtubeId=y;}
    public int getSortOrder(){return sortOrder;}public void setSortOrder(int s){this.sortOrder=s;}
}
