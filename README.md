# 🌐 Social Media Simulation

> A Java-based social media platform simulation featuring both **GUI** and **CLI** interfaces, built as a BS CS final project demonstrating Object-Oriented Programming principles.

[![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![JavaFX](https://img.shields.io/badge/JavaFX-17+-007ACC?style=for-the-badge&logo=javafx&logoColor=white)](https://openjfx.io/)
[![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)](LICENSE)
[![Status](https://img.shields.io/badge/Status-Complete-brightgreen?style=for-the-badge)]()

---

## ✨ Features

<table>
<tr>
<td width="50%">

### 🖥️ **GUI Interface** (JavaFX)
- Modern, responsive desktop application
- Intuitive dashboard with real-time updates
- Rich text post creation with formatting
- Interactive notifications panel
- Profile management with avatar support
- Direct messaging with conversation threads

</td>
<td width="50%">

### ⌨️ **CLI Interface**
- Lightweight terminal-based experience
- Keyboard-driven navigation
- Scriptable for automation
- Low resource footprint
- Perfect for SSH/remote access
- Great for learning console I/O

</td>
</tr>
</table>

### 🎯 Core Functionality

| Feature | Description |
|---------|-------------|
| 👤 **User Authentication** | Sign up, login, session management |
| 📝 **Posts & Feed** | Create, like, comment, share posts |
| 💬 **Direct Messages** | Private conversations with real-time feel |
| 🔔 **Notifications** | Like, comment, follow, mention alerts |
| 👥 **Social Graph** | Follow/unfollow, friend suggestions |
| 📁 **Data Persistence** | File-based storage (JSON-ready structure) |
| 🔍 **Search** | Find users, posts, hashtags |

---

## 🏗️ Project Structure

```
Social Media Simulation/
├── .gitignore                 # Git ignore rules
├── README.md                  # This file
├── LICENSE                    # MIT License
├── GUI + CLI/                 # Main application (Source + GUI)
│   ├── *.java                 # 20+ Java source files
│   ├── lib/                   # JavaFX dependencies
│   │   └── javafx-*.jar       # JavaFX 17+ modules
│   ├── *.txt                  # Runtime data files
│   └── .vscode/               # VS Code launch config
│
└── Total GUI/                 # Compiled version (with .class files)
    ├── *.java                 # Source files (copy)
    ├── *.class                # Compiled bytecode
    ├── lib/                   # JavaFX dependencies
    └── *.txt                  # Runtime data files
```

### 📦 Key Classes

```
┌─────────────────────────────────────────────────────────────┐
│                    APPLICATION LAYER                        │
├──────────────────┬──────────────────┬───────────────────────┤
│   AppMain.java   │     Main.java    │   (Entry Points)      │
└──────────────────┴──────────────────┴───────────────────────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        ▼                     ▼                     ▼
┌───────────────┐    ┌───────────────┐    ┌───────────────┐
│  UserSystem   │    │  PostSystem   │    │ MessageSystem │
│  (Auth,       │    │  (Posts,      │    │  (DMs,        │
│   Profiles)   │    │   Feed, Likes)│    │   Conversations)│
└───────┬───────┘    └───────┬───────┘    └───────┬───────┘
        │                    │                    │
        └────────────────────┼────────────────────┘
                             ▼
                    ┌─────────────────┐
                    │   DataStore     │
                    │  (FileManager)  │
                    └─────────────────┘
```

---

## 🚀 Quick Start

### Prerequisites

- **Java 17+** (JDK)
- **JavaFX 17+** (included in `lib/`)
- **Git** (optional, for cloning)

### Option 1: Run GUI Version (Recommended)

```bash
# Navigate to the GUI + CLI directory
cd "GUI + CLI"

# Compile all Java files
javac --module-path lib --add-modules javafx.controls,javafx.fxml *.java

# Run the application
java --module-path lib --add-modules javafx.controls,javafx.fxml AppMain
```

### Option 2: Run CLI Version

```bash
cd "GUI + CLI"

# Compile
javac *.java

# Run CLI main class
java Main
```

### Option 3: Use Pre-compiled (Total GUI)

```bash
cd "Total GUI"

# Run directly (classes already compiled)
java --module-path lib --add-modules javafx.controls,javafx.fxml AppMain
```

### Option 4: VS Code (Easiest)

1. Open folder in VS Code
2. Press `F5` or use **Run → Start Debugging**
3. The `.vscode/launch.json` handles JavaFX module path automatically

---

## 🎮 Usage Guide

### 🖱️ GUI Walkthrough

```
┌────────────────────────────────────────────────────────────┐
│  LOGIN SCREEN                                              │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  🌐 Social Media Sim                                 │  │
│  │  ┌────────────────────────────────────────────────┐  │  │
│  │  │ Username: [________________]                   │  │  │
│  │  │ Password: [________________]                   │  │  │
│  │  ├────────────────────────────────────────────────┤  │  │
│  │  │  [ Login ]          [ Sign Up ]                │  │  │
│  │  └────────────────────────────────────────────────┘  │  │
│  └──────────────────────────────────────────────────────┘  │
└────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌────────────────────────────────────────────────────────────┐
│  DASHBOARD (Main Feed)                                     │
│  ┌─────────────┐  ┌─────────────────────────────────────┐  │
│  │ 👤 Profile  │  │ 📝 What's on your mind?             │  │
│  │   @username │  │  [_______________________________]  │  │
│  │   42 posts  │  │  [Post]  [Add Image]  [😊]          │  │
│  │   128 follow│  ├─────────────────────────────────────┤  │
│  │   96 followers            FEED                       │  │
│  ├─────────────┤  │ ┌─────────────────────────────────┐ │  │
│  │ 🔔 Notifs(3)│  │ │ @alice  2h ago                  │ │  │
│  │ 💬 Messages │  │ │ "Just finished my project!"     │ │  │
│  │ ⚙️ Settings │  │ │ 👍 12  💬 3  🔁 1               │ │  │
│  └─────────────┘  │ ├─────────────────────────────────┤ │  │
│                   │ │ @bob    5h ago                  │ │  │
│                   │ │ "JavaFX is amazing for GUIs"    │ │  │
│                   │ │ 👍 8   💬 1  🔁 0               │ │  │
│                   │ └─────────────────────────────────┘ │  │
│                   └─────────────────────────────────────┘  │
└────────────────────────────────────────────────────────────┘
```

### ⌨️ CLI Menu Example

```bash
╔══════════════════════════════════════════════════════════╗
║           SOCIAL MEDIA SIMULATION - CLI                  ║
╠══════════════════════════════════════════════════════════╣
║  Welcome back, @john_doe!                                ║
║                                                          ║
║  1. 📱 View Feed                                         ║
║  2. ✏️  Create Post                                       ║
║  3. 👤 View Profile                                      ║
║  4. 🔍 Search Users                                      ║
║  5. 💬 Messages                                          ║
║  6. 🔔 Notifications                                     ║
║  7. 👥 Follow/Unfollow                                   ║
║  8. ⚙️  Settings                                         ║
║  9. 🚪 Logout                                            ║
║  0. ❌ Exit                                              ║
╠══════════════════════════════════════════════════════════╣
║  Enter choice [0-9]: █                                   ║
╚══════════════════════════════════════════════════════════╝
```

---

## 🛠️ Development

### Building from Source

```bash
# Clean compile
cd "GUI + CLI"
rm -f *.class
javac --module-path lib --add-modules javafx.controls,javafx.fxml *.java

# Run tests (if any)
java --module-path lib --add-modules javafx.controls,javafx.fxml TestRunner
```

### Adding Features

1. **New Screen**: Extend `Displayable` interface, add to navigation
2. **New Data Model**: Create class in root, update `DataStore` & `FileManager`
3. **New Feature**: Follow MVC pattern - Model → System → Screen

### Code Style

- **Naming**: PascalCase for classes, camelCase for methods/fields
- **Comments**: Javadoc for public APIs
- **Structure**: One class per file, grouped by feature

---

## 📊 Data Storage

The simulation uses **flat-file persistence** (easily migratable to SQLite/JSON):

| File | Purpose | Format |
|------|---------|--------|
| `users.txt` | User accounts & profiles | `id|username|password|bio|followers|following` |
| `posts.txt` | Posts & feed data | `id|authorId|content|timestamp|likes|comments` |
| `messages.txt` | Direct messages | `id|fromId|toId|content|timestamp|read` |
| `notifications.txt` | Notification queue | `id|userId|type|referenceId|timestamp|read` |
| `comments.txt` | Post comments | `id|postId|authorId|content|timestamp` |

> **Note**: Data files are auto-generated on first run. Delete them to reset the simulation.

---

## 🎨 Screenshots

<div align="center">

### 🔐 Login & Sign Up
![Login Screen](docs/1.jpg)

*Clean authentication interface with sign up/login options*

---

### 📱 Main Dashboard (Feed)
![Dashboard](docs/2.jpg)

*Real-time feed with posts, likes, comments, and sidebar navigation*

---

### 👤 Profile View
![Profile](docs/3.jpg)

*User profile with posts, followers/following counts, and bio*

---

### 💬 Messages & Notifications
![Messages](docs/4.jpg)

*Direct messaging interface with conversation threads*

</div>

> **Note**: Screenshots captured from the JavaFX GUI version. The CLI version provides equivalent functionality via terminal menus.

---

## 🧪 Testing

```bash
# Manual testing checklist
□ User signup → login → logout flow
□ Create post → appears in feed
□ Like/comment on post
□ Follow user → see their posts
□ Send DM → receive notification
□ Notification badge updates
□ Profile edit saves correctly
□ Data persists after restart
□ CLI mirrors GUI functionality
```

---

## 📚 Learning Outcomes

This project demonstrates:

- ✅ **OOP Principles**: Encapsulation, Inheritance, Polymorphism, Abstraction
- ✅ **Design Patterns**: MVC, Singleton (DataStore), Observer (Notifications)
- ✅ **JavaFX**: FXML-free programmatic UI, CSS styling, Event handling
- ✅ **File I/O**: Serialization, concurrent access handling
- ✅ **Data Structures**: Lists, Maps, custom collections
- ✅ **Exception Handling**: Custom exceptions, graceful degradation
- ✅ **Modular Architecture**: Separation of concerns, low coupling

---

## 🤝 Contributing

1. Fork the repository
2. Create feature branch: `git checkout -b feature/amazing-feature`
3. Commit changes: `git commit -m 'Add amazing feature'`
4. Push to branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

---

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.

```
MIT License

Copyright (c) 2024 BS CS Student

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software...
```

---

## 👨‍💻 Author

**Umar** — BS Computer Science Student

- GitHub: [@yourusername](https://github.com/yourusername)
- LinkedIn: [Your Profile](https://linkedin.com/in/yourprofile)
- Email: your.email@university.edu

---

## 🙏 Acknowledgments

- [JavaFX](https://openjfx.io/) — Modern UI toolkit for Java
- [Oracle JDK](https://jdk.java.net/) — Java Development Kit
- University Faculty — Guidance & Support
- Open Source Community — Inspiration & Libraries

---

<div align="center">

**⭐ Star this repo if you found it helpful!**

Made with ☕ and 💻 for BS CS Final Project

</div>