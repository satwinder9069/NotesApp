package task4_NotesApp;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class NotesApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        NoteManager noteManager = new NoteManager();
        while (true) {
            System.out.println("----Notes App----");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Clear All Notes");
            System.out.println("4. Update Note");
            System.out.println("5. Exit");

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine().trim()); // safe input
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Selected option: Add Note");
                    System.out.print("Enter your note: ");
                    String note = input.nextLine();
                    try {
                        noteManager.saveNote(note);
                        System.out.println("Note saved successfully!");
                    } catch (IOException e) {
                        System.err.println("Error saving note: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("Selected option: View notes");
                    try {
                        String notes = noteManager.readNotes();
                        System.out.println("---Your Notes---");
                        System.out.println(notes);
                    } catch (IOException e) {
                        System.err.println("Error in viewing notes: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Selected option: Clear notes");
                    try {
                        noteManager.clearNotes();
                        System.out.println("All notes cleared!");
                    } catch (IOException e) {
                        System.err.println("Error clearing notes: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Selected option: Update Note");
                    try {
                        List<String> allNotes = noteManager.getAllNotes();
                        if(allNotes.isEmpty()) {
                            System.out.println("There are no notes to update.");
                        } else {
                            System.out.println("Notes with line numbers:");
                            for(int i = 0; i < allNotes.size(); i++) {
                                System.out.println((i + 1) + ". " + allNotes.get(i));
                            }
                            System.out.print("Enter a line number to update: ");
                            int lineNumber = Integer.parseInt(input.nextLine());
                            System.out.print("Enter a new note: ");
                            String newNote = input.nextLine();

                            noteManager.updateNote(lineNumber, newNote);
                            System.out.println("Note Updated successfully!");
                        }
                    } catch (IOException | NumberFormatException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Selected option: Exit");

                    System.out.println("Exiting the app...");
                    input.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Please choose between 1-5.");
            }
        }
    }
}
