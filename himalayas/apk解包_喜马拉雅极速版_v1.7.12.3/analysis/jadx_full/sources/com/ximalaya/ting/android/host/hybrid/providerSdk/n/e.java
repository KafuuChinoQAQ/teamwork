package com.ximalaya.ting.android.host.hybrid.providerSdk.n;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.ximalaya.ting.android.host.MainApplication;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private b bRw;

    private static class a {
        private static e bRx = new e();
    }

    private e() {
        this.bRw = new b(MainApplication.getMyApplicationContext());
    }

    public static e QB() {
        return a.bRx;
    }

    private boolean a(SQLiteDatabase sQLiteDatabase, String str, String str2, byte[] bArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("Domain", str);
        contentValues.put("Key", str2);
        contentValues.put("Value", bArr);
        try {
            return sQLiteDatabase.insertOrThrow("cache_table", null, contentValues) != -1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037 A[FINALLY_INSNS] */
    private int c(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM domain_table WHERE domain= ? ", new String[]{str});
            if (cursorRawQuery.moveToFirst()) {
                return cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("Size"));
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
    }

    public int b(String str, String str2, byte[] bArr) {
        if (bArr.length > 1048576) {
            return -2;
        }
        SQLiteDatabase writableDatabase = null;
        try {
            try {
                writableDatabase = this.bRw.getWritableDatabase();
                writableDatabase.beginTransaction();
                int iC = c(writableDatabase, str);
                byte[] bArrB = b(writableDatabase, str, str2);
                if (bArrB != null) {
                    int length = (iC + bArr.length) - bArrB.length;
                    if (length > 52428800) {
                        return -3;
                    }
                    if (b(writableDatabase, str, str2, bArr)) {
                        a(writableDatabase, str, length);
                        writableDatabase.setTransactionSuccessful();
                        return 0;
                    }
                } else {
                    int length2 = iC + bArr.length;
                    if (length2 > 52428800) {
                        return -3;
                    }
                    if (a(writableDatabase, str, str2, bArr)) {
                        a(writableDatabase, str, length2);
                        writableDatabase.setTransactionSuccessful();
                        return 0;
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return -1;
        } finally {
            writableDatabase.endTransaction();
        }
    }

    private boolean b(SQLiteDatabase sQLiteDatabase, String str, String str2, byte[] bArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("Domain", str);
        contentValues.put("Key", str2);
        contentValues.put("Value", bArr);
        try {
            return ((long) sQLiteDatabase.update("cache_table", contentValues, "Domain=? AND Key= ? ", new String[]{str, str2})) != -1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public byte[] ak(String str, String str2) {
        try {
            return b(this.bRw.getReadableDatabase(), str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private byte[] b(SQLiteDatabase sQLiteDatabase, String str, String str2) throws Throwable {
        Cursor cursorRawQuery;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT Value FROM cache_table WHERE Domain= ? AND Key=? ", new String[]{str, str2});
            try {
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return null;
                    }
                    byte[] blob = cursorRawQuery.getBlob(cursorRawQuery.getColumnIndex("Value"));
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return blob;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
        th = th;
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    public byte[] al(String str, String str2) throws Throwable {
        SQLiteDatabase writableDatabase;
        try {
            writableDatabase = this.bRw.getWritableDatabase();
            try {
                try {
                    writableDatabase.beginTransaction();
                    byte[] bArrB = b(writableDatabase, str, str2);
                    if (bArrB != null) {
                        writableDatabase.delete("cache_table", "Domain= ? AND Key= ? ", new String[]{str, str2});
                        a(writableDatabase, str, c(writableDatabase, str) - bArrB.length);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                        return bArrB;
                    }
                } catch (SQLException e) {
                    e = e;
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                th = th;
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e2) {
            e = e2;
            writableDatabase = null;
        } catch (Throwable th2) {
            th = th2;
            writableDatabase = null;
            writableDatabase.endTransaction();
            throw th;
        }
        writableDatabase.endTransaction();
        return null;
    }

    public void gZ(String str) {
        SQLiteDatabase writableDatabase = null;
        try {
            try {
                writableDatabase = this.bRw.getWritableDatabase();
                writableDatabase.beginTransaction();
                writableDatabase.delete("cache_table", "Domain= ? ", new String[]{str});
                a(writableDatabase, str, 0);
                writableDatabase.setTransactionSuccessful();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            writableDatabase.endTransaction();
        }
    }

    private boolean a(SQLiteDatabase sQLiteDatabase, String str, int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("Domain", str);
        contentValues.put("Size", Integer.valueOf(i));
        try {
            return this.bRw.getWritableDatabase().replaceOrThrow("domain_table", null, contentValues) != -1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
