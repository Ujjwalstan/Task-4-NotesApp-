
// notesApp.java
// Simple Notes App using FileWriter and FileReader
// Author: Student Developer
// Task 4 - Java Developer Internship

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class notesApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "notes.txt";

        while (true) {
            System.out.println("\n===== Simple Notes App =====");
            System.out.println("1. Write a Note");
            System.out.println("2. Read Notes");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    writeNote(fileName, sc);
                    break;
                case 2:
                    readNotes(fileName);
                    break;
                case 3:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Method to write note to file
    public static void writeNote(String fileName, Scanner sc) {
        try {
            FileWriter fw = new FileWriter(fileName, true); // append mode
            System.out.print("Enter your note: ");
            String note = sc.nextLine();
            fw.write(note + "\n");
            fw.close();
            System.out.println("✅ Note saved successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error writing to file: " + e.getMessage());
        }
    }

    // Method to read notes from file
    public static void readNotes(String fileName) {
        try {
            FileReader fr = new FileReader(fileName);
            int i;
            System.out.println("\nYour Saved Notes:");
            while ((i = fr.read()) != -1) {
                System.out.print((char) i);
            }
            fr.close();
        } catch (IOException e) {
            System.out.println("❌ Error reading file: " + e.getMessage());
        }
    }
}
