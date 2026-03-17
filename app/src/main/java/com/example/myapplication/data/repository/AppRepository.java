package com.example.attendanceapp.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.attendanceapp.data.dao.AttendanceDao;
import com.example.attendanceapp.data.dao.CourseDao;
import com.example.attendanceapp.data.dao.StudentDao;
import com.example.attendanceapp.data.database.AppDatabase;
import com.example.attendanceapp.data.entity.Attendance;
import com.example.attendanceapp.data.entity.Course;
import com.example.attendanceapp.data.entity.Student;

import java.util.List;

public class AppRepository {

    private StudentDao studentDao;
    private CourseDao courseDao;
    private AttendanceDao attendanceDao;

    public AppRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        studentDao = db.studentDao();
        courseDao = db.courseDao();
        attendanceDao = db.attendanceDao();
    }

    public void insertStudent(Student student) {
        new Thread(() -> studentDao.insert(student)).start();
    }

    public void insertCourse(Course course) {
        new Thread(() -> courseDao.insert(course)).start();
    }

    public void insertAttendance(Attendance attendance) {
        new Thread(() -> attendanceDao.insert(attendance)).start();
    }

    public LiveData<List<Student>> getAllStudents() {
        return studentDao.getAllStudents();
    }

    public LiveData<List<Course>> getAllCourses() {
        return courseDao.getAllCourses();
    }

    public LiveData<List<Attendance>> getAllAttendance() {
        return attendanceDao.getAllAttendance();
    }
}