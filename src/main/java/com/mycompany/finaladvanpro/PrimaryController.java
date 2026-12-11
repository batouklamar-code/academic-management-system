/*
 * Academic Management System - Advanced Programming course project
 * Umm Al-Qura University
 */

package com.mycompany.finaladvanpro;
//from Scene Builder
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class PrimaryController {
    //L for lable
    @FXML private TextField nameL;
    @FXML private TextField IdL; 
    @FXML private PasswordField PsL;
    @FXML private Label Password;
    @FXML private Label id;
    @FXML private Label name;
    @FXML private Button primaryButton;
    @FXML private Label welcome;
    
// the Condetion for Entring The System

    @FXML
    void switchToSecondary(ActionEvent event) {
        String enteredName = nameL.getText().trim();
        String enteredID = IdL.getText().trim();
        String enteredPassword = PsL.getText();

        if (enteredName.isEmpty() || enteredID.isEmpty() || enteredPassword.isEmpty()) {
            welcome.setText("Please fill in all fields!");
            return;
        }

        // Demo accounts (the real student IDs and passwords were removed before publishing)
        if (isValidLogin(enteredName, enteredID, enteredPassword)) {
            changeScene();
        } else {
            welcome.setText("Wrong ID or Password or User name!");
        }
    }
// Chnge the Scene from the Log in page to the Home page

    // Demo users: {name, id, password}
    private static final String[][] DEMO_USERS = {
        {"Admin", "1001", "admin123"},
        {"Teacher", "1002", "teacher123"}
    };

    private boolean isValidLogin(String name, String id, String password) {
        for (String[] user : DEMO_USERS) {
            if (user[0].equals(name) && user[1].equals(id) && user[2].equals(password)) {
                return true;
            }
        }
        return false;
    }

    private void changeScene() {
        javafx.application.Platform.runLater(() -> {
            try {
                App.setRoot("secondary");
            } catch (Exception e) {
                welcome.setText("Error entering dashboard.");
                e.printStackTrace();
            }
        });
    }
}