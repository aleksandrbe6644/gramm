package org.telegram.messenger.asiosgram;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import org.telegram.messenger.ApplicationLoader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AsiosgramDatabase extends SQLiteOpenHelper {
    public static final String TABLE = "saved_messages";
    private static AsiosgramDatabase instance;

    public static AsiosgramDatabase getInstance() {
        if (instance == null) {
            instance = new AsiosgramDatabase(ApplicationLoader.applicationContext);
        }
        return instance;
    }

    private AsiosgramDatabase(Context context) {
        super(context, "asiosgram.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "dialog_id INTEGER, " +
                "message_id INTEGER, " +
                "type TEXT, " +
                "old_text TEXT, " +
                "new_text TEXT, " +
                "media_path TEXT, " +
                "encrypted INTEGER DEFAULT 0, " +
                "date INTEGER, " +
                "from_id INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {}

    public void insert(long dialogId, int messageId, String type, String oldText, String newText,
                       String mediaPath, boolean encrypted, long fromId) {
        ContentValues cv = new ContentValues();
        cv.put("dialog_id", dialogId);
        cv.put("message_id", messageId);
        cv.put("type", type);
        cv.put("old_text", oldText);
        cv.put("new_text", newText);
        cv.put("media_path", mediaPath);
        cv.put("encrypted", encrypted ? 1 : 0);
        cv.put("date", System.currentTimeMillis());
        cv.put("from_id", fromId);
        getWritableDatabase().insert(TABLE, null, cv);
    }

    public List<Map<String, Object>> getSaved(Long dialogId) {
        List<Map<String, Object>> result = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String selection = dialogId != null ? "dialog_id = ?" : null;
        String[] args = dialogId != null ? new String[]{String.valueOf(dialogId)} : null;
        try (Cursor c = db.query(TABLE, null, selection, args, null, null, "date DESC")) {
            while (c.moveToNext()) {
                Map<String, Object> row = new HashMap<>();
                row.put("id", c.getLong(0));
                row.put("dialog_id", c.getLong(1));
                row.put("message_id", c.getInt(2));
                row.put("type", c.getString(3));
                row.put("old_text", c.getString(4));
                row.put("new_text", c.getString(5));
                row.put("media_path", c.getString(6));
                row.put("encrypted", c.getInt(7) == 1);
                row.put("date", c.getLong(8));
                row.put("from_id", c.getLong(9));
                result.add(row);
            }
        }
        return result;
    }
}
