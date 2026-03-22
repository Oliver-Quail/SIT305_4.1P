package com.example.myapplication.data.DAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.myapplication.data.entity.Event;

import java.util.List;

@Dao
public interface EventDAO {

    @Query("SELECT * FROM event ORDER BY year DESC, month DESC, day DESC, hour DESC, minute DESC")
    List<Event> getAll();

    @Insert
    void createEvent(Event event);

    @Update
    void updateEvent(Event event);

    @Query("SELECT * FROM event WHERE id = :id")
    Event getEventById(int id);

    @Delete
    void deleteEvent(Event event);
}
