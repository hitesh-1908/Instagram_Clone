# Instagram Clone — Master Task List
> **Stack**: Android (Java) · XAMPP (Apache + MySQL) · Apache Tomcat (Java Servlets)  
> **Backend Base URL**: `http://192.168.31.252:8080/Instagram/`  
> **Database**: MySQL via XAMPP  
> **Project Root**: `c:\Users\hites\AndroidStudioProjects\Instagram`  
> **Package**: `com.example.instagram`  
> 
> ✅ Mark each task `[x]` after completing it. Follow phases in order — later phases depend on earlier ones.

---

## ✅ Phase 0: Already Completed (Do Not Redo)

- [x] `SplashActivity.java` — Lottie animation + session-aware navigation
- [x] `LoginActivity.java` — POST to `/LoginServlet`, session saving, progress bar
- [x] `RegisterActivity.java` — UI complete (backend NOT connected yet)
- [x] `ForgotPasswordActivity.java` — UI complete (backend NOT connected yet)
- [x] `MainActivity.java` — Fragment shell with `BottomNavigationView` (5 tabs), double-back-to-exit
- [x] `SettingsActivity.java` — Logout, dark mode toggle
- [x] `StoryViewActivity.java` — Full-screen story viewer, progress bars, tap navigation
- [x] `ChatActivity.java` — Chat UI with sent/received bubbles
- [x] `Fragments/HomeFragment.java` — Stories + Reels + Posts feed, SwipeRefreshLayout, RapidAPI calls
- [x] `Fragments/ExploreFragment.java` — Search bar + 3-column explore grid
- [x] `Fragments/AddPostFragment.java` — Stub layout
- [x] `Fragments/ReelsFragment.java` — ViewPager2 + ExoPlayer full-screen reels
- [x] `Fragments/ProfileFragment.java` — Profile header, stats, post grid, hamburger → Settings
- [x] `Fragments/ChatListFragment.java` — Chat threads list
- [x] `Fragments/NotificationsFragment.java` — Notifications list
- [x] `Fragments/PostDetailFragment.java` — Single post + comments view
- [x] All 10 Adapters (ReelsListAdapter, PostListAdapter, StoryAdapter, ReelsFullscreenAdapter, ExploreGridAdapter, ChatListAdapter, MessageAdapter, NotificationAdapter, PostItemClicked, ReelsItemClicked)
- [x] All 8 POJOs (ReelResponse, PostResponse, StoryResponse, UserProfileResponse, ExploreResponse, Chat, Message, NotificationItem)
- [x] `utils/SessionManager.java` — login/logout session persistence
- [x] `utils/ValidationUtils.java` — email, password, username validators
- [x] `API/Environment_Variables.java` — IP, port, all servlet URLs, RapidAPI host
- [x] All XML layouts (25 layout files), drawables, menus, colors, themes
- [x] `app/build.gradle.kts` — All dependencies added (Glide, Gson, Lottie, ExoPlayer, ViewPager2, CircleImageView, SwipeRefreshLayout, loopj, AsyncHttpClient)
- [x] `AndroidManifest.xml` — All activities declared, INTERNET + ACCESS_NETWORK_STATE permissions

---

## 🗄️ Phase 1: MySQL Database Setup (XAMPP)

> Do this in **phpMyAdmin** (`http://localhost/phpmyadmin`) before writing any servlet code.

### 1.1 Create Database & Tables
- [ ] Open phpMyAdmin and create database: `instagram_clone`
- [ ] Create table `users`:
  ```sql
  CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(30) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    bio TEXT,
    profile_pic_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
  );
  ```
- [ ] Create table `posts`:
  ```sql
  CREATE TABLE posts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    image_url VARCHAR(500) NOT NULL,
    caption TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
  );
  ```
- [ ] Create table `likes`:
  ```sql
  CREATE TABLE likes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    post_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY unique_like (user_id, post_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (post_id) REFERENCES posts(id) ON DELETE CASCADE
  );
  ```
- [ ] Create table `comments`:
  ```sql
  CREATE TABLE comments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    post_id INT NOT NULL,
    comment_text TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (post_id) REFERENCES posts(id) ON DELETE CASCADE
  );
  ```
- [ ] Create table `follows`:
  ```sql
  CREATE TABLE follows (
    id INT AUTO_INCREMENT PRIMARY KEY,
    follower_id INT NOT NULL,
    following_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY unique_follow (follower_id, following_id),
    FOREIGN KEY (follower_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (following_id) REFERENCES users(id) ON DELETE CASCADE
  );
  ```
- [ ] Create table `stories`:
  ```sql
  CREATE TABLE stories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    media_url VARCHAR(500) NOT NULL,
    media_type ENUM('image','video') DEFAULT 'image',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP GENERATED ALWAYS AS (created_at + INTERVAL 24 HOUR) STORED,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
  );
  ```
- [ ] Create table `messages`:
  ```sql
  CREATE TABLE messages (
    id INT AUTO_INCREMENT PRIMARY KEY,
    sender_id INT NOT NULL,
    receiver_id INT NOT NULL,
    message_text TEXT NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (sender_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (receiver_id) REFERENCES users(id) ON DELETE CASCADE
  );
  ```
- [ ] Create table `notifications`:
  ```sql
  CREATE TABLE notifications (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    actor_id INT NOT NULL,
    type ENUM('like','comment','follow','mention') NOT NULL,
    post_id INT DEFAULT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (actor_id) REFERENCES users(id) ON DELETE CASCADE
  );
  ```
- [ ] Create table `saved_posts`:
  ```sql
  CREATE TABLE saved_posts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    post_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY unique_save (user_id, post_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (post_id) REFERENCES posts(id) ON DELETE CASCADE
  );
  ```
- [ ] Create table `reels`:
  ```sql
  CREATE TABLE reels (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    video_url VARCHAR(500) NOT NULL,
    thumbnail_url VARCHAR(500),
    caption TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
  );
  ```
- [ ] Create table `password_resets`:
  ```sql
  CREATE TABLE password_resets (
    id INT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(100) NOT NULL,
    otp VARCHAR(6) NOT NULL,
    expires_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
  );
  ```
- [ ] Insert 2–3 test user rows directly in phpMyAdmin to verify table structure is correct

### 1.2 Database Connection Class (Tomcat Side)
- [ ] In your Tomcat project, create `src/main/java/com/example/instagram/db/DBConnection.java`
  - [ ] Add `mysql-connector-java-8.x.x.jar` to `WEB-INF/lib/`
  - [ ] `getConnection()` returns `DriverManager.getConnection("jdbc:mysql://localhost:3306/instagram_clone", "root", "")`
  - [ ] Make it a singleton — `private static Connection conn`; reconnect if `conn == null || conn.isClosed()`
- [ ] Test connection: create `TestConnectionServlet.java`, call `DBConnection.getConnection()`, return `{"connected": true}` — hit it from browser to confirm

---

## 🔐 Phase 2: Authentication Servlets (Tomcat)

> All servlets return JSON. Set `response.setContentType("application/json; charset=UTF-8")` in every servlet.

