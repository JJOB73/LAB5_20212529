package com.example.lab5_20212529;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab5_20212529.Adapters.CourseAdapter;
import com.example.lab5_20212529.Models.Course;
import com.example.lab5_20212529.Utils.StorageHelper;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class CoursesActivity extends AppCompatActivity implements CourseAdapter.OnCourseClickListener {

    private RecyclerView recyclerViewCourses;
    private TextView tvEmptyState;
    private CourseAdapter courseAdapter;
    private StorageHelper storageHelper;
    private List<Course> courses;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses);

        initViews();
        initStorage();
        setupRecyclerView();
        loadCourses();
        setupClickListeners();
    }

    private void initViews() {
        recyclerViewCourses = findViewById(R.id.recyclerViewCourses);
        tvEmptyState = findViewById(R.id.tvEmptyState);
    }

    private void initStorage() {
        storageHelper = new StorageHelper(this);
    }

    private void setupRecyclerView() {
        courseAdapter = new CourseAdapter(courses, this);
        recyclerViewCourses.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewCourses.setAdapter(courseAdapter);
    }

    private void loadCourses() {
        courses = storageHelper.getCourses();
        courseAdapter.updateCourses(courses);
        updateEmptyState();
    }

    private void updateEmptyState() {
        if (courses.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            recyclerViewCourses.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            recyclerViewCourses.setVisibility(View.VISIBLE);
        }
    }

    private void setupClickListeners() {
        FloatingActionButton fabAddCourse = findViewById(R.id.fabAddCourse);
        fabAddCourse.setOnClickListener(v -> {
            Intent intent = new Intent(this, CreateCourseActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public void onDeleteCourse(Course course) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar Curso")
                .setMessage("¿Estás seguro de que quieres eliminar el curso \"" + course.getName() + "\"?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    storageHelper.removeCourse(course.getId());
                    loadCourses();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCourses();
    }
}
