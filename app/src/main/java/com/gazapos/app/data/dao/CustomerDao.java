package com.gazapos.app.data.dao;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.gazapos.app.data.entity.Customer;

import java.util.List;

@Dao
public interface CustomerDao {

    @Query("SELECT * FROM customer ORDER BY name")
    LiveData<List<Customer>> getAll();

    @Query("SELECT * FROM customer WHERE debtBalance > 0 ORDER BY debtBalance DESC, name")
    LiveData<List<Customer>> getDebtors();

    @Query("SELECT * FROM customer WHERE id = :id")
    LiveData<Customer> getById(long id);

    /** Reads once. Call it from a background thread only. */
    @Query("SELECT * FROM customer WHERE id = :id")
    Customer findById(long id);

    /** Reads once. Used to schedule the reminders again after the phone restarts. */
    @Query("SELECT * FROM customer WHERE reminderDate IS NOT NULL")
    List<Customer> findWithReminder();

    @Insert
    long insert(Customer customer);

    @Query("UPDATE customer SET name = :name, phone = :phone, notes = :notes WHERE id = :id")
    void updateDetails(long id, String name, String phone, @Nullable String notes);

    /** Adds to the balance. Pass a negative amount to reverse the debt of a returned invoice. */
    @Query("UPDATE customer SET debtBalance = debtBalance + :amount WHERE id = :id")
    void changeDebt(long id, long amount);

    /** Returns 0 and changes nothing when the amount is larger than the debt. */
    @Query("UPDATE customer SET debtBalance = debtBalance - :amount "
            + "WHERE id = :id AND debtBalance >= :amount")
    int payDebt(long id, long amount);

    @Query("UPDATE customer SET reminderDate = :reminderDate WHERE id = :id")
    void setReminderDate(long id, @Nullable Long reminderDate);

    /** Returns 0 and deletes nothing when the customer has a balance. */
    @Query("DELETE FROM customer WHERE id = :id AND debtBalance = 0")
    int deleteIfNoBalance(long id);
}
