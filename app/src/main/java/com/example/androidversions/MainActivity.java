package com.example.androidversions;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_SORT = "sort_mode";
    private static final int SORT_NONE = 0;
    private static final int SORT_NAME = 1;
    private static final int SORT_VERSION = 2;

    private final ArrayList<AndroidVersion> versionList = new ArrayList<>();
    private AndroidVersionAdapter adapter;
    private RecyclerView recyclerView;
    private int sortMode = SORT_NONE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        fillVersionList();

        adapter = new AndroidVersionAdapter(this, versionList);
        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        findViewById(R.id.sort_name_button).setOnClickListener(view -> sortList(SORT_NAME));
        findViewById(R.id.sort_version_button).setOnClickListener(view -> sortList(SORT_VERSION));

        if (savedInstanceState != null) {
            sortList(savedInstanceState.getInt(KEY_SORT, SORT_NONE));
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_SORT, sortMode);
    }

    private void fillVersionList() {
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

    private void add(int imageResId, String codeName, String version) {
        versionList.add(new AndroidVersion(imageResId, codeName, version));
    }

    private void sortList(int mode) {
        sortMode = mode;
        if (mode == SORT_NAME) {
            Collator collator = Collator.getInstance(Locale.ENGLISH);
            Collections.sort(versionList,
                    (a, b) -> collator.compare(a.codeName, b.codeName));
        } else if (mode == SORT_VERSION) {
            Collections.sort(versionList,
                    (a, b) -> Double.compare(b.getStartVersion(), a.getStartVersion()));
        } else {
            return;
        }
        adapter.notifyDataSetChanged();
        recyclerView.scrollToPosition(0);
    }
}
