# Instagram Clone Android App — Task List

> **Instructions**: Complete tasks in order. After finishing each task, mark it `[x]`. Sub-tasks are indented under their parent. File paths are relative to `c:\Users\hites\AndroidStudioProjects\Instagram\app\src\main\`.

---

## ✅ Phase 0: Already Completed

- [x] Create `SplashActivity.java` with Lottie animation and sequential text fade-in
- [x] Create `activity_splash.xml` layout
- [x] Create `LoginActivity.java` with username/password fields and loopj POST to `/LoginServlet`
- [x] Create `activity_login.xml` layout
- [x] Create `RegisterActivity.java` with basic input fields (backend not yet connected)
- [x] Create `activity_register.xml` layout
- [x] Create `ForgotPasswordActivity.java` with email field (not yet functional)
- [x] Create `activity_forgot_password.xml` layout
- [x] Create `MainActivity.java` with toolbar, stories RecyclerView, reels RecyclerView, and BottomNavigationView
- [x] Create `activity_main.xml` layout
- [x] Create `ReelsListAdapter.java` with Glide image loading and VideoView
- [x] Create `ReelsItemClicked.java` interface
- [x] Create `item_reels.xml` layout
- [x] Create `ReelResponse.java` POJO with full Gson annotations
- [x] Create `API/Environment_Variables.java` with IP, port, and URL constants
- [x] Create `res/menu/bottom_nav_menu.xml` with 5 tabs

---

## 🔧 Phase 1: Fix & Complete Existing Features

### 1.1 Input Validation Utilities
- [ ] Create `java/com/example/instagram/utils/ValidationUtils.java`
  - [ ] Add `isValidEmail(String email)` method using `android.util.Patterns.EMAIL_ADDRESS`
  - [ ] Add `isValidPassword(String password)` method (min 6 chars, at least 1 number)
  - [ ] Add `isValidUsername(String username)` method (min 3 chars, alphanumeric + underscore)
  - [ ] Add `isNotEmpty(String... fields)` helper method

### 1.2 Complete RegisterActivity Backend
- [ ] Open `RegisterActivity.java`
  - [ ] Import `ValidationUtils` and add real-time validation on each field using `TextWatcher`
  - [ ] Show inline error on `TextInputLayout` for invalid username, email, password
  - [ ] Add `ProgressBar` to `activity_register.xml` (visibility GONE by default)
  - [ ] Replace Toast-only logic with actual POST request to `Environment_Variables.USER_REGISTER_CONNECT_URL`
  - [ ] Send params: `username`, `email`, `password` via loopj `AsyncHttpClient`
  - [ ] On success: show Toast "Account created!" and navigate to `LoginActivity`
  - [ ] On failure: hide progress bar and show server error message
  - [ ] Disable register button and show progress bar while request is in flight

### 1.3 Complete ForgotPasswordActivity
- [ ] Open `ForgotPasswordActivity.java`
  - [ ] Add email format validation using `ValidationUtils.isValidEmail()`
  - [ ] Add `ProgressBar` to `activity_forgot_password.xml`
  - [ ] Implement POST to `http://10.0.2.2:8080/Instagram/ForgotPasswordServlet` with `email` param
  - [ ] On success: show "Check your email for a reset link" and disable the button
  - [ ] On failure: show error message from server response

### 1.4 Session Management with SharedPreferences
- [ ] Create `java/com/example/instagram/utils/SessionManager.java`
  - [ ] Constructor takes `Context`, initializes `SharedPreferences` with key `"InstagramSession"`
  - [ ] Add `saveSession(String username, String userId)` — stores `isLoggedIn=true`, `username`, `userId`
  - [ ] Add `isLoggedIn()` — returns boolean
  - [ ] Add `getUsername()` and `getUserId()` getters
  - [ ] Add `clearSession()` — clears all preferences (for logout)
- [ ] Open `LoginActivity.java`
  - [ ] In `onCreate`, check `SessionManager.isLoggedIn()` and skip to `MainActivity` if true
  - [ ] After successful login, call `SessionManager.saveSession(username, userId)`
- [ ] Open `SplashActivity.java`
  - [ ] Replace hardcoded navigation to `LoginActivity` with a check: if `SessionManager.isLoggedIn()` go to `MainActivity`, else `LoginActivity`

### 1.5 Loading Indicators
- [ ] Add `ProgressBar` (circular, centered) to `activity_login.xml`
- [ ] In `LoginActivity.java`, show progress bar on button click, hide on response
- [ ] Create reusable style `@style/LoadingSpinner` in `res/values/styles.xml`

