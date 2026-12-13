package com.template;

import javafx.scene.control.Alert;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

// Group: Fantastic Ninja Turtles
// Members: Cassandra Faith A. Ebcas, Marc Cabanlas, Avril Celesios,
//          Auvrey Gel Patindol, Hannah Tabuan
// Section: IT2R6
// Part: Save Record - Auvrey Gel Patindol

public class StudentFileUtility
{
    private static final String FILE_NAME = "students.txt";

    // MY PART: saves the student record to students.txt
    // and shows a message when it is saved successfully
    public static void saveStudent(String name, String course, String yearLevel) {
        // append = true so earlier records are kept
        try (PrintWriter out = new PrintWriter(
                new BufferedWriter(new FileWriter(FILE_NAME, true)))) {

            out.println(name + ", " + course + ", " + yearLevel);

            showMessage(Alert.AlertType.INFORMATION, "Success",
                    "Student record saved successfully!");

        } catch (IOException e) {
            showMessage(Alert.AlertType.ERROR, "Error",
                    "Could not save the record: " + e.getMessage());
        }
    }

    private static void showMessage(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
