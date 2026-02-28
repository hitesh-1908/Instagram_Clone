# Detailed Prompt for AI Agent — Instagram Clone Android App

> **Instructions for AI Agent**: Read this entire prompt carefully. Based on it, create a comprehensive `task.md` file with all tasks required to build a full-featured Instagram clone Android app. Each task should be a checkbox (`[ ]`). After completing a task, mark it as done (`[x]`). Follow every instruction sequentially. Sub-tasks should be indented under their parent task.

---

## 📱 Project Overview

We are building an **Instagram Clone** native Android app using **Java** in **Android Studio**. The app replicates core Instagram features — splash screen, authentication, home feed with reels, stories, user profiles, search/explore, posting, messaging, and more.

---

## 🏗️ Current Project State (What Has Been Built So Far)

The project lives at: `c:\Users\hites\AndroidStudioProjects\Instagram`  
Package name: `com.example.instagram`

### ✅ Already Completed Features

1. **Splash Screen (`SplashActivity.java`)**
   - Lottie animation plays on launch
   - After animation ends, "Instagram", "from", "Meta" text fades in sequentially
   - After a 3-second delay, navigates to `LoginActivity`
   - Layout: `activity_splash.xml`

2. **Login Screen (`LoginActivity.java`)**
   - Username and Password input fields using Material `TextInputEditText`
   - Login button — sends credentials to a local backend server via `loopj AsyncHttpClient`
   - POST request to `http://<ip>:<port>/Instagram/LoginServlet` with username & password
   - On success (JSON `"success": true`), navigates to `MainActivity`
   - "Create New Account" button → navigates to `RegisterActivity`
   - "Forgot Password" text → navigates to `ForgotPasswordActivity`
   - Layout: `activity_login.xml`

3. **Register Screen (`RegisterActivity.java`)**
   - Input fields: Username, Email, Password
   - Basic validation (empty check only)
   - TODO: Backend registration not yet implemented (just shows Toast)
   - "Go to Login" button navigates back to `LoginActivity`
   - Layout: `activity_register.xml`

4. **Forgot Password Screen (`ForgotPasswordActivity.java`)**
   - Email input field
   - "Reset Password" button (TODO: not yet functional, just shows Toast)
   - "Back to Login" button
   - Layout: `activity_forgot_password.xml`

5. **Main Screen / Home Feed (`MainActivity.java`)**
   - Instagram-style toolbar with logo, "Instagram" text, add post icon, heart (notifications) icon, messages icon
   - Stories section: horizontal `RecyclerView` (placeholder, not yet populated with data)
   - Reels/Feed section: vertical `RecyclerView` displaying reels fetched from **RapidAPI**
   - Bottom Navigation Bar with 5 tabs (Home, Search, Add, Reels, Profile) — using `BottomNavigationView` with `@menu/bottom_nav_menu`
   - Layout: `activity_main.xml` using `CoordinatorLayout` + `AppBarLayout` + `NestedScrollView`

6. **Reels List Adapter (`ReelsListAdapter.java`)**
   - `RecyclerView.Adapter` for displaying reels
   - Each reel item shows: profile pic (loaded via **Glide**), username, video (via `VideoView`), like count, caption
   - Click listener interface `ReelsItemClicked`
   - Layout: `item_reels.xml` using `ConstraintLayout`

7. **POJO / Data Model (`ReelResponse.java`)**
   - Full JSON mapping with Gson `@SerializedName` annotations
   - Nested classes: `Data`, `Items`, `User`, `Caption`, `Media`, `VideoVersion`, `ImageVersions`, `Candidate`
   - Maps the RapidAPI response structure: `data.items[].user`, `data.items[].caption`, `data.items[].media.video_versions[]`

8. **Environment Variables (`Environment_Variables.java`)**
   - `ip_address` = `"10.0.2.2"` (Android emulator localhost)
   - `port_no` = `"8080"`
   - `USER_REGISTER_CONNECT_URL` → `http://<ip>:<port>/Instagram/RegisterServlet`
   - `USER_LOGIN_CONNECT_URL` → `http://<ip>:<port>/Instagram/LoginServlet`
   - `RAPIDAPI_HOST` = `"instagram-scraper-stable-api.p.rapidapi.com"`

---

## 🔌 APIs Used

