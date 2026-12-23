package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private final List<AndroidVersion> versions = new ArrayList<>();
    private boolean sortByName = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        fillList();

        RecyclerView list = findViewById(R.id.versionList);
        list.setLayoutManager(new LinearLayoutManager(this));
        VersionAdapter adapter = new VersionAdapter(versions);
        list.setAdapter(adapter);

        Button sortButton = findViewById(R.id.sortButton);
        sortButton.setOnClickListener(v -> {
            if (sortByName) {
                Collator collator = Collator.getInstance(Locale.US);
                versions.sort((a, b) -> collator.compare(a.codeName, b.codeName));
                sortButton.setText("Sort by version");
            } else {
                versions.sort((a, b) -> Double.compare(number(b), number(a)));
                sortButton.setText("Sort by name");
            }
            sortByName = !sortByName;
            adapter.notifyDataSetChanged();
            list.scrollToPosition(0);
        });
    }

    private double number(AndroidVersion item) {
        return Double.parseDouble(item.version.split(" ")[0]);
    }

    private void fillList() {
        add(R.drawable.donut, "Donut", "1.6");
        add(R.drawable.eclair, "Éclair", "2.0 - 2.1");
        add(R.drawable.froyo, "Froyo", "2.2 - 2.2.3");
        add(R.drawable.gingerbread, "Gingerbread", "2.3 - 2.3.7");
        add(R.drawable.honeycomb, "Honeycomb", "3.0 - 3.2.6");
        add(R.drawable.ice_cream_sandwich, "Ice Cream Sandwich", "4.0 - 4.0.4");
        add(R.drawable.jelly_bean, "Jelly Bean", "4.1 - 4.3.1");
        add(R.drawable.kitkat, "KitKat", "4.4 - 4.4.4");
        add(R.drawable.lollipop, "Lollipop", "5.0 - 5.1.1");
        add(R.drawable.marshmallow, "Marshmallow", "6.0 - 6.0.1");
        add(R.drawable.nougat, "Nougat", "7.0 - 7.1.2");
        add(R.drawable.oreo, "Oreo", "8.0 - 8.1");
    }

    private void add(int image, String name, String version) {
        versions.add(new AndroidVersion(image, name, version));
    }
}