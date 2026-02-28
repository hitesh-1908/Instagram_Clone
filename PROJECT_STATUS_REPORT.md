# Instagram Clone — Project Status Report

> **Generated**: February 28, 2026  
> **Project Root**: `c:\Users\hites\AndroidStudioProjects\Instagram`  
> **Package**: `com.example.instagram`

---

## 1. All Files Created

The following files were created from scratch during development. Paths are relative to `app/src/main/`.

### Java Source Files — Activities

| File | Description |
|------|-------------|
| `java/com/example/instagram/SplashActivity.java` | Splash screen with Lottie animation, sequential text fade-in ("Instagram", "from", "Meta"), and session-aware navigation (logged-in users skip to `MainActivity`). |
| `java/com/example/instagram/LoginActivity.java` | Login screen with username/password fields, loopj POST to backend `/LoginServlet`, session saving via `SessionManager`, progress bar, and navigation to Register/ForgotPassword. |
| `java/com/example/instagram/RegisterActivity.java` | Registration screen with username, email, and password input fields. Basic empty-check validation only — backend connection not yet wired. |
| `java/com/example/instagram/ForgotPasswordActivity.java` | Forgot password screen with email input. Currently shows a Toast placeholder — backend POST not yet implemented. |
| `java/com/example/instagram/MainActivity.java` | Main app shell with `BottomNavigationView` controlling 5 fragment tabs (Home, Explore, AddPost, Reels, Profile), `FragmentContainerView`, and double-back-to-exit handling. |
| `java/com/example/instagram/SettingsActivity.java` | Settings screen with back button, dark mode toggle (persisted to `SharedPreferences`), edit profile placeholder, and logout functionality (clears session, redirects to Login). |
| `java/com/example/instagram/StoryViewActivity.java` | Full-screen story viewer with progress bar, tap-to-navigate (left/right), auto-advance timer, and reply UI. |
| `java/com/example/instagram/ChatActivity.java` | Individual chat screen with message bubbles (sent/received), `EditText` + send button, and message adapter. |

### Java Source Files — Fragments

| File | Description |
|------|-------------|
| `java/com/example/instagram/Fragments/HomeFragment.java` | Home feed fragment with stories `RecyclerView`, reels `RecyclerView`, posts `RecyclerView`, SwipeRefreshLayout, and API calls to fetch reels, feed posts, and stories from RapidAPI. |
| `java/com/example/instagram/Fragments/ExploreFragment.java` | Explore/search fragment with search bar and 3-column grid of trending posts. |
| `java/com/example/instagram/Fragments/AddPostFragment.java` | Stub fragment for creating new posts (placeholder UI). |
| `java/com/example/instagram/Fragments/ReelsFragment.java` | Full-screen vertical reels fragment with `ViewPager2` and `ExoPlayer` integration. |
| `java/com/example/instagram/Fragments/ProfileFragment.java` | Profile screen fragment showing user info (profile pic, username, bio, post/follower/following counts), post grid, hamburger menu linking to `SettingsActivity`, and RapidAPI data fetching. |
| `java/com/example/instagram/Fragments/ChatListFragment.java` | Chat list fragment displaying conversation threads. |
| `java/com/example/instagram/Fragments/NotificationsFragment.java` | Notifications fragment showing activity items (likes, follows, comments). |
| `java/com/example/instagram/Fragments/PostDetailFragment.java` | Post detail view fragment for viewing a single post with comments and interactions. |

### Java Source Files — Adapters

| File | Description |
|------|-------------|
| `java/com/example/instagram/Adapter/ReelsListAdapter.java` | RecyclerView adapter for home feed reel items — loads profile pics with Glide and videos with `VideoView`. |
| `java/com/example/instagram/Adapter/ReelsItemClicked.java` | Click listener interface for reel items. |
| `java/com/example/instagram/Adapter/PostListAdapter.java` | RecyclerView adapter for feed posts — shows header (profile pic, username), post image, action bar (like/comment/share/save), like count, and caption. |
| `java/com/example/instagram/Adapter/PostItemClicked.java` | Click listener interface for post items (image click, like, comment, share, save, username click). |
| `java/com/example/instagram/Adapter/StoryAdapter.java` | RecyclerView adapter for horizontal stories row — circular profile pics with gradient ring + username. |
| `java/com/example/instagram/Adapter/ReelsFullscreenAdapter.java` | Adapter for full-screen vertical reels in `ViewPager2` using ExoPlayer. |
| `java/com/example/instagram/Adapter/ExploreGridAdapter.java` | Adapter for the 3-column explore/discovery grid of post thumbnails. |
| `java/com/example/instagram/Adapter/ChatListAdapter.java` | Adapter for displaying chat thread items (profile pic, username, last message, timestamp). |
| `java/com/example/instagram/Adapter/MessageAdapter.java` | Adapter for individual chat messages with multi-view-type (sent vs received bubbles). |
| `java/com/example/instagram/Adapter/NotificationAdapter.java` | Adapter for notification items (profile pic, action text, thumbnail, time). |

