package com.example.lab5_20212529.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab5_20212529.Models.Course;
import com.example.lab5_20212529.R;
import android.widget.ImageButton;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private List<Course> courses;
    private OnCourseClickListener listener;

    public interface OnCourseClickListener {
        void onDeleteCourse(Course course);
    }

    public CourseAdapter(List<Course> courses, OnCourseClickListener listener) {
        this.courses = courses;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courses.get(position);
        holder.bind(course);
    }

    @Override
    public int getItemCount() {
        return courses.size();
    }

    public void updateCourses(List<Course> newCourses) {
        this.courses = newCourses;
        notifyDataSetChanged();
    }

    class CourseViewHolder extends RecyclerView.ViewHolder {
        private TextView tvCourseName, tvCategory, tvFrequency, tvNextSession;
        private ImageButton btnDelete;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCourseName = itemView.findViewById(R.id.tvCourseName);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvFrequency = itemView.findViewById(R.id.tvFrequency);
            tvNextSession = itemView.findViewById(R.id.tvNextSession);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }

        public void bind(Course course) {
            tvCourseName.setText(course.getName());
            tvCategory.setText(course.getCategory());
            tvFrequency.setText("Frecuencia: " + course.getFrequency());
            tvNextSession.setText("Próxima sesión: " + course.getFormattedNextSession());

            btnDelete.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onDeleteCourse(course);
                }
            });
        }
    }
}
