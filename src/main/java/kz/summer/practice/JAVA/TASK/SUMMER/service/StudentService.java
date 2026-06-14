package kz.summer.practice.JAVA.TASK.SUMMER.service;

import kz.summer.practice.JAVA.TASK.SUMMER.dto.StudentDTO;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final List<StudentDTO> students = new ArrayList<>();

    public List<StudentDTO> getAllStudents(Integer id) throws FileNotFoundException {
        File file = new File(
                "D:\\JAVA-TASK-SUMMER\\src\\main\\java\\kz\\summer\\practice\\JAVA\\TASK\\SUMMER\\File.txt");
        Scanner fileScanner = new Scanner(file);
        List<StudentDTO> students = new ArrayList<>();

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine().trim();
            String[] data = line.split(",");
            Integer studentId = Integer.parseInt(data[0]);
            String name = data[1];
            int age = Integer.parseInt(data[2]);
            StudentDTO student = new StudentDTO(studentId, name, age);
            if (id != null && studentId.equals(id)) {
                students.add(student);
            }
            if (id == null) {
                students.add(student);
            }
        }
        fileScanner.close();
        return students;
    }

    public void saveStudent(String name, Integer age) {
        File file = new File(
                "D:\\JAVA-TASK-SUMMER\\src\\main\\java\\kz\\summer\\practice\\JAVA\\TASK\\SUMMER\\File.txt");
        Integer maxId = 0;

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty())
                    continue;

                String[] data = line.split(",");
                Integer studentId = Integer.parseInt(data[0].trim());

                if (studentId > maxId) {
                    maxId = studentId;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден, создаем новый с ID = 0");
        }

        try (PrintWriter writer = new PrintWriter(new FileOutputStream(file, true))) {
            writer.println((maxId + 1) + "," + name + "," + age);
            writer.flush();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public boolean updateStudent(Long id, StudentDTO updatedStudent) {
        for (StudentDTO student : students) {
            if (student.getId().equals(id)) {
                student.setName(updatedStudent.getName());
                student.setAge(updatedStudent.getAge());
                return true;
            }
        }
        return false; 
    }

    public boolean deleteStudent(Long id) {
        return students.removeIf(student -> student.getId().equals(id));
    }
}