### 1.6 Back Press Handling
- [ ] In `RegisterActivity.java`, override `onBackPressed()` to navigate to `LoginActivity` (clear back stack)
- [ ] In `ForgotPasswordActivity.java`, override `onBackPressed()` to navigate to `LoginActivity`
- [ ] In `MainActivity.java`, override `onBackPressed()` to show "Press back again to exit" Toast with a 2-second double-tap window

---

## 🏠 Phase 2: Home Feed Enhancement

### 2.1 Post POJO
- [ ] Create `java/com/example/instagram/POJO/PostResponse.java`
  - [ ] Map RapidAPI `/v1/feed` JSON: `data.items[].id`, `user.username`, `user.profile_pic_url`, `image_versions.candidates[0].url`, `like_count`, `caption.text`, `comment_count`, `taken_at`
  - [ ] Use Gson `@SerializedName` for all fields
  - [ ] Add nested classes: `FeedData`, `FeedItem`, `FeedUser`, `FeedCaption`, `FeedImageVersions`, `FeedCandidate`

### 2.2 Post Adapter
- [ ] Create `res/layout/item_post.xml`
  - [ ] Header row: `CircleImageView` (profile pic) + username `TextView` + options `ImageButton` (`⋮`)
  - [ ] Post image: full-width `ImageView` (aspect ratio 1:1)
  - [ ] Action row: like `ImageButton`, comment `ImageButton`, share `ImageButton`, save `ImageButton` (right-aligned)
  - [ ] Like count `TextView`, caption `TextView` (bold username + caption text), comment count `TextView`, timestamp `TextView`
- [ ] Add `de.hdodenhof:circleimageview:3.1.0` dependency to `build.gradle.kts`
- [ ] Create `java/com/example/instagram/Adapter/PostListAdapter.java`
  - [ ] Extend `RecyclerView.Adapter<PostListAdapter.PostViewHolder>`
  - [ ] Load profile pic with Glide into `CircleImageView`
  - [ ] Load post image with Glide
  - [ ] Display like count, caption, comment count
  - [ ] Handle like button toggle (filled/outlined heart icon) with local state
  - [ ] Create `PostItemClicked` interface in `java/com/example/instagram/Adapter/PostItemClicked.java`

### 2.3 Stories POJO & Adapter
- [ ] Create `java/com/example/instagram/POJO/StoryResponse.java`
  - [ ] Map RapidAPI `/v1/stories` JSON: `data.items[].user.username`, `user.profile_pic_url`, `user.pk`
- [ ] Create `res/layout/item_story.xml`
  - [ ] Vertical `LinearLayout`: gradient ring `CircleImageView` (use 3dp padding + gradient drawable) + username `TextView` (10sp, centered, max 1 line ellipsis)
- [ ] Create `res/drawable/story_ring_gradient.xml` — gradient ring using `shape` with `stroke` in Instagram gradient colors (`#405DE6` → `#833AB4` → `#C13584` → `#E1306C` → `#FD1D1D` → `#F56040` → `#F77737`)
- [ ] Create `java/com/example/instagram/Adapter/StoryAdapter.java`
  - [ ] Extend `RecyclerView.Adapter`, load profile pic with Glide, display username
  - [ ] Include "Your Story" as first item with a `+` icon overlay

### 2.4 Fetch Feed & Stories in MainActivity
- [ ] Open `MainActivity.java`
  - [ ] Add method `fetchFeedPosts()` — GET `https://instagram-scraper-stable-api.p.rapidapi.com/v1/feed?username_or_id=25025320`
  - [ ] Parse response into `List<PostResponse.FeedItem>` using Gson
  - [ ] Pass to `PostListAdapter` and set on the feed `RecyclerView`
  - [ ] Add method `fetchStories()` — GET `/v1/stories?username_or_id=25025320`
  - [ ] Parse and pass to `StoryAdapter`, set on stories `RecyclerView`
  - [ ] Call both fetch methods in `onCreate`

### 2.5 Pull-to-Refresh
- [ ] Add `androidx.swiperefreshlayout:swiperefreshlayout:1.1.0` to `build.gradle.kts`
- [ ] Wrap the `NestedScrollView` in `activity_main.xml` with `SwipeRefreshLayout`
- [ ] In `MainActivity.java`, implement `OnRefreshListener` to re-fetch posts & stories, then call `setRefreshing(false)` on completion

### 2.6 Double-Tap to Like
- [ ] Create `java/com/example/instagram/utils/DoubleTapListener.java` — abstract class extending `GestureDetector.SimpleOnGestureListener`, override `onDoubleTap()`
- [ ] In `PostListAdapter`, attach a `GestureDetectorCompat` to the post image
- [ ] On double-tap, show animated heart overlay: add a `ImageView` (heart icon, size 80dp) centered on the post image, animate with scale (0→1.3→1) + fade out using `ViewPropertyAnimator`
- [ ] Toggle like state and update like count