### Java Source Files — POJOs / Data Models

| File | Description |
|------|-------------|
| `java/com/example/instagram/POJO/ReelResponse.java` | Full JSON mapping for RapidAPI reels response with Gson `@SerializedName` annotations. Nested classes: `Data`, `Items`, `User`, `Caption`, `Media`, `VideoVersion`, `ImageVersions`, `Candidate`. |
| `java/com/example/instagram/POJO/PostResponse.java` | POJO for feed post data from `/v1/feed` — maps user, image versions, like count, caption, comments. |
| `java/com/example/instagram/POJO/StoryResponse.java` | POJO for stories data from `/v1/stories` — maps user profile pic, username, and story items. |
| `java/com/example/instagram/POJO/UserProfileResponse.java` | POJO for user profile info from `/v1/user/info` — maps username, full name, bio, profile pic, follower/following/media counts. |
| `java/com/example/instagram/POJO/ExploreResponse.java` | POJO for explore feed data from `/v1/explore`. |
| `java/com/example/instagram/POJO/Chat.java` | Local data model for chat threads (userId, username, profilePicUrl, lastMessage, timestamp). |
| `java/com/example/instagram/POJO/Message.java` | Local data model for individual chat messages (senderId, text, timestamp, isSent). |
| `java/com/example/instagram/POJO/NotificationItem.java` | Local data model for notification items (action type, user, text, thumbnail, time). |

### Java Source Files — Utilities

| File | Description |
|------|-------------|
| `java/com/example/instagram/utils/SessionManager.java` | SharedPreferences-based session manager — `saveSession()`, `isLoggedIn()`, `getUsername()`, `getUserId()`, `clearSession()`. |
| `java/com/example/instagram/utils/ValidationUtils.java` | Input validation utilities — `isValidEmail()`, `isValidPassword()` (min 6 chars + digit), `isValidUsername()` (alphanumeric + underscore), `isNotEmpty()`. |

### Java Source Files — API

| File | Description |
|------|-------------|
| `java/com/example/instagram/API/Environment_Variables.java` | Centralized API configuration — IP address, port, backend servlet URLs (Login, Register, ForgotPassword), and RapidAPI host constant. |

### XML Layout Files

| File | Description |
|------|-------------|
| `res/layout/activity_splash.xml` | Splash screen layout with Lottie animation view and three fade-in TextViews. |
| `res/layout/activity_login.xml` | Login screen with Material `TextInputEditText` fields, login button, progress bar, create account button, and forgot password link. |
| `res/layout/activity_register.xml` | Registration form layout with username, email, password fields and register button. |
| `res/layout/activity_forgot_password.xml` | Forgot password layout with email input and reset/back buttons. |
| `res/layout/activity_main.xml` | Main shell layout with `FragmentContainerView` and `BottomNavigationView`. |
| `res/layout/activity_settings.xml` | Settings screen layout with back button, dark mode switch, edit profile row, and logout button. |
| `res/layout/activity_story_view.xml` | Full-screen story viewer with image, progress bars, user info overlay, and tap zones. |
| `res/layout/activity_chat.xml` | Chat screen layout with toolbar, messages RecyclerView, and input bar. |
| `res/layout/fragment_home.xml` | Home feed fragment layout with SwipeRefreshLayout, stories/reels/posts RecyclerViews. |
| `res/layout/fragment_explore.xml` | Explore fragment layout with SearchView and 3-column RecyclerView grid. |
| `res/layout/fragment_add_post.xml` | Add post stub fragment layout. |
| `res/layout/fragment_reels.xml` | Full-screen reels fragment layout with ViewPager2. |
| `res/layout/fragment_profile.xml` | Profile fragment layout with profile header, stats row, post grid, and hamburger menu. |
| `res/layout/fragment_chat_list.xml` | Chat list fragment layout with RecyclerView. |
| `res/layout/fragment_notifications.xml` | Notifications fragment layout with RecyclerView. |
| `res/layout/fragment_post_detail.xml` | Post detail fragment layout with post, comments, and input bar. |
| `res/layout/item_reels.xml` | Reel item layout (profile pic, username, video, like count, caption). |
| `res/layout/item_post.xml` | Feed post item layout (header row, image, action bar, like count, caption). |
| `res/layout/item_story.xml` | Story item layout (circular profile pic with gradient ring + username). |
| `res/layout/item_reel_fullscreen.xml` | Full-screen reel item with video surface, overlay controls, and user info. |
| `res/layout/item_explore_post.xml` | Explore grid cell layout (single ImageView). |
| `res/layout/item_chat.xml` | Chat thread item layout (profile pic, username, last message, time). |
| `res/layout/item_message_sent.xml` | Sent message bubble (right-aligned, blue background). |
| `res/layout/item_message_received.xml` | Received message bubble (left-aligned, grey background). |
| `res/layout/item_notification.xml` | Notification item layout (profile pic, action text, thumbnail, time). |

