package com.example.humanjavafxfrom;

import Personnel.Student;



import Personnel.StudentPool;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    private StudentPool studentPool = new StudentPool();

    @FXML
    private Label welcomeText;
    @FXML
    private TextField txtID;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtScore;


    @FXML
    protected void onButtonRegisterClick() {
        Student s = new Student();
        s.setId(txtID.getText());
        s.setName(txtName.getText());
        s.setScore(Integer.parseInt(txtScore.getText()));

        studentPool.addStudent(s);
        welcomeText.setText("Insert successful");
    }


    @FXML
    protected void onButtonSearchByIDClick() {
        String id = txtID.getText().trim(); // รับ ID ที่ผู้ใช้พิมพ์
        String result = studentPool.searchStudentNameByID(id); // ค้นหาใน pool
        welcomeText.setText(result); // แสดงผลลัพธ์บน Label
    }

    @FXML
    protected void onButtonShowAllClick() {
        String allStudents = studentPool.displayStudentInfo();
        welcomeText.setText(allStudents);
    }










}