---

## 🧭 Phase 3: Fragment-Based Navigation

### 3.1 Create Fragments
- [ ] Create `java/com/example/instagram/fragments/HomeFragment.java`
  - [ ] Move all home feed logic from `MainActivity.java` into `HomeFragment`
  - [ ] Inflate `fragment_home.xml`
- [ ] Create `res/layout/fragment_home.xml` — copy `activity_main.xml` content (toolbar excluded, just SwipeRefreshLayout + RecyclerViews)
- [ ] Create `java/com/example/instagram/fragments/SearchFragment.java` (stub — implement in Phase 4)
- [ ] Create `res/layout/fragment_search.xml` (stub with `SearchView` + `RecyclerView`)
- [ ] Create `java/com/example/instagram/fragments/AddPostFragment.java` (stub — implement in Phase 8)
- [ ] Create `res/layout/fragment_add_post.xml` (stub)
- [ ] Create `java/com/example/instagram/fragments/ReelsFragment.java` (stub — implement in Phase 5)
- [ ] Create `res/layout/fragment_reels.xml` (stub with `ViewPager2`)
- [ ] Create `java/com/example/instagram/fragments/ProfileFragment.java` (stub — implement in Phase 6)
- [ ] Create `res/layout/fragment_profile.xml` (stub)

### 3.2 Refactor MainActivity for Fragment Navigation
- [ ] Refactor `activity_main.xml`: replace content area with `FragmentContainerView` (id `fragment_container`); keep toolbar and `BottomNavigationView`
- [ ] In `MainActivity.java`:
  - [ ] Remove all feed/story fetching logic (now in `HomeFragment`)
  - [ ] Load `HomeFragment` as default on `onCreate`
  - [ ] Implement `BottomNavigationView.OnItemSelectedListener` to swap fragments
  - [ ] Use `getSupportFragmentManager().beginTransaction().replace()` for tab switching
  - [ ] Maintain fragment instances in a `SparseArray<Fragment>` to avoid recreating on re-select
  - [ ] Handle back stack: pressing Back on a non-home tab goes to Home

---

## 🔍 Phase 4: Search / Explore Screen

### 4.1 Search User POJO
- [ ] Create `java/com/example/instagram/POJO/UserSearchResponse.java`
  - [ ] Map `/v1/user/search` response: `data.users[].username`, `full_name`, `profile_pic_url`, `pk`, `is_verified`, `follower_count`

### 4.2 Explore Grid Post POJO
- [ ] Reuse `PostResponse.FeedItem` or create `ExploreItem.java` mapping `/v1/explore` response fields

### 4.3 Search/Explore Layout
- [ ] Design `fragment_search.xml`
  - [ ] `SearchView` (Material) at top
  - [ ] `RecyclerView` (id `rv_search_results`) — hidden by default, shows user search results
  - [ ] `RecyclerView` (id `rv_explore_grid`) — staggered 3-column grid, shows explore posts
- [ ] Create `res/layout/item_user_search.xml` — `CircleImageView` + username + full name + verified badge + follow `Button`
- [ ] Create `res/layout/item_explore_grid.xml` — single `ImageView` filling the cell

### 4.4 Search & Explore Adapters
- [ ] Create `java/com/example/instagram/Adapter/UserSearchAdapter.java`
- [ ] Create `java/com/example/instagram/Adapter/ExploreGridAdapter.java`
  - [ ] Use `GridLayoutManager(context, 3)` in `SearchFragment`

### 4.5 Implement SearchFragment Logic
- [ ] Open `SearchFragment.java`
  - [ ] On `onViewCreated`, fetch explore posts from `/v1/explore` and display in grid
  - [ ] Add `SearchView.OnQueryTextListener`:
    - [ ] `onQueryTextChange`: debounce 500ms using `Handler.postDelayed`, then call search API
    - [ ] `onQueryTextSubmit`: call `/v1/user/search?query=<text>` and show results
    - [ ] On empty query: hide results list, show explore grid
  - [ ] On user result click: navigate to `ProfileActivity` with `userId` extra

---

## 🎬 Phase 5: Full-Screen Reels Viewer

### 5.1 Reels ViewPager Setup
- [ ] Add `androidx.viewpager2:viewpager2:1.0.0` to `build.gradle.kts`
- [ ] Design `fragment_reels.xml` — full-screen `ViewPager2` with `orientation="vertical"`
- [ ] Create `res/layout/item_reel_fullscreen.xml`
  - [ ] `TextureView` or `SurfaceView` (full screen, behind all) for video
  - [ ] Overlay `ConstraintLayout`:
    - [ ] Bottom-left: profile pic (`CircleImageView`, 40dp) + username `TextView` + follow `Button`
    - [ ] Below username: caption `TextView` (collapsible, max 2 lines + "more")
    - [ ] Bottom-right: like `ImageButton` + like count, comment `ImageButton` + count, share `ImageButton`, save `ImageButton`
    - [ ] Bottom: music note icon + scrolling song name `TextView` (marquee)