### 1. RapidAPI — Instagram Scraper Stable API
- **Host**: `instagram-scraper-stable-api.p.rapidapi.com`
- **Authentication**: API Key via `x-rapidapi-key` header
- **Current endpoint used**: `GET /v1/reels?username_or_id=25025320`
- **Purpose**: Fetches Instagram reels data (video URLs, user info, captions, likes)
- **Available endpoints to explore**:
  - `/v1/reels` — Get reels by username or user ID
  - `/v1/feed` — Get user feed posts
  - `/v1/user/info` — Get user profile info
  - `/v1/user/search` — Search for users
  - `/v1/stories` — Get user stories
  - `/v1/post/info` — Get post details
  - `/v1/post/comments` — Get post comments
  - `/v1/explore` — Get explore/discover feed

### 2. Local Backend Server (Java Servlet on Tomcat/etc.)
- **Base URL**: `http://10.0.2.2:8080/Instagram/`
- **Endpoints**:
  - `POST /LoginServlet` — User login (username + password)
  - `POST /RegisterServlet` — User registration (not yet connected from app)
- **Purpose**: Handles user authentication against a database

---

## 🛠️ Technology Stack

| Layer | Technology |
|---|---|
| **Language** | Java |
| **IDE** | Android Studio |
| **Min SDK** | 24 (Android 7.0 Nougat) |
| **Target SDK** | 35 |
| **Compile SDK** | 35 |
| **Java Version** | 17 |
| **Build System** | Gradle (Kotlin DSL `.kts`) |
| **UI Framework** | Android XML Layouts |
| **Architecture** | Activity-based (no MVVM/fragments yet) |

### Libraries & Dependencies

| Library | Version | Purpose |
|---|---|---|
| **AndroidX AppCompat** | (from version catalog) | Backward-compatible UI components |
| **Material Components** | (from version catalog) | Material Design widgets (TextInputEditText, BottomNavigationView, MaterialButton) |
| **ConstraintLayout** | (from version catalog) | Flexible XML layouts |
| **RecyclerView** | 1.3.2 | Efficient scrollable lists |
| **Glide** | 4.16.0 | Image loading & caching (profile pics, thumbnails) |
| **Gson** | 2.10.1 | JSON parsing for API responses |
| **Lottie** | 6.1.0 | Animated splash screen (JSON animations) |
| **Volley** | 1.2.1 | HTTP networking (available but consider replacing with Retrofit) |
| **AsyncHttpClient (loopj)** | 1.4.11 | Used for Login POST requests |
| **AsyncHttpClient (org.asynchttpclient)** | 2.12.3 | Used for RapidAPI GET requests |
| **Netty** | 4.1.97.Final | Dependency for org.asynchttpclient |

---

## 📂 Current Project Structure

```
com.example.instagram/
├── API/
│   └── Environment_Variables.java          ✅ Done
├── Adapter/
│   ├── ReelsItemClicked.java               ✅ Done (interface)
│   └── ReelsListAdapter.java               ✅ Done
├── POJO/
│   └── ReelResponse.java                   ✅ Done
├── SplashActivity.java                     ✅ Done
├── LoginActivity.java                      ✅ Done
├── RegisterActivity.java                   ⚠️ Partial (no backend connection)
├── ForgotPasswordActivity.java             ⚠️ Partial (no backend connection)
└── MainActivity.java                       ⚠️ Partial (only reels feed works)

res/layout/
├── activity_splash.xml                     ✅ Done
├── activity_login.xml                      ✅ Done
├── activity_register.xml                   ✅ Done
├── activity_forgot_password.xml            ✅ Done
├── activity_main.xml                       ✅ Done
└── item_reels.xml                          ✅ Done

res/menu/
└── bottom_nav_menu.xml                     ✅ Done
```

---

## 🎯 What Needs To Be Built (High-Level Feature List)

The AI agent should create a `task.md` breaking down ALL of the following into granular, actionable checkbox tasks. Each major feature should be a section with sub-tasks. Remember to mention that after completing each task, it should be marked `[x]`.

### Phase 1: Fix & Complete Existing Features
- Connect `RegisterActivity` to the backend server (`/RegisterServlet`)
- Connect `ForgotPasswordActivity` to backend (or implement email-based reset)
- Add proper input validation (email format, password strength) to Login & Register
- Add loading indicators / progress bars during API calls
- Add SharedPreferences for session management (stay logged in)
- Handle back press properly across all activities

