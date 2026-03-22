package com.example.myapplication.data;


import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.myapplication.data.DAO.EventDAO;
import com.example.myapplication.data.entity.Event;

@Database(entities = {Event.class}, version = 1)
public abstract class EventDatabase extends RoomDatabase {
    public abstract EventDAO eventDAO();
}