### XML Resource Files

| File | Description |
|------|-------------|
| `res/menu/bottom_nav_menu.xml` | Bottom navigation menu with 5 tabs: Home, Search, Add, Reels, Profile. |
| `res/drawable/story_ring_gradient.xml` | Gradient ring drawable for story circles (Instagram gradient colors). |
| `res/drawable/bg_message_sent.xml` | Blue bubble background for sent messages. |
| `res/drawable/bg_message_received.xml` | Grey bubble background for received messages. |
| `res/drawable/story_progress_bg.xml` | Background drawable for story progress bar. |
| `res/drawable/story_reply_bg.xml` | Background for story reply input field. |
| `res/drawable/instabtn_bg.xml` | Instagram-styled button background. |
| `res/drawable/search_bg.xml` | Search bar background drawable. |
| `res/drawable/bottom_nav_color_selector.xml` | Color selector for bottom navigation icon states. |
| `res/color/nav_item_colors.xml` | Color state list for navigation items. |
| `res/values/colors.xml` | App color definitions. |
| `res/values/strings.xml` | String resources. |
| `res/values/styles.xml` | Custom styles. |
| `res/values/themes.xml` | Light theme (`Theme.Material3.DayNight.NoActionBar`). |
| `res/values-night/themes.xml` | Dark theme variant. |
| `res/raw/animation_instagram.json` | Lottie animation JSON for splash screen. |
| `res/drawable/*.xml, *.png` | Various icons: `add.xml`, `arrow_back.xml`, `camera.xml`, `close.xml`, `save.xml`, `share.xml`, plus PNG assets (`chat.png`, `comment.png`, `heart.png`, `home.png`, `instagram.png`, `menu.png`, `more.png`, `search.png`, `user.png`, `video.png`). |

### Build & Config Files

| File | Description |
|------|-------------|
| `app/build.gradle.kts` | App-level Gradle build script with all dependencies (Glide, Gson, Lottie, Volley, loopj, AsyncHttpClient, Netty, CircleImageView, SwipeRefreshLayout, ExoPlayer/Media3, ViewPager2). |
| `build.gradle.kts` (project root) | Project-level Gradle build script. |
| `settings.gradle.kts` | Gradle settings with project name and repository configuration. |
| `AndroidManifest.xml` | Declares all activities (Splash, Login, Register, ForgotPassword, Main, Settings, StoryView, Chat) with Splash as launcher. Internet and network state permissions. |
| `instagram_project_prompt.md` | Detailed project requirements document covering all 14 phases. |
| `task.md` | Comprehensive task checklist with ~150 actionable items across 14 development phases. |

---

## 2. All Files Modified

The following pre-existing files were modified during development sessions:

### `app/src/main/java/com/example/instagram/API/Environment_Variables.java`
- **Changed**: `RAPIDAPI_HOST` updated from a previous API host to `"instagram-scraper-stable-api.p.rapidapi.com"`.
- **Changed**: `ip_address` updated from `"10.0.2.2"` (emulator localhost) to `"192.168.31.252"` (physical device IP).
- **Added**: `FORGOT_PASSWORD_CONNECT_URL` constant for the ForgotPassword servlet endpoint.

### `app/src/main/java/com/example/instagram/MainActivity.java`
- **Refactored**: Completely rewritten from an activity-based home feed (with inline stories/reels fetching) to a fragment-based navigation shell.
- **Removed**: All inline feed/story/reels fetching logic (moved to `HomeFragment`).
- **Added**: `BottomNavigationView.OnItemSelectedListener` to switch between `HomeFragment`, `ExploreFragment`, `AddPostFragment`, `ReelsFragment`, and `ProfileFragment`.
- **Added**: `FragmentContainerView` for fragment hosting.
- **Added**: Double-back-to-exit with a 2-second Toast window.

