# IDC Lab Manager – Android Application

A Java + XML Android coursework project for Assignments 1–4.

## Implemented
- Splash, login, registration, forgot-password and reset-password screens.
- Local demo authentication and login session using SharedPreferences.
- Dashboard, profile and logout.
- Lab equipment, booking and attendance records stored in SQLite.
- ListView with ArrayAdapter (default adapter).
- Options menu, item long-press context menu and PopupMenu.
- Simple expandable navigation panel (drawer-style navigation).
- Horizontal tab-style shortcuts for Equipment, Bookings and Attendance.
- WebView mini-browser.
- Light and night resource themes.

## Run
1. Open this folder in Android Studio.
2. Allow Gradle sync and install the required Android SDK platform.
3. Run the `app` configuration on an emulator or Android phone.
4. Register a demo account, then log in.

## Demo limitations and security
This is an educational local prototype. Passwords are stored locally in SharedPreferences for demonstration only; this is NOT production-safe authentication. Password recovery is simulated and does not send email. The browser uses HTTPS by default. No cloud sync is configured. The Notices screen is a placeholder; connect a real REST API before claiming live API integration.

## Assignment 4 extension
The project includes a WebView. For a real REST API integration, add a trusted API endpoint and implement network calls on a background thread; test the endpoint in Postman first. Cloud synchronization and notifications can be added after the local workflow is tested.
