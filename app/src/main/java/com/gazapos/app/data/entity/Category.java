package com.gazapos.app.data.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "category", indices = @Index(value = "name", unique = true))
public class Category {

    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    public String name;

    public Category(@NonNull String name) {
        this.name = name;
    }
}
