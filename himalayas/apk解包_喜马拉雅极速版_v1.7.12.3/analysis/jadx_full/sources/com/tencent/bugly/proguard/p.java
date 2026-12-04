package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static p f3485a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q f3486b = null;
    private static boolean c = false;

    private p(Context context, List<com.tencent.bugly.a> list) {
        f3486b = new q(context, list);
    }

    public static synchronized p a(Context context, List<com.tencent.bugly.a> list) {
        if (f3485a == null) {
            f3485a = new p(context, list);
        }
        return f3485a;
    }

    public static synchronized p a() {
        return f3485a;
    }

    public final long a(String str, ContentValues contentValues, o oVar, boolean z) {
        return a(str, contentValues, (o) null);
    }

    public final Cursor a(String str, String[] strArr, String str2, String[] strArr2, o oVar, boolean z) {
        return a(false, str, strArr, str2, null, null, null, null, null, null);
    }

    public final int a(String str, String str2, String[] strArr, o oVar, boolean z) {
        return a(str, str2, (String[]) null, (o) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized long a(String str, ContentValues contentValues, o oVar) {
        long j;
        j = 0;
        try {
            try {
                SQLiteDatabase writableDatabase = f3486b.getWritableDatabase();
                if (writableDatabase != null && contentValues != null) {
                    long jReplace = writableDatabase.replace(str, "_id", contentValues);
                    if (jReplace >= 0) {
                        x.c("[Database] insert %s success.", str);
                    } else {
                        x.d("[Database] replace %s error.", str);
                    }
                    j = jReplace;
                }
                if (oVar != null) {
                    Long.valueOf(j);
                }
            } catch (Throwable th) {
                if (!x.a(th)) {
                    th.printStackTrace();
                }
                if (oVar != null) {
                }
            }
        } catch (Throwable th2) {
            if (oVar != null) {
                Long.valueOf(0L);
            }
            throw th2;
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized Cursor a(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, o oVar) {
        Cursor cursorQuery;
        cursorQuery = null;
        try {
            SQLiteDatabase writableDatabase = f3486b.getWritableDatabase();
            if (writableDatabase != null) {
                cursorQuery = writableDatabase.query(z, str, strArr, str2, strArr2, str3, str4, str5, str6);
            }
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
        }
        return cursorQuery;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized int a(String str, String str2, String[] strArr, o oVar) {
        int iDelete;
        iDelete = 0;
        try {
            try {
                SQLiteDatabase writableDatabase = f3486b.getWritableDatabase();
                iDelete = writableDatabase != null ? writableDatabase.delete(str, str2, strArr) : 0;
                if (oVar != null) {
                    Integer.valueOf(iDelete);
                }
            } catch (Throwable th) {
                if (!x.a(th)) {
                    th.printStackTrace();
                }
                if (oVar != null) {
                }
            }
        } catch (Throwable th2) {
            if (oVar != null) {
                Integer.valueOf(0);
            }
            throw th2;
        }
        return iDelete;
    }

    public final boolean a(int i, String str, byte[] bArr, o oVar, boolean z) {
        if (!z) {
            a aVar = new a(4, null);
            aVar.a(i, str, bArr);
            w.a().a(aVar);
            return true;
        }
        return a(i, str, bArr, (o) null);
    }

    public final Map<String, byte[]> a(int i, o oVar, boolean z) {
        return a(i, (o) null);
    }

    public final boolean a(int i, String str, o oVar, boolean z) {
        return a(555, str, (o) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean a(int i, String str, byte[] bArr, o oVar) {
        boolean zB = false;
        try {
            r rVar = new r();
            rVar.f3490a = i;
            rVar.f = str;
            rVar.e = System.currentTimeMillis();
            rVar.g = bArr;
            zB = b(rVar);
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
        } finally {
            if (oVar != null) {
                Boolean.valueOf(false);
            }
        }
        return zB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Map<String, byte[]> a(int i, o oVar) {
        HashMap map = null;
        try {
            List<r> listC = c(i);
            if (listC == null) {
                return null;
            }
            HashMap map2 = new HashMap();
            try {
                for (r rVar : listC) {
                    byte[] bArr = rVar.g;
                    if (bArr != null) {
                        map2.put(rVar.f, bArr);
                    }
                }
                return map2;
            } catch (Throwable th) {
                th = th;
                map = map2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (x.a(th)) {
            return map;
        }
        th.printStackTrace();
        return map;
    }

    public final synchronized boolean a(r rVar) {
        ContentValues contentValuesC;
        if (rVar == null) {
            return false;
        }
        try {
            SQLiteDatabase writableDatabase = f3486b.getWritableDatabase();
            if (writableDatabase == null || (contentValuesC = c(rVar)) == null) {
                return false;
            }
            long jReplace = writableDatabase.replace("t_lr", "_id", contentValuesC);
            if (jReplace < 0) {
                return false;
            }
            x.c("[Database] insert %s success.", "t_lr");
            rVar.f3490a = jReplace;
            return true;
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    private synchronized boolean b(r rVar) {
        ContentValues contentValuesD;
        if (rVar == null) {
            return false;
        }
        try {
            SQLiteDatabase writableDatabase = f3486b.getWritableDatabase();
            if (writableDatabase == null || (contentValuesD = d(rVar)) == null) {
                return false;
            }
            long jReplace = writableDatabase.replace("t_pf", "_id", contentValuesD);
            if (jReplace < 0) {
                return false;
            }
            x.c("[Database] insert %s success.", "t_pf");
            rVar.f3490a = jReplace;
            return true;
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ad A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #1 {all -> 0x00b6, blocks: (B:19:0x003c, B:20:0x0046, B:22:0x004d, B:24:0x0053, B:26:0x0057, B:28:0x006f, B:29:0x0077, B:31:0x0081, B:37:0x00a7, B:39:0x00ad), top: B:54:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b2 A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #5 {, blocks: (B:3:0x0001, B:16:0x0037, B:33:0x00a1, B:41:0x00b2, B:44:0x00b9, B:45:0x00bc), top: B:57:0x0001 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized List<r> a(int i) {
        String str;
        Throwable th;
        Cursor cursorQuery;
        SQLiteDatabase writableDatabase = f3486b.getWritableDatabase();
        if (writableDatabase != null) {
            try {
                if (i >= 0) {
                    try {
                        str = "_tp = " + ((int) i);
                    } catch (Throwable th2) {
                        th = th2;
                        i = 0;
                        if (i != 0) {
                            i.close();
                        }
                        throw th;
                    }
                } else {
                    str = null;
                }
                cursorQuery = writableDatabase.query("t_lr", null, str, null, null, null, null);
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
                try {
                    StringBuilder sb = new StringBuilder();
                    ArrayList arrayList = new ArrayList();
                    while (cursorQuery.moveToNext()) {
                        r rVarA = a(cursorQuery);
                        if (rVarA != null) {
                            arrayList.add(rVarA);
                        } else {
                            try {
                                long j = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
                                sb.append(" or _id");
                                sb.append(" = ");
                                sb.append(j);
                            } catch (Throwable unused) {
                                x.d("[Database] unknown id.", new Object[0]);
                            }
                        }
                    }
                    String string = sb.toString();
                    if (string.length() > 0) {
                        x.d("[Database] deleted %s illegal data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", string.substring(4), null)));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayList;
                } catch (Throwable th3) {
                    th = th3;
                    if (!x.a(th)) {
                        th.printStackTrace();
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return null;
    }

    public final synchronized void a(List<r> list) {
        if (list != null) {
            if (list.size() != 0) {
                SQLiteDatabase writableDatabase = f3486b.getWritableDatabase();
                if (writableDatabase != null) {
                    StringBuilder sb = new StringBuilder();
                    for (r rVar : list) {
                        sb.append(" or _id");
                        sb.append(" = ");
                        sb.append(rVar.f3490a);
                    }
                    String string = sb.toString();
                    if (string.length() > 0) {
                        string = string.substring(4);
                    }
                    sb.setLength(0);
                    try {
                        x.c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", string, null)));
                    } catch (Throwable th) {
                        if (x.a(th)) {
                            return;
                        }
                        th.printStackTrace();
                    }
                }
            }
        }
    }

    public final synchronized void b(int i) {
        String str;
        SQLiteDatabase writableDatabase = f3486b.getWritableDatabase();
        if (writableDatabase != null) {
            if (i >= 0) {
                try {
                    try {
                        str = "_tp = " + i;
                    } catch (Throwable th) {
                        if (x.a(th)) {
                            return;
                        }
                        th.printStackTrace();
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                str = null;
            }
            x.c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", str, null)));
        }
    }

    private static ContentValues c(r rVar) {
        if (rVar == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (rVar.f3490a > 0) {
                contentValues.put("_id", Long.valueOf(rVar.f3490a));
            }
            contentValues.put("_tp", Integer.valueOf(rVar.f3491b));
            contentValues.put("_pc", rVar.c);
            contentValues.put("_th", rVar.d);
            contentValues.put("_tm", Long.valueOf(rVar.e));
            if (rVar.g != null) {
                contentValues.put("_dt", rVar.g);
            }
            return contentValues;
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private static r a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            r rVar = new r();
            rVar.f3490a = cursor.getLong(cursor.getColumnIndex("_id"));
            rVar.f3491b = cursor.getInt(cursor.getColumnIndex("_tp"));
            rVar.c = cursor.getString(cursor.getColumnIndex("_pc"));
            rVar.d = cursor.getString(cursor.getColumnIndex("_th"));
            rVar.e = cursor.getLong(cursor.getColumnIndex("_tm"));
            rVar.g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return rVar;
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00bb A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #5 {all -> 0x00bf, blocks: (B:9:0x0029, B:26:0x009c, B:39:0x00b3, B:44:0x00bb, B:45:0x00be), top: B:55:0x0002 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized List<r> c(int i) {
        Cursor cursorQuery;
        try {
            try {
                SQLiteDatabase writableDatabase = f3486b.getWritableDatabase();
                if (writableDatabase != null) {
                    String str = "_id = " + i;
                    cursorQuery = writableDatabase.query("t_pf", null, str, null, null, null, null);
                    if (cursorQuery == null) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    try {
                        try {
                            StringBuilder sb = new StringBuilder();
                            ArrayList arrayList = new ArrayList();
                            while (cursorQuery.moveToNext()) {
                                r rVarB = b(cursorQuery);
                                if (rVarB != null) {
                                    arrayList.add(rVarB);
                                } else {
                                    try {
                                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("_tp"));
                                        sb.append(" or _tp");
                                        sb.append(" = ");
                                        sb.append(string);
                                    } catch (Throwable unused) {
                                        x.d("[Database] unknown id.", new Object[0]);
                                    }
                                }
                            }
                            if (sb.length() > 0) {
                                sb.append(" and _id");
                                sb.append(" = ");
                                sb.append(i);
                                x.d("[Database] deleted %s illegal data %d.", "t_pf", Integer.valueOf(writableDatabase.delete("t_pf", str.substring(4), null)));
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            if (!x.a(th)) {
                                th.printStackTrace();
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            cursorQuery = null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized boolean a(int i, String str, o oVar) {
        boolean z;
        String str2;
        z = false;
        try {
            try {
                SQLiteDatabase writableDatabase = f3486b.getWritableDatabase();
                if (writableDatabase != null) {
                    if (z.a(str)) {
                        str2 = "_id = " + i;
                    } else {
                        str2 = "_id = " + i + " and _tp = \"" + str + "\"";
                    }
                    int iDelete = writableDatabase.delete("t_pf", str2, null);
                    x.c("[Database] deleted %s data %d", "t_pf", Integer.valueOf(iDelete));
                    if (iDelete > 0) {
                        z = true;
                    }
                }
                if (oVar != null) {
                    Boolean.valueOf(z);
                }
            } catch (Throwable th) {
                if (!x.a(th)) {
                    th.printStackTrace();
                }
                if (oVar != null) {
                }
            }
        } catch (Throwable th2) {
            if (oVar != null) {
                Boolean.valueOf(false);
            }
            throw th2;
        }
        return z;
    }

    private static ContentValues d(r rVar) {
        if (rVar == null || z.a(rVar.f)) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (rVar.f3490a > 0) {
                contentValues.put("_id", Long.valueOf(rVar.f3490a));
            }
            contentValues.put("_tp", rVar.f);
            contentValues.put("_tm", Long.valueOf(rVar.e));
            if (rVar.g != null) {
                contentValues.put("_dt", rVar.g);
            }
            return contentValues;
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private static r b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            r rVar = new r();
            rVar.f3490a = cursor.getLong(cursor.getColumnIndex("_id"));
            rVar.e = cursor.getLong(cursor.getColumnIndex("_tm"));
            rVar.f = cursor.getString(cursor.getColumnIndex("_tp"));
            rVar.g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return rVar;
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3487a;
        private ContentValues aKK;
        private o bjh;
        private String[] bji;
        private byte[] bjj;
        private String c;
        private boolean e;
        private String[] f;
        private String g;
        private String[] h;
        private String i;
        private String j;
        private String k;
        private String l;
        private String m;
        private int o;
        private String p;

        public a(int i, o oVar) {
            this.f3487a = i;
            this.bjh = oVar;
        }

        public final void a(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
            this.e = z;
            this.c = str;
            this.f = strArr;
            this.g = str2;
            this.h = strArr2;
            this.i = str3;
            this.j = str4;
            this.k = str5;
            this.l = str6;
        }

        public final void a(int i, String str, byte[] bArr) {
            this.o = i;
            this.p = str;
            this.bjj = bArr;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            switch (this.f3487a) {
                case 1:
                    p.this.a(this.c, this.aKK, this.bjh);
                    break;
                case 2:
                    p.this.a(this.c, this.m, this.bji, this.bjh);
                    break;
                case 3:
                    Cursor cursorA = p.this.a(this.e, this.c, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.bjh);
                    if (cursorA != null) {
                        cursorA.close();
                    }
                    break;
                case 4:
                    p.this.a(this.o, this.p, this.bjj, this.bjh);
                    break;
                case 5:
                    p.this.a(this.o, this.bjh);
                    break;
                case 6:
                    p.this.a(this.o, this.p, this.bjh);
                    break;
            }
        }
    }
}
