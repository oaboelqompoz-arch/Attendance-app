package com.example.attendanceapp.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.attendanceapp.data.entity.Attendance;
import com.example.attendanceapp.data.entity.Course;
import com.example.attendanceapp.data.entity.Student;
import com.example.attendanceapp.data.repository.AppRepository;

import java.util.List;

public class AppViewModel extends AndroidViewModel {

    private AppRepository repository;

    public AppViewModel(@NonNull Application application) {
        super(application);
        repository = new AppRepository(application);
    }

    public void insertStudent(Student student){
        repository.insertStudent(student);
    }

    public void insertCourse(Course course){
        repository.insertCourse(course);
    }

    public void insertAttendance(Attendance attendance){
        repository.insertAttendance(attendance);
    }

    public LiveData<List<Student>> getAllStudents(){
        return repository.getAllStudents();
    }

    public LiveData<List<Course>> getAllCourses(){
        return repository.getAllCourses();
    }

    public LiveData<List<Attendance>> getAllAttendance(){
        return repository.getAllAttendance();
    }
}