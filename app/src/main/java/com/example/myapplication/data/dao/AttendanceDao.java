package com.example.attendanceapp.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.attendanceapp.data.entity.Attendance;

import java.util.List;

@Dao
public interface AttendanceDao {

    @Insert
    void insert(Attendance attendance);

    @Query("SELECT * FROM Attendance")
    LiveData<List<Attendance>> getAllAttendance();
}