### 5.2 Reels Adapter with ExoPlayer
- [ ] Add `androidx.media3:media3-exoplayer:1.2.1` and `androidx.media3:media3-ui:1.2.1` to `build.gradle.kts`
- [ ] Create `java/com/example/instagram/Adapter/ReelsFullscreenAdapter.java`
  - [ ] Extend `RecyclerView.Adapter` for `ViewPager2`
  - [ ] Each ViewHolder holds an `ExoPlayer` instance (lazy init)
  - [ ] In `onViewAttachedToWindow`: create player, set media URL, set `playWhenReady = true`, mute by default
  - [ ] In `onViewDetachedFromWindow`: stop and release player
  - [ ] Override `onViewRecycled`: release player
  - [ ] Handle mute/unmute on single tap

### 5.3 Implement ReelsFragment Logic
- [ ] Open `ReelsFragment.java`
  - [ ] Fetch reels from `/v1/reels?username_or_id=25025320` using Retrofit (migrate from AsyncHttpClient — see Phase 14)
  - [ ] Pass list to `ReelsFullscreenAdapter` and set on `ViewPager2`
  - [ ] Register `ViewPager2.OnPageChangeCallback` to pause previous reel and play current
  - [ ] Implement infinite scroll: when within 2 items of end, fetch next page (if API supports pagination)

---

## 👤 Phase 6: User Profile Screen

### 6.1 Profile POJO
- [ ] Create `java/com/example/instagram/POJO/UserProfile.java`
  - [ ] Map `/v1/user/info` response: `data.username`, `full_name`, `biography`, `profile_pic_url`, `media_count`, `follower_count`, `following_count`, `is_verified`, `pk`

### 6.2 Profile Activity Layout
- [ ] Create `java/com/example/instagram/ProfileActivity.java`
- [ ] Create `res/layout/activity_profile.xml`
  - [ ] `CollapsingToolbarLayout` with `AppBarLayout`
  - [ ] Profile header: `CircleImageView` (80dp) + username + full name + bio + stats row (Posts / Followers / Following)
  - [ ] Action buttons row: "Edit Profile" (if own profile) or "Follow" / "Message"
  - [ ] `TabLayout` with 3 tabs: Posts (grid icon), Reels (play icon), Tagged (tag icon)
  - [ ] `ViewPager2` below tabs for each grid

### 6.3 Profile Grid Adapter
- [ ] Create `java/com/example/instagram/Adapter/ProfileGridAdapter.java` — same as `ExploreGridAdapter` (reuse or extend)

### 6.4 Implement ProfileActivity Logic
- [ ] In `ProfileActivity.java`:
  - [ ] Get `userId` from `Intent` extras (or use session userId for own profile)
  - [ ] Fetch user info from `/v1/user/info?username_or_id=<userId>`
  - [ ] Bind all profile header data (Glide for profile pic, formatted numbers for counts)
  - [ ] Set up `TabLayout` + `ViewPager2` with a `FragmentStateAdapter` containing three grid fragments
  - [ ] Fetch user posts from `/v1/feed?username_or_id=<userId>` for Posts tab
  - [ ] Fetch user reels from `/v1/reels?username_or_id=<userId>` for Reels tab
- [ ] Register `ProfileActivity` in `AndroidManifest.xml`

---

## 📸 Phase 7: Post Detail & Interactions

### 7.1 Comment POJO
- [ ] Create `java/com/example/instagram/POJO/CommentResponse.java`
  - [ ] Map `/v1/post/comments` response: `data.comments[].user.username`, `user.profile_pic_url`, `text`, `created_at`, `like_count`

### 7.2 Post Detail Activity
- [ ] Create `java/com/example/instagram/PostDetailActivity.java`
- [ ] Create `res/layout/activity_post_detail.xml`
  - [ ] Scrollable layout: post header + post image + action bar (like/comment/share/save) + like count + caption + comments list
  - [ ] Pinned comment input (`EditText` + send `ImageButton`) at the bottom
- [ ] Create `res/layout/item_comment.xml` — `CircleImageView` + username (bold) + comment text + time + like button

### 7.3 Comment Adapter
- [ ] Create `java/com/example/instagram/Adapter/CommentAdapter.java`

