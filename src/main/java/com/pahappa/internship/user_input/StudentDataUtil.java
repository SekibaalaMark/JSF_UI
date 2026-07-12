package com.pahappa.internship.user_input;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import java.util.ArrayList;
import java.util.List;

@Named("studentDataUtil")
@ApplicationScoped
public class StudentDataUtil {
    private List<Student> students;

    public StudentDataUtil(){
        loadSampleData();
    }

    public void loadSampleData(){
        students = new ArrayList<>();
        students.add(new Student("Mark","Sekibaala","Year 3","CS"));
        students.add(new Student("Kim","Mercy","Year 2","SE"));
        students.add(new Student("Faith","Kaina","Year 3","BIST"));
    }

    public List<Student> getStudents(){
        return students;
    }

}
