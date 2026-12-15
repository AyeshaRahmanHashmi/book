<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0f0f0f,100:1a1a1a&height=150&section=header&text=%20Mini%20Project%20Book&fontSize=42&fontColor=00ff9c&animation=fadeIn&fontAlignY=38&desc=Mobile%20App%20Development%20Open-Ended%20Lab&descAlignY=55&descSize=16" width="100%"/>

<a href="https://git.io/typing-svg"> <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&speed=50&pause=400&center=true&vCenter=true&width=600&color=1E90FF&lines=Book%20Tracker+%E2%80%94+Track+What+You+Read;Add+a+book%2C+mark+it+read;Offline+SQLite+storage+with+RecyclerView" alt="Typing SVG" /> </a>

<br>

</div>

<br>

```yaml
project: "Mini Project Book: Personal Reading Tracker"
type: "Native Android app (Java) with SQLite + RecyclerView"
author: "Ayesha Rahman"
roll_number: "242201006"
class: "BSCS 5A"
course: "Mobile App Development"
lab: "Open-Ended Lab"
```

<br>

![Status](https://img.shields.io/badge/STATUS-Working-2EA043?style=for-the-badge&labelColor=000000)
![Platform](https://img.shields.io/badge/PLATFORM-Android-FFD700?style=for-the-badge&labelColor=000000)
![Offline](https://img.shields.io/badge/STORAGE-SQLite-FF6B6B?style=for-the-badge&labelColor=000000)
<br>

### 📖 About
Keeping track of the books you have read — or plan to read — is easy to forget. Mini Project **Book** solves this on the phone itself: you add a book with its title, author and status, the app stores everything in a local SQLite database, and a RecyclerView displays your collection in a scrollable list. You can mark books as read, edit them, or delete them — all offline, with no account or internet needed.

All data stays on the device, so your reading list is private and always available.

<br>

### ⚙️ Tech Stack

![Java](https://img.shields.io/badge/Java-000000?style=for-the-badge&logo=openjdk&logoColor=00FF9C)
![Android](https://img.shields.io/badge/Android-000000?style=for-the-badge&logo=android&logoColor=00FF9C)
![Sqlite](https://img.shields.io/badge/SQLite-000000?style=for-the-badge&logo=sqlite&logoColor=00FF9C)
![Gradle](https://img.shields.io/badge/Gradle-000000?style=for-the-badge&logo=gradle&logoColor=00FF9C)

<br>

### ✨ Features

```bash
$ cat features.txt
-  Add a book: title, author, and reading status
-  RecyclerView list showing all saved books
-  SQLite database for offline persistence
-  Mark a book as Read / Unread with a single tap
-  Edit or delete any book from the list
-  Empty-state message when no books are added yet
-  Data survives app restarts and phone reboots
-  No internet permission required — fully offline
```
<br>

### 🗂️ Project Structure

```bash
MiniProjectBook/
├── app/
│   ├── build.gradle                  # Module config + RecyclerView / AppCompat dependencies
│   └── src/main/
│       ├── AndroidManifest.xml       # App declaration, launcher activity
│       ├── java/.../
│       │   ├── MainActivity.java     # RecyclerView setup, add-book dialog, list updates
│       │   ├── Book.java             # Model class (id, title, author, status)
│       │   ├── BookAdapter.java      # RecyclerView.Adapter for the book list
│       │   └── DatabaseHelper.java   # SQLiteOpenHelper: create, insert, query, update, delete
│       └── res/
│           ├── layout/
│           │   ├── activity_main.xml # RecyclerView + "Add Book" button
│           │   └── item_book.xml     # Single row layout for the RecyclerView
│           └── values/               # Strings, colors, themes
├── build.gradle                      # Project-level Gradle config
├── settings.gradle
└── README.md
```

<br>

### 📋 Prerequisites
| Requirement | Details |
| Android Studio | Latest stable version 
| JDK | JDK 17 
| Android SDK | API 24 or higher
| Git | To clone the repository
| Device | Physical Android phone with USB debugging or an Android emulator (API 24+)

<br>

### 📦 Dependencies
```gradle
dependencies {
    implementation "androidx.appcompat:appcompat:<version>"
    implementation "androidx.recyclerview:recyclerview:<version>"
    implementation "com.google.android.material:material:<version>"
}
```
<br>

### 🚀 Installation and Running

```bash
# 1. Clone the repo
git clone https://github.com/AyeshaRahmanHashmi/MiniProjectBook.git

# 2. Move into the folder
cd MiniProjectBook
```
1. Open Android Studio and choose File → Open, then select the cloned MiniProjectBook folder.

2. Wait for Gradle sync to finish.

3. Connect a phone with USB debugging enabled, or start an emulator from Device Manager.

4. Press Run ▶ to build and install the app.

5. On the phone, open Mini Project Book, tap Add Book, enter the title and author, and save. The book appears in the RecyclerView list.

6. Run from the zipped project: extract MiniProjectBook.zip, then follow steps 1 to 5 above starting from File → Open.

7. Install the APK directly (optional): copy app-debug.apk to the phone, allow installs from unknown sources and open it.

<br>

### 🔄 How It Works

```text
User taps "Add Book"
   │
   ▼
Dialog collects title + author + status
   │
   ▼
DatabaseHelper.insertBook()  →  SQLite INSERT
   │
   ▼
MainActivity reloads list from SQLite
   │
   ▼
BookAdapter binds rows  →  RecyclerView displays books
   │
   ▼
Tap a book  →  toggle Read/Unread  →  SQLite UPDATE  →  list refreshes
```
<br>


### ⚠️ Limitations
The app stores data only on the local device, so there is no cloud backup or sync across devices. There is no search or filter yet, and the list is not sorted automatically. Covers or ISBNs are not supported.

<br>

### 🔮 Next Quests
- [ ] Search and filter books by title, author or status
- [ ] Sort options (recently added, title, author)
- [ ] Book cover image support
- [ ] Reading statistics and progress tracking
- [ ] Cloud backup / sync
<br>

### 💌 Let's Connect
Found a bug or have an idea? Feel free to open an issue or reach out.

<div align="center">
<a href="https://www.linkedin.com/in/ayesha-rahman-1060933a2"><img src="https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white" height="45"/></a>
<a href="https://instagram.com/ayesharahman900"><img src="https://img.shields.io/badge/Instagram-E4405F?style=for-the-badge&logo=instagram&logoColor=white" height="45"/></a>
<a href="mailto:ayesha.rahman.hashmi@gmail.com"><img src="https://img.shields.io/badge/Email-EA4335?style=for-the-badge&logo=gmail&logoColor=white" height="45"/></a>

</div>
