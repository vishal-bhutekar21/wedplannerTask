package com.example.task01.adapters;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.R;
import com.example.task01.models.Task;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * TaskAdapter handles the display of wedding planning tasks in RecyclerView
 * Supports task completion, editing, and deletion
 */
public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<Task> tasks;
    private TaskClickListener listener;
    private SimpleDateFormat dateFormat;

    public interface TaskClickListener {
        void onTaskClick(Task task);
        void onTaskCheckChanged(Task task, boolean isChecked);
        void onEditClick(Task task);
        void onDeleteClick(Task task);
    }

    public TaskAdapter(List<Task> tasks, TaskClickListener listener) {
        this.tasks = tasks;
        this.listener = listener;
        this.dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = tasks.get(position);
        holder.bind(task);
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    public class TaskViewHolder extends RecyclerView.ViewHolder {
        private CheckBox cbTaskCompleted;
        private TextView tvTaskTitle;
        private TextView tvTaskDescription;
        private TextView tvDueDate;
        private ImageButton btnEditTask;
        private ImageButton btnDeleteTask;
        private View viewPriority;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            
            cbTaskCompleted = itemView.findViewById(R.id.cb_task_completed);
            tvTaskTitle = itemView.findViewById(R.id.tv_task_title);
            tvTaskDescription = itemView.findViewById(R.id.tv_task_description);
            tvDueDate = itemView.findViewById(R.id.tv_due_date);
            btnEditTask = itemView.findViewById(R.id.btn_edit_task);
            btnDeleteTask = itemView.findViewById(R.id.btn_delete_task);
            viewPriority = itemView.findViewById(R.id.view_priority);

            setupClickListeners();
        }

        private void setupClickListeners() {
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onTaskClick(tasks.get(position));
                }
            });

            cbTaskCompleted.setOnCheckedChangeListener((buttonView, isChecked) -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    Task task = tasks.get(position);
                    listener.onTaskCheckChanged(task, isChecked);
                    updateTaskAppearance(task, isChecked);
                }
            });

            btnEditTask.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onEditClick(tasks.get(position));
                }
            });

            btnDeleteTask.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onDeleteClick(tasks.get(position));
                }
            });
        }

        public void bind(Task task) {
            // Set task data
            tvTaskTitle.setText(task.getTitle());
            tvTaskDescription.setText(task.getDescription());
            
            // Format and set due date
            Date dueDate = new Date(task.getDueDate());
            tvDueDate.setText("Due: " + dateFormat.format(dueDate));
            
            // Set completion status
            cbTaskCompleted.setOnCheckedChangeListener(null); // Temporarily remove listener
            cbTaskCompleted.setChecked(task.isCompleted());
            cbTaskCompleted.setOnCheckedChangeListener((buttonView, isChecked) -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onTaskCheckChanged(task, isChecked);
                    updateTaskAppearance(task, isChecked);
                }
            });
            
            // Update appearance based on completion status
            updateTaskAppearance(task, task.isCompleted());
            
            // Show priority indicator for overdue tasks
            updatePriorityIndicator(task);
            
            // Show description only if it's not empty
            if (task.getDescription() == null || task.getDescription().trim().isEmpty()) {
                tvTaskDescription.setVisibility(View.GONE);
            } else {
                tvTaskDescription.setVisibility(View.VISIBLE);
            }
        }

        private void updateTaskAppearance(Task task, boolean isCompleted) {
            if (isCompleted) {
                // Strike through completed tasks
                tvTaskTitle.setPaintFlags(tvTaskTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
                tvTaskDescription.setPaintFlags(tvTaskDescription.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
                
                // Reduce opacity for completed tasks
                itemView.setAlpha(0.6f);
            } else {
                // Remove strike through for pending tasks
                tvTaskTitle.setPaintFlags(tvTaskTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
                tvTaskDescription.setPaintFlags(tvTaskDescription.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
                
                // Full opacity for pending tasks
                itemView.setAlpha(1.0f);
            }
        }

        private void updatePriorityIndicator(Task task) {
            long currentTime = System.currentTimeMillis();
            long taskDueTime = task.getDueDate();
            long timeDifference = taskDueTime - currentTime;
            
            // Show priority indicator for tasks due within 3 days or overdue
            boolean showPriority = timeDifference < (3 * 24 * 60 * 60 * 1000L) && !task.isCompleted();
            
            if (showPriority) {
                viewPriority.setVisibility(View.VISIBLE);
                
                // Change color based on urgency
                if (timeDifference < 0) {
                    // Overdue - red
                    viewPriority.setBackgroundColor(itemView.getContext().getColor(R.color.error));
                } else if (timeDifference < (24 * 60 * 60 * 1000L)) {
                    // Due within 24 hours - orange
                    viewPriority.setBackgroundColor(itemView.getContext().getColor(R.color.warning));
                } else {
                    // Due within 3 days - gold
                    viewPriority.setBackgroundColor(itemView.getContext().getColor(R.color.wedding_gold));
                }
            } else {
                viewPriority.setVisibility(View.GONE);
            }
            
            // Update due date text color for overdue tasks
            if (timeDifference < 0 && !task.isCompleted()) {
                tvDueDate.setTextColor(itemView.getContext().getColor(R.color.error));
                tvDueDate.setText("Overdue: " + dateFormat.format(new Date(taskDueTime)));
            } else {
                tvDueDate.setTextColor(itemView.getContext().getColor(R.color.text_hint));
                tvDueDate.setText("Due: " + dateFormat.format(new Date(taskDueTime)));
            }
        }
    }

    public void updateTasks(List<Task> newTasks) {
        this.tasks.clear();
        this.tasks.addAll(newTasks);
        notifyDataSetChanged();
    }
}
