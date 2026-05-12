package com.learnforge.model;

import java.util.List;

/**
 * Course domain model.
 * Maps to the 'courses' table in MySQL.
 */
public class Course {
    private Long id;
    private String title;
    private String description;
    private String fullDesc;
    private String category;
    private String difficulty;   // Beginner | Intermediate | Advanced
    private String instructor;
    private String duration;
    private String icon;
    private Double rating;
    private List<Lesson> lessons;

    // Getters & Setters
    public Long getId(){return id;}public void setId(Long id){this.id=id;}
    public String getTitle(){return title;}public void setTitle(String t){this.title=t;}
    public String getDescription(){return description;}public void setDescription(String d){this.description=d;}
    public String getFullDesc(){return fullDesc;}public void setFullDesc(String f){this.fullDesc=f;}
    public String getCategory(){return category;}public void setCategory(String c){this.category=c;}
    public String getDifficulty(){return difficulty;}public void setDifficulty(String d){this.difficulty=d;}
    public String getInstructor(){return instructor;}public void setInstructor(String i){this.instructor=i;}
    public String getDuration(){return duration;}public void setDuration(String d){this.duration=d;}
    public String getIcon(){return icon;}public void setIcon(String i){this.icon=i;}
    public Double getRating(){return rating;}public void setRating(Double r){this.rating=r;}
    public List<Lesson> getLessons(){return lessons;}public void setLessons(List<Lesson> l){this.lessons=l;}
}