### 2.1 RegisterServlet
- [ ] Add `jbcrypt-0.4.jar` to Tomcat project's `WEB-INF/lib/` for password hashing
- [ ] Create `RegisterServlet.java` mapped to `/RegisterServlet`
  - [ ] Read POST params: `username`, `email`, `password`, `full_name`
  - [ ] Validate all non-empty; email format valid; username 3–30 chars; password min 6 chars
  - [ ] On validation fail: return `{"success": false, "message": "Validation error description"}`
  - [ ] Check duplicates: `SELECT id FROM users WHERE username=? OR email=?`
  - [ ] If found: return `{"success": false, "message": "Username or email already taken"}`
  - [ ] Hash password: `BCrypt.hashpw(password, BCrypt.gensalt(12))`
  - [ ] Insert: `INSERT INTO users (username, email, password, full_name) VALUES (?,?,?,?)`
  - [ ] Get generated ID, return `{"success": true, "message": "Account created", "userId": <id>, "username": "<username>"}`

### 2.2 LoginServlet (Update Existing)
- [ ] Open existing `LoginServlet.java`
  - [ ] Keep existing param reading (`username`, `password`)
  - [ ] Update query: `SELECT id, username, password, full_name, profile_pic_url FROM users WHERE username=?`
  - [ ] If no row: return `{"success": false, "message": "User not found"}`
  - [ ] Verify: `BCrypt.checkpw(inputPassword, storedHash)` — if false: return `{"success": false, "message": "Incorrect password"}`
  - [ ] On success: return `{"success": true, "userId": <id>, "username": "<username>", "fullName": "<fullName>", "profilePicUrl": "<url or empty>"}`

### 2.3 ForgotPasswordServlet
- [ ] Create `ForgotPasswordServlet.java` mapped to `/ForgotPasswordServlet`
  - [ ] Read POST param: `email`
  - [ ] Query: `SELECT id FROM users WHERE email=?`
  - [ ] If not found: return `{"success": false, "message": "No account with that email"}`
  - [ ] Generate 6-digit OTP: `String otp = String.format("%06d", (int)(Math.random() * 1000000))`
  - [ ] Delete any old OTP for this email: `DELETE FROM password_resets WHERE email=?`
  - [ ] Insert: `INSERT INTO password_resets (email, otp, expires_at) VALUES (?, ?, DATE_ADD(NOW(), INTERVAL 15 MINUTE))`
  - [ ] Send email with OTP using JavaMail API:
    - [ ] Add `javax.mail.jar` (or `jakarta.mail.jar`) to `WEB-INF/lib/`
    - [ ] Configure Gmail SMTP: host `smtp.gmail.com`, port 587, TLS, use a Gmail App Password (not your real password)
    - [ ] Email subject: `"Your Instagram Clone OTP"`, body: `"Your OTP is: <otp>. Expires in 15 minutes."`
  - [ ] Return `{"success": true, "message": "OTP sent to your email"}`

### 2.4 ResetPasswordServlet
- [ ] Create `ResetPasswordServlet.java` mapped to `/ResetPasswordServlet`
  - [ ] Read POST params: `email`, `otp`, `new_password`
  - [ ] Query: `SELECT otp, expires_at FROM password_resets WHERE email=? ORDER BY created_at DESC LIMIT 1`
  - [ ] If no row or OTP mismatch: return `{"success": false, "message": "Invalid or expired OTP"}`
  - [ ] Check expiry: `expires_at > NOW()` — if expired: return `{"success": false, "message": "OTP expired"}`
  - [ ] Hash new password with BCrypt
  - [ ] `UPDATE users SET password=? WHERE email=?`
  - [ ] `DELETE FROM password_resets WHERE email=?`
  - [ ] Return `{"success": true, "message": "Password reset successfully"}`

### 2.5 Wire Android — RegisterActivity
- [ ] Open `RegisterActivity.java`
  - [ ] Add `TextWatcher` on username field — use `ValidationUtils.isValidUsername()`, show error on `TextInputLayout`
  - [ ] Add `TextWatcher` on email field — use `ValidationUtils.isValidEmail()`
  - [ ] Add `TextWatcher` on password field — use `ValidationUtils.isValidPassword()`
  - [ ] Show `ProgressBar`, disable register button on submit
  - [ ] POST to `Environment_Variables.USER_REGISTER_CONNECT_URL` with params: `username`, `email`, `password`, `full_name`
  - [ ] On `"success": true`: show Toast "Account created!" + navigate to `LoginActivity` (clear back stack)
  - [ ] On `"success": false`: hide progress, show server `message` as Snackbar or TextInputLayout error

### 2.6 Wire Android — ForgotPasswordActivity
- [ ] Open `ForgotPasswordActivity.java`
  - [ ] **Step 1** (default visible): email `EditText` + "Send OTP" button
  - [ ] **Step 2** (hidden initially): OTP `EditText` + new password `EditText` + "Reset Password" button
  - [ ] On "Send OTP": validate email → POST to `/ForgotPasswordServlet` → on success switch to Step 2 view
  - [ ] On "Reset Password": POST to `/ResetPasswordServlet` with `email`, `otp`, `new_password`
  - [ ] On success: Toast "Password reset!" + navigate to `LoginActivity` (clear back stack)

---

## 📸 Phase 3: Post Upload (Android + Servlet)

### 3.1 UploadPostServlet (Tomcat)
- [ ] Add `commons-fileupload-1.5.jar` and `commons-io-2.x.jar` to `WEB-INF/lib/`
- [ ] Create `UploadPostServlet.java` mapped to `/UploadPostServlet` — annotate `@MultipartConfig(maxFileSize = 10485760)` (10MB)
  - [ ] Read parts: `user_id` (text), `caption` (text), `image` (file)
  - [ ] Validate: `user_id` not empty, image part not null, file size > 0
  - [ ] Check file MIME type starts with `image/`
  - [ ] Define upload directory: `<servlet_context_real_path>/uploads/posts/` — create if not exists
  - [ ] Generate unique filename: `UUID.randomUUID().toString() + ".jpg"`
  - [ ] Write file: `Files.copy(part.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING)`
  - [ ] Build public URL: `"http://192.168.31.252:8080/Instagram/uploads/posts/" + filename`
  - [ ] Insert: `INSERT INTO posts (user_id, image_url, caption) VALUES (?,?,?)`
  - [ ] Return `{"success": true, "postId": <id>, "imageUrl": "<url>"}`

### 3.2 AddPostFragment — Image Picker
- [ ] Open `Fragments/AddPostFragment.java`
  - [ ] Add runtime permission request for `READ_MEDIA_IMAGES` (API 33+) or `READ_EXTERNAL_STORAGE` (API < 33)
  - [ ] Use `ActivityResultContracts.PickVisualMedia` (Photo and Video → Photo only) for gallery
  - [ ] Use `ActivityResultContracts.TakePicture` for camera
  - [ ] Add `FileProvider` authority `com.example.instagram.provider` to `AndroidManifest.xml`
  - [ ] Create `res/xml/file_paths.xml`:
    ```xml
    <?xml version="1.0" encoding="utf-8"?>
    <paths>
      <external-files-path name="images" path="Pictures/"/>
    </paths>
    ```
  - [ ] Show selected image in a preview `ImageView` using Glide
  - [ ] Show "Next →" button (hidden by default) once image is selected

