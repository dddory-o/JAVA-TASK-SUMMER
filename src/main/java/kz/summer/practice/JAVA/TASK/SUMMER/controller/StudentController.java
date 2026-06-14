package kz.summer.practice.JAVA.TASK.SUMMER.controller;

import kz.summer.practice.JAVA.TASK.SUMMER.dto.StudentDTO;
import kz.summer.practice.JAVA.TASK.SUMMER.service.StudentService;

import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
    public List<StudentDTO> handleGetRequest(@RequestParam(name = "id", required = false) Integer id) {
        System.out.println("\n[HTTP GET] Requesting student list...");
        try {
            List<StudentDTO> result = studentService.getAllStudents(id);
            return result;
        } catch (FileNotFoundException e) {
            System.out.println("Exception");
            return Collections.EMPTY_LIST;
        }
    }

    @GetMapping("/createStudent")
    public void createStudentRequest(@RequestParam("name") String studentName,
            @RequestParam("age") Integer studentAge) {
        System.out.println("\n[HTTP POST] Saving new student: " + studentName);

        studentService.saveStudent(studentName, studentAge);

        System.out.println("Response Status: 201 Created");
    }

    public void handlePutRequest(Long id, StudentDTO updatedData) {
        System.out.println("\n[HTTP PUT] Updating student with ID: " + id);
        boolean isUpdated = studentService.updateStudent(id, updatedData);

        if (isUpdated) {
            System.out.println("Response Status: 200 OK (Successfully updated)");
        } else {
            System.out.println("Response Status: 404 Not Found (Student not found)");
        }
    }

    public void handleDeleteRequest(Long id) {
        System.out.println("\n[HTTP DELETE] Deleting student with ID: " + id);
        boolean isDeleted = studentService.deleteStudent(id);

        if (isDeleted) {
            System.out.println("Response Status: 200 OK (Successfully deleted)");
        } else {
            System.out.println("Response Status: 404 Not Found");
        }
    }
}