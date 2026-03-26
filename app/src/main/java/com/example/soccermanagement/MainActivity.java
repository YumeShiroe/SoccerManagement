package com.example.soccermanagement;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.example.soccermanagement.data.DataProvider;
import com.example.soccermanagement.fragments.TeamsFragment;
import com.example.soccermanagement.repository.TeamRepository;
import com.example.soccermanagement.models.Team;
import com.example.soccermanagement.iterator.TeamIterator;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        ViewPager2 viewPager = findViewById(R.id.viewPager);

        // provide fragments for each tab
        ViewPageAdapter adapter = new ViewPageAdapter(this);
        viewPager.setAdapter(adapter);

        // changing tabs
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    switch (position) {
                        case 0:
                            tab.setText("Teams");
                            break;
                        case 1:
                            tab.setText("Players");
                            break;
                        case 2:
                            tab.setText("Matches");
                            break;
                    }
                }
        ).attach();
    }
}