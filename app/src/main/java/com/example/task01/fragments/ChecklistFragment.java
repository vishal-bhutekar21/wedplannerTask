package com.example.task01.fragments;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.MainActivity;
import com.example.task01.R;
import com.example.task01.adapters.TaskAdapter;
import com.example.task01.database.DBHelper;
import com.example.task01.models.Task;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * ChecklistFragment handles the wedding planning checklist
 * Displays tasks with CRUD operations and filtering/sorting
 */
public class ChecklistFragment extends Fragment implements TaskAdapter.TaskClickListener {

    private RecyclerView rvTasks;
    private FloatingActionButton fabAddTask;
    private TextView tvWelcome, tvTaskSummary;
    private Spinner spinnerFilter, spinnerSort;
    private ProgressBar progressBar;
    private View layoutEmpty;
    private MaterialButton btnAddFirstTask;

    private TaskAdapter taskAdapter;
    private List<Task> allTasks;
    private List<Task> filteredTasks;
    private DBHelper dbHelper;

    private static final String[] FILTER_OPTIONS = {"All Tasks", "Pending", "Completed"};
    private static final String[] SORT_OPTIONS = {"By Date", "By Status", "By Title"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_checklist, container, false);
        
        initViews(view);
        initDatabase();
        setupRecyclerView();
        setupSpinners();
        setupClickListeners();
        loadTasks();
        
