/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import Models.Enrollment;
import DAO.EnrollmentDAO;

public class EnrollmentController {

    @FXML
    private TextField studentIdField;

    @FXML
    private TextField courseIdField;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TableView<Enrollment> enrollmentTable;

    @FXML
    private TableColumn<Enrollment, Integer> idColumn;

    @FXML
    private TableColumn<Enrollment, Integer> studentColumn;

    @FXML
    private TableColumn<Enrollment, Integer> courseColumn;

    @FXML
    private TableColumn<Enrollment, String> dateColumn;

    private EnrollmentDAO dao = new EnrollmentDAO();

    @FXML
    public void initialize() {

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        studentColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        courseColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("enrollmentDate"));

        loadData();

        enrollmentTable.setOnMouseClicked(e -> {
            Enrollment selected = enrollmentTable.getSelectionModel().getSelectedItem();

            if (selected != null) {
                studentIdField.setText(String.valueOf(selected.getStudentId()));
                courseIdField.setText(String.valueOf(selected.getCourseId()));
                datePicker.setValue(java.time.LocalDate.parse(selected.getEnrollmentDate()));
            }
        });
    }

    private void loadData() {
        ObservableList<Enrollment> data =
                FXCollections.observableArrayList(dao.getAllEnrollments());

        enrollmentTable.setItems(data);
    }

    @FXML
    private void addEnrollment() {

        if (studentIdField.getText().isEmpty()
                || courseIdField.getText().isEmpty()
                || datePicker.getValue() == null) {

            showAlert("Error", "Please fill all fields.");
            return;
        }

        try {

            int studentId = Integer.parseInt(studentIdField.getText());
            int courseId = Integer.parseInt(courseIdField.getText());
            String date = datePicker.getValue().toString();

            if (dao.isDuplicate(studentId, courseId)) {
                showAlert("Duplicate Enrollment",
                        "This student is already enrolled in this course.");
                return;
            }

            dao.addEnrollment(studentId, courseId, date);
            loadData();
            clearFields();

            showAlert("Success", "Enrollment added successfully.");

        } catch (NumberFormatException e) {
            showAlert("Error", "Student ID and Course ID must be numbers.");
        }
    }

    @FXML
    private void updateEnrollment() {

        Enrollment selected = enrollmentTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Error", "Please select an enrollment first.");
            return;
        }

        if (studentIdField.getText().isEmpty()
                || courseIdField.getText().isEmpty()
                || datePicker.getValue() == null) {

            showAlert("Error", "Please fill all fields.");
            return;
        }

        try {

            int studentId = Integer.parseInt(studentIdField.getText());
            int courseId = Integer.parseInt(courseIdField.getText());
            String date = datePicker.getValue().toString();

            dao.updateEnrollment(selected.getId(), studentId, courseId, date);
            loadData();
            clearFields();

            showAlert("Success", "Enrollment updated successfully.");

        } catch (NumberFormatException e) {
            showAlert("Error", "Student ID and Course ID must be numbers.");
        }
    }

    @FXML
    private void deleteEnrollment() {

        Enrollment selected = enrollmentTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Error", "Please select an enrollment first.");
            return;
        }

        dao.deleteEnrollment(selected.getId());
        loadData();
        clearFields();

        showAlert("Success", "Enrollment deleted successfully.");
    }

    @FXML
    private void clearFields() {
        studentIdField.clear();
        courseIdField.clear();
        datePicker.setValue(null);
        enrollmentTable.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}