package com.example.clase30825;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

public class HobbyFormActivity extends AppCompatActivity {

    private static final String TAG = "HobbyFormActivity";
    private EditText etNombre;
    private Spinner spDificultad;
    private HobbyDao hobbyDao;
    private long editingId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hobby_form);

        etNombre = findViewById(R.id.etNombre);
        spDificultad = findViewById(R.id.spDificultad);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnCancel = findViewById(R.id.btnCancel);

        hobbyDao = new HobbyDao(this);

        String[] niveles = new String[]{"Fácil", "Medio", "Difícil"};
        spDificultad.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, niveles));

        if (getIntent() != null && getIntent().hasExtra("hobby_id")) {
            editingId = getIntent().getLongExtra("hobby_id", -1);
            if (editingId != -1) {
                Hobby h = hobbyDao.getById(editingId);
                if (h != null) {
                    etNombre.setText(h.getNombre());
                    // seleccionar spinner
                    for (int i = 0; i < niveles.length; i++) {
                        if (niveles[i].equals(h.getDificultad())) {
                            spDificultad.setSelection(i);
                            break;
                        }
                    }
                }
            }
        }

        btnSave.setOnClickListener(v -> save());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void save() {
        String nombre = etNombre.getText().toString().trim();
        String dificultad = spDificultad.getSelectedItem() != null ? spDificultad.getSelectedItem().toString() : "Fácil";

        if (TextUtils.isEmpty(nombre)) {
            etNombre.setError("El nombre no puede quedar vacío");
            return;
        }

        Hobby h = new Hobby();
        h.setNombre(nombre);
        h.setDificultad(dificultad);

        try {
            if (editingId == -1) {
                long id = hobbyDao.insert(h);
                if (id == -1) {
                    Toast.makeText(this, "Error al agregar hobby", Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "Insert returned -1");
                    return;
                }
                Toast.makeText(this, "Hobby agregado", Toast.LENGTH_SHORT).show();
            } else {
                h.setId(editingId);
                int rows = hobbyDao.update(h);
                if (rows <= 0) {
                    Toast.makeText(this, "Error al actualizar hobby", Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "Update affected rows: " + rows);
                    return;
                }
                Toast.makeText(this, "Hobby actualizado", Toast.LENGTH_SHORT).show();
            }
            setResult(RESULT_OK);
            finish();
        } catch (Exception e) {
            Log.e(TAG, "Error guardando hobby", e);
            Toast.makeText(this, "Ocurrió un error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
