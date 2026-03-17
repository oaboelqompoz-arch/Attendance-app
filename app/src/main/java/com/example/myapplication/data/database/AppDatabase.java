package com.example.attendanceapp.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.attendanceapp.data.dao.AttendanceDao;
import com.example.attendanceapp.data.dao.CourseDao;
import com.example.attendanceapp.data.dao.StudentDao;
import com.example.attendanceapp.data.entity.Attendance;
import com.example.attendanceapp.data.entity.Course;
import com.example.attendanceapp.data.entity.Student;

@Database(entities = {Student.class, Course.class, Attendance.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    public abstract StudentDao studentDao();
    public abstract CourseDao courseDao();
    public abstract AttendanceDao attendanceDao();

    private static AppDatabase instance;

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "attendance_database")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}