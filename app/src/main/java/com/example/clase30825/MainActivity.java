package com.example.clase30825;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity implements HobbyAdapter.HobbyListener {

    private static final int REQ_ADD_EDIT = 100;
    private HobbyDao hobbyDao;
    private HobbyAdapter adapter;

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

        hobbyDao = new HobbyDao(this);

        RecyclerView rv = findViewById(R.id.recycler);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HobbyAdapter(this);
        rv.setAdapter(adapter);

        FloatingActionButton fab = findViewById(R.id.fab_add);
        fab.setOnClickListener(v -> {
            Intent i = new Intent(this, HobbyFormActivity.class);
            startActivityForResult(i, REQ_ADD_EDIT);
        });

        loadHobbies();
    }

    private void loadHobbies() {
        List<Hobby> list = hobbyDao.getAll();
        adapter.setItems(list);
    }

    @Override
    public void onEdit(Hobby hobby) {
        Intent i = new Intent(this, HobbyFormActivity.class);
        i.putExtra("hobby_id", hobby.getId());
        startActivityForResult(i, REQ_ADD_EDIT);
    }

    @Override
    public void onDelete(Hobby hobby) {
        hobbyDao.delete(hobby.getId());
        loadHobbies();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_ADD_EDIT) {
            loadHobbies();
        }
    }
}