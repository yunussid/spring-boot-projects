package net.javaguides.springboot.restapi.controller;

import net.javaguides.springboot.restapi.bean.Student;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {
    @GetMapping("/student")
    public ResponseEntity<Student> getStudent(){
        Student student = new Student(
            1,"John", "Doe");
        // return new ResponseEntity<>(student,HttpStatus.OK);
        return ResponseEntity.ok()
                .header("Custom-Header", "CustomHeaderValue")
                .body(student);
    }
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getStudents(){
        List<Student> students = new ArrayList<>();
        students.add(new Student(1,"John", "Doe"));
        students.add(new Student(2,"Jane", "Smith"));
        students.add(new Student(3,"Mike", "Johnson"));
        return ResponseEntity.ok()
                .header("Custom-Header", "CustomHeaderValue")
                .body(students);
    }


    //{id} => URI Template Variable
    //localhost:8080/students/5
    @GetMapping("/students/{id}/{firstname}/{lastname}")
    public Student studentPathVariable(@PathVariable("id") int studentId,
                                       @PathVariable("firstname") String studentName,
                                       @PathVariable("lastname") String studentLastName){
        return new Student(studentId, studentName, studentLastName);
    }

    //Spring-bbot rest api with request param
    //localhost:8080/student/query?id=5&firstname=John&lastname=Doe
    @GetMapping("/student/query")
    public Student studentRequestParam(@RequestParam("id") int studentId,
                                       @RequestParam("firstname") String studentName,
                                       @RequestParam("lastname") String studentLastName) {
        return new Student(studentId, studentName, studentLastName);
    }

    //Springboot rest API that handles http post request
    //@PostMapping and @RequestBody
    @PostMapping("/students/create")
//    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        System.out.println(student.getId());
        System.out.println(student.getFirstName());
        System.out.println(student.getLastName());
        return new ResponseEntity<>(student,HttpStatus.CREATED);
    }

    //Spring boot REST API that handles HTTP PUT request
    @PutMapping("/students/update/{id}")
    public Student updateStudent(@PathVariable("id") int studentId, @RequestBody Student student) {
        System.out.println("Updating student with ID: " + studentId);
        System.out.println(student.getId());
        System.out.println(student.getFirstName());
        System.out.println(student.getLastName());
        // In a real application, you would update the student in the database here
        return student;
    }

    //Spring boot REST API that handles HTTP DELETE request
    @DeleteMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable("id") int studentId) {
        System.out.println("Deleting student with ID: " + studentId);
        // In a real application, you would delete the student from the database here
        return "Student with ID " + studentId + " deleted successfully.";
    }
}
