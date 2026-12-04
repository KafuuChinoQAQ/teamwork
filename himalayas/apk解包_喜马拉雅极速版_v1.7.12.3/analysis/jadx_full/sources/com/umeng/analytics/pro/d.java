package com.umeng.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class d extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f3935b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3936a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f3937a = new d(d.f3935b, f.b(d.f3935b), c.f3914b, null, 2);

        private a() {
        }
    }

    public static d a(Context context) {
        if (f3935b == null) {
            f3935b = context.getApplicationContext();
        }
        return a.f3937a;
    }

    private d(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        this(new com.umeng.analytics.pro.a(context, str), str2, cursorFactory, i);
    }

    private d(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, TextUtils.isEmpty(str) ? c.f3914b : str, cursorFactory, i);
        this.f3936a = null;
        a();
    }

    public void a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!f.a(c.d.f3930a, writableDatabase)) {
                c(writableDatabase);
            }
            if (!f.a(c.C0169c.f3925a, writableDatabase)) {
                d(writableDatabase);
            }
            if (!f.a(c.b.f3920a, writableDatabase)) {
                b(writableDatabase);
            }
            if (f.a(c.a.f3915a, writableDatabase)) {
                return;
            }
            a(writableDatabase);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                c(sQLiteDatabase);
                d(sQLiteDatabase);
                b(sQLiteDatabase);
                a(sQLiteDatabase);
                sQLiteDatabase.setTransactionSuccessful();
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th) {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused2) {
                    }
                }
                throw th;
            }
        } catch (SQLiteDatabaseCorruptException unused3) {
            f.a(f3935b);
            if (sQLiteDatabase != null) {
            }
        } catch (Throwable unused4) {
            if (sQLiteDatabase == null) {
            }
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f3936a = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL(this.f3936a);
        } catch (SQLException unused) {
        }
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f3936a = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL(this.f3936a);
        } catch (SQLException unused) {
        }
    }

    private void c(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f3936a = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL(this.f3936a);
        } catch (SQLException unused) {
        }
    }

    private void d(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f3936a = "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL(this.f3936a);
        } catch (SQLException unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i2 <= i || i != 1) {
            return;
        }
        try {
            try {
                e(sQLiteDatabase);
            } catch (Exception unused) {
                f(sQLiteDatabase);
            }
        } catch (Exception unused2) {
            e(sQLiteDatabase);
        }
    }

    private void e(SQLiteDatabase sQLiteDatabase) {
        if (!f.a(sQLiteDatabase, c.d.f3930a, "__av")) {
            f.a(sQLiteDatabase, c.d.f3930a, "__sp", "TEXT");
            f.a(sQLiteDatabase, c.d.f3930a, "__pp", "TEXT");
            f.a(sQLiteDatabase, c.d.f3930a, "__av", "TEXT");
            f.a(sQLiteDatabase, c.d.f3930a, "__vc", "TEXT");
        }
        if (!f.a(sQLiteDatabase, c.b.f3920a, "__av")) {
            f.a(sQLiteDatabase, c.b.f3920a, "__av", "TEXT");
            f.a(sQLiteDatabase, c.b.f3920a, "__vc", "TEXT");
        }
        if (f.a(sQLiteDatabase, c.a.f3915a, "__av")) {
            return;
        }
        f.a(sQLiteDatabase, c.a.f3915a, "__av", "TEXT");
        f.a(sQLiteDatabase, c.a.f3915a, "__vc", "TEXT");
    }

    private void f(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase, c.d.f3930a);
        a(sQLiteDatabase, c.b.f3920a);
        a(sQLiteDatabase, c.a.f3915a);
        a();
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (SQLException unused) {
        }
    }
}