### 3.3 CaptionActivity (Android)
- [ ] Create `java/com/example/instagram/CaptionActivity.java`
- [ ] Create `res/layout/activity_caption.xml`:
  - [ ] Toolbar with title "New Post" and "Share" `TextView` button (top-right)
  - [ ] `ImageView` thumbnail (80dp × 80dp, left side) + caption `EditText` (multiline, right side)
  - [ ] Character counter below caption (`0/2200`)
  - [ ] `ProgressBar` centered, `GONE` by default
- [ ] Add `id.zelory:compressor:3.0.1` to `build.gradle.kts`
- [ ] Add OkHttp multipart dependency (already added via Retrofit): `com.squareup.okhttp3:okhttp:4.12.0`
- [ ] In `CaptionActivity.java`:
  - [ ] Get image URI from `Intent` extra key `"imageUri"`, load thumbnail with Glide
  - [ ] Caption `EditText` `TextWatcher` → update character counter
  - [ ] On "Share" click:
    - [ ] Show `ProgressBar`, disable "Share"
    - [ ] Compress image using `Compressor.compress(context, imageFile)` (async, on IO thread)
    - [ ] Build `OkHttp MultipartBody` with `user_id`, `caption`, and compressed image file
    - [ ] POST to `Environment_Variables.UPLOAD_POST_URL` (`/UploadPostServlet`)
    - [ ] On success: navigate to `MainActivity`, switch BottomNav to Home tab, show Toast "Posted!"
    - [ ] On failure: hide progress, re-enable "Share", show Snackbar with error
- [ ] Register `CaptionActivity` in `AndroidManifest.xml`
- [ ] In `AddPostFragment.java`: "Next →" button click → start `CaptionActivity` with image URI as extra

---

## 👤 Phase 4: User Profile Servlets (Tomcat)

### 4.1 GetProfileServlet
- [ ] Create `GetProfileServlet.java` mapped to `/GetProfileServlet`
  - [ ] Read GET param: `user_id`, optional `current_user_id` (to determine is_following)
  - [ ] Query:
    ```sql
    SELECT u.id, u.username, u.full_name, u.bio, u.profile_pic_url,
           (SELECT COUNT(*) FROM posts WHERE user_id = u.id) AS post_count,
           (SELECT COUNT(*) FROM follows WHERE following_id = u.id) AS follower_count,
           (SELECT COUNT(*) FROM follows WHERE follower_id = u.id) AS following_count,
           EXISTS(SELECT 1 FROM follows
                  WHERE follower_id = ? AND following_id = u.id) AS is_following
    FROM users u WHERE u.id = ?
    ```
  - [ ] Return full profile JSON

### 4.2 UpdateProfileServlet
- [ ] Create `UpdateProfileServlet.java` mapped to `/UpdateProfileServlet` — `@MultipartConfig`
  - [ ] Read parts: `user_id`, `full_name`, `bio`; optional `profile_pic` file
  - [ ] If profile pic present: save to `uploads/profile_pics/`, build URL
  - [ ] `UPDATE users SET full_name=?, bio=?, profile_pic_url=? WHERE id=?`
  - [ ] Return `{"success": true, "profilePicUrl": "<url>", "fullName": "<name>", "bio": "<bio>"}`

### 4.3 FollowServlet
- [ ] Create `FollowServlet.java` mapped to `/FollowServlet`
  - [ ] Read POST params: `follower_id`, `following_id`, `action` (`"follow"` or `"unfollow"`)
  - [ ] Follow: `INSERT IGNORE INTO follows (follower_id, following_id) VALUES (?,?)`
  - [ ] Unfollow: `DELETE FROM follows WHERE follower_id=? AND following_id=?`
  - [ ] On follow: insert notification → `INSERT INTO notifications (user_id, actor_id, type) VALUES (following_id, follower_id, 'follow')`
  - [ ] Get updated counts: `SELECT COUNT(*) FROM follows WHERE following_id=?` (follower count)
  - [ ] Return `{"success": true, "isFollowing": true/false, "followerCount": <n>}`

### 4.4 GetUserPostsServlet
- [ ] Create `GetUserPostsServlet.java` mapped to `/GetUserPostsServlet`
  - [ ] Read GET params: `user_id`, `page` (default 1), `limit` (default 12), `current_user_id`
  - [ ] Query with pagination (offset = (page-1) * limit):
    ```sql
    SELECT p.id, p.image_url, p.caption, p.created_at,
           (SELECT COUNT(*) FROM likes WHERE post_id = p.id) AS like_count,
           (SELECT COUNT(*) FROM comments WHERE post_id = p.id) AS comment_count,
           EXISTS(SELECT 1 FROM likes WHERE user_id = ? AND post_id = p.id) AS is_liked
    FROM posts p WHERE p.user_id = ?
    ORDER BY p.created_at DESC LIMIT ? OFFSET ?
    ```
  - [ ] Return `{"success": true, "posts": [...], "hasMore": true/false}`

### 4.5 Wire Android — ProfileFragment (Own Profile)
- [ ] Open `Fragments/ProfileFragment.java`
  - [ ] Replace RapidAPI calls with `RetrofitClient → getProfile(sessionUserId, sessionUserId)`
  - [ ] Replace post grid data with `RetrofitClient → getUserPosts(sessionUserId, 1, sessionUserId)`
  - [ ] Bind all data: profile pic (Glide), username, full name, bio, post/follower/following counts
  - [ ] "Edit Profile" button → open `EditProfileActivity`
  - [ ] Profile pic click → open `EditProfileActivity` (scroll to pic section)

### 4.6 EditProfileActivity (Android)
- [ ] Create `java/com/example/instagram/EditProfileActivity.java`
- [ ] Create `res/layout/activity_edit_profile.xml`:
  - [ ] `CircleImageView` (80dp, tappable) with camera icon overlay
  - [ ] `TextInputEditText`: Full Name, Bio (multiline, max 150 chars with counter)
  - [ ] Username row (read-only `TextView` — cannot be changed here)
  - [ ] Toolbar with "✓ Save" action button
  - [ ] `ProgressBar` centered, hidden by default
- [ ] In `EditProfileActivity.java`:
  - [ ] Pre-fill fields from `Intent` extras or `SessionManager`
  - [ ] Profile pic tap → launch image picker → on selected: show preview, mark `picChanged = true`
  - [ ] On Save: if `picChanged`, compress and include in multipart; POST to `/UpdateProfileServlet`
  - [ ] On success: update `SessionManager` with new data, Toast "Profile updated", `finish()`
- [ ] Register `EditProfileActivity` in `AndroidManifest.xml`

### 4.7 ProfileActivity (Other Users)
- [ ] Create `java/com/example/instagram/ProfileActivity.java`
- [ ] Create `res/layout/activity_profile.xml`:
  - [ ] Same header as `fragment_profile.xml` but with "Follow" / "Following" / "Message" buttons
  - [ ] Post grid `RecyclerView`
  - [ ] `TabLayout` with Posts, Reels, Tagged tabs (stub Reels and Tagged tabs for now)