### 7.4 Implement PostDetailActivity Logic
- [ ] Get `postId` from `Intent` extras
- [ ] Fetch post info from `/v1/post/info?post_id=<postId>`
- [ ] Fetch comments from `/v1/post/comments?post_id=<postId>`
- [ ] Bind post data and comments list
- [ ] Like button: toggle icon + increment/decrement count (local only; backend optional)
- [ ] Share button: open Android share sheet via `Intent.ACTION_SEND` with post URL
- [ ] Save button: toggle bookmark icon + save `postId` to `SharedPreferences` (local bookmarks)
- [ ] Comment input: on send, prepend new comment to adapter list (local optimistic update)
- [ ] Register `PostDetailActivity` in `AndroidManifest.xml`
- [ ] In `PostListAdapter`, set click listener on post image to open `PostDetailActivity` with `postId`

---

## 📷 Phase 8: Create Post / Upload

### 8.1 Image Picker & Camera
- [ ] Add `id.zelory:compressor:3.0.1` to `build.gradle.kts` for image compression
- [ ] Create `java/com/example/instagram/AddPostActivity.java`
- [ ] Create `res/layout/activity_add_post.xml`
  - [ ] Preview `ImageView` (top half, tappable to re-select)
  - [ ] Grid of recent gallery images (`RecyclerView`)
  - [ ] Bottom bar: "Camera" and "Gallery" buttons
- [ ] In `AddPostActivity.java`:
  - [ ] Request `READ_MEDIA_IMAGES` / `READ_EXTERNAL_STORAGE` permission at runtime
  - [ ] Use `ActivityResultContracts.PickVisualMedia` for gallery picker
  - [ ] Use `ActivityResultContracts.TakePicture` for camera with `FileProvider`
  - [ ] Add `FileProvider` to `AndroidManifest.xml` and create `res/xml/file_paths.xml`
  - [ ] Show selected image in preview `ImageView` using Glide

### 8.2 Image Filter & Caption Screen
- [ ] Create `java/com/example/instagram/CaptionActivity.java`
- [ ] Create `res/layout/activity_caption.xml`
  - [ ] Small thumbnail of selected image (left) + caption `EditText` (right)
  - [ ] Hashtag suggestions row (horizontal `RecyclerView`)
  - [ ] "Share" button (top-right in toolbar)
- [ ] Pass image URI from `AddPostActivity` to `CaptionActivity` via `Intent`
- [ ] On "Share" button click:
  - [ ] Compress image with Compressor
  - [ ] POST multipart request to `http://10.0.2.2:8080/Instagram/UploadPostServlet` with image bytes + caption + username
  - [ ] On success: navigate to `MainActivity` and show Toast "Posted!"
- [ ] Register both activities in `AndroidManifest.xml`

---

## 📖 Phase 9: Stories Feature

### 9.1 Story Viewer Activity
- [ ] Create `java/com/example/instagram/StoryViewerActivity.java`
- [ ] Create `res/layout/activity_story_viewer.xml`
  - [ ] Full-screen `ImageView` (background, loaded with Glide)
  - [ ] Top progress bars: `LinearLayout` of thin `ProgressBar` strips (one per story)
  - [ ] Top overlay: `CircleImageView` (profile pic) + username `TextView` + time ago `TextView` + close `ImageButton`
  - [ ] Invisible left/right tap zones (`View`) for prev/next navigation

### 9.2 Implement StoryViewerActivity Logic
- [ ] Get `userId` from `Intent` extras
- [ ] Fetch stories from `/v1/stories?username_or_id=<userId>`
- [ ] Display first story image; start `CountDownTimer` (5 seconds) to auto-advance
- [ ] Animate the current progress bar strip with `ObjectAnimator` (width 0 → full in 5s)
- [ ] On right tap or timer end: advance to next story; on left tap: go to previous
- [ ] On last story complete: `finish()` activity
- [ ] Register `StoryViewerActivity` in `AndroidManifest.xml`
- [ ] In `StoryAdapter`, on item click: open `StoryViewerActivity` with `userId` extra

---

## 💬 Phase 10: Direct Messages

### 10.1 Chat List Screen
- [ ] Create `java/com/example/instagram/MessagesActivity.java`
- [ ] Create `res/layout/activity_messages.xml` — toolbar ("Messages") + `RecyclerView`
- [ ] Create `res/layout/item_chat_thread.xml` — `CircleImageView` + username + last message preview + timestamp + unread badge
- [ ] Create `java/com/example/instagram/POJO/ChatThread.java` (local model: `userId`, `username`, `profilePicUrl`, `lastMessage`, `timestamp`, `unreadCount`)
- [ ] Create `java/com/example/instagram/Adapter/ChatThreadAdapter.java`
- [ ] In `MessagesActivity.java`, populate with dummy/mock data initially
- [ ] Wire up messages icon in `MainActivity` toolbar to open `MessagesActivity`
- [ ] Register `MessagesActivity` in `AndroidManifest.xml`

