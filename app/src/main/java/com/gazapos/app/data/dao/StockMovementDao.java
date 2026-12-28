package com.gazapos.app.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.gazapos.app.data.entity.StockMovement;

import java.util.List;

@Dao
public interface StockMovementDao {

    @Query("SELECT * FROM stock_movement WHERE productId = :productId "
            + "ORDER BY dateTime DESC, id DESC")
    LiveData<List<StockMovement>> getByProduct(long productId);

    @Insert
    long insert(StockMovement movement);
}
