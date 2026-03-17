package com.example.attendanceapp.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Attendance {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int studentId;

    public int courseId;

    public String date;

    public String status;
}