- [ ] In `ProfileActivity.java`:
  - [ ] Get `userId` and `username` from `Intent` extras
  - [ ] Fetch profile via `RetrofitClient → getProfile(userId, sessionUserId)`
  - [ ] Fetch posts via `RetrofitClient → getUserPosts(userId, 1, sessionUserId)`
  - [ ] Follow/Unfollow button: call `RetrofitClient → toggleFollow()`, update button text + follower count
  - [ ] Message button: open `ChatActivity` with this user's `userId` + `username`
  - [ ] Post grid item click: open `PostDetailFragment` with `postId`
- [ ] Register `ProfileActivity` in `AndroidManifest.xml`
- [ ] In `UserSearchAdapter` and `NotificationAdapter` on username click → open `ProfileActivity`

---

## 🌐 Phase 5: Retrofit Migration + Feed from Own Backend

### 5.1 Add Retrofit + OkHttp
- [ ] Add to `app/build.gradle.kts`:
  ```kotlin
  implementation("com.squareup.retrofit2:retrofit:2.9.0")
  implementation("com.squareup.retrofit2:converter-gson:2.9.0")
  implementation("com.squareup.okhttp3:okhttp:4.12.0")
  implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
  ```
- [ ] Sync Gradle and verify build succeeds

### 5.2 Create RetrofitClient
- [ ] Create `java/com/example/instagram/API/RetrofitClient.java`
  - [ ] `OkHttpClient` with `HttpLoggingInterceptor(BODY)` for debug builds only: `if (BuildConfig.DEBUG)`
  - [ ] `Retrofit.Builder` with base URL `"http://192.168.31.252:8080/Instagram/"`
  - [ ] `GsonConverterFactory.create()`
  - [ ] Expose `static BackendApiService getApi()`

### 5.3 Create BackendApiService Interface
- [ ] Create `java/com/example/instagram/API/BackendApiService.java`:
  ```java
  @FormUrlEncoded @POST("LoginServlet")
  Call<LoginResponse> login(@Field("username") String u, @Field("password") String p);

  @FormUrlEncoded @POST("RegisterServlet")
  Call<BaseResponse> register(@Field("username") String u, @Field("email") String e,
                               @Field("password") String p, @Field("full_name") String fn);

  @GET("GetFeedServlet")
  Call<FeedResponse> getFeed(@Query("user_id") String uid, @Query("page") int page);

  @GET("GetUserPostsServlet")
  Call<FeedResponse> getUserPosts(@Query("user_id") String uid,
                                   @Query("page") int page,
                                   @Query("current_user_id") String currentUid);

  @GET("GetProfileServlet")
  Call<ProfileResponse> getProfile(@Query("user_id") String uid,
                                    @Query("current_user_id") String currentUid);

  @GET("GetStoriesServlet")
  Call<StoriesResponse> getStories(@Query("user_id") String uid);

  @GET("GetCommentsServlet")
  Call<CommentsResponse> getComments(@Query("post_id") String pid,
                                      @Query("page") int page);

  @FormUrlEncoded @POST("LikeServlet")
  Call<LikeResponse> toggleLike(@Field("user_id") String uid, @Field("post_id") String pid);

  @FormUrlEncoded @POST("CommentServlet")
  Call<CommentPostResponse> postComment(@Field("user_id") String uid,
                                         @Field("post_id") String pid,
                                         @Field("text") String text);

  @FormUrlEncoded @POST("SavePostServlet")
  Call<SaveResponse> toggleSave(@Field("user_id") String uid, @Field("post_id") String pid);

  @FormUrlEncoded @POST("FollowServlet")
  Call<FollowResponse> toggleFollow(@Field("follower_id") String fid,
                                     @Field("following_id") String fgid,
                                     @Field("action") String action);

  @GET("GetConversationsServlet")
  Call<ConversationsResponse> getConversations(@Query("user_id") String uid);

  @GET("GetMessagesServlet")
  Call<MessagesResponse> getMessages(@Query("sender_id") String sid,
                                      @Query("receiver_id") String rid,
                                      @Query("page") int page);

  @FormUrlEncoded @POST("SendMessageServlet")
  Call<BaseResponse> sendMessage(@Field("sender_id") String sid,
                                  @Field("receiver_id") String rid,
                                  @Field("message") String msg);

  @GET("GetNotificationsServlet")
  Call<NotificationsResponse> getNotifications(@Query("user_id") String uid,
                                                @Query("page") int page);

  @GET("SearchUsersServlet")
  Call<SearchResponse> searchUsers(@Query("query") String q,
                                    @Query("current_user_id") String currentUid);
  ```

### 5.4 Create Backend Response POJOs
- [ ] Create `POJO/LoginResponse.java` — `boolean success`, `String message`, `int userId`, `String username`, `String fullName`, `String profilePicUrl`
- [ ] Create `POJO/BaseResponse.java` — `boolean success`, `String message`
- [ ] Create `POJO/FeedPost.java` — `int id`, `int userId`, `String username`, `String profilePicUrl`, `String imageUrl`, `String caption`, `int likeCount`, `int commentCount`, `boolean isLiked`, `boolean isSaved`, `String createdAt`
- [ ] Create `POJO/FeedResponse.java` — `boolean success`, `List<FeedPost> posts`, `boolean hasMore`
- [ ] Create `POJO/UserData.java` — `int id`, `String username`, `String fullName`, `String bio`, `String profilePicUrl`, `int postCount`, `int followerCount`, `int followingCount`, `boolean isFollowing`
- [ ] Create `POJO/ProfileResponse.java` — `boolean success`, `UserData data`
- [ ] Create `POJO/StoryItem.java` — `int id`, `int userId`, `String username`, `String profilePicUrl`, `String mediaUrl`, `String mediaType`, `String createdAt`
- [ ] Create `POJO/StoriesResponse.java` — `boolean success`, `List<StoryItem> stories`
- [ ] Create `POJO/CommentItem.java` — `int id`, `int userId`, `String username`, `String profilePicUrl`, `String text`, `String createdAt`
- [ ] Create `POJO/CommentsResponse.java` — `boolean success`, `List<CommentItem> comments`, `boolean hasMore`
- [ ] Create `POJO/LikeResponse.java` — `boolean success`, `boolean isLiked`, `int likeCount`
- [ ] Create `POJO/SaveResponse.java` — `boolean success`, `boolean isSaved`
- [ ] Create `POJO/CommentPostResponse.java` — `boolean success`, `CommentItem comment`
- [ ] Create `POJO/FollowResponse.java` — `boolean success`, `boolean isFollowing`, `int followerCount`
- [ ] Create `POJO/ConversationItem.java` — `int partnerId`, `String username`, `String profilePicUrl`, `String lastMessage`, `String lastMessageTime`, `int unreadCount`
- [ ] Create `POJO/ConversationsResponse.java` — `boolean success`, `List<ConversationItem> conversations`
- [ ] Create `POJO/MessageItem.java` — `int id`, `int senderId`, `String text`, `boolean isRead`, `String createdAt`
- [ ] Create `POJO/MessagesResponse.java` — `boolean success`, `List<MessageItem> messages`, `boolean hasMore`
- [ ] Create `POJO/NotifItem.java` — `int id`, `String type`, `String actorUsername`, `String actorProfilePic`, `String postImageUrl`, `boolean isRead`, `String createdAt`
- [ ] Create `POJO/NotificationsResponse.java` — `boolean success`, `List<NotifItem> notifications`, `int unreadCount`
- [ ] Create `POJO/SearchUser.java` — `int id`, `String username`, `String fullName`, `String profilePicUrl`, `boolean isFollowing`
- [ ] Create `POJO/SearchResponse.java` — `boolean success`, `List<SearchUser> users`

