package com.example.lab5_20212529;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab5_20212529.Models.Course;
import com.example.lab5_20212529.Utils.StorageHelper;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;

public class CreateCourseActivity extends AppCompatActivity {

    private TextInputEditText etCourseName, etFrequencyNumber;
    private AutoCompleteTextView actvCategory, actvFrequencyType;
    private Button btnSelectDate, btnSelectTime;
    private TextView tvSelectedDateTime;
    private StorageHelper storageHelper;
    private Calendar selectedDateTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_course);

        initViews();
        initStorage();
        setupCategorySpinner();
        setupFrequencyTypeSpinner();
        setupClickListeners();
        initDateTime();
    }

    private void initViews() {
        etCourseName = findViewById(R.id.etCourseName);
        etFrequencyNumber = findViewById(R.id.etFrequencyNumber);
        actvCategory = findViewById(R.id.actvCategory);
        actvFrequencyType = findViewById(R.id.actvFrequencyType);
        btnSelectDate = findViewById(R.id.btnSelectDate);
        btnSelectTime = findViewById(R.id.btnSelectTime);
        tvSelectedDateTime = findViewById(R.id.tvSelectedDateTime);
    }

    private void initStorage() {
        storageHelper = new StorageHelper(this);
    }

    private void setupCategorySpinner() {
        String[] categories = {"Laboratorio", "Clase", "Examen", "Practica calificada", "Practica dirigida"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, categories);
        actvCategory.setAdapter(adapter);
        actvCategory.setThreshold(0);
        actvCategory.setOnClickListener(v -> {
            if (actvCategory.getAdapter() != null) {
                actvCategory.showDropDown();
            }
        });
        actvCategory.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                actvCategory.showDropDown();
            }
        });
    }

    private void setupFrequencyTypeSpinner() {
        String[] frequencyTypes = {"horas", "días"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, frequencyTypes);
        actvFrequencyType.setAdapter(adapter);
        actvFrequencyType.setThreshold(0);
        actvFrequencyType.setOnClickListener(v -> {
            if (actvFrequencyType.getAdapter() != null) {
                actvFrequencyType.showDropDown();
            }
        });
        actvFrequencyType.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                actvFrequencyType.showDropDown();
            }
        });
    }

    private void initDateTime() {
        selectedDateTime = Calendar.getInstance();
        updateDateTimeDisplay();
    }

    private void setupClickListeners() {
        btnSelectDate.setOnClickListener(v -> showDatePicker());
        btnSelectTime.setOnClickListener(v -> showTimePicker());

        findViewById(R.id.btnSaveCourse).setOnClickListener(v -> saveCourse());
    }

    private void showDatePicker() {
        Calendar calendar = selectedDateTime != null ? selectedDateTime : Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    if (selectedDateTime == null) {
                        selectedDateTime = Calendar.getInstance();
                    }
                    selectedDateTime.set(Calendar.YEAR, year);
                    selectedDateTime.set(Calendar.MONTH, month);
                    selectedDateTime.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                    updateDateTimeDisplay();
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void showTimePicker() {
        Calendar calendar = selectedDateTime != null ? selectedDateTime : Calendar.getInstance();
        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minute) -> {
                    if (selectedDateTime == null) {
                        selectedDateTime = Calendar.getInstance();
                    }
                    selectedDateTime.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    selectedDateTime.set(Calendar.MINUTE, minute);
                    updateDateTimeDisplay();
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true);
        timePickerDialog.show();
    }

    private void updateDateTimeDisplay() {
        if (selectedDateTime != null) {
            String dateTime = String.format("%02d/%02d/%04d %02d:%02d",
                    selectedDateTime.get(Calendar.DAY_OF_MONTH),
                    selectedDateTime.get(Calendar.MONTH) + 1,
                    selectedDateTime.get(Calendar.YEAR),
                    selectedDateTime.get(Calendar.HOUR_OF_DAY),
                    selectedDateTime.get(Calendar.MINUTE));
            tvSelectedDateTime.setText(dateTime);
        } else {
            tvSelectedDateTime.setText("No seleccionada");
        }
    }

    private void saveCourse() {
        try {
            String courseName = etCourseName.getText().toString().trim();
            String category = actvCategory.getText().toString().trim();
            String frequencyNumberText = etFrequencyNumber.getText().toString().trim();
            String frequencyType = actvFrequencyType.getText().toString().trim();

            if (TextUtils.isEmpty(courseName)) {
                etCourseName.setError("El nombre del curso es obligatorio");
                return;
            }

            if (TextUtils.isEmpty(category)) {
                actvCategory.setError("La categoría es obligatoria");
                return;
            }

            if (TextUtils.isEmpty(frequencyNumberText)) {
                etFrequencyNumber.setError("La frecuencia es obligatoria");
                return;
            }

            if (TextUtils.isEmpty(frequencyType)) {
                actvFrequencyType.setError("El tipo de frecuencia es obligatorio");
                return;
            }

            // Validar que la frecuencia sea un número válido
            int frequencyNumber;
            try {
                frequencyNumber = Integer.parseInt(frequencyNumberText);
                if (frequencyNumber <= 0) {
                    etFrequencyNumber.setError("La frecuencia debe ser mayor a 0");
                    return;
                }
            } catch (NumberFormatException e) {
                etFrequencyNumber.setError("Ingresa un número válido");
                return;
            }

            if (selectedDateTime == null) {
                Toast.makeText(this, "Por favor selecciona la fecha y hora de la próxima sesión", Toast.LENGTH_SHORT).show();
                return;
            }

            String frequency = frequencyNumber + " " + frequencyType;
            Course course = new Course(courseName, category, frequency, selectedDateTime);
            storageHelper.addCourse(course);

            Toast.makeText(this, "Curso guardado exitosamente", Toast.LENGTH_SHORT).show();
            finish();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error al guardar el curso: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