### 10.2 Chat Screen
- [ ] Create `java/com/example/instagram/ChatActivity.java`
- [ ] Create `res/layout/activity_chat.xml` — toolbar (username + profile pic) + `RecyclerView` (messages) + bottom bar (`EditText` + send `ImageButton`)
- [ ] Create `res/layout/item_message_sent.xml` — right-aligned bubble (`#3797F0` blue bg, white text)
- [ ] Create `res/layout/item_message_received.xml` — left-aligned bubble (grey bg, black text)
- [ ] Create `java/com/example/instagram/POJO/ChatMessage.java` (`senderId`, `text`, `timestamp`, `isSent`)
- [ ] Create `java/com/example/instagram/Adapter/ChatAdapter.java` (multi-view-type: sent vs received)
- [ ] In `ChatActivity.java`:
  - [ ] Get `userId` and `username` from `Intent`
  - [ ] Load message history from `SharedPreferences` (JSON array keyed by `userId`)
  - [ ] On send: append message to list, save to SharedPreferences, scroll to bottom
- [ ] Register `ChatActivity` in `AndroidManifest.xml`
- [ ] In `ChatThreadAdapter`, on item click: open `ChatActivity` with `userId` + `username`

### 10.3 Firebase Real-Time Messaging (Optional Enhancement)
- [ ] Add `com.google.firebase:firebase-database-ktx` and `firebase-auth-ktx` to `build.gradle.kts`
- [ ] Create Firebase project at `console.firebase.google.com`, download `google-services.json` to `app/`
- [ ] Apply `com.google.gms.google-services` plugin in `build.gradle.kts`
- [ ] In `ChatActivity.java`, replace SharedPreferences with Firebase Realtime Database listener
- [ ] Structure: `messages/{threadId}/{messageId}` → `{senderId, text, timestamp}`
- [ ] Add `ValueEventListener` in `onStart`, remove in `onStop`

---

## 🔔 Phase 11: Notifications

### 11.1 Notifications Screen
- [ ] Create `java/com/example/instagram/NotificationsActivity.java`
- [ ] Create `res/layout/activity_notifications.xml` — toolbar + `RecyclerView`
- [ ] Create `res/layout/item_notification.xml` — profile pic + action text (e.g., "john_doe liked your post") + post thumbnail + time
- [ ] Create `java/com/example/instagram/POJO/Notification.java` (local model)
- [ ] Create `java/com/example/instagram/Adapter/NotificationsAdapter.java`
- [ ] Populate with mock data initially; wire heart icon in `MainActivity` toolbar to open `NotificationsActivity`
- [ ] Register `NotificationsActivity` in `AndroidManifest.xml`

### 11.2 Firebase Cloud Messaging (Push Notifications)
- [ ] Add `com.google.firebase:firebase-messaging-ktx` to `build.gradle.kts`
- [ ] Create `java/com/example/instagram/services/FCMService.java` extending `FirebaseMessagingService`
  - [ ] Override `onMessageReceived(RemoteMessage)` to build and show a `NotificationCompat.Builder` notification
  - [ ] Override `onNewToken(String token)` to send token to backend server
- [ ] Register `FCMService` in `AndroidManifest.xml` with intent filter `com.google.firebase.MESSAGING_EVENT`
- [ ] Request `POST_NOTIFICATIONS` permission on Android 13+ in `MainActivity`

---

## ⚙️ Phase 12: Settings & Account

### 12.1 Settings Screen
- [ ] Create `java/com/example/instagram/SettingsActivity.java`
- [ ] Create `res/layout/activity_settings.xml` — grouped list of settings rows
- [ ] Settings sections: Account (Edit Profile, Change Password), Privacy, Notifications, Theme, Help, About, Log Out
- [ ] Create `res/layout/item_settings_row.xml` — icon + label + optional arrow/toggle

### 12.2 Logout
- [ ] In `SettingsActivity.java`, on "Log Out" click:
  - [ ] Show `AlertDialog` "Are you sure?"
  - [ ] On confirm: call `SessionManager.clearSession()` + navigate to `LoginActivity` + `finishAffinity()`
- [ ] Register `SettingsActivity` in `AndroidManifest.xml`
- [ ] Wire gear/settings icon in `ProfileFragment` to open `SettingsActivity`

### 12.3 Dark Mode Toggle
- [ ] In `res/values/themes.xml`, create `Theme.Instagram.Light` and `Theme.Instagram.Dark` (extend `Theme.MaterialComponents`)
- [ ] In `SettingsActivity`, add a `SwitchMaterial` for dark mode
- [ ] On toggle: call `AppCompatDelegate.setDefaultNightMode()` and save preference to `SharedPreferences`
- [ ] In `MainActivity.onCreate`, read preference and apply `setDefaultNightMode` before `setContentView`

