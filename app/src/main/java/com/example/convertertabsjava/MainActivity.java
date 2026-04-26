package com.example.convertertabsjava;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private TabLayout bioTabLayout;
    private ViewPager2 bioViewPager;
    private ViewPagerAdapter bioAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bioTabLayout = findViewById(R.id.bioTabLayout);
        bioViewPager = findViewById(R.id.bioViewPager);

        bioAdapter = new ViewPagerAdapter(this);
        bioViewPager.setAdapter(bioAdapter);

        new TabLayoutMediator(bioTabLayout, bioViewPager,
                (tab, position) -> {
                    if (position == 0)
                        tab.setText("🌡️  Thermo");
                    else
                        tab.setText("🌿  Distance");
                }
        ).attach();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_exit) {
            showExitDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onBackPressed() {
        showExitDialog();
    }

    private void showExitDialog() {
        new AlertDialog.Builder(this)
                .setTitle("🌿 Quitter Bio Converter ?")
                .setMessage("Voulez-vous vraiment fermer l'application ?")
                .setPositiveButton("Oui, quitter", (dialog, which) -> finish())
                .setNegativeButton("Rester", null)
                .show();
    }
}