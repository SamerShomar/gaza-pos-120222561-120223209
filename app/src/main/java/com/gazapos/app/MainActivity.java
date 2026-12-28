package com.gazapos.app;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.gazapos.app.data.AppDatabase;

/** Phase 1: shows that the database opens and can be read. The real screens come in phase 2. */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvStatus = findViewById(R.id.tvStatus);
        AppDatabase.getInstance(this).shopSettingsDao().get().observe(this, settings -> {
            if (settings != null) {
                tvStatus.setText(R.string.db_ready);
            }
        });
    }
}
