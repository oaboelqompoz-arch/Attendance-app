package com.example.attendanceapp.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.attendanceapp.data.entity.Course;

import java.util.List;

@Dao
public interface CourseDao {

    @Insert
    void insert(Course course);

    @Query("SELECT * FROM Course")
    LiveData<List<Course>> getAllCourses();
}