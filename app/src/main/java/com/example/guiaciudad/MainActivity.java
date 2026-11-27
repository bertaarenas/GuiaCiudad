package com.example.guiaciudad;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        ViewPager2 viewPager = findViewById(R.id.viewPager);

        viewPager.setAdapter(new PaginasAdapter(this));

        String[] titulos = {
                getString(R.string.tab_monumentos),
                getString(R.string.tab_restaurantes),
                getString(R.string.tab_ocio)
        };

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(titulos[position])
        ).attach();
    }
}