package com.template;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class MainController
{
    // Group: Fantastic Ninja Turtles
    // Members: Cassandra Faith A. Ebcas, Marc Cabanlas, Avril Celesios,
    //          Aubrey Gel Patindol, Hannah Tabuan

    // STUDENT INFORMATION INPUT
    @FXML private TextField txtName;
    @FXML private TextField txtCourse;
    @FXML private TextField txtYearLevel;

    @FXML
    private void handleSave() {
        String name = txtName.getText().trim();
        String course = txtCourse.getText().trim();
        String yearLevel = txtYearLevel.getText().trim();

        StudentFileUtility.saveStudent(name, course, yearLevel);
    }

    @FXML
    private void initialize()
    {
        System.out.println("FXML loaded successfully!");
    }
}