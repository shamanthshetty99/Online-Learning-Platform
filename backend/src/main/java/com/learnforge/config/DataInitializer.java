package com.learnforge.config;

import com.learnforge.model.Course;
import com.learnforge.model.Lesson;
import com.learnforge.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Seeds the in-memory course store on startup.
 * Replace with a SQL data.sql / Flyway migration when using MySQL.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CourseService courseService;

    @Override
    public void run(String... args) {
        if (!courseService.getCourses(null, null, null).isEmpty()) return; // already seeded

        seedCourse(1L, "Full-Stack Web Development Bootcamp", "Web Development", "Beginner",
            "Sarah Chen", "42 hours", "🌐", 4.9,
            "Go from zero to full-stack developer. Master HTML, CSS, JavaScript, Node.js, and React.",
            "This bootcamp takes you from complete beginner to confident full-stack developer.",
            List.of(
                lesson("1-1", 1L, "HTML & Semantic Structure",      "45 min", "UB1O30fR-EE", 1),
                lesson("1-2", 1L, "CSS Fundamentals & Flexbox",     "60 min", "yfoY53QXEnI", 2),
                lesson("1-3", 1L, "CSS Grid & Responsive Design",   "50 min", "t6CBKf8K_Ac", 3),
                lesson("1-4", 1L, "JavaScript Essentials",          "75 min", "W6NZfCO5SIk", 4),
                lesson("1-5", 1L, "DOM Manipulation",               "55 min", "5fb2aPlgoys", 5),
                lesson("1-6", 1L, "Async JS & Fetch API",           "65 min", "PoRJizFvM7s", 6),
                lesson("1-7", 1L, "Node.js & Express Basics",       "80 min", "Oe421EPjeBE", 7),
                lesson("1-8", 1L, "REST APIs & JSON",               "70 min", "SLwpqD8n3d0", 8),
                lesson("1-9", 1L, "React Fundamentals",             "90 min", "Ke90Tje7VS0", 9),
                lesson("1-10",1L, "React Hooks & State",            "85 min", "O6P86uwfdR0",10),
                lesson("1-11",1L, "Databases & SQL Intro",          "65 min", "HXV3zeQKqGY",11),
                lesson("1-12",1L, "Deploying Your App",             "45 min", "l134cBAJCuc",12)
            ));

        seedCourse(2L, "Python for Data Science & ML", "Data Science", "Intermediate",
            "Dr. James Wei", "38 hours", "📊", 4.8,
            "Master Python, pandas, NumPy, scikit-learn, and TensorFlow.",
            "Dive deep into the Python data science ecosystem.",
            List.of(
                lesson("2-1",2L,"Python Refresher for DS",       "45 min","rfscVS0vtbw",1),
                lesson("2-2",2L,"NumPy & Array Computing",       "60 min","QUT1VHiLmmI",2),
                lesson("2-3",2L,"Data Wrangling with Pandas",    "80 min","vmEHCJofslg",3),
                lesson("2-4",2L,"Data Visualization",            "65 min","a9UrKTVEeZA",4),
                lesson("2-5",2L,"Statistics for Data Science",   "70 min","xxpc-HPKN28",5),
                lesson("2-6",2L,"Machine Learning Concepts",     "55 min","NWONeJKn9Kc",6),
                lesson("2-7",2L,"Regression & Classification",   "90 min","7eh4d9ejTnc",7),
                lesson("2-8",2L,"Model Evaluation & Tuning",     "75 min","85dtiMz9tSo",8),
                lesson("2-9",2L,"Neural Networks & TensorFlow",  "95 min","tPYj3fFJGjk",9),
                lesson("2-10",2L,"Capstone Project",            "120 min","i_LwzRVP7bg",10)
            ));

        seedCourse(3L, "UI/UX Design Mastery", "Design", "Beginner",
            "Priya Nair", "28 hours", "🎨", 4.7,
            "Learn user research, wireframing, prototyping, and visual design using Figma.",
            "Transform how you think about design.",
            List.of(
                lesson("3-1",3L,"Design Thinking & UX Principles","50 min","_r0VX-mDpvk",1),
                lesson("3-2",3L,"User Research Methods",          "55 min","7_sFVYfatXY",2),
                lesson("3-3",3L,"Information Architecture",       "45 min","Iqmk5jlbEGY",3),
                lesson("3-4",3L,"Wireframing & Sketching",        "60 min","qpH7-KFWZRI",4),
                lesson("3-5",3L,"Figma Fundamentals",             "75 min","FTFaQWZBqQ8",5),
                lesson("3-6",3L,"Visual Design & Typography",     "70 min","yNDgFK2JEOY",6),
                lesson("3-7",3L,"Color Theory & Brand",           "55 min","HZy8kpQE78E",7),
                lesson("3-8",3L,"Prototyping & Animations",       "80 min","A2LtFqNMGwk",8),
                lesson("3-9",3L,"Usability Testing & Handoff",    "65 min","9gM8K4BFQZE",9)
            ));

        seedCourse(4L, "Java Spring Boot for Backend", "Backend", "Intermediate",
            "Arjun Sharma", "35 hours", "☕", 4.9,
            "Build robust, production-ready REST APIs using Spring Boot, Spring MVC, and JPA/Hibernate.",
            "Master the industry-standard Java backend stack.",
            List.of(
                lesson("4-1",4L,"Spring Boot Quick Start",      "50 min","9SGDpanrc8U",1),
                lesson("4-2",4L,"Spring MVC & REST Controllers","65 min","vtPkZShrvXQ",2),
                lesson("4-3",4L,"Dependency Injection & Beans", "55 min","aS9SQITRocc",3),
                lesson("4-4",4L,"JPA & Hibernate ORM",          "80 min","ykDMI4pNZb8",4),
                lesson("4-5",4L,"MySQL Integration & JDBC",     "70 min","HXV3zeQKqGY",5),
                lesson("4-6",4L,"Spring Security & JWT",        "90 min","her_7pa0vrg",6),
                lesson("4-7",4L,"Exception Handling",           "60 min","eFILGbHwQD0",7),
                lesson("4-8",4L,"Unit Testing with JUnit",      "65 min","vZm0lHciFsQ",8),
                lesson("4-9",4L,"Docker & Containerization",    "75 min","fqMOX6JJhGo",9),
                lesson("4-10",4L,"CI/CD Pipelines",             "60 min","R8_veQiYBjI",10),
                lesson("4-11",4L,"Cloud Deployment (AWS)",      "80 min","tgbNymZ7vqY",11)
            ));

        System.out.println("[LearnForge] Seeded " +
            courseService.getCourses(null, null, null).size() + " courses.");
    }

    private void seedCourse(Long id, String title, String category, String difficulty,
                             String instructor, String duration, String icon, double rating,
                             String desc, String fullDesc, List<Lesson> lessons) {
        Course c = new Course();
        c.setId(id); c.setTitle(title); c.setCategory(category);
        c.setDifficulty(difficulty); c.setInstructor(instructor);
        c.setDuration(duration); c.setIcon(icon); c.setRating(rating);
        c.setDescription(desc); c.setFullDesc(fullDesc);
        c.setLessons(lessons);
        courseService.create(c);
    }

    private Lesson lesson(String id, Long cid, String title, String dur, String yt, int order) {
        Lesson l = new Lesson();
        l.setId(id); l.setCourseId(cid); l.setTitle(title);
        l.setDuration(dur); l.setYoutubeId(yt); l.setSortOrder(order);
        return l;
    }
}
