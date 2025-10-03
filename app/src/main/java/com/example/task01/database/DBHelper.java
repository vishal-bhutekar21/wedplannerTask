package com.example.task01.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.example.task01.models.Task;
import com.example.task01.models.User;
import com.example.task01.models.Venue;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/**
 * Database helper class for Wedding Planner App
 * Handles SQLite database operations for users, tasks, and venues
 */
public class DBHelper extends SQLiteOpenHelper {
    private static final String TAG = "DBHelper";
    private static final String DATABASE_NAME = "WeddingPlannerDB";
    private static final int DATABASE_VERSION = 1;

    // Table names
    private static final String USERS_TABLE = "users";
    private static final String TASKS_TABLE = "tasks";
    private static final String VENUES_TABLE = "venues";

    // Users table columns
    private static final String USER_ID = "id";
    private static final String USER_EMAIL = "email";
    private static final String USER_MOBILE = "mobile";
    private static final String USER_PASSWORD = "password";

    // Tasks table columns
    private static final String TASK_ID = "id";
    private static final String TASK_TITLE = "title";
    private static final String TASK_DESCRIPTION = "description";
    private static final String TASK_DUE_DATE = "due_date";
    private static final String TASK_IS_COMPLETED = "is_completed";
    private static final String TASK_USER_ID = "user_id";

    // Venues table columns
    private static final String VENUE_ID = "id";
    private static final String VENUE_NAME = "name";
    private static final String VENUE_LOCATION = "location";
    private static final String VENUE_PRICE_MIN = "price_min";
    private static final String VENUE_PRICE_MAX = "price_max";
    private static final String VENUE_CAPACITY = "capacity";
    private static final String VENUE_IMAGE_RES = "image_res";
    private static final String VENUE_DESCRIPTION = "description";
    private static final String VENUE_RATING = "rating";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create users table
        String createUsersTable = "CREATE TABLE " + USERS_TABLE + " (" +
                USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                USER_EMAIL + " TEXT UNIQUE, " +
                USER_MOBILE + " TEXT UNIQUE, " +
                USER_PASSWORD + " TEXT)";

        // Create tasks table
        String createTasksTable = "CREATE TABLE " + TASKS_TABLE + " (" +
                TASK_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                TASK_TITLE + " TEXT, " +
                TASK_DESCRIPTION + " TEXT, " +
                TASK_DUE_DATE + " INTEGER, " +
                TASK_IS_COMPLETED + " INTEGER DEFAULT 0, " +
                TASK_USER_ID + " INTEGER, " +
                "FOREIGN KEY(" + TASK_USER_ID + ") REFERENCES " + USERS_TABLE + "(" + USER_ID + "))";

        // Create venues table
        String createVenuesTable = "CREATE TABLE " + VENUES_TABLE + " (" +
                VENUE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                VENUE_NAME + " TEXT, " +
                VENUE_LOCATION + " TEXT, " +
                VENUE_PRICE_MIN + " INTEGER, " +
                VENUE_PRICE_MAX + " INTEGER, " +
                VENUE_CAPACITY + " INTEGER, " +
                VENUE_IMAGE_RES + " INTEGER, " +
                VENUE_DESCRIPTION + " TEXT, " +
                VENUE_RATING + " REAL)";

        db.execSQL(createUsersTable);
        db.execSQL(createTasksTable);
        db.execSQL(createVenuesTable);

        Log.d(TAG, "Database tables created successfully");