---

## 🎨 Phase 13: UI/UX Polish

### 13.1 Consistent Color Scheme & Theme
- [ ] Update `res/values/colors.xml`:
  - [ ] `colorPrimary` = `#405DE6` (Instagram blue)
  - [ ] `colorInstagramGradientStart` = `#FD1D1D`
  - [ ] `colorInstagramGradientEnd` = `#833AB4`
  - [ ] `colorBackground` = `#FFFFFF`
  - [ ] `colorTextPrimary` = `#262626`
  - [ ] `colorTextSecondary` = `#8E8E8E`
- [ ] Update `res/values/themes.xml` to use these colors across the app

### 13.2 Shimmer Loading Effect
- [ ] Add `com.facebook.shimmer:shimmer:0.5.0` to `build.gradle.kts`
- [ ] Create `res/layout/shimmer_item_post.xml` — placeholder shapes matching `item_post.xml` structure
- [ ] Create `res/layout/shimmer_item_reel.xml`
- [ ] In `HomeFragment`, show `ShimmerFrameLayout` while fetch is in progress, hide and show real list on completion

### 13.3 Smooth Transitions & Animations
- [ ] Add shared element transition when opening `PostDetailActivity`: post image transitions to detail image (`transitionName` attribute)
- [ ] In `HomeFragment`, set `transitionName` on each post image view dynamically (e.g., `"post_image_" + postId`)
- [ ] In `PostDetailActivity`, call `postponeEnterTransition()` until Glide finishes loading, then `startPostponedEnterTransition()`
- [ ] Add slide-in transition to `StoryViewerActivity` via `overridePendingTransition(R.anim.slide_up, 0)`
- [ ] Create `res/anim/slide_up.xml` and `res/anim/slide_down.xml`

### 13.4 Empty States & Error Handling
- [ ] Create `res/layout/layout_empty_state.xml` — centered illustration + message `TextView` + retry `Button`
- [ ] Create `res/layout/layout_error_state.xml` — error icon + message + retry button
- [ ] In `HomeFragment`, show empty state if feed returns 0 items
- [ ] In `SearchFragment`, show "No results found" when search returns empty
- [ ] Create `java/com/example/instagram/utils/NetworkUtils.java` with `isNetworkAvailable(Context)` method
- [ ] Before every API call, check network; if unavailable, show a `Snackbar` "No internet connection"

### 13.5 Responsive Layouts
- [ ] Create `res/layout-land/` versions of `activity_login.xml` and `activity_register.xml` with side-by-side layout for landscape
- [ ] Test on small (4"), medium (5.5"), large (6.7"), and tablet (10") screen sizes in the emulator
- [ ] Fix any overflow or clipping issues in layouts

---

## 🏗️ Phase 14: Architecture & Code Quality

### 14.1 Migrate HTTP Client to Retrofit + OkHttp
- [ ] Add `com.squareup.retrofit2:retrofit:2.9.0`, `converter-gson:2.9.0`, `com.squareup.okhttp3:logging-interceptor:4.12.0` to `build.gradle.kts`
- [ ] Create `java/com/example/instagram/API/ApiClient.java`
  - [ ] Build `OkHttpClient` with `Interceptor` that adds `x-rapidapi-key` and `x-rapidapi-host` headers to every request
  - [ ] Build `Retrofit` instance with base URL `https://instagram-scraper-stable-api.p.rapidapi.com/`
  - [ ] Expose static `getInstance()` singleton
- [ ] Create `java/com/example/instagram/API/InstagramApiService.java` interface
  - [ ] `@GET("v1/reels") Call<ReelResponse> getReels(@Query("username_or_id") String id)`
  - [ ] `@GET("v1/feed") Call<PostResponse> getFeed(@Query("username_or_id") String id)`
  - [ ] `@GET("v1/stories") Call<StoryResponse> getStories(@Query("username_or_id") String id)`
  - [ ] `@GET("v1/user/info") Call<UserProfile> getUserInfo(@Query("username_or_id") String id)`
  - [ ] `@GET("v1/user/search") Call<UserSearchResponse> searchUsers(@Query("query") String query)`
  - [ ] `@GET("v1/post/comments") Call<CommentResponse> getComments(@Query("post_id") String postId)`
  - [ ] `@GET("v1/explore") Call<PostResponse> getExplore()`
- [ ] Replace all `org.asynchttpclient` API calls in all Activities/Fragments with `ApiClient.getInstance().getReels(...)` etc.
- [ ] Remove unused `org.asynchttpclient` and `Netty` dependencies from `build.gradle.kts`