### Phase 2: Home Feed Enhancement
- Fetch and display actual Instagram-style posts (photos) in the feed using RapidAPI
- Create a proper `PostListAdapter` for photo posts (with like, comment, share, save icons)
- Implement Stories section with data (circular profile pics with gradient ring)
- Create `StoryAdapter` for horizontal stories RecyclerView
- Add pull-to-refresh on the home feed
- Implement "double-tap to like" animation on posts

### Phase 3: Navigation & Fragments
- Convert the app from Activity-based to Fragment-based navigation
- Create Fragments: `HomeFragment`, `SearchFragment`, `AddPostFragment`, `ReelsFragment`, `ProfileFragment`
- Wire up `BottomNavigationView` to switch between fragments
- Implement proper fragment transactions and back stack management

### Phase 4: Search / Explore Screen
- Build the Explore/Search screen with a search bar
- Use RapidAPI `/v1/user/search` to search for users
- Display explore grid (3-column grid of trending posts/reels)
- User search results with profile pics and usernames

### Phase 5: Reels Screen (Full-Screen Vertical Swipe)
- Create a dedicated full-screen Reels viewer (like TikTok/Instagram Reels)
- Use `ViewPager2` for vertical swipe between reels
- Auto-play/pause videos on swipe
- Show overlay UI: username, caption, like/comment/share buttons, music info
- Fetch reels from RapidAPI `/v1/reels`

### Phase 6: User Profile Screen
- Build the Profile screen with user info header (profile pic, username, bio, post/follower/following counts)
- Display user's posts in a 3-column grid
- Tabs for Posts, Reels, Tagged
- Edit Profile button/screen
- Fetch user info from RapidAPI `/v1/user/info`

### Phase 7: Post Detail & Interactions
- Post detail view (single post with comments)
- Fetch comments from RapidAPI `/v1/post/comments`
- Like/unlike animation
- Comment input field
- Share post functionality (share via intent)
- Save/bookmark post

### Phase 8: Create Post / Upload
- Camera/gallery image picker
- Image crop/filter screen
- Caption input with hashtag suggestions
- Location tagging (optional)
- Post upload to backend server

### Phase 9: Stories Feature
- Story viewer (full-screen, auto-progress bar at top)
- Tap left/right to go previous/next story
- Fetch stories from RapidAPI `/v1/stories`
- Create/upload story from camera/gallery

### Phase 10: Direct Messages (DM)
- Chat list screen showing conversations
- Individual chat screen with message bubbles
- Send text messages
- Real-time messaging (using WebSocket or Firebase)
- Share posts via DM

### Phase 11: Notifications
- Notification screen listing likes, comments, follows
- Push notifications (using Firebase Cloud Messaging)

### Phase 12: Settings & Extras
- Settings screen (account, privacy, notifications, help)
- Dark mode / theme toggle
- Logout functionality
- About screen

### Phase 13: UI/UX Polish
- Consistent Instagram-like color scheme (#405DE6 blue, gradient pink-orange-purple for stories)
- Smooth transitions and animations between screens
- Proper error handling and empty states
- Loading skeletons / shimmer effect for content loading
- Responsive layouts for different screen sizes

### Phase 14: Code Architecture & Best Practices
- Migrate to MVVM architecture with ViewModel and LiveData
- Create a Repository layer for data management
- Consolidate HTTP clients (pick one: Retrofit + OkHttp recommended)
- Add proper error handling middleware
- Implement RecyclerView `DiffUtil` for efficient list updates
- Add ProGuard rules for release builds

---

## ⚠️ Important Instructions for the AI Agent

1. **Create `task.md`** at the project root with ALL tasks as checkboxes
2. **Format**: Use `[ ]` for incomplete tasks and `[x]` for completed tasks
3. **Granularity**: Each task should be specific enough that one task = one focused coding session (create a file, implement a function, wire up UI, etc.)
4. **Order**: Tasks should be ordered so dependencies are completed first
5. **Mark already-completed features** as `[x]` in the task list
6. **Include file paths** where relevant (e.g., "Create `SearchFragment.java` at `com/example/instagram/fragments/SearchFragment.java`")
7. **Include which API endpoints** to use for each data-fetching task
8. **Follow the existing project structure** and coding style (Java, XML layouts, existing package naming)
9. **DO NOT delete or break existing working code** — only add to it or refactor carefully
10. **After completing each task, mark it `[x]`** and move to the next one sequentially