### 5.5 GetFeedServlet (Tomcat)
- [ ] Create `GetFeedServlet.java` mapped to `/GetFeedServlet`
  - [ ] Read GET params: `user_id`, `page` (default 1), `limit` (default 10)
  - [ ] Calculate `offset = (page - 1) * limit`
  - [ ] Query:
    ```sql
    SELECT p.id, p.image_url, p.caption, p.created_at,
           u.id AS user_id, u.username, u.profile_pic_url,
           (SELECT COUNT(*) FROM likes WHERE post_id = p.id) AS like_count,
           (SELECT COUNT(*) FROM comments WHERE post_id = p.id) AS comment_count,
           EXISTS(SELECT 1 FROM likes WHERE user_id = ? AND post_id = p.id) AS is_liked,
           EXISTS(SELECT 1 FROM saved_posts WHERE user_id = ? AND post_id = p.id) AS is_saved
    FROM posts p
    JOIN users u ON p.user_id = u.id
    WHERE p.user_id = ? OR p.user_id IN (
      SELECT following_id FROM follows WHERE follower_id = ?
    )
    ORDER BY p.created_at DESC LIMIT ? OFFSET ?
    ```
  - [ ] Check `hasMore`: fetch `limit + 1` rows — if got `limit + 1`, set `hasMore = true`, return only `limit`
  - [ ] Build JSON array and return response

### 5.6 GetStoriesServlet (Tomcat)
- [ ] Create `GetStoriesServlet.java` mapped to `/GetStoriesServlet`
  - [ ] Read GET param: `user_id`
  - [ ] Query (followed users + self, not expired):
    ```sql
    SELECT s.id, s.media_url, s.media_type, s.created_at,
           u.id AS user_id, u.username, u.profile_pic_url
    FROM stories s
    JOIN users u ON s.user_id = u.id
    WHERE (s.user_id = ? OR s.user_id IN (SELECT following_id FROM follows WHERE follower_id = ?))
      AND s.expires_at > NOW()
    ORDER BY u.id = ? DESC, s.created_at DESC
    ```
  - [ ] Return JSON

### 5.7 Update HomeFragment to Use Own Backend
- [ ] Open `Fragments/HomeFragment.java`
  - [ ] Replace RapidAPI story call with `RetrofitClient.getApi().getStories(sessionUserId).enqueue(...)`
  - [ ] Replace RapidAPI feed call with `RetrofitClient.getApi().getFeed(sessionUserId, 1).enqueue(...)`
  - [ ] Keep RapidAPI reels call as-is (discovery content from real Instagram)
  - [ ] Pass `FeedPost` list to `PostListAdapter` (update adapter to accept `FeedPost` if it uses `ReelResponse.Items`)
  - [ ] Pass `StoryItem` list to `StoryAdapter` (update adapter to accept `StoryItem`)
  - [ ] Implement infinite scroll: `RecyclerView.addOnScrollListener` — when last 3 items visible, fetch next page and append

### 5.8 Migrate LoginActivity to Retrofit
- [ ] Open `LoginActivity.java`
  - [ ] Replace loopj call with `RetrofitClient.getApi().login(username, password).enqueue(...)`
  - [ ] On success: extract `userId`, `username`, `profilePicUrl` from `LoginResponse` → save to `SessionManager`

---

## ❤️ Phase 6: Post Interactions (Likes, Comments, Save)

### 6.1 LikeServlet (Tomcat)
- [ ] Create `LikeServlet.java` mapped to `/LikeServlet`
  - [ ] Read POST params: `user_id`, `post_id`
  - [ ] Check existing like: `SELECT id FROM likes WHERE user_id=? AND post_id=?`
  - [ ] If exists → unlike: `DELETE FROM likes WHERE user_id=? AND post_id=?`; `isLiked = false`
  - [ ] If not → like: `INSERT INTO likes (user_id, post_id) VALUES (?,?)`; `isLiked = true`
  - [ ] On like only: get post owner → `INSERT INTO notifications (user_id, actor_id, type, post_id) VALUES (postOwner, userId, 'like', postId)` — skip if liking own post
  - [ ] Get updated count: `SELECT COUNT(*) FROM likes WHERE post_id=?`
  - [ ] Return `{"success": true, "isLiked": <bool>, "likeCount": <n>}`

### 6.2 GetCommentsServlet (Tomcat)
- [ ] Create `GetCommentsServlet.java` mapped to `/GetCommentsServlet`
  - [ ] Read GET params: `post_id`, `page` (default 1), `limit` (default 20)
  - [ ] Query:
    ```sql
    SELECT c.id, c.comment_text, c.created_at,
           u.id AS user_id, u.username, u.profile_pic_url
    FROM comments c JOIN users u ON c.user_id = u.id
    WHERE c.post_id = ? ORDER BY c.created_at ASC LIMIT ? OFFSET ?
    ```
  - [ ] Return paginated JSON

### 6.3 CommentServlet (Tomcat)
- [ ] Create `CommentServlet.java` mapped to `/CommentServlet`
  - [ ] Read POST params: `user_id`, `post_id`, `text`
  - [ ] Validate text not empty, length ≤ 1000
  - [ ] Insert comment, get generated ID, get `username` and `profile_pic_url` from `users` table
  - [ ] Insert notification for post owner (skip if commenting on own post)
  - [ ] Return `{"success": true, "comment": { "id": <id>, "userId": <uid>, "username": "<name>", "profilePicUrl": "<url>", "text": "<text>", "createdAt": "<time>" }}`

### 6.4 SavePostServlet (Tomcat)
- [ ] Create `SavePostServlet.java` mapped to `/SavePostServlet`
  - [ ] Read POST params: `user_id`, `post_id`
  - [ ] Check if saved: `SELECT id FROM saved_posts WHERE user_id=? AND post_id=?`
  - [ ] If saved → unsave: `DELETE ...`; `isSaved = false`
  - [ ] If not → save: `INSERT ...`; `isSaved = true`
  - [ ] Return `{"success": true, "isSaved": <bool>}`

### 6.5 Wire Android — PostListAdapter Interactions
- [ ] Open `PostListAdapter.java` (update to use `FeedPost` POJO):
  - [ ] Like button click → `RetrofitClient.getApi().toggleLike(userId, postId).enqueue(...)` → on response: update `heart` icon (filled `R.drawable.heart` vs outline) and like count `TextView`
  - [ ] Save button click → `RetrofitClient.getApi().toggleSave(userId, postId).enqueue(...)` → update bookmark icon
  - [ ] Comment button click → open `PostDetailFragment` via `FragmentManager` or navigate to `PostDetailActivity`
  - [ ] Share button click → `Intent.ACTION_SEND` with text `"Check out this post: <imageUrl>"`
  - [ ] Username / profile pic click → open `ProfileActivity` with `postItem.getUserId()`

