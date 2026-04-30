package org.example.schoolmanagementsystem.Service;

import org.example.schoolmanagementsystem.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {
    ArrayList<Student> students=new ArrayList<>();

    public ArrayList<Student> get(){
        return students;
    }

    public void add(Student student){
        students.add(student);

    }

    public boolean delete(String id){
        for(int i =0;i<students.size();i++){
            if(students.get(i).getId().equalsIgnoreCase(id)){
                students.remove(i);
            return true;}
        }
        return false;
    }

    public boolean update(String id,Student student){
        for(int i =0;i<students.size();i++){
            if(students.get(i).getId().equalsIgnoreCase(id)){
                students.set(i,student);
                return true;
            }
        }
        return false;

    }

    public Student studentName(String name){
        for(int i =0;i<students.size();i++){
            if(students.get(i).getName().equalsIgnoreCase(name))
                return students.get(i);
        }
        return null;
    }

    public ArrayList<Student> StudentMajor(String major){
        ArrayList<Student> students1=new ArrayList<>();

        for(int i =0;i<students.size();i++){
            if(students.get(i).getMajor().equalsIgnoreCase(major))
                students1.add(students.get(i));
        }
        if(students1.isEmpty())
            return null;

        return students1;
    }
}

