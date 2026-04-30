package org.example.schoolmanagementsystem.Service;

import org.apache.tomcat.util.http.parser.TE;
import org.example.schoolmanagementsystem.Model.Student;
import org.example.schoolmanagementsystem.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TeacherService {
    ArrayList<Teacher> teachers=new ArrayList<>();

    public ArrayList<Teacher> get(){
        return teachers;
    }

    public void add(Teacher teacher ){
        teachers.add(teacher);

    }

    public boolean delete(String id){
        for(int i =0;i<teachers.size();i++){
            if(teachers.get(i).getId().equalsIgnoreCase(id)){
                teachers.remove(i);
                return true;}
        }
        return false;
    }

    public boolean update(String id,Teacher teacher){
        for(int i =0;i<teachers.size();i++){
            if(teachers.get(i).getId().equalsIgnoreCase(id)){
                teachers.set(i,teacher);
                return true;
            }
        }
        return false;

    }

    public Teacher teacherName(String id){
        for(int i =0;i<teachers.size();i++){
            if(teachers.get(i).getId().equalsIgnoreCase(id))
                return teachers.get(i);
        }
        return null;
    }

    public ArrayList<Teacher> TeacherSalary(double salary){
        ArrayList<Teacher> teachers1=new ArrayList<>();

        for(int i =0;i<teachers.size();i++){
            if(teachers.get(i).getSalary()>=salary)
                teachers1.add(teachers.get(i));
        }
        if(teachers1.isEmpty())
            return null;

        return teachers1;
    }
}
