#  📝 Console Notes App
## Task 4: Java File I/O – Notes App

## Description
This is a simple text-based Notes App built in Java using File I/O operations. It allows users to add, view, update, and clear notes stored in a text file. This project is ideal for beginners learning Java console applications and file handling.

---
## ⚡ Features
- ➕ Add new notes
- 📖 View all saved notes
- ♻️ Clear all notes
- ✏️ Update a specific note by line number
- 🔚**Exit**: Close the application safely.
- ✔️ **Input Validation**: Prevents empty notes or invalid line numbers.
- 💾 All notes are saved in a **`notes.txt`** file in the project directory


---
## 🗂️ Project Structure

task4_NotesApp/

├── NoteManager.java # Handles file operations (save, read, update, clear)

├── NotesApp.java # Main class for the console-based user interface

├── README.md # Project documentation

---
## 🚀 How to Run
#### ▶️ Step-by-step:
1. **Clone the repo** or **download source code**
   ```
   git clone https://github.com/satwinder9069/NotesApp.git
   cd NotesApp
   ```
2. Compile the Java files
   ```
   javac NoteManager.java NotesApp.java
   ```
3. Run the application
   ```
   java task4_NotesApp.NotesApp
   ```
4. Sample Output:
```
----Notes App----
1. Add Note
2. View Notes
3. Clear All Notes
4. Update Note
5. Exit
Enter your choice: 1
Selected option: Add Note
Enter your note: Finish Java homework
Note saved successfully!

----Notes App----
1. Add Note
2. View Notes
3. Clear All Notes
4. Update Note
5. Exit
Enter your choice: 1
Selected option: Add Note
Enter your note: Buy groceries
Note saved successfully!

----Notes App----
1. Add Note
2. View Notes
3. Clear All Notes
4. Update Note
5. Exit
Enter your choice: 2
Selected option: View notes
---Your Notes---
1. Finish Java homework
2. Buy groceries

----Notes App----
1. Add Note
2. View Notes
3. Clear All Notes
4. Update Note
5. Exit
Enter your choice: 4
Selected option: Update Note
Notes with line numbers:
1. Finish Java homework
2. Buy groceries
Enter a line number to update: 2
Enter a new note: Buy milk and eggs
Note Updated successfully!

----Notes App----
1. Add Note
2. View Notes
3. Clear All Notes
4. Update Note
5. Exit
Enter your choice: 2
Selected option: View notes
---Your Notes---
1. Finish Java homework
2. Buy milk and eggs

```
---
### 📄 Example notes.txt Content
```
Finish Java homework
Buy milk and eggs
```
---

## 📊 Method Graphs (Internal Workings)
📘 saveNote(note)
```
    A[saveNote(String note)] --> B{Is note empty or null?}
    B -->|Yes| C[Throw IOException: "Note cannot be empty"]
    B -->|No| D[Open FileWriter in Append Mode]
    D --> E[Write note + newline to notes.txt]
    E --> F[Auto-close File]
    F --> G[Done ✅]
```
📘 readNotes()
```
    A[readNotes()] --> B{Does notes.txt exist?}
    B -->|No| C[Return "No notes found"]
    B -->|Yes| D[Open BufferedReader]
    D --> E[Read each line and append to StringBuilder]
    E --> F{Any content in notes?}
    F -->|No| G[Return "No notes found"]
    F -->|Yes| H[Return notes as full String]
```
📘 clearNotes()
```
    A[clearNotes()] --> B[Open FileWriter in Overwrite Mode (false)]
    B --> C[Write empty text ("")]
    C --> D[File auto-closes]
    D --> E[Done ✅]
```
📘 getAllNotes()
```
    A[getAllNotes()] --> B{Does notes.txt exist?}
    B -->|No| C[Return empty List]
    B -->|Yes| D[Open BufferedReader]
    D --> E[For each line -> add to List<String>]
    E --> F[Return note list]
```
📘 updateNote(int lineNumber, String newNote)
```
    A[updateNote(lineNumber, newNote)] --> B[Get notes list using getAllNotes()]
    B --> C{Is line number valid?}
    C -->|No| D[Throw IOException: "Invalid line number"]
    C -->|Yes| E{Is newNote empty or null?}
    E -->|Yes| F[Throw IOException: "Note can't be empty"]
    E -->|No| G[Replace note at lineNumber - 1]
    G --> H[Open FileWriter in overwrite mode]
    H --> I[Write updated notes list line by line]
    I --> J[Close File]
    J --> K[Done ✅]
```
The file is updated every time you use the app. You don’t need to create it manually — it's auto-created by Java.

---
## 🛠️ Technologies Used

- ☕Java (JDK 8+)
- 💡Intellij IDEA / Any Java IDE
- 💻 Terminal / Command Prompt
- 🖊️ FileWriter, FileReader, BufferedReader
- 💬 User Input via Scanner

---