### 6.6 Double-Tap to Like
- [ ] Create `java/com/example/instagram/utils/DoubleTapListener.java`:
  ```java
  public abstract class DoubleTapListener extends GestureDetector.SimpleOnGestureListener {
    @Override public boolean onDoubleTap(MotionEvent e) { onDoubleTapped(); return true; }
    public abstract void onDoubleTapped();
  }
  ```
- [ ] In `PostListAdapter.PostViewHolder`, create `GestureDetectorCompat` with `DoubleTapListener`
- [ ] Set `postImage.setOnTouchListener((v, event) -> { gestureDetector.onTouchEvent(event); return true; })`
- [ ] On double-tap: if `!post.isLiked()` → call like API; animate ❤️ overlay:
  - [ ] Add `ImageView` (heart icon, white, 80dp) centered on post image (same parent `ConstraintLayout`)
  - [ ] `heartOverlay.setVisibility(VISIBLE)` → `ViewPropertyAnimator`: scale 0→1.3 (150ms) → 1.0 (100ms) → setAlpha 0 (300ms) → `GONE`

### 6.7 Wire Android — PostDetailFragment
- [ ] Open `Fragments/PostDetailFragment.java`
  - [ ] Get `postId` from arguments bundle
  - [ ] Fetch comments via `RetrofitClient.getApi().getComments(postId, 1).enqueue(...)`
  - [ ] Update `CommentAdapter` with response data
  - [ ] Comment send button click:
    - [ ] Read text from `EditText`, validate not empty
    - [ ] Optimistically add comment to top of list (`adapter.addComment(...)`, scroll to it)
    - [ ] POST via `RetrofitClient.getApi().postComment(userId, postId, text).enqueue(...)`
    - [ ] On failure: remove optimistic comment, show Snackbar
  - [ ] "Load more" when scrolled to bottom → fetch next page, append to adapter

---

## 💬 Phase 7: Chat (Servlets + Android)

### 7.1 GetConversationsServlet (Tomcat)
- [ ] Create `GetConversationsServlet.java` mapped to `/GetConversationsServlet`
  - [ ] Read GET param: `user_id`
  - [ ] Query to get unique conversations with last message and unread count:
    ```sql
    SELECT
      partner_id,
      u.username,
      u.profile_pic_url,
      (SELECT message_text FROM messages
       WHERE (sender_id = ? AND receiver_id = partner_id)
          OR (sender_id = partner_id AND receiver_id = ?)
       ORDER BY created_at DESC LIMIT 1) AS last_message,
      (SELECT created_at FROM messages
       WHERE (sender_id = ? AND receiver_id = partner_id)
          OR (sender_id = partner_id AND receiver_id = ?)
       ORDER BY created_at DESC LIMIT 1) AS last_time,
      (SELECT COUNT(*) FROM messages
       WHERE sender_id = partner_id AND receiver_id = ? AND is_read = FALSE) AS unread
    FROM (
      SELECT DISTINCT IF(sender_id = ?, receiver_id, sender_id) AS partner_id
      FROM messages WHERE sender_id = ? OR receiver_id = ?
    ) AS partners
    JOIN users u ON u.id = partner_id
    ORDER BY last_time DESC
    ```
  - [ ] Return `{"success": true, "conversations": [...]}`

### 7.2 GetMessagesServlet (Tomcat)
- [ ] Create `GetMessagesServlet.java` mapped to `/GetMessagesServlet`
  - [ ] Read GET params: `sender_id`, `receiver_id`, `page` (default 1), `limit` (default 30)
  - [ ] Query (newest first for pagination):
    ```sql
    SELECT id, sender_id, message_text, is_read, created_at
    FROM messages
    WHERE (sender_id=? AND receiver_id=?) OR (sender_id=? AND receiver_id=?)
    ORDER BY created_at DESC LIMIT ? OFFSET ?
    ```
  - [ ] Mark fetched messages as read: `UPDATE messages SET is_read=TRUE WHERE receiver_id=? AND sender_id=?`
  - [ ] Return JSON (Android will reverse to show oldest first)

### 7.3 SendMessageServlet (Tomcat)
- [ ] Create `SendMessageServlet.java` mapped to `/SendMessageServlet`
  - [ ] Read POST params: `sender_id`, `receiver_id`, `message`
  - [ ] Validate message not empty, ≤ 2000 chars
  - [ ] `INSERT INTO messages (sender_id, receiver_id, message_text) VALUES (?,?,?)`
  - [ ] Return `{"success": true, "messageId": <id>, "createdAt": "<timestamp>"}`

### 7.4 GetNewMessagesServlet (Tomcat — for polling)
- [ ] Create `GetNewMessagesServlet.java` mapped to `/GetNewMessagesServlet`
  - [ ] Read GET params: `sender_id`, `receiver_id`, `last_message_id`
  - [ ] Query: `SELECT ... FROM messages WHERE ... AND id > ? ORDER BY created_at ASC`
  - [ ] Return only new messages since `last_message_id`
  - [ ] Mark as read

### 7.5 Wire Android — ChatListFragment
- [ ] Open `Fragments/ChatListFragment.java`
  - [ ] Fetch via `RetrofitClient.getApi().getConversations(sessionUserId).enqueue(...)`
  - [ ] Bind `ConversationItem` list to `ChatListAdapter`
  - [ ] Unread count badge: show red dot on avatar if `unreadCount > 0`
  - [ ] Item click → open `ChatActivity` with `partnerId`, `username`, `profilePicUrl`
  - [ ] Add "New Message" `FloatingActionButton` → open `SearchActivity` or user search dialog to start new chat

### 7.6 Wire Android — ChatActivity
- [ ] Open `ChatActivity.java`
  - [ ] Get `partnerId`, `partnerUsername`, `partnerProfilePic` from `Intent`
  - [ ] Set toolbar: partner profile pic (Glide into toolbar `CircleImageView`) + username
  - [ ] Fetch messages via `getMessages(myId, partnerId, 1)` on open
  - [ ] Reverse list (adapter should display oldest at top) and submit to `MessageAdapter`
  - [ ] Scroll to bottom on initial load
  - [ ] Send button click:
    - [ ] Validate non-empty text
    - [ ] Optimistically add sent message to `MessageAdapter`, scroll to bottom, clear `EditText`
    - [ ] POST via `sendMessage(myId, partnerId, text)` — on failure remove optimistic message
  - [ ] **Polling**: `Handler.postDelayed(pollRunnable, 3000)` — calls `getNewMessages(myId, partnerId, lastMessageId)`; on new messages, append to adapter and scroll
  - [ ] Stop polling: override `onStop()` → `handler.removeCallbacks(pollRunnable)`
  - [ ] Restart polling: override `onStart()` → `handler.post(pollRunnable)`

---

## 🔔 Phase 8: Notifications