### `app/src/main/java/com/example/instagram/SplashActivity.java`
- **Added**: `SessionManager` integration — checks `isLoggedIn()` after animation ends and navigates to `MainActivity` (if logged in) or `LoginActivity` (if not), instead of always going to Login.

### `app/src/main/java/com/example/instagram/LoginActivity.java`
- **Added**: `SessionManager` — checks `isLoggedIn()` in `onCreate` to auto-skip to `MainActivity`.
- **Added**: `ProgressBar` — shows loading indicator during login request, hides on response.
- **Added**: Calls `sessionManager.saveSession(username, userId)` on successful login.
- **Added**: Sets `FLAG_ACTIVITY_CLEAR_TOP | FLAG_ACTIVITY_NEW_TASK` intent flags when navigating after login.

### `app/src/main/AndroidManifest.xml`
- **Added**: Activity declarations for `StoryViewActivity`, `ChatActivity`, `SettingsActivity`, `RegisterActivity`, `ForgotPasswordActivity`.
- **Added**: `ACCESS_NETWORK_STATE` permission.
- **Modified**: Theme assignment for `StoryViewActivity` to `Theme.MaterialComponents.DayNight.NoActionBar`.

### `app/build.gradle.kts`
- **Added**: `de.hdodenhof:circleimageview:3.1.0` — for rounded profile pictures.
- **Added**: `androidx.swiperefreshlayout:swiperefreshlayout:1.1.0` — for pull-to-refresh.
- **Added**: `androidx.media3:media3-exoplayer:1.1.1` and `media3-ui:1.1.1` — for ExoPlayer reels playback.
- **Modified**: `isMinifyEnabled = true` enabled for release builds.
- **Added**: `packagingOptions` to exclude META-INF conflicts from Netty.

### `res/layout/activity_main.xml`
- **Refactored**: Content area changed from inline `RecyclerView`s + `NestedScrollView` to a `FragmentContainerView` (id `fragment_container`), keeping `BottomNavigationView`.

---

## 3. Summary of What Was Built

### ✅ Core Authentication Flow
- **Splash screen** with Lottie animation and session-aware navigation
- **Login screen** with backend POST integration, progress indicator, and session persistence
- **Register screen** (UI complete, backend not connected)
- **Forgot password screen** (UI complete, backend not connected)
- **Session management** via `SharedPreferences` — stays logged in, auto-skip login on app restart

### ✅ Fragment-Based Navigation
- **5-tab navigation** using `BottomNavigationView` + `FragmentContainerView`
- Fragments for: Home, Explore/Search, Add Post, Reels, Profile
- Double-back-to-exit handling in `MainActivity`

### ✅ Home Feed (HomeFragment)
- **Stories** horizontal RecyclerView with gradient-ring story circles
- **Reels** feed with video playback via `VideoView`
- **Posts** feed with post cards (header, image, action bar, likes, caption)
- **Pull-to-refresh** via `SwipeRefreshLayout`
- All data fetched from RapidAPI (`/v1/reels`, `/v1/feed`, `/v1/stories`)

### ✅ Explore / Search (ExploreFragment)
- Search bar UI
- 3-column grid of trending posts/thumbnails

### ✅ Full-Screen Reels (ReelsFragment)
- Vertical swipeable `ViewPager2` with ExoPlayer integration
- Full-screen video playback with overlay UI (username, caption, like/comment/share)

### ✅ User Profile (ProfileFragment)
- Profile header with CircleImageView, username, full name, bio
- Stats row (posts / followers / following counts)
- Post grid display
- Hamburger menu linking to Settings
- Data fetched from RapidAPI (`/v1/user/info`, `/v1/feed`)

### ✅ Settings & Account (SettingsActivity)
- **Logout** — clears session and redirects to Login with back-stack cleared
- **Dark mode toggle** — persists preference to SharedPreferences, applies via `AppCompatDelegate`
- Edit profile placeholder
- Linked from Profile fragment hamburger menu

### ✅ Story Viewer (StoryViewActivity)
- Full-screen story display with image loading
- Progress bars for auto-advance
- Tap-left / tap-right navigation
- Reply UI

### ✅ Chat / Messages
- **Chat list** fragment with conversation threads
- **Chat activity** with sent/received message bubbles
- Message adapter with multi-view-type support

### ✅ Notifications (NotificationsFragment)
- Notification list UI with adapter
- Data model for notification items

### ✅ Input Validation
- `ValidationUtils` with email, password, username validation
- `isNotEmpty()` helper for bulk field checks

---

## 4. What Was NOT Changed

