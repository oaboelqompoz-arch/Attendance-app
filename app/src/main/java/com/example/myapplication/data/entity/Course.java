package com.example.attendanceapp.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Course {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;

    public String code;
}