### 8.1 GetNotificationsServlet (Tomcat)
- [ ] Create `GetNotificationsServlet.java` mapped to `/GetNotificationsServlet`
  - [ ] Read GET params: `user_id`, `page` (default 1), `limit` (default 20)
  - [ ] Query:
    ```sql
    SELECT n.id, n.type, n.is_read, n.created_at,
           u.username AS actor_username, u.profile_pic_url AS actor_pic,
           p.image_url AS post_image
    FROM notifications n
    JOIN users u ON n.actor_id = u.id
    LEFT JOIN posts p ON n.post_id = p.id
    WHERE n.user_id = ?
    ORDER BY n.created_at DESC LIMIT ? OFFSET ?
    ```
  - [ ] Get total unread count: `SELECT COUNT(*) FROM notifications WHERE user_id=? AND is_read=FALSE`
  - [ ] Mark fetched as read: `UPDATE notifications SET is_read=TRUE WHERE user_id=? AND id IN (...fetched ids...)`
  - [ ] Return `{"success": true, "notifications": [...], "unreadCount": <n>}`

### 8.2 Wire Android — NotificationsFragment
- [ ] Open `Fragments/NotificationsFragment.java`
  - [ ] Fetch via `RetrofitClient.getApi().getNotifications(sessionUserId, 1).enqueue(...)`
  - [ ] Pass `NotifItem` list to `NotificationAdapter`
  - [ ] Build notification text per `type`:
    - [ ] `"like"` → `"<actorUsername> liked your photo"`
    - [ ] `"comment"` → `"<actorUsername> commented on your photo"`
    - [ ] `"follow"` → `"<actorUsername> started following you"`
  - [ ] Load actor pic with Glide; load post thumbnail with Glide (if `postImageUrl` not null)
  - [ ] On item click: for like/comment → open `PostDetailFragment`; for follow → open `ProfileActivity`

### 8.3 Unread Badge on Bottom Nav
- [ ] In `MainActivity.java`:
  - [ ] Add method `refreshNotificationBadge()` that calls `/GetNotificationsServlet` with `limit=1` (just for `unreadCount`)
  - [ ] Use `BottomNavigationView`'s `getBadge(R.id.nav_notifications)` → `BadgeDrawable`
  - [ ] If `unreadCount > 0`: show badge with count; else `removeBadge(...)`
  - [ ] Schedule polling: `Handler.postDelayed(badgeRefreshRunnable, 30000)` while app is in foreground
  - [ ] Clear badge when `NotificationsFragment` is selected

---

## 🔍 Phase 9: Search Users (Own Backend)

### 9.1 SearchUsersServlet (Tomcat)
- [ ] Create `SearchUsersServlet.java` mapped to `/SearchUsersServlet`
  - [ ] Read GET params: `query`, `current_user_id`, `limit` (default 20)
  - [ ] Query:
    ```sql
    SELECT u.id, u.username, u.full_name, u.profile_pic_url,
           EXISTS(SELECT 1 FROM follows
                  WHERE follower_id = ? AND following_id = u.id) AS is_following
    FROM users u
    WHERE (u.username LIKE CONCAT('%', ?, '%')
        OR u.full_name LIKE CONCAT('%', ?, '%'))
      AND u.id != ?
    ORDER BY u.username ASC LIMIT ?
    ```
  - [ ] Return `{"success": true, "users": [...]}`

### 9.2 Wire Android — ExploreFragment
- [ ] Open `Fragments/ExploreFragment.java`
  - [ ] Keep RapidAPI explore grid (random/trending content)
  - [ ] `SearchView.OnQueryTextListener`:
    - [ ] `onQueryTextChange`: if length ≥ 2, debounce 500ms via `Handler.postDelayed`, then call `searchUsers(query, myId)`
    - [ ] Show `rv_search_results`, hide `rv_explore_grid` while results showing
    - [ ] Empty query → hide results, show explore grid
  - [ ] `UserSearchAdapter` "Follow" button → `toggleFollow()` → update button text
  - [ ] Username click → open `ProfileActivity`

---

## 🎨 Phase 10: UI/UX Polish

### 10.1 Instagram Color Scheme
- [ ] Update `res/values/colors.xml` with exact Instagram colors:
  ```xml
  <color name="ig_blue">#405DE6</color>
  <color name="ig_purple">#833AB4</color>
  <color name="ig_pink">#C13584</color>
  <color name="ig_red">#E1306C</color>
  <color name="ig_orange">#F56040</color>
  <color name="ig_yellow">#FFDC80</color>
  <color name="text_primary">#262626</color>
  <color name="text_secondary">#8E8E8E</color>
  <color name="divider">#DBDBDB</color>
  <color name="white">#FFFFFF</color>
  <color name="black">#000000</color>
  ```
- [ ] Update `res/values/themes.xml` — apply `colorPrimary = ig_blue`
- [ ] Update `res/values-night/themes.xml` — background black, text white

### 10.2 Shimmer Loading
- [ ] Add `com.facebook.shimmer:shimmer:0.5.0` to `build.gradle.kts`
- [ ] Create `res/layout/shimmer_item_post.xml` — grey rounded rectangles matching post card layout
- [ ] Create `res/layout/shimmer_item_story.xml` — grey circles
- [ ] In `HomeFragment`:
  - [ ] Wrap RecyclerViews in `ShimmerFrameLayout`
  - [ ] `startShimmer()` before fetch, `stopShimmer()` + hide shimmer after data loads

### 10.3 Empty States & Error Handling
- [ ] Create `java/com/example/instagram/utils/NetworkUtils.java` — `isNetworkAvailable(Context)` using `ConnectivityManager`
- [ ] Create `res/layout/layout_empty_feed.xml` — camera icon + "Follow people to see their posts" + "Find people" button
- [ ] Create `res/layout/layout_error.xml` — error icon + message + "Retry" button
- [ ] In `HomeFragment`, `ExploreFragment`, `NotificationsFragment`, `ChatListFragment`:
  - [ ] Check `NetworkUtils.isNetworkAvailable()` before API calls
  - [ ] Show `layout_error` on network error with retry button
  - [ ] Show `layout_empty_feed` when list returns empty

### 10.4 Smooth Transitions
- [ ] Create `res/anim/slide_up.xml` and `res/anim/slide_down.xml`
- [ ] Apply to `StoryViewActivity`: `overridePendingTransition(R.anim.slide_up, 0)` on start; `overridePendingTransition(0, R.anim.slide_down)` on finish
- [ ] Add `R.anim.fade_in` and `R.anim.fade_out` for fragment transitions in `MainActivity`

### 10.5 DiffUtil Optimization
- [ ] Create `java/com/example/instagram/utils/FeedPostDiffCallback.java` extending `DiffUtil.ItemCallback<FeedPost>` — `areItemsTheSame` compares `id`, `areContentsTheSame` compares `likeCount + isLiked + isSaved`
- [ ] Upgrade `PostListAdapter` to extend `ListAdapter<FeedPost, ...>`, use `submitList()` instead of `notifyDataSetChanged()`
- [ ] Apply same pattern to `NotifItem` in `NotificationAdapter`

---

## 🛡️ Phase 11: Security & Code Quality

