package com.ximalaya.ting.android.hybridview.a.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class c extends SQLiteOpenHelper {
    private String cGc;
    private String cGd;
    private String cGe;

    public c(String str, Context context, int i) {
        super(context, str + com.umeng.analytics.process.a.d, (SQLiteDatabase.CursorFactory) null, i);
        this.cGc = str;
        this.cGd = str;
        this.cGe = "comps_records";
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + this.cGd + " (id TEXT PRIMARY KEY NOT NULL, objectJson TEXT NOT NULL, configJson TEXT NOT NULL)");
        j(sQLiteDatabase);
    }

    public ContentValues h(Component component) {
        if (component == null || TextUtils.isEmpty(component.akb())) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", component.getID());
        contentValues.put("objectJson", component.akb());
        contentValues.put("configJson", component.aka());
        return contentValues;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i == 1 && i2 == 2) {
            j(sQLiteDatabase);
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + this.cGd, null);
                while (cursorRawQuery.moveToNext()) {
                    a(sQLiteDatabase, j(cursorRawQuery));
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            }
        }
    }

    public Component j(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        int columnCount = cursor.getColumnCount();
        int count = cursor.getCount();
        if (columnCount <= 0 || count <= 0) {
            return null;
        }
        String string = cursor.getString(1);
        try {
            return com.ximalaya.ting.android.hybridview.a.c.a.f(new JSONObject(string), cursor.getString(2));
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase, Component component) {
        if (component != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", component.getID());
            contentValues.put("down", Integer.valueOf(component.ajV()));
            contentValues.put("isCard", Integer.valueOf(component.ajY()));
            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
            sQLiteDatabase.replaceOrThrow(this.cGe, null, contentValues);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043 A[DONT_GENERATE, PHI: r1
      0x0043: PHI (r1v4 android.database.Cursor) = (r1v2 android.database.Cursor), (r1v5 android.database.Cursor) binds: [B:16:0x0038, B:21:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean b(SQLiteDatabase sQLiteDatabase, Component component) {
        Cursor cursorQuery = null;
        try {
            if (component != null) {
                cursorQuery = sQLiteDatabase.query(this.cGe, new String[]{"count(id)"}, "id=?", new String[]{component.getID()}, null, null, null);
                if (cursorQuery.moveToNext()) {
                    return cursorQuery.getInt(0) > 0;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return false;
    }

    private void j(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + this.cGe + " (id TEXT PRIMARY KEY NOT NULL, down INT(3) NOT NULL, isCard INT(3) NOT NULL, time INT(10) NOT NULL)");
    }
}
