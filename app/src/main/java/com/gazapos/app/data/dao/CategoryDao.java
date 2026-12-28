package com.gazapos.app.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.gazapos.app.data.entity.Category;

import java.util.List;

@Dao
public interface CategoryDao {

    @Query("SELECT * FROM category ORDER BY name")
    LiveData<List<Category>> getAll();

    @Insert
    long insert(Category category);

    @Query("UPDATE category SET name = :name WHERE id = :id")
    void rename(long id, String name);

    /** Returns 0 and deletes nothing when the category still has products. */
    @Query("DELETE FROM category WHERE id = :id "
            + "AND NOT EXISTS (SELECT 1 FROM product WHERE categoryId = :id)")
    int deleteIfEmpty(long id);
}
