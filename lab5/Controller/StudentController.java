package com.example.lab5.Controller;

import com.example.lab5.APIRespond.APIRespond;
import com.example.lab5.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    ArrayList<Student> students=new ArrayList<>();
    @GetMapping("/get")
    public ArrayList<Student> getStudents (){
        return students;
    }
    @PostMapping("/add")
    public  APIRespond addStudent (@RequestBody Student student){
        students.add(student);
        return new APIRespond("Added successfully");
    }
    @PutMapping("/update/{id}")
    public APIRespond updateStudent(@PathVariable String id , @RequestBody Student student){
        for (int i = 0; i < students.size() ; i++) {
            if (id.equals(students.get(i).getId())){
                students.set(i,student);
                return new APIRespond("Updated successfully ");
            }
        }return new APIRespond("Did not Update successfully");

    }
    @DeleteMapping("/delete/{id}")
    public APIRespond deleteStudent(@PathVariable String id ){
        for (Student s :students){
            if(s.getId().equals(id)){
                students.remove(s);
                return new APIRespond("Deleted successfully");
            }
        } return new APIRespond("Did not delete successfully");
    }

    @GetMapping("/GPA-greater-AVG")
    public ArrayList<Student> GPAGreaterAVG(){
        ArrayList<Student> greaterAVG = new ArrayList<>();

        double sum=0 ;
        for (Student s :students){
            sum+=s.getGPA();
        }
        double AVG = sum/students.size();
        for (Student s :students){
            if(s.getGPA()>=AVG){
                greaterAVG.add(s);
            }
        }
        return greaterAVG;
    }
    @GetMapping("students-Category/{categoryType}")
    public ArrayList<Student> studentsCategory(@PathVariable String categoryType){
        ArrayList<Student> firstHonor= new ArrayList<>();
        ArrayList<Student> secondHonor= new ArrayList<>();
        ArrayList<Student> noHoner= new ArrayList<>();
        for (Student s :students){
            if (s.getGPA()>=3.75){
                firstHonor.add(s);
            }else if (s.getGPA()>=3){
                secondHonor.add(s);
            }else noHoner.add(s);
        }
        if (categoryType.equalsIgnoreCase("first-class-honor")){
            return firstHonor;
        }else if (categoryType.equalsIgnoreCase("second-class-honor")){
            return secondHonor;
        }else if (categoryType.equalsIgnoreCase("No-class-honor")){
            return noHoner ;
        }else {
            return null;
        }

    }






}
