package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final Object c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f1692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1693b;

    f(Context context) {
        try {
            this.f1693b = context == null ? n.a() : context.getApplicationContext();
            if (this.f1692a == null) {
                this.f1692a = new c();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context c() {
        Context context = this.f1693b;
        return context == null ? n.a() : context;
    }

    public class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SQLiteDatabase f1698b = null;

        public c() {
        }

        private synchronized void d() {
            try {
                synchronized (f.c) {
                    if (this.f1698b == null || !this.f1698b.isOpen()) {
                        this.f1698b = f.this.new a(f.this.c()).getWritableDatabase();
                        this.f1698b.setLockingEnabled(false);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                if (e()) {
                    throw th;
                }
            }
        }

        public synchronized void a(String str) throws SQLException {
            try {
                d();
                this.f1698b.execSQL(str);
            } catch (Throwable th) {
                if (e()) {
                    throw th;
                }
            }
        }

        public synchronized Cursor a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursorQuery;
            try {
                d();
                cursorQuery = this.f1698b.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                th.printStackTrace();
                b bVar = new b();
                if (e()) {
                    throw th;
                }
                cursorQuery = bVar;
            }
            return cursorQuery;
        }

        public synchronized int a(String str, ContentValues contentValues, String str2, String[] strArr) {
            int iUpdate;
            try {
                d();
                iUpdate = this.f1698b.update(str, contentValues, str2, strArr);
            } catch (Exception e) {
                e.printStackTrace();
                if (e()) {
                    throw e;
                }
                iUpdate = 0;
            }
            return iUpdate;
        }

        public synchronized long a(String str, String str2, ContentValues contentValues) {
            long jInsert;
            try {
                d();
                jInsert = this.f1698b.insert(str, str2, contentValues);
            } catch (Exception e) {
                e.printStackTrace();
                if (e()) {
                    throw e;
                }
                jInsert = -1;
            }
            return jInsert;
        }

        public synchronized int a(String str, String str2, String[] strArr) {
            int iDelete;
            try {
                d();
                iDelete = this.f1698b.delete(str, str2, strArr);
            } catch (Exception e) {
                e.printStackTrace();
                if (e()) {
                    throw e;
                }
                iDelete = 0;
            }
            return iDelete;
        }

        public synchronized void a() {
            d();
            if (this.f1698b == null) {
                return;
            }
            this.f1698b.beginTransaction();
        }

        public synchronized void b() {
            d();
            if (this.f1698b == null) {
                return;
            }
            this.f1698b.setTransactionSuccessful();
        }

        public synchronized void c() {
            d();
            if (this.f1698b == null) {
                return;
            }
            this.f1698b.endTransaction();
        }

        private synchronized boolean e() {
            SQLiteDatabase sQLiteDatabase;
            sQLiteDatabase = this.f1698b;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }
    }

    private class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f1694a;

        public a(Context context) {
            super(context, "ttopensdk.db", (SQLiteDatabase.CursorFactory) null, 6);
            this.f1694a = context;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                a(sQLiteDatabase, this.f1694a);
            } catch (Throwable unused) {
            }
        }

        private void a(SQLiteDatabase sQLiteDatabase, Context context) {
            com.bytedance.sdk.openadsdk.utils.t.b("DBHelper", "initDB........");
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.c.f.e());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.c.n.g());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.c.l.e());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.i.g.b());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.widget.webview.a.a.d());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            try {
                com.bytedance.sdk.openadsdk.utils.t.b("DBHelper", "onUpgrade....数据库版本升级.....old:" + i + ",new:" + i2);
                if (i <= i2) {
                    a(sQLiteDatabase, f.this.f1693b);
                } else {
                    a(sQLiteDatabase);
                    a(sQLiteDatabase, f.this.f1693b);
                    com.bytedance.sdk.openadsdk.utils.t.b("DBHelper", "onUpgrade...逆向安装.数据库重置-创建表.....");
                }
                switch (i) {
                    case 1:
                        com.bytedance.sdk.openadsdk.utils.t.b("DBHelper", "onUpgrade.....执行表创建.....");
                        break;
                    case 2:
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                        break;
                    case 3:
                        sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.c.n.g());
                        break;
                    case 4:
                        sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.widget.webview.a.a.d());
                        break;
                    case 5:
                        sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.c.l.e());
                        break;
                    default:
                        break;
                }
            } catch (Throwable unused) {
            }
        }

        private void a(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayListB = b(sQLiteDatabase);
            if (arrayListB == null || arrayListB.size() <= 0) {
                return;
            }
            Iterator<String> it = arrayListB.iterator();
            while (it.hasNext()) {
                sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
            }
        }

        private ArrayList<String> b(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayList = new ArrayList<>();
            try {
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(0);
                        if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                            arrayList.add(string);
                        }
                    }
                    cursorRawQuery.close();
                }
            } catch (Exception unused) {
            }
            return arrayList;
        }
    }

    public c a() {
        return this.f1692a;
    }

    private class b extends AbstractCursor {
        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }

        private b() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }
    }
}
