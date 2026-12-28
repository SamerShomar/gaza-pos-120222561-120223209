package com.gazapos.app.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.gazapos.app.data.entity.Payment;

import java.util.List;

@Dao
public interface PaymentDao {

    @Query("SELECT * FROM payment WHERE invoiceId = :invoiceId ORDER BY id")
    LiveData<List<Payment>> getByInvoice(long invoiceId);

    /** The payments a customer made on their debt, for the Payments tab. */
    @Query("SELECT * FROM payment WHERE customerId = :customerId AND type = 'DEBT_PAYMENT' "
            + "ORDER BY dateTime DESC, id DESC")
    LiveData<List<Payment>> getDebtPayments(long customerId);

    /** The part of an invoice that was sold on debt, or 0. */
    @Query("SELECT COALESCE(SUM(amount), 0) FROM payment "
            + "WHERE invoiceId = :invoiceId AND method = 'DEBT'")
    long findDebtPart(long invoiceId);

    @Insert
    long insert(Payment payment);

    @Insert
    void insertAll(List<Payment> payments);
}
