# FocusPulse

A cross-platform productivity calendar app built with **Compose Multiplatform** (Android + iOS).

Track your focus time, categorize tasks, and visualize weekly productivity — all synced with your Google Calendar.

## Problem

You create focus time blocks in your calendar (e.g., "Feature 1 PR review - 1 hour") but lack visibility into:
- How your time is actually distributed across task types
- Whether you're hitting your productivity targets
- Weekly trends and completion rates

## Features

- **Google Calendar Sync** — Pulls events from your Google Calendar, filtering only events you created or accepted
- **Auto-Categorization** — Automatically suggests categories (Tech Focus, Product Discussion, Ad Hoc, etc.) based on event title keywords
- **Progress Tracking** — Mark focus blocks as complete, log actual time spent vs planned
- **Daily View** — See today's tracked events with completion status and category tags
- **Weekly Summary** — Pie charts for category distribution, bar charts for daily focus hours, target vs actual comparisons
- **Email Summary** — Generate and share a formatted weekly productivity report
- **Configurable Categories** — Customize categories, target percentages, and keyword rules

## Tech Stack

| Layer | Technology |
|-------|-----------|
| UI | Compose Multiplatform |
| Shared Logic | Kotlin Multiplatform (KMP) |
| Architecture | MVI + ViewModel |
| DI | Koin |
| Networking | Ktor |
| Local DB | SQLDelight |
| Navigation | Compose Navigation |

## Project Structure

```
FocusPulse/
├── composeApp/          # Shared module (UI + business logic)
│   └── src/
│       ├── commonMain/  # Shared Kotlin code
│       ├── androidMain/ # Android-specific (auth, DB driver)
│       └── iosMain/     # iOS-specific (auth, DB driver)
├── androidApp/          # Android entry point
└── iosApp/              # iOS entry point (Swift)
```

## Getting Started

### Prerequisites
- Android Studio Ladybug or later
- Xcode 15+ (for iOS)
- JDK 17+
- Google Cloud project with Calendar API enabled

### Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/dhruvdroid/Hosting.git
   cd Hosting
   ```

2. Configure Google OAuth:
   - Create a project at [Google Cloud Console](https://console.cloud.google.com)
   - Enable the **Google Calendar API**
   - Create OAuth 2.0 credentials (Android + iOS client IDs)
   - Add your `google-services.json` to `androidApp/`
   - Add your `GoogleService-Info.plist` to `iosApp/iosApp/`

3. Build & Run:
   ```bash
   # Android
   ./gradlew :androidApp:installDebug

   # iOS (via Xcode)
   open iosApp/iosApp.xcodeproj
   ```

## Default Categories

| Category | Target | Keywords |
|----------|--------|----------|
| Tech Focus | 20% | feature, bug, fix, implement, code, debug, refactor |
| Product & Discussion | 30% | product, solution, design, discussion, roadmap, spec |
| Ad Hoc & Reviews | 30% | PR review, doc review, standup, 1:1, sync, hotfix |
| Other | 20% | meeting, team, retro, sprint, learning, training |

Categories, target percentages, and keywords are fully customizable in Settings.

## Roadmap

- [x] Project scaffold with CMP
- [x] Data models and auto-categorization engine
- [x] UI screens (Auth, Today, Weekly, Detail, Settings)
- [x] Custom Canvas charts (Pie + Bar)
- [ ] Wire up Google OAuth (Android)
- [ ] Wire up Google OAuth (iOS)
- [ ] SQLDelight local persistence
- [ ] Background calendar sync
- [ ] Push notifications for daily/weekly summaries
- [ ] Export weekly summary as PDF
- [ ] Widget support (Android + iOS)

## Contributing

This is an open source project! Contributions are welcome.

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes
4. Push to the branch
5. Open a Pull Request

## License

This project is open source under the [MIT License](LICENSE).
