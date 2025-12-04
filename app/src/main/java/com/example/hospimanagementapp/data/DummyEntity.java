package com.example.hospimanagementapp.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/*
    Lab 4:
    Simple dummy entity so Room has at least one table.
    This app does not use this table.
*/
@Entity(tableName = "dummy_table")
public class DummyEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;   // simple primary key
}
