package com.ximalaya.ting.android.hybridview.g;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.util.Log;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import com.ximalaya.ting.android.hybridview.f;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static a cIO;
    private SQLiteDatabase brg;
    private final String cIB;
    private boolean cID;
    private C0270a cIE;
    private C0270a cIF;
    private C0270a cIG;
    private C0270a cIH;
    private DatabaseUtils.InsertHelper cII;
    private int cIJ;
    private int cIK;
    private int cIL;
    private int cIM;
    private int cIN;
    private final AtomicInteger cIC = new AtomicInteger();
    private final AtomicInteger cIA = new AtomicInteger();

    private a(SQLiteDatabase sQLiteDatabase, String str) {
        this.brg = sQLiteDatabase;
        if (sQLiteDatabase == null) {
            this.cIB = null;
            return;
        }
        this.cIB = str;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + str + " (K TEXT, C TEXT,T INT8, E INT8,V BLOB, PRIMARY KEY (K, C));");
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM ");
        sb.append(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" WHERE E>0 AND E<");
        sb2.append(System.currentTimeMillis());
        sb.append(sb2.toString());
        sQLiteDatabase.execSQL(sb.toString());
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM " + str, null);
        try {
            if (cursorRawQuery.moveToFirst()) {
                this.cIC.set(cursorRawQuery.getInt(0));
            }
            cursorRawQuery.close();
            this.cIE = new C0270a("SELECT T FROM " + str + " WHERE K=? and C=?");
            this.cIF = new C0270a("DELETE FROM " + str + " WHERE K=? and C=?");
            this.cIG = new C0270a("UPDATE " + str + " SET T=? WHERE K=? and C=?");
            this.cIH = new C0270a("UPDATE " + str + " SET T=?,V=?,E=? WHERE K=? and C=?");
            this.cII = new DatabaseUtils.InsertHelper(sQLiteDatabase, str);
            this.cIJ = this.cII.getColumnIndex("K");
            this.cIL = this.cII.getColumnIndex("T");
            this.cIN = this.cII.getColumnIndex("V");
            this.cIK = this.cII.getColumnIndex("C");
            this.cIM = this.cII.getColumnIndex("E");
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public static a akr() {
        if (cIO == null) {
            synchronized (a.class) {
                if (cIO == null) {
                    try {
                        cIO = new a(SQLiteDatabase.openOrCreateDatabase(new File(f.aiX().getCacheDir(), "comp_cache.db"), (SQLiteDatabase.CursorFactory) null), "comp_cache");
                    } catch (Exception unused) {
                        Log.e("cache", "CompCacheService init failed,cannot open database!");
                    }
                }
            }
        }
        return cIO;
    }

    private SQLiteDatabase aks() {
        synchronized (this.cIA) {
            if (this.cID) {
                return null;
            }
            this.cIA.incrementAndGet();
            return this.brg;
        }
    }

    private void k(SQLiteDatabase sQLiteDatabase) {
        synchronized (this.cIA) {
            this.cIA.decrementAndGet();
        }
    }

    public long aK(String str, String str2) {
        SQLiteDatabase sQLiteDatabaseAks = aks();
        if (sQLiteDatabaseAks == null) {
            return -1L;
        }
        SQLiteStatement sQLiteStatementAku = null;
        try {
            sQLiteStatementAku = this.cIE.aku();
            sQLiteStatementAku.bindString(1, str);
            sQLiteStatementAku.bindString(2, str2);
            return sQLiteStatementAku.simpleQueryForLong();
        } catch (Exception unused) {
            return -1L;
        } finally {
            if (sQLiteStatementAku != null) {
                this.cIE.b(sQLiteStatementAku);
            }
            k(sQLiteDatabaseAks);
        }
    }

    public Object aL(String str, String str2) {
        SQLiteDatabase sQLiteDatabaseAks = aks();
        byte[] bArr = null;
        try {
            if (sQLiteDatabaseAks == null) {
                return null;
            }
            Cursor cursorRawQuery = sQLiteDatabaseAks.rawQuery("SELECT V, E FROM " + this.cIB + " WHERE K=? and C=?", new String[]{str, str2});
            if (cursorRawQuery.moveToFirst()) {
                byte[] blob = cursorRawQuery.getBlob(0);
                long j = cursorRawQuery.getLong(1);
                cursorRawQuery.close();
                if (j <= 0 || j >= System.currentTimeMillis()) {
                    SQLiteStatement sQLiteStatementAku = this.cIG.aku();
                    sQLiteStatementAku.bindLong(1, System.currentTimeMillis());
                    sQLiteStatementAku.bindString(2, str);
                    sQLiteStatementAku.bindString(3, str2);
                    sQLiteStatementAku.executeInsert();
                    bArr = blob;
                }
                return bArr;
            }
            cursorRawQuery.close();
            return null;
        } catch (Exception e) {
            Log.e("cache", e.getMessage());
            return null;
        } finally {
            k(sQLiteDatabaseAks);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[DONT_GENERATE, PHI: r1
      0x0036: PHI (r1v3 android.database.sqlite.SQLiteStatement) = (r1v2 android.database.sqlite.SQLiteStatement), (r1v4 android.database.sqlite.SQLiteStatement) binds: [B:15:0x0034, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    public void aM(String str, String str2) {
        SQLiteDatabase sQLiteDatabaseAks = aks();
        if (sQLiteDatabaseAks == null) {
            return;
        }
        SQLiteStatement sQLiteStatementAku = null;
        try {
            sQLiteStatementAku = this.cIF.aku();
            sQLiteStatementAku.bindString(1, str);
            sQLiteStatementAku.bindString(2, str2);
            if (sQLiteStatementAku.executeInsert() > 0) {
                this.cIC.decrementAndGet();
            }
        } catch (Exception e) {
            Log.e("cache", e.getMessage());
        } finally {
            if (sQLiteStatementAku != null) {
                this.cIF.b(sQLiteStatementAku);
            }
            k(sQLiteDatabaseAks);
        }
    }

    public boolean a(String str, String str2, long j, byte[] bArr, long j2) {
        SQLiteDatabase sQLiteDatabaseAks = aks();
        if (sQLiteDatabaseAks == null) {
            return false;
        }
        synchronized (this.cII) {
            try {
                try {
                    this.cII.prepareForInsert();
                    this.cII.bind(this.cIJ, str);
                    this.cII.bind(this.cIL, j2);
                    this.cII.bind(this.cIN, bArr);
                    this.cII.bind(this.cIK, str2);
                    this.cII.bind(this.cIM, j);
                    if (this.cII.execute() >= 0) {
                        this.cIC.incrementAndGet();
                        k(sQLiteDatabaseAks);
                        return true;
                    }
                    k(sQLiteDatabaseAks);
                    return false;
                } catch (Exception e) {
                    Log.e("cache", e.getMessage());
                    k(sQLiteDatabaseAks);
                    return false;
                }
            } catch (Throwable th) {
                k(sQLiteDatabaseAks);
                throw th;
            }
        }
    }

    public int count() {
        return this.cIC.get();
    }

    public boolean a(String str, String str2, long j, Object obj, long j2) {
        if (!(obj instanceof byte[])) {
            return false;
        }
        if (j > 0 && j < System.currentTimeMillis()) {
            aM(str, str2);
            return false;
        }
        if (aK(str, str2) < 0) {
            return a(str, str2, j, (byte[]) obj, j2);
        }
        SQLiteDatabase sQLiteDatabaseAks = aks();
        if (sQLiteDatabaseAks == null) {
            return false;
        }
        SQLiteStatement sQLiteStatementAku = null;
        try {
            sQLiteStatementAku = this.cIH.aku();
            sQLiteStatementAku.bindLong(1, j2);
            sQLiteStatementAku.bindBlob(2, (byte[]) obj);
            sQLiteStatementAku.bindLong(3, j);
            sQLiteStatementAku.bindString(4, str);
            sQLiteStatementAku.bindString(5, str2);
            return sQLiteStatementAku.executeInsert() >= 0;
        } catch (Exception e) {
            Log.e("cache", e.getMessage());
            return false;
        } finally {
            if (sQLiteStatementAku != null) {
                this.cIH.b(sQLiteStatementAku);
            }
            k(sQLiteDatabaseAks);
        }
    }

    public boolean a(String str, String str2, Object obj, long j) {
        return a(str, str2, 0L, obj, j);
    }

    public synchronized int lZ(int i) {
        SQLiteDatabase sQLiteDatabaseAks = aks();
        if (sQLiteDatabaseAks == null) {
            return 0;
        }
        int iCount = count() - i;
        try {
            if (iCount <= 0) {
                return 0;
            }
            try {
                Cursor cursorRawQuery = sQLiteDatabaseAks.rawQuery("SELECT T FROM " + this.cIB + " ORDER BY T ASC LIMIT 1 OFFSET " + iCount, null);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    k(sQLiteDatabaseAks);
                    return 0;
                }
                long j = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                k(sQLiteDatabaseAks);
                return aZ(j);
            } catch (Exception e) {
                Log.e("cache", e.getMessage());
                k(sQLiteDatabaseAks);
                return 0;
            }
        } catch (Throwable th) {
            k(sQLiteDatabaseAks);
            throw th;
        }
    }

    public synchronized int aZ(long j) {
        SQLiteDatabase sQLiteDatabaseAks = aks();
        if (sQLiteDatabaseAks == null) {
            return 0;
        }
        try {
            try {
                int iDelete = sQLiteDatabaseAks.delete(this.cIB, "T < " + j, null);
                if (iDelete > 0) {
                    this.cIC.addAndGet(-iDelete);
                }
                k(sQLiteDatabaseAks);
                return iDelete;
            } catch (Exception e) {
                Log.e("cache", e.getMessage());
                k(sQLiteDatabaseAks);
                return 0;
            }
        } catch (Throwable th) {
            k(sQLiteDatabaseAks);
            throw th;
        }
    }

    public synchronized void ba(long j) {
        if (j > 0) {
            if (aks() == null) {
                return;
            }
            int iCount = count();
            while (iCount > 0 && size() > j) {
                if (iCount == 1) {
                    clear();
                    break;
                } else {
                    iCount /= 2;
                    lZ(iCount);
                }
            }
        }
    }

    public synchronized void akt() {
        lZ(TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_BAD_INTERLEAVING);
        ba(20971520L);
    }

    public long size() {
        SQLiteDatabase sQLiteDatabaseAks = aks();
        if (sQLiteDatabaseAks == null) {
            return 0L;
        }
        if (count() == 0) {
            k(sQLiteDatabaseAks);
            return 0L;
        }
        File file = new File(sQLiteDatabaseAks.getPath());
        if (!file.isFile()) {
            k(sQLiteDatabaseAks);
            return 0L;
        }
        long length = file.length();
        k(sQLiteDatabaseAks);
        return length;
    }

    public void clear() {
        SQLiteDatabase sQLiteDatabaseAks = aks();
        if (sQLiteDatabaseAks != null) {
            try {
                try {
                    sQLiteDatabaseAks.delete(this.cIB, (String) null, (String[]) null);
                    this.cIC.set(0);
                } catch (Exception e) {
                    Log.e("cache", e.getMessage());
                }
            } finally {
                k(sQLiteDatabaseAks);
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.hybridview.g.a$a, reason: collision with other inner class name */
    private class C0270a {
        private final String cIP;
        private SQLiteStatement cIQ;

        public C0270a(String str) {
            this.cIP = str;
        }

        public SQLiteStatement aku() {
            synchronized (this) {
                if (this.cIQ == null) {
                    return a.this.brg.compileStatement(this.cIP);
                }
                SQLiteStatement sQLiteStatement = this.cIQ;
                this.cIQ = null;
                return sQLiteStatement;
            }
        }

        public void b(SQLiteStatement sQLiteStatement) {
            synchronized (this) {
                if (this.cIQ == null) {
                    this.cIQ = sQLiteStatement;
                } else {
                    sQLiteStatement.close();
                }
            }
        }
    }
}
