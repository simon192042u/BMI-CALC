package com.example.bmicalc;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private ActionBarDrawerToggle toggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Navigation Drawer Setup
        drawerLayout = findViewById(R.id.drawer_layout);
        toggle = new ActionBarDrawerToggle(this, drawerLayout, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Klick auf Menü-Items
        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(item -> {
            // Hier könntest du weitere Seiten aufrufen
            drawerLayout.closeDrawers();
            return true;
        });

        // Deine bisherige Berechnungs-Logik
        android.widget.Button btn = findViewById(R.id.btn_calculate);
        android.widget.EditText editW = findViewById(R.id.edit_weight);
        android.widget.EditText editH = findViewById(R.id.edit_height);

        btn.setOnClickListener(v -> {
            String w = editW.getText().toString();
            String h = editH.getText().toString();
            if(!w.isEmpty() && !h.isEmpty()) {
                Intent intent = new Intent(this, ResultActivity.class);
                intent.putExtra("EXTRA_WEIGHT", Double.parseDouble(w));
                intent.putExtra("EXTRA_HEIGHT", Double.parseDouble(h));
                startActivity(intent);
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (toggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}