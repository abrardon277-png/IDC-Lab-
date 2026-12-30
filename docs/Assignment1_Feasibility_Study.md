# Assignment 1 – Feasibility Study
## Project: IDC Lab Manager (Android Application)

**Platform:** Android | **Language:** Java | **UI:** XML

### 1. Overview
IDC Lab Manager is a mobile application concept for organizing laboratory resources and student lab activities. It provides student access to equipment information, lab bookings, attendance and profile details. Local data is available offline; online services can later synchronize selected information.

### 2. Functional requirements

| Feature | Requirement |
|---|---|
| Authentication | Login, registration, forgot and reset password |
| Dashboard | Show lab modules as cards/grid |
| Profile | Display user details and logout |
| Equipment | Display equipment records and availability |
| Booking | Display lab booking records |
| Attendance | Display attendance records |
| Adapters | Display data using ListView and ArrayAdapter |
| Menus | Options, context and popup menus |
| Navigation | Drawer-style panel and section navigation |
| Offline storage | SharedPreferences and SQLite |
| WebView | Open a website inside the application |
| Web services | Future REST API integration and Postman testing |

### 3. Resources and technology stack

| Resource | Purpose |
|---|---|
| Android Studio, Android SDK | Development tools |
| Java and XML | Application logic and layouts |
| SharedPreferences | Local session and simple settings |
| SQLiteOpenHelper | Offline records database |
| ListView / ArrayAdapter | Data presentation |
| WebView | Embedded website |
| Postman | API request testing |
| Git and GitHub | Version control and hosting |

### 4. Risks and limitations
- Internet is needed for remote websites and APIs.
- Local records can be lost if app data is cleared or the app is uninstalled.
- Demo password storage is not secure and must not be used in production.
- API providers may impose rate limits or become unavailable.
- WebView should load trusted HTTPS websites only.
- Android SDK and Gradle versions must be compatible.

### 5. Open-source alternatives

| Resource | Alternative |
|---|---|
| Retrofit | Volley or HttpURLConnection |
| SQLiteOpenHelper | Room |
| Firebase | Supabase |
| Google Maps | OpenStreetMap |
| GitHub | GitLab |

### 6. Conclusion
The project is technically and economically feasible as a student prototype because it uses Android development tools and built-in Android storage. It can be extended with secure authentication, a live API and cloud synchronization after the local modules are validated.
