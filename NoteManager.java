package task4_NotesApp;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class NoteManager {
    private static final String FILE_NAME = "notes.txt";

    public void saveNote(String note) throws IOException {
        if (note == null || note.trim().isEmpty()) {
            throw new IOException("Note cannot be empty!");
        }

        List<String> notes = getAllNotes();
        int newNumber = notes.size() + 1;

        String numberedNote = newNumber + ". " + note.trim();

        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(numberedNote + "\n");
        }
    }

    public String readNotes() throws IOException {
        StringBuilder notes = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                return "No notes found";
            }
            String line;
            while ((line = reader.readLine()) != null) {
                notes.append(line).append("\n");
            }
        }
        return notes.toString().isEmpty() ? "No notes found" : notes.toString();
    }

    public void clearNotes() throws IOException {
        try (FileWriter writer = new FileWriter(FILE_NAME, false)) {
            writer.write("");
        }
    }

    public List<String> getAllNotes() throws IOException {
        List<String> notes = new ArrayList<>();
        File file = new File(FILE_NAME);

        if(!file.exists()) {
            return notes; //empty list
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = reader.readLine()) != null) {
                notes.add(line);
            }
        }
        return notes;
    }

    public void updateNote(int lineNumber, String newNote) throws IOException {
        if(newNote == null || newNote.trim().isEmpty()) {
            throw new IOException("Note can't be empty!");
        }

        List<String> notes = getAllNotes();

        if(lineNumber < 1 || lineNumber > notes.size()) {
            throw new IOException("Invalid line number " + lineNumber);
        }

        notes.set(lineNumber - 1 , newNote);

        //Overwrite the file with updated list
        try (FileWriter writer = new FileWriter(FILE_NAME, false)){
            for (String note: notes) {
                writer.write(note + "\n");
            }
        }
    }
}