### 14.2 Migrate to MVVM Architecture
- [ ] Add `androidx.lifecycle:lifecycle-viewmodel:2.7.0` and `lifecycle-livedata:2.7.0` to `build.gradle.kts`
- [ ] Create `java/com/example/instagram/repository/InstagramRepository.java`
  - [ ] Wrap all `ApiClient` calls; expose `LiveData<Result<T>>` for each endpoint
  - [ ] Create sealed `Result<T>` class with `Success`, `Error`, `Loading` states in `java/com/example/instagram/utils/Result.java`
- [ ] Create `java/com/example/instagram/viewmodel/HomeViewModel.java`
  - [ ] `MutableLiveData<Result<List<FeedItem>>> feedLiveData`
  - [ ] `MutableLiveData<Result<List<StoryItem>>> storiesLiveData`
  - [ ] `fetchFeed()` and `fetchStories()` methods calling repository
- [ ] Create `java/com/example/instagram/viewmodel/ReelsViewModel.java`
- [ ] Create `java/com/example/instagram/viewmodel/ProfileViewModel.java`
- [ ] Create `java/com/example/instagram/viewmodel/SearchViewModel.java`
- [ ] Refactor `HomeFragment` to use `HomeViewModel` via `ViewModelProvider`; observe `feedLiveData` and update adapter in observer

### 14.3 DiffUtil for RecyclerView
- [ ] Create `java/com/example/instagram/utils/PostDiffCallback.java` extending `DiffUtil.ItemCallback<FeedItem>`
  - [ ] `areItemsTheSame`: compare `id`
  - [ ] `areContentsTheSame`: compare full object equality
- [ ] Update `PostListAdapter` to extend `ListAdapter<FeedItem, PostViewHolder>` using `PostDiffCallback`
- [ ] Replace `notifyDataSetChanged()` calls with `submitList(newList)`
- [ ] Repeat for `ReelsFullscreenAdapter` and `ExploreGridAdapter`

### 14.4 ProGuard Rules
- [ ] Open `app/proguard-rules.pro`
  - [ ] Add keep rules for all POJO classes: `-keep class com.example.instagram.POJO.** { *; }`
  - [ ] Add keep rules for Retrofit: `-keep interface com.example.instagram.API.**`
  - [ ] Add Gson keep rules: `-keepattributes Signature` and `-keepattributes *Annotation*`
  - [ ] Add Glide rules: `-keep public class * implements com.bumptech.glide.module.GlideModule`
- [ ] In `build.gradle.kts`, enable minify for release: `isMinifyEnabled = true`

### 14.5 API Key Security
- [ ] Create `local.properties` entry: `rapidapi.key=YOUR_KEY_HERE`
- [ ] In `build.gradle.kts`, read key from `local.properties` and inject via `BuildConfig.RAPIDAPI_KEY`
- [ ] Add `local.properties` to `.gitignore` (verify it's excluded)
- [ ] Replace hardcoded API key string in `Environment_Variables.java` / `ApiClient.java` with `BuildConfig.RAPIDAPI_KEY`

### 14.6 Final Cleanup
- [ ] Remove `Volley` dependency from `build.gradle.kts` (replaced by Retrofit)
- [ ] Remove `loopj AsyncHttpClient` dependency if all usages migrated to Retrofit
- [ ] Remove `org.asynchttpclient` and `Netty` dependencies
- [ ] Run `Build > Analyze APK` and check APK size — target under 15 MB
- [ ] Run `Lint` checks (`Analyze > Inspect Code`) and fix all warnings
- [ ] Test full app flow end-to-end on emulator (API 24) and physical device
- [ ] Test on API 35 emulator for latest compatibility
- [ ] Create a release build: `Build > Generate Signed Bundle / APK` and verify it runs without crashes

---

## 📋 Quick Reference: API Endpoints

| Feature | Method | Endpoint |
|---|---|---|
| Reels | GET | `/v1/reels?username_or_id=<id>` |
| Feed Posts | GET | `/v1/feed?username_or_id=<id>` |
| Stories | GET | `/v1/stories?username_or_id=<id>` |
| User Info | GET | `/v1/user/info?username_or_id=<id>` |
| Search Users | GET | `/v1/user/search?query=<text>` |
| Explore | GET | `/v1/explore` |
| Post Info | GET | `/v1/post/info?post_id=<id>` |
| Comments | GET | `/v1/post/comments?post_id=<id>` |
| Login | POST | `http://10.0.2.2:8080/Instagram/LoginServlet` |
| Register | POST | `http://10.0.2.2:8080/Instagram/RegisterServlet` |
| Forgot PW | POST | `http://10.0.2.2:8080/Instagram/ForgotPasswordServlet` |
| Upload Post | POST | `http://10.0.2.2:8080/Instagram/UploadPostServlet` |

---

*Total uncompleted tasks: ~150 | Estimated completion: 14 focused development phases*
