package mobilehacking.kr.minishop;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class FlagDatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "flags.db";
    private static final int DB_VERSION = 2;

    private static final String TABLE_FLAGS = "flags";
    private static final String COL_ID = "id";
    private static final String COL_HASH = "flag_hash";
    private static final String COL_PAYLOAD = "payload";

    public static final int FLAG_STATIC = 1;
    public static final int FLAG_DYNAMIC = 2;
    public static final int FLAG_VIP = 3;

    public FlagDatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE " + TABLE_FLAGS + " ("
                        + COL_ID + " INTEGER PRIMARY KEY, "
                        + COL_HASH + " TEXT NOT NULL, "
                        + COL_PAYLOAD + " BLOB NOT NULL)"
        );
        insertFlags(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FLAGS);
        onCreate(db);
    }

    private void insertFlags(SQLiteDatabase db) {
        insertFlag(db, FLAG_STATIC,
                "7e8a58f888866e625d042f75c3cc7e0d",
                new byte[]{
                        0x23, 0x27, 0x39, 0x3F, 0x2C, 0x24, 0x14, 0x31, 0x22, 0x3D,
                        0x3B, 0x3D, 0x23
                });
        insertFlag(db, FLAG_DYNAMIC,
                "f245ba995e39a596f2c431eef3b13835",
                new byte[]{
                        0x28, 0x30, 0x3B, 0x3D, 0x3F, 0x3C, 0x2E, 0x36, 0x12, 0x29,
                        0x2F, 0x3F, 0x24, 0x26
                });
        insertFlag(db, FLAG_VIP,
                "c5f0bc371416a17679c6ca87f25da825",
                new byte[]{
                        0x35, 0x27, 0x39, 0x0D, 0x3B, 0x21, 0x3B
                });
    }

    private void insertFlag(SQLiteDatabase db, int id, String hash, byte[] payload) {
        db.execSQL(
                "INSERT INTO " + TABLE_FLAGS + " ("
                        + COL_ID + ", " + COL_HASH + ", " + COL_PAYLOAD
                        + ") VALUES (?, ?, ?)",
                new Object[]{id, hash, payload}
        );
    }

    public String getFlag(int flagId) {
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.rawQuery(
                "SELECT " + COL_HASH + ", " + COL_PAYLOAD + " FROM " + TABLE_FLAGS
                        + " WHERE " + COL_ID + " = ?",
                new String[]{String.valueOf(flagId)})) {
            if (cursor.moveToFirst()) {
                String storedHash = cursor.getString(0);
                byte[] payload = cursor.getBlob(1);
                String decrypted = CryptoUtil.decrypt(payload);
                if (CryptoUtil.md5(decrypted).equals(storedHash)) {
                    return decrypted;
                }
            }
        }
        return "";
    }
}
