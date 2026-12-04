package com.ximalaya.ting.android.xmtrace.a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static a dbs;
    private SQLiteDatabase brg;
    private b dbr;
    private final int version = 2;

    private a(Context context) {
        this.dbr = new b(context, "TraceDb.db", null, 2);
        try {
            this.brg = this.dbr.getWritableDatabase();
        } catch (SQLiteFullException unused) {
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static a fH(Context context) {
        if (dbs == null) {
            synchronized (a.class) {
                if (dbs == null) {
                    dbs = new a(context);
                }
            }
        }
        return dbs;
    }

    public synchronized long mP(String str) {
        long jExecuteInsert;
        jExecuteInsert = -1;
        try {
            SQLiteStatement sQLiteStatementCompileStatement = this.brg.compileStatement("insert into events(content) values(?)");
            sQLiteStatementCompileStatement.bindString(1, str);
            jExecuteInsert = sQLiteStatementCompileStatement.executeInsert();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jExecuteInsert;
    }

    public synchronized boolean np(int i) {
        try {
            if (this.brg.compileStatement("delete from events where _id <= " + i).executeUpdateDelete() > 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public synchronized boolean bs(long j) {
        try {
            if (this.brg.compileStatement("delete from events where _id = " + j).executeUpdateDelete() > 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean nq(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("delete from events order by _id desc limit ");
        sb.append(i);
        try {
            return this.brg.compileStatement(sb.toString()).executeUpdateDelete() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized c bt(long j) {
        c cVar;
        int i;
        cVar = new c();
        int i2 = 0;
        try {
            Cursor cursorRawQuery = this.brg.rawQuery("select * from events order by _id asc Limit " + j, null);
            StringBuilder sb = new StringBuilder();
            if (cursorRawQuery.moveToFirst()) {
                do {
                    String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content"));
                    i = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("_id"));
                    sb.append(string);
                    sb.append('\n');
                } while (cursorRawQuery.moveToNext());
                i2 = i;
            }
            cVar.mQ(sb.toString());
            cVar.setId(i2);
            cursorRawQuery.close();
        } catch (Exception unused) {
            return cVar;
        }
        return cVar;
    }

    public List<String> nr(int i) {
        ArrayList arrayList = new ArrayList(50);
        try {
            Cursor cursorRawQuery = this.brg.rawQuery("select * from events order by _id desc Limit " + i, null);
            if (cursorRawQuery.moveToFirst()) {
                do {
                    arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public synchronized void atj() {
        this.brg.compileStatement("delete from events").executeUpdateDelete();
    }

    public synchronized long getCount() {
        try {
            Cursor cursorRawQuery = this.brg.rawQuery("select * from events", null);
            if (cursorRawQuery == null) {
                return 0L;
            }
            long count = cursorRawQuery.getCount();
            cursorRawQuery.close();
            return count;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
        throw th;
    }
}
