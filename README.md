# QRBox — Kotlin Android Note Sharing App

QRBox is an Android application that allows users to create and manage notes and share them easily via **QR codes**.  
All data is stored **locally** using SQLite, making the app fully functional **offline**.  
The app also provides a **sharing history**, showing when and with whom each note was shared.

---

## ✨ Features

- 📝 Create, edit, and delete notes
- 📦 Local data persistence using **SQLite** (no Room; manual DB implementation)
- 🔳 Generate **QR codes** for notes (ZXing)
- 📷 Scan QR codes to **retrieve shared notes** (CameraX + ML Kit)
- 📚 Track **sharing history** per note (timestamp + person mapping)

---

## 🛠 Tech Stack

| Technology | Purpose |
|-----------|---------|
| **Kotlin** | Application logic |
| **Jetpack Compose** | UI layout & components |
| **SQLite (SQLiteOpenHelper)** | Local database storage |
| **CameraX + ML Kit** | QR code scanning |
| **ZXing** | QR code generation |

---

## 📱 Screenshots

### 🏠 Main Screen
Users can create notes, view saved notes, delete them, or navigate to QR actions.

![main_screen](screenshots/main_screen.png)

---

### ✏️ Note Edit + Sharing History
Each note shows who it has been shared with and when.

![note_edit_screen](screenshots/note_edit_screen.png)

---

### 🔳 QR Code Generator
Converts the selected note into a QR code.

![qr_generator](screenshots/qr_generator.png)

---

### 📷 QR Code Scanner
Scans QR codes to import notes into the app.

![qr_scanner](screenshots/qr_scanner.png)

---

## 🗄️ Database Structure

QRBox uses **three relational tables** inside `qrbox.db`:

| Table | Description |
|-------|-------------|
| `notes` | Stores note title, content, and creation date |
| `people` | Stores recipient/user identity for sharing |
| `shared_events` | Links notes to people with a timestamp (note history) |

### Database Inspector View:
![database_inspector](screenshots/database_inspector.png)

---

## 📂 Project Structure