        return view;
    }

    private void initViews(View view) {
        rvTasks = view.findViewById(R.id.rv_tasks);
        fabAddTask = view.findViewById(R.id.fab_add_task);
        tvWelcome = view.findViewById(R.id.tv_welcome);
        tvTaskSummary = view.findViewById(R.id.tv_task_summary);
        spinnerFilter = view.findViewById(R.id.spinner_filter);
        spinnerSort = view.findViewById(R.id.spinner_sort);
        progressBar = view.findViewById(R.id.progress_bar);
        layoutEmpty = view.findViewById(R.id.layout_empty);
        btnAddFirstTask = view.findViewById(R.id.btn_add_first_task);

        allTasks = new ArrayList<>();
        filteredTasks = new ArrayList<>();
    }

    private void initDatabase() {
        dbHelper = new DBHelper(requireContext());
    }

    private void setupRecyclerView() {
        taskAdapter = new TaskAdapter(filteredTasks, this);
        rvTasks.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvTasks.setAdapter(taskAdapter);

        // Setup swipe to delete
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                Task task = filteredTasks.get(position);
                deleteTask(task);
            }
        });
        itemTouchHelper.attachToRecyclerView(rvTasks);
    }

    private void setupSpinners() {
        // Filter spinner
        ArrayAdapter<String> filterAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, FILTER_OPTIONS);
        filterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilter.setAdapter(filterAdapter);
        spinnerFilter.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                filterTasks(position);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // Sort spinner
        ArrayAdapter<String> sortAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, SORT_OPTIONS);
        sortAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(sortAdapter);
        spinnerSort.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                sortTasks(position);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void setupClickListeners() {
        fabAddTask.setOnClickListener(v -> showAddTaskDialog());
        btnAddFirstTask.setOnClickListener(v -> showAddTaskDialog());
    }

    private void loadTasks() {
        showProgress(true);
        
        new Thread(() -> {
            try {
                Thread.sleep(500); // Simulate loading
                
                int userId = getCurrentUserId();
                List<Task> tasks = dbHelper.getAllTasks(userId);
                
                requireActivity().runOnUiThread(() -> {
                    showProgress(false);
                    allTasks.clear();
                    allTasks.addAll(tasks);
                    filterTasks(spinnerFilter.getSelectedItemPosition());
                    updateTaskSummary();
                });
                
            } catch (InterruptedException e) {
                requireActivity().runOnUiThread(() -> {
                    showProgress(false);
                    Toast.makeText(requireContext(), "Error loading tasks", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private void filterTasks(int filterType) {
        filteredTasks.clear();
        
        switch (filterType) {
            case 0: // All Tasks
                filteredTasks.addAll(allTasks);
                break;
            case 1: // Pending
                for (Task task : allTasks) {
                    if (!task.isCompleted()) {
                        filteredTasks.add(task);
                    }
                }
                break;
            case 2: // Completed
                for (Task task : allTasks) {
                    if (task.isCompleted()) {
                        filteredTasks.add(task);
                    }
                }
                break;
        }
        
        sortTasks(spinnerSort.getSelectedItemPosition());
        updateEmptyState();
    }

    private void sortTasks(int sortType) {
        switch (sortType) {
            case 0: // By Date
                Collections.sort(filteredTasks, new Comparator<Task>() {
                    @Override
                    public int compare(Task t1, Task t2) {
                        return Long.compare(t1.getDueDate(), t2.getDueDate());
                    }
                });
                break;
            case 1: // By Status
                Collections.sort(filteredTasks, new Comparator<Task>() {
                    @Override
                    public int compare(Task t1, Task t2) {
                        return Boolean.compare(t1.isCompleted(), t2.isCompleted());
                    }
                });
                break;
            case 2: // By Title
                Collections.sort(filteredTasks, new Comparator<Task>() {
                    @Override
                    public int compare(Task t1, Task t2) {
                        return t1.getTitle().compareToIgnoreCase(t2.getTitle());
                    }
                });
                break;
        }
        
        taskAdapter.notifyDataSetChanged();
    }

    private void showAddTaskDialog() {
        showTaskDialog(null);
    }

    private void showTaskDialog(Task existingTask) {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_task, null);
        
        TextInputEditText etTitle = dialogView.findViewById(R.id.et_task_title);
        TextInputEditText etDescription = dialogView.findViewById(R.id.et_task_description);
        MaterialButton btnSelectDate = dialogView.findViewById(R.id.btn_select_date);
        TextView tvSelectedDate = dialogView.findViewById(R.id.tv_selected_date);
        
        Calendar selectedDate = Calendar.getInstance();
        
        if (existingTask != null) {
            etTitle.setText(existingTask.getTitle());
            etDescription.setText(existingTask.getDescription());
            selectedDate.setTimeInMillis(existingTask.getDueDate());
            updateDateDisplay(tvSelectedDate, selectedDate);
        } else {
            selectedDate.add(Calendar.DAY_OF_MONTH, 7); // Default to 1 week from now
            updateDateDisplay(tvSelectedDate, selectedDate);
        }
        
        btnSelectDate.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                requireContext(),
                (view, year, month, dayOfMonth) -> {
                    selectedDate.set(year, month, dayOfMonth);
                    updateDateDisplay(tvSelectedDate, selectedDate);
                },
                selectedDate.get(Calendar.YEAR),
                selectedDate.get(Calendar.MONTH),
                selectedDate.get(Calendar.DAY_OF_MONTH)
            );
            datePickerDialog.show();
        });
        
        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle(existingTask == null ? "Add Task" : "Edit Task")
                .setView(dialogView)
                .setPositiveButton("Save", (d, which) -> {
                    String title = etTitle.getText().toString().trim();
                    String description = etDescription.getText().toString().trim();
                    
                    if (title.isEmpty()) {
                        Toast.makeText(requireContext(), "Please enter a task title", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    if (existingTask == null) {
                        addTask(title, description, selectedDate.getTimeInMillis());
                    } else {
                        existingTask.setTitle(title);
                        existingTask.setDescription(description);
                        existingTask.setDueDate(selectedDate.getTimeInMillis());
                        updateTask(existingTask);
                    }
                })
                .setNegativeButton("Cancel", null)
                .create();
        
        dialog.show();
    }

    private void updateDateDisplay(TextView tvDate, Calendar calendar) {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        tvDate.setText("Due: " + sdf.format(calendar.getTime()));
    }

    private void addTask(String title, String description, long dueDate) {
        Task newTask = new Task(title, description, dueDate, false, getCurrentUserId());
        
        new Thread(() -> {
            long result = dbHelper.insertTask(newTask);
            
            requireActivity().runOnUiThread(() -> {
                if (result != -1) {
                    Toast.makeText(requireContext(), getString(R.string.task_added), Toast.LENGTH_SHORT).show();
                    loadTasks();
                } else {
                    Toast.makeText(requireContext(), getString(R.string.error_occurred), Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }

    private void updateTask(Task task) {
        new Thread(() -> {
            int result = dbHelper.updateTask(task);
            
            requireActivity().runOnUiThread(() -> {
                if (result > 0) {
                    Toast.makeText(requireContext(), getString(R.string.task_updated), Toast.LENGTH_SHORT).show();
                    loadTasks();
                } else {
                    Toast.makeText(requireContext(), getString(R.string.error_occurred), Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }

    private void deleteTask(Task task) {
        new Thread(() -> {
            int result = dbHelper.deleteTask(task.getId());
            
            requireActivity().runOnUiThread(() -> {
                if (result > 0) {
                    Toast.makeText(requireContext(), getString(R.string.task_deleted), Toast.LENGTH_SHORT).show();
                    loadTasks();
                } else {
                    Toast.makeText(requireContext(), getString(R.string.error_occurred), Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }

    private void updateTaskSummary() {
        int completedTasks = 0;
        for (Task task : allTasks) {
            if (task.isCompleted()) {
                completedTasks++;
            }
        }
        
        String summary = completedTasks + " of " + allTasks.size() + " tasks completed";
        tvTaskSummary.setText(summary);
    }

    private void updateEmptyState() {
        boolean isEmpty = filteredTasks.isEmpty();
        layoutEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        rvTasks.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    private void showProgress(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    private int getCurrentUserId() {
        if (getActivity() instanceof MainActivity) {
            return ((MainActivity) getActivity()).getCurrentUserId();
        }
        return -1;
    }

    // TaskAdapter.TaskClickListener implementation
    @Override
    public void onTaskClick(Task task) {
        showTaskDialog(task);
    }

    @Override
    public void onTaskCheckChanged(Task task, boolean isChecked) {
        task.setCompleted(isChecked);
        updateTask(task);
    }

    @Override
    public void onEditClick(Task task) {
        showTaskDialog(task);
    }

    @Override
    public void onDeleteClick(Task task) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Task")
                .setMessage("Are you sure you want to delete this task?")
                .setPositiveButton("Delete", (dialog, which) -> deleteTask(task))
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
