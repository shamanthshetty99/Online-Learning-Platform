# LearnForge — Online Learning Platform

A complete full-stack online learning platform with YouTube video lessons, automatic progress tracking, Google Sign-In, and certificate generation.

---

Website Link: https://shamanthshetty99.github.io/Online-Learning-Platform/

## 🚀 Quick Start (Frontend Only — No Server Needed)

```bash
# Just open index.html in any modern browser
open index.html          # macOS
start index.html         # Windows
xdg-open index.html      # Linux
```

All features work immediately via LocalStorage — no server required.

---

## ✨ Features

| Feature | Details |
|---|---|
| **Sign In / Sign Up** | Email+password form with validation |
| **Google Sign-In** | One-tap Google OAuth (configure Client ID) |
| **Navbar** | Home · Explore Courses · My Learnings · Profile dropdown |
| **Profile dropdown** | My Profile · My Learnings · Admin Panel · Log Out |
| **Course catalog** | 8 courses, search + category/level filters |
| **YouTube video player** | Embedded player per lesson, auto-plays on lesson click |
| **Auto progress tracking** | Marks lesson done on video end or "Mark Complete" click |
| **Auto-advance** | Moves to next lesson 1.5s after video finishes |
| **Progress bars** | Per-lesson and per-course, stored in LocalStorage |
| **My Learnings dashboard** | Enrolled / Completed / Bookmarks tabs with live stats |
| **Profile page** | Edit name/email, view learning stats |
| **Certificate** | Canvas-drawn PNG, downloadable on course completion |
| **Dark / Light mode** | Toggle with preference saved |
| **Admin panel** | Add / delete courses with YouTube ID |
| **Spring MVC backend** | REST API stubs (Java) |
| **MySQL schema** | Full relational schema |

---

## 📁 Folder Structure

```
learnforge/
├── index.html                          ← Complete frontend SPA
├── README.md
└── backend/
    ├── pom.xml                         ← Maven build (Spring Boot 3)
    ├── schema.sql                      ← MySQL database schema
    └── src/main/
        ├── resources/
        │   └── application.properties  ← DB + JWT + Google config
        └── java/com/learnforge/
            ├── controller/
            │   ├── AuthController.java       ← /api/auth/*
            │   ├── CourseController.java     ← /api/courses/*
            │   ├── EnrollmentController.java ← /api/enroll, /api/my-courses
            │   └── ProgressController.java   ← /api/progress/*
            ├── service/
            │   ├── AuthService.java
            │   ├── CourseService.java
            │   ├── EnrollmentService.java
            │   └── ProgressService.java
            └── model/
                ├── User.java
                ├── Course.java
                ├── Lesson.java
                ├── Enrollment.java
                └── Progress.java
```

---

## 🔐 Enabling Real Google Sign-In

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a project → **APIs & Services** → **Credentials**
3. Create an **OAuth 2.0 Client ID** (Web application)
4. Add your domain to **Authorized JavaScript origins**  
   (e.g. `http://localhost:5500` for Live Server)
5. Copy the **Client ID** and replace in `index.html`:
   ```js
   client_id: 'YOUR_GOOGLE_CLIENT_ID.apps.googleusercontent.com'
   ```
6. Also set it in `backend/src/main/resources/application.properties`:
   ```
   app.google.client-id=YOUR_GOOGLE_CLIENT_ID.apps.googleusercontent.com
   ```

---

## 🛠 Backend Setup (Spring MVC + MySQL)

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.0+

### Steps

```bash
# 1. Create database and tables
mysql -u root -p < backend/schema.sql

# 2. Edit credentials
nano backend/src/main/resources/application.properties
# → set spring.datasource.username and spring.datasource.password

# 3. Build and run
cd backend
mvn clean spring-boot:run

# API available at http://localhost:8080/api
```

---

## 📡 REST API Reference

### Auth
| Method | Endpoint | Body | Description |
|---|---|---|---|
| POST | `/api/auth/signup` | `{name,email,password}` | Register new user |
| POST | `/api/auth/login` | `{email,password}` | Login, returns JWT |
| POST | `/api/auth/google` | `{idToken}` | Verify Google ID token |

### Courses
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/courses` | List all (optional `?category=&difficulty=&search=`) |
| GET | `/api/courses/{id}` | Single course with lessons |
| POST | `/api/courses` | Create course (admin) |
| PUT | `/api/courses/{id}` | Update course |
| DELETE | `/api/courses/{id}` | Delete course |

### Enrollment
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/enroll` | `{userId, courseId}` |
| GET | `/api/my-courses?userId=1` | Get enrolled courses |

### Progress
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/progress` | Mark lesson complete |
| GET | `/api/progress/{courseId}?userId=1` | Get progress |

---

## 💾 LocalStorage Keys

| Key | Type | Description |
|---|---|---|
| `lf2_user` | `{name,email,picture?}` | Logged-in user session |
| `lf2_enrolled` | `{courseId: true}` | Enrolled course IDs |
| `lf2_progress` | `{courseId: {lessonId: true}}` | Completed lessons |
| `lf2_bookmarks` | `{courseId: true}` | Bookmarked courses |
| `lf2_courses` | `Course[]` | Full course list (admin edits) |
| `lf2_theme` | `'light'\|'dark'` | UI theme preference |
| `lf2_joined` | `string` | Member-since date |

---

## 🎥 YouTube Auto-Progress Flow

```
User clicks lesson row
       ↓
playLesson(courseId, index)
       ↓
YouTube iframe src updated → video plays
       ↓
YouTube postMessage (playerState = 0 = video ended)
       ↓
markDone(false) — lesson marked complete in LocalStorage
       ↓
setTimeout 1500ms → navL(+1) — auto-advance to next lesson
       ↓
Progress bar updates in real time
       ↓
If all lessons done → Certificate unlocked toast
```

---

## 🔮 Production Improvements

1. Replace in-memory service stores with JPA repositories
2. Add JWT filter to all protected routes
3. Implement real Google token verification with `google-api-client`
4. Add BCrypt password hashing (already in `AuthService`)
5. Use Redis for session/progress caching
6. Add S3 video hosting instead of YouTube embeds (for private content)
7. Stripe integration for paid courses
8. Add email verification on signup
9. Deploy with Docker Compose (app + MySQL containers)

---

*LearnForge — Built with Java Spring MVC, Vanilla JS, and YouTube IFrame API*