### 11.1 API Key Security
- [ ] Add to `local.properties`: `rapidapi.key=YOUR_KEY_HERE`
- [ ] In `app/build.gradle.kts`, inject into `BuildConfig`:
  ```kotlin
  android { buildFeatures { buildConfig = true } }
  defaultConfig {
    val props = java.util.Properties()
    props.load(rootProject.file("local.properties").inputStream())
    buildConfigField("String", "RAPIDAPI_KEY", "\"${props["rapidapi.key"]}\"")
  }
  ```
- [ ] Replace hardcoded API key with `BuildConfig.RAPIDAPI_KEY` in all RapidAPI calls
- [ ] Confirm `local.properties` is listed in `.gitignore`

### 11.2 Servlet Security Hardening
- [ ] Verify every DB write uses `PreparedStatement` with `?` — no string concatenation
- [ ] Add length limits in every servlet (username ≤ 30, caption ≤ 2200, comment ≤ 1000, bio ≤ 150)
- [ ] Whitelist file types in upload servlets: reject if `contentType` does not start with `image/` or `video/`
- [ ] Add `response.setHeader("Access-Control-Allow-Origin", "*")` for testing; restrict in production

### 11.3 ProGuard Rules
- [ ] Open `proguard-rules.pro`, add:
  ```
  -keep class com.example.instagram.POJO.** { *; }
  -keepattributes Signature
  -keepattributes *Annotation*
  -keep interface com.example.instagram.API.** { *; }
  -dontwarn okhttp3.**
  -keep class com.google.android.exoplayer2.** { *; }
  -keep public class * implements com.bumptech.glide.module.GlideModule
  ```

### 11.4 Dependency Cleanup
- [ ] Remove `org.asynchttpclient` dependency (replaced by Retrofit/OkHttp)
- [ ] Remove `Netty` dependency
- [ ] Remove `loopj` AsyncHttpClient (replaced by Retrofit)
- [ ] Remove `Volley` if not used
- [ ] Delete error log files from project root (`build_err*.txt`, `compile_err.txt`)
- [ ] Run Gradle sync and confirm no dependency conflicts

---

## 🧪 Phase 12: Testing & Release

### 12.1 Backend Testing (Postman)
- [ ] Test `RegisterServlet` — new user registers, row appears in DB, password is BCrypt hash
- [ ] Test `LoginServlet` — correct credentials → `success: true` with userId; wrong password → `success: false`
- [ ] Test `GetFeedServlet` — create 2 users, follow each other, post images, verify feed returns both users' posts
- [ ] Test `LikeServlet` — like a post → `isLiked: true`, like again → `isLiked: false`
- [ ] Test `SendMessageServlet` + `GetMessagesServlet` — send message, fetch, confirm `is_read` updates
- [ ] Test `SearchUsersServlet` — search by partial username and partial full name
- [ ] Test `UploadPostServlet` — multipart upload, verify file saved in `uploads/posts/`, URL accessible from browser

### 12.2 Android End-to-End Testing
- [ ] **Emulator API 24** — complete flow: register → login → home feed → like post → comment → open chat → send message → settings → logout
- [ ] **Emulator API 35** — media picker with `PickVisualMedia`, verify `READ_MEDIA_IMAGES` permission
- [ ] **Physical device** on same WiFi as server — image upload, story upload, all API calls succeed
- [ ] **Session persistence** — login → kill app → reopen → lands on `MainActivity` (not login)
- [ ] **No network** — disable WiFi → open app → error state shown, no crash
- [ ] **Dark mode** — toggle in Settings → restart app → theme persists
- [ ] **Back navigation** — all screens have sensible back behavior, no activity stack leaks

### 12.3 Release Build
- [ ] Run `Analyze > Inspect Code (Lint)` — fix all Error-level issues
- [ ] Run `Build > Generate Signed Bundle / APK` (release variant with minify enabled)
- [ ] Install release APK on physical device — verify no crashes on launch, login, and feed load
- [ ] Check APK size via `Build > Analyze APK` — target under 20MB

---

## 📋 Complete Backend Servlet Checklist

| Servlet | Endpoint | Method | Priority |
|---------|----------|--------|----------|
| LoginServlet | `/LoginServlet` | POST | 🔴 Update (add BCrypt) |
| RegisterServlet | `/RegisterServlet` | POST | 🔴 Build |
| ForgotPasswordServlet | `/ForgotPasswordServlet` | POST | 🔴 Build |
| ResetPasswordServlet | `/ResetPasswordServlet` | POST | 🔴 Build |
| GetFeedServlet | `/GetFeedServlet` | GET | 🔴 Build |
| GetStoriesServlet | `/GetStoriesServlet` | GET | 🔴 Build |
| GetUserPostsServlet | `/GetUserPostsServlet` | GET | 🔴 Build |
| GetProfileServlet | `/GetProfileServlet` | GET | 🔴 Build |
| UpdateProfileServlet | `/UpdateProfileServlet` | POST multipart | 🔴 Build |
| FollowServlet | `/FollowServlet` | POST | 🔴 Build |
| UploadPostServlet | `/UploadPostServlet` | POST multipart | 🔴 Build |
| UploadStoryServlet | `/UploadStoryServlet` | POST multipart | 🔴 Build |
| LikeServlet | `/LikeServlet` | POST | 🔴 Build |
| GetCommentsServlet | `/GetCommentsServlet` | GET | 🔴 Build |
| CommentServlet | `/CommentServlet` | POST | 🔴 Build |
| SavePostServlet | `/SavePostServlet` | POST | 🔴 Build |
| GetConversationsServlet | `/GetConversationsServlet` | GET | 🔴 Build |
| GetMessagesServlet | `/GetMessagesServlet` | GET | 🔴 Build |
| GetNewMessagesServlet | `/GetNewMessagesServlet` | GET | 🔴 Build |
| SendMessageServlet | `/SendMessageServlet` | POST | 🔴 Build |
| GetNotificationsServlet | `/GetNotificationsServlet` | GET | 🔴 Build |
| SearchUsersServlet | `/SearchUsersServlet` | GET | 🔴 Build |

---

## 📊 Phase Progress Tracker

| Phase | Description | Status |
|-------|-------------|--------|
| Phase 0 | Existing Android UI work | ✅ Done |
| Phase 1 | MySQL DB + tables setup | 🔴 Not started |
| Phase 2 | Auth servlets (Register, Login, ForgotPW, ResetPW) + Android wiring | 🔴 Not started |
| Phase 3 | Post upload (Android image picker + UploadPostServlet) | 🔴 Not started |
| Phase 4 | Profile servlets + EditProfile Android | 🔴 Not started |
| Phase 5 | Retrofit migration + Feed/Stories from own backend | 🔴 Not started |
| Phase 6 | Likes, Comments, Save (servlets + Android) | 🔴 Not started |
| Phase 7 | Chat servlets + Android polling | 🔴 Not started |
| Phase 8 | Notifications servlet + Android badge | 🔴 Not started |
| Phase 9 | Search users (servlet + ExploreFragment) | 🔴 Not started |
| Phase 10 | UI/UX polish (shimmer, empty states, transitions) | 🔴 Not started |
| Phase 11 | Security + dependency cleanup | 🔴 Not started |
| Phase 12 | Testing + release build | 🔴 Not started |

---

*~200 total tasks remaining · Build Phase 1 → 2 → 3 in strict order as each depends on the previous*