        // Insert sample data
        insertSampleData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + USERS_TABLE);
        db.execSQL("DROP TABLE IF EXISTS " + TASKS_TABLE);
        db.execSQL("DROP TABLE IF EXISTS " + VENUES_TABLE);
        onCreate(db);
    }

    // Hash password using MD5 (Note: For prototype only, use bcrypt in production)
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashBytes = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            Log.e(TAG, "Error hashing password", e);
            return password; // Fallback to plain text (not recommended)
        }
    }

    // User operations
    public long insertUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(USER_EMAIL, user.getEmail());
        values.put(USER_MOBILE, user.getMobile());
        values.put(USER_PASSWORD, hashPassword(user.getPassword()));

        long result = db.insert(USERS_TABLE, null, values);
        db.close();
        return result;
    }

    public User getUser(String identifier) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + USERS_TABLE + " WHERE " + USER_EMAIL + " = ? OR " + USER_MOBILE + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{identifier, identifier});

        User user = null;
        if (cursor.moveToFirst()) {
            user = new User(
                    cursor.getInt(cursor.getColumnIndexOrThrow(USER_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(USER_EMAIL)),
                    cursor.getString(cursor.getColumnIndexOrThrow(USER_MOBILE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(USER_PASSWORD))
            );
        }
        cursor.close();
        db.close();
        return user;
    }

    public boolean validateLogin(String identifier, String password) {
        User user = getUser(identifier);
        if (user != null) {
            return user.getPassword().equals(hashPassword(password));
        }
        return false;
    }

    public boolean userExists(String email, String mobile) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT 1 FROM " + USERS_TABLE + " WHERE " + USER_EMAIL + " = ? OR " + USER_MOBILE + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{email, mobile});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    // Task operations
    public long insertTask(Task task) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TASK_TITLE, task.getTitle());
        values.put(TASK_DESCRIPTION, task.getDescription());
        values.put(TASK_DUE_DATE, task.getDueDate());
        values.put(TASK_IS_COMPLETED, task.isCompleted() ? 1 : 0);
        values.put(TASK_USER_ID, task.getUserId());

        long result = db.insert(TASKS_TABLE, null, values);
        db.close();
        return result;
    }

    public int updateTask(Task task) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TASK_TITLE, task.getTitle());
        values.put(TASK_DESCRIPTION, task.getDescription());
        values.put(TASK_DUE_DATE, task.getDueDate());
        values.put(TASK_IS_COMPLETED, task.isCompleted() ? 1 : 0);

        int result = db.update(TASKS_TABLE, values, TASK_ID + " = ?", new String[]{String.valueOf(task.getId())});
        db.close();
        return result;
    }

    public int deleteTask(int taskId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TASKS_TABLE, TASK_ID + " = ?", new String[]{String.valueOf(taskId)});
        db.close();
        return result;
    }

    public List<Task> getAllTasks(int userId) {
        List<Task> tasks = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TASKS_TABLE + " WHERE " + TASK_USER_ID + " = ? ORDER BY " + TASK_DUE_DATE + " ASC";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            do {
                Task task = new Task(
                        cursor.getInt(cursor.getColumnIndexOrThrow(TASK_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(TASK_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(TASK_DESCRIPTION)),
                        cursor.getLong(cursor.getColumnIndexOrThrow(TASK_DUE_DATE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(TASK_IS_COMPLETED)) == 1,
                        cursor.getInt(cursor.getColumnIndexOrThrow(TASK_USER_ID))
                );
                tasks.add(task);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return tasks;
    }

    // Venue operations
    public List<Venue> getAllVenues() {
        List<Venue> venues = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + VENUES_TABLE + " ORDER BY " + VENUE_RATING + " DESC";
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Venue venue = new Venue(
                        cursor.getInt(cursor.getColumnIndexOrThrow(VENUE_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(VENUE_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(VENUE_LOCATION)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(VENUE_PRICE_MIN)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(VENUE_PRICE_MAX)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(VENUE_CAPACITY)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(VENUE_IMAGE_RES)),
                        cursor.getString(cursor.getColumnIndexOrThrow(VENUE_DESCRIPTION)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(VENUE_RATING))
                );
                venues.add(venue);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return venues;
    }

    private void insertSampleData(SQLiteDatabase db) {
        // Insert sample tasks (will be associated with users later)
        insertSampleTasks(db);
        
        // Insert sample venues
        insertSampleVenues(db);
    }

    private void insertSampleTasks(SQLiteDatabase db) {
        long currentTime = System.currentTimeMillis();
        long oneWeek = 7 * 24 * 60 * 60 * 1000L;
        long twoWeeks = 14 * 24 * 60 * 60 * 1000L;
        long oneMonth = 30 * 24 * 60 * 60 * 1000L;

        String[][] sampleTasks = {
                {"Venue Booking", "Book the perfect wedding venue", String.valueOf(currentTime + oneWeek)},
                {"Send Invitations", "Design and send wedding invitations", String.valueOf(currentTime + twoWeeks)},
                {"Choose Wedding Dress", "Find and purchase the perfect wedding dress", String.valueOf(currentTime + oneMonth)},
                {"Book Photographer", "Hire professional wedding photographer", String.valueOf(currentTime + oneWeek)},
                {"Plan Menu", "Decide on wedding reception menu", String.valueOf(currentTime + twoWeeks)},
                {"Book DJ/Band", "Arrange music for wedding ceremony and reception", String.valueOf(currentTime + oneMonth)},
                {"Wedding Cake", "Order custom wedding cake", String.valueOf(currentTime + twoWeeks)},
                {"Flower Arrangements", "Choose and order wedding flowers", String.valueOf(currentTime + oneWeek)}
        };

        for (String[] task : sampleTasks) {
            ContentValues values = new ContentValues();
            values.put(TASK_TITLE, task[0]);
            values.put(TASK_DESCRIPTION, task[1]);
            values.put(TASK_DUE_DATE, Long.parseLong(task[2]));
            values.put(TASK_IS_COMPLETED, 0);
            values.put(TASK_USER_ID, 1); // Default user ID, will be updated when user logs in
            db.insert(TASKS_TABLE, null, values);
        }
    }

    private void insertSampleVenues(SQLiteDatabase db) {
        String[][] sampleVenues = {
                {"Grand Ballroom", "New York, NY", "8000", "15000", "300", "Elegant ballroom with crystal chandeliers", "4.8"},
                {"Garden Paradise", "Los Angeles, CA", "5000", "10000", "200", "Beautiful outdoor garden venue", "4.6"},
                {"Royal Palace Hall", "Chicago, IL", "10000", "20000", "500", "Luxurious palace-style venue", "4.9"},
                {"Beachside Resort", "Miami, FL", "6000", "12000", "250", "Stunning beachfront wedding venue", "4.7"},
                {"Mountain View Lodge", "Denver, CO", "4000", "8000", "150", "Rustic lodge with mountain views", "4.5"},
                {"Historic Mansion", "Boston, MA", "7000", "14000", "180", "Charming historic mansion venue", "4.6"},
                {"Modern Loft", "Seattle, WA", "5500", "11000", "120", "Contemporary urban loft space", "4.4"},
                {"Country Club", "Dallas, TX", "6500", "13000", "280", "Elegant country club with golf course views", "4.7"},
                {"Vineyard Estate", "Napa Valley, CA", "9000", "18000", "220", "Romantic vineyard wedding venue", "4.9"},
                {"Lakeside Pavilion", "Orlando, FL", "4500", "9000", "160", "Scenic lakeside venue with pavilion", "4.5"}
        };

        for (String[] venue : sampleVenues) {
            ContentValues values = new ContentValues();
            values.put(VENUE_NAME, venue[0]);
            values.put(VENUE_LOCATION, venue[1]);
            values.put(VENUE_PRICE_MIN, Integer.parseInt(venue[2]));
            values.put(VENUE_PRICE_MAX, Integer.parseInt(venue[3]));
            values.put(VENUE_CAPACITY, Integer.parseInt(venue[4]));
            values.put(VENUE_IMAGE_RES, android.R.drawable.ic_menu_gallery); // Default image
            values.put(VENUE_DESCRIPTION, venue[5]);
            values.put(VENUE_RATING, Float.parseFloat(venue[6]));
            db.insert(VENUES_TABLE, null, values);
        }
    }
}