The following files/features already existed and were **left untouched** (or only minimally touched):

- [x] `res/layout/activity_splash.xml` — Original splash layout unchanged
- [x] `res/layout/activity_login.xml` — Layout structure unchanged (progress bar was already present in XML)
- [x] `res/layout/activity_register.xml` — Layout unchanged
- [x] `res/layout/activity_forgot_password.xml` — Layout unchanged
- [x] `res/raw/animation_instagram.json` — Lottie animation asset unchanged
- [x] `res/drawable/ic_launcher_background.xml` / `ic_launcher_foreground.xml` — Default launcher icons
- [x] `res/xml/backup_rules.xml` / `data_extraction_rules.xml` — Default Android backup config
- [x] `build.gradle.kts` (project root) — Untouched
- [x] `settings.gradle.kts` — Untouched
- [x] `gradle.properties` — Untouched
- [x] `local.properties` — Untouched
- [x] `gradlew` / `gradlew.bat` — Gradle wrapper scripts unchanged
- [x] `proguard-rules.pro` — Default ProGuard rules (no custom keep rules added yet)
- [x] `.gitignore` — Unchanged
- [x] `RegisterActivity.java` — Backend registration POST not implemented (only Toast placeholder)
- [x] `ForgotPasswordActivity.java` — Backend reset POST not implemented (only Toast placeholder)

---

## 5. Known Issues & TODOs

### 🔴 Critical / High Priority

- [ ] **RegisterActivity backend** — POST to `/RegisterServlet` is not wired; currently only shows a Toast
- [ ] **ForgotPasswordActivity backend** — POST to `/ForgotPasswordServlet` is not implemented
- [ ] **API key is hardcoded** — RapidAPI key should be moved to `local.properties` and accessed via `BuildConfig`
- [ ] **No error states / empty states** — Missing UI for network errors, empty feeds, and no-results scenarios
- [ ] **No `NetworkUtils`** — No pre-flight network availability check before API calls

### 🟡 Medium Priority

- [ ] **Input validation not wired to Register/ForgotPassword** — `ValidationUtils` exists but is not yet used in RegisterActivity or ForgotPasswordActivity with `TextWatcher` real-time validation
- [ ] **Loading indicators** — Missing shimmer/skeleton loading effects for content (Phase 13.2)
- [ ] **Double-tap to like** — Not yet implemented on post images (Phase 2.6)
- [ ] **Post detail view** — `PostDetailFragment` exists but may not be fully functional with comments from `/v1/post/comments`
- [ ] **User search** — Search functionality in ExploreFragment may not be connected to `/v1/user/search` API
- [ ] **ProGuard rules** — No custom keep rules for POJOs, Retrofit, Gson, or Glide in `proguard-rules.pro`
- [ ] **Fragment caching** — Fragments are recreated on every tab switch; should use `SparseArray<Fragment>` cache

### 🟢 Low Priority / Future Enhancements

- [ ] **MVVM architecture** — No ViewModel/LiveData/Repository layer (Phase 14.2)
- [ ] **Retrofit migration** — Still using `org.asynchttpclient` + loopj; should consolidate to Retrofit + OkHttp (Phase 14.1)
- [ ] **DiffUtil** — RecyclerView adapters use `notifyDataSetChanged()` instead of `DiffUtil` (Phase 14.3)
- [ ] **Firebase messaging** — Real-time chat and push notifications not implemented (Phases 10.3, 11.2)
- [ ] **Image upload/post creation** — Camera/gallery picker, image compression, and upload to backend not built (Phase 8)
- [ ] **Shared element transitions** — No animated transitions between screens (Phase 13.3)
- [ ] **Responsive layouts** — No landscape-specific layouts (Phase 13.5)
- [ ] **Instagram color scheme** — `colors.xml` and `themes.xml` not fully customized with Instagram brand colors (Phase 13.1)
- [ ] **Remove unused dependencies** — Volley is included but unused; Netty/AsyncHttpClient should be consolidated

### 📝 Build Artifacts to Clean Up

- [ ] Multiple `build_err*.txt` and `compile_err.txt` files in project root should be deleted

---

## Quick Stats

| Metric | Count |
|--------|-------|
| Java source files | 37 |
| XML layout files | 25 |
| XML resource files (drawable, menu, color, values) | 52+ |
| Activities | 8 |
| Fragments | 8 |
| Adapters | 10 |
| POJOs / Models | 8 |
| Utility classes | 2 |
| Phases completed (of 14) | ~4 (Phase 0 + partial 1, 2, 3, 12) |
| Estimated remaining tasks | ~120 |
