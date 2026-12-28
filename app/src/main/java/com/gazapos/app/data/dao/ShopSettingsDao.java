package com.gazapos.app.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Update;

import com.gazapos.app.data.entity.ShopSettings;

/** The only row is added when the database is created, so there is no insert here. */
@Dao
public interface ShopSettingsDao {

    @Query("SELECT * FROM shop_settings WHERE id = " + ShopSettings.ROW_ID)
    LiveData<ShopSettings> get();

    /** Reads once. Call it from a background thread only. */
    @Query("SELECT * FROM shop_settings WHERE id = " + ShopSettings.ROW_ID)
    ShopSettings find();

    @Update
    void update(ShopSettings settings);
}
