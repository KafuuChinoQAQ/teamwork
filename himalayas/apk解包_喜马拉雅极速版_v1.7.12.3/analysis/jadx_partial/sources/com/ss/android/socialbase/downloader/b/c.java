package com.ss.android.socialbase.downloader.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.downloader.k;
import com.ss.android.socialbase.downloader.downloader.l;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class c implements k {
    private static volatile SQLiteDatabase bfm;
    private d bfn;
    private d bfo;
    private volatile boolean d;

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i, List<com.ss.android.socialbase.downloader.f.b> list) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(com.ss.android.socialbase.downloader.f.c cVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> ea(String str) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> eb(String str) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gE(int i) {
        return null;
    }

    public c() {
        this(false);
    }

    public c(boolean z) {
        if (z) {
            this.d = false;
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (bfm == null) {
            synchronized (c.class) {
                if (bfm == null) {
                    try {
                        bfm = a.Ds().getWritableDatabase();
                        this.bfn = new d(bfm, "downloader", com.ss.android.socialbase.downloader.a.c.f3232a, com.ss.android.socialbase.downloader.a.c.f3233b);
                        this.bfo = new d(bfm, "downloadChunk", com.ss.android.socialbase.downloader.a.c.c, com.ss.android.socialbase.downloader.a.c.d);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        }
    }

    public void a() {
        a((SparseArray<com.ss.android.socialbase.downloader.f.c>) null, (SparseArray<List<com.ss.android.socialbase.downloader.f.b>>) null, (b) null);
    }

    public void a(final SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray, final SparseArray<List<com.ss.android.socialbase.downloader.f.b>> sparseArray2, final b bVar) {
        try {
            Runnable runnable = new Runnable() { // from class: com.ss.android.socialbase.downloader.b.c.1
                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // java.lang.Runnable
                public void run() {
                    com.ss.android.socialbase.downloader.f.c cVar;
                    com.ss.android.socialbase.downloader.f.c cVar2;
                    com.ss.android.socialbase.downloader.f.c cVar3;
                    boolean z;
                    c.this.e();
                    if (c.bfm == null) {
                        return;
                    }
                    l lVarDL = com.ss.android.socialbase.downloader.downloader.b.DL();
                    SparseArray sparseArray3 = new SparseArray();
                    ArrayList arrayList = new ArrayList();
                    Cursor cursorRawQuery = null;
                    int i = 0;
                    try {
                        try {
                            try {
                                cursorRawQuery = c.bfm.rawQuery("SELECT * FROM downloader", null);
                                while (cursorRawQuery.moveToNext()) {
                                    com.ss.android.socialbase.downloader.f.c cVar4 = new com.ss.android.socialbase.downloader.f.c(cursorRawQuery);
                                    if (cVar4.Fp()) {
                                        cVar4.a(-5);
                                    }
                                    if (TextUtils.isEmpty(cVar4.k()) || TextUtils.isEmpty(cVar4.h())) {
                                        z = true;
                                    } else {
                                        z = (cVar4.q() == -3 && !new File(cVar4.k(), cVar4.h()).exists()) || (cVar4.q() == 1 && cVar4.Q() <= 0) || !(cVar4.q() == -3 || cVar4.Fj());
                                    }
                                    if (z) {
                                        arrayList.add(Integer.valueOf(cVar4.g()));
                                    } else {
                                        int iG = cVar4.g();
                                        int iA = lVarDL != null ? lVarDL.a(cVar4.j(), cVar4.k()) : 0;
                                        if (iA != iG) {
                                            cVar4.f(iA);
                                            sparseArray3.put(iG, cVar4);
                                        }
                                        if (sparseArray != null) {
                                            synchronized (sparseArray) {
                                                try {
                                                    sparseArray.put(cVar4.g(), cVar4);
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                if (cursorRawQuery != null) {
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Throwable th2) {
                                        th2.printStackTrace();
                                    }
                                }
                                c.this.a(arrayList, (SparseArray<com.ss.android.socialbase.downloader.f.c>) sparseArray3, (SparseArray<com.ss.android.socialbase.downloader.f.c>) sparseArray, (SparseArray<List<com.ss.android.socialbase.downloader.f.b>>) sparseArray2);
                                if (sparseArray != null) {
                                    synchronized (sparseArray) {
                                        ArrayList arrayList2 = new ArrayList();
                                        while (i < sparseArray.size()) {
                                            int iKeyAt = sparseArray.keyAt(i);
                                            if (iKeyAt != 0 && (cVar3 = (com.ss.android.socialbase.downloader.f.c) sparseArray.get(iKeyAt)) != null && !cVar3.Fk()) {
                                                arrayList2.add(Integer.valueOf(cVar3.g()));
                                                sparseArray2.remove(cVar3.g());
                                            }
                                            i++;
                                        }
                                        Iterator it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            sparseArray.remove(((Integer) it.next()).intValue());
                                        }
                                    }
                                }
                                if (bVar != null) {
                                    bVar.a();
                                    c.this.d = true;
                                }
                            } catch (Throwable th3) {
                                if (cursorRawQuery != null) {
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Throwable th4) {
                                        th4.printStackTrace();
                                    }
                                }
                                c.this.a(arrayList, (SparseArray<com.ss.android.socialbase.downloader.f.c>) sparseArray3, (SparseArray<com.ss.android.socialbase.downloader.f.c>) sparseArray, (SparseArray<List<com.ss.android.socialbase.downloader.f.b>>) sparseArray2);
                                try {
                                    if (sparseArray != null) {
                                        synchronized (sparseArray) {
                                            ArrayList arrayList3 = new ArrayList();
                                            while (i < sparseArray.size()) {
                                                int iKeyAt2 = sparseArray.keyAt(i);
                                                if (iKeyAt2 != 0 && (cVar2 = (com.ss.android.socialbase.downloader.f.c) sparseArray.get(iKeyAt2)) != null && !cVar2.Fk()) {
                                                    arrayList3.add(Integer.valueOf(cVar2.g()));
                                                    sparseArray2.remove(cVar2.g());
                                                }
                                                i++;
                                            }
                                            Iterator it2 = arrayList3.iterator();
                                            while (it2.hasNext()) {
                                                sparseArray.remove(((Integer) it2.next()).intValue());
                                            }
                                        }
                                    }
                                    if (bVar != null) {
                                        bVar.a();
                                        c.this.d = true;
                                        throw th3;
                                    }
                                    throw th3;
                                } catch (Throwable th5) {
                                    th5.printStackTrace();
                                    throw th3;
                                }
                            }
                        } catch (Throwable th6) {
                            th6.printStackTrace();
                            if (cursorRawQuery != null) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Throwable th7) {
                                    th7.printStackTrace();
                                }
                            }
                            c.this.a(arrayList, (SparseArray<com.ss.android.socialbase.downloader.f.c>) sparseArray3, (SparseArray<com.ss.android.socialbase.downloader.f.c>) sparseArray, (SparseArray<List<com.ss.android.socialbase.downloader.f.b>>) sparseArray2);
                            if (sparseArray != null) {
                                synchronized (sparseArray) {
                                    ArrayList arrayList4 = new ArrayList();
                                    while (i < sparseArray.size()) {
                                        int iKeyAt3 = sparseArray.keyAt(i);
                                        if (iKeyAt3 != 0 && (cVar = (com.ss.android.socialbase.downloader.f.c) sparseArray.get(iKeyAt3)) != null && !cVar.Fk()) {
                                            arrayList4.add(Integer.valueOf(cVar.g()));
                                            sparseArray2.remove(cVar.g());
                                        }
                                        i++;
                                    }
                                    Iterator it3 = arrayList4.iterator();
                                    while (it3.hasNext()) {
                                        sparseArray.remove(((Integer) it3.next()).intValue());
                                    }
                                }
                            }
                            if (bVar != null) {
                                bVar.a();
                                c.this.d = true;
                            }
                        }
                    } catch (Throwable th8) {
                        th8.printStackTrace();
                    }
                }
            };
            ExecutorService executorServiceDF = com.ss.android.socialbase.downloader.downloader.b.DF();
            if (executorServiceDF != null) {
                executorServiceDF.execute(runnable);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void f() {
        bfm.beginTransaction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Integer> list, SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray, SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray2, SparseArray<List<com.ss.android.socialbase.downloader.f.b>> sparseArray3) {
        int size = sparseArray.size();
        if (size < 0 || bfm == null) {
            return;
        }
        synchronized (bfm) {
            try {
                try {
                    f();
                    if (!list.isEmpty()) {
                        String strJoin = TextUtils.join(", ", list);
                        bfm.delete("downloader", "_id IN (?)", new String[]{strJoin});
                        bfm.delete("downloadChunk", "_id IN (?)", new String[]{strJoin});
                    }
                    for (int i = 0; i < size; i++) {
                        int iKeyAt = sparseArray.keyAt(i);
                        com.ss.android.socialbase.downloader.f.c cVar = sparseArray.get(iKeyAt);
                        bfm.delete("downloader", "_id = ?", new String[]{String.valueOf(iKeyAt)});
                        bfm.insert("downloader", null, cVar.Es());
                        if (cVar.Fr() > 1) {
                            List<com.ss.android.socialbase.downloader.f.b> listGG = gG(iKeyAt);
                            if (listGG.size() > 0) {
                                bfm.delete("downloadChunk", "_id = ?", new String[]{String.valueOf(iKeyAt)});
                                for (com.ss.android.socialbase.downloader.f.b bVar : listGG) {
                                    bVar.b(cVar.g());
                                    bfm.insert("downloadChunk", null, bVar.Eo());
                                }
                            }
                        }
                    }
                    if (sparseArray2 != null && sparseArray3 != null) {
                        synchronized (sparseArray2) {
                            int size2 = sparseArray2.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                int iG = sparseArray2.valueAt(i2).g();
                                List<com.ss.android.socialbase.downloader.f.b> listA = com.ss.android.socialbase.downloader.j.d.a(gG(iG));
                                if (listA != null && listA.size() > 0) {
                                    sparseArray3.put(iG, listA);
                                }
                            }
                        }
                    }
                    bfm.setTransactionSuccessful();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                g();
            } catch (Throwable th2) {
                g();
                throw th2;
            }
        }
    }

    public boolean b(int i) {
        try {
            return gF(i) != null;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gF(int i) throws Throwable {
        Cursor cursorRawQuery;
        e();
        ?? r1 = 0;
        try {
            try {
                if (bfm != null) {
                    try {
                        cursorRawQuery = bfm.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloader", "_id"), new String[]{Integer.toString(i)});
                        try {
                            if (cursorRawQuery.moveToNext()) {
                                com.ss.android.socialbase.downloader.f.c cVar = new com.ss.android.socialbase.downloader.f.c(cursorRawQuery);
                                if (cursorRawQuery != null) {
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Throwable th) {
                                        th.printStackTrace();
                                    }
                                }
                                return cVar;
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            th.printStackTrace();
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursorRawQuery = null;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                r1 = i;
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.b> gG(int i) {
        ArrayList arrayList = new ArrayList();
        e();
        if (bfm != null) {
            Cursor cursorRawQuery = null;
            try {
                try {
                    try {
                        cursorRawQuery = bfm.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloadChunk", "_id"), new String[]{Integer.toString(i)});
                        while (cursorRawQuery.moveToNext()) {
                            arrayList.add(new com.ss.android.socialbase.downloader.f.b(cursorRawQuery));
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (Throwable th) {
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th3.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void e(final int i) {
        e();
        if (bfm == null || this.bfo == null) {
            return;
        }
        if (com.ss.android.socialbase.downloader.j.d.e()) {
            ExecutorService executorServiceDF = com.ss.android.socialbase.downloader.downloader.b.DF();
            if (executorServiceDF == null) {
                return;
            }
            executorServiceDF.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.b.c.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        c.this.a(i, c.this.bfo.Du());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            return;
        }
        try {
            a(i, this.bfo.Du());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                sQLiteStatement.bindLong(1, i);
                sQLiteStatement.execute();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(final com.ss.android.socialbase.downloader.f.b bVar) {
        e();
        if (bfm == null || this.bfo == null) {
            return;
        }
        if (com.ss.android.socialbase.downloader.j.d.e()) {
            ExecutorService executorServiceDF = com.ss.android.socialbase.downloader.downloader.b.DF();
            if (executorServiceDF == null) {
                return;
            }
            executorServiceDF.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.b.c.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        c.this.a(bVar, c.this.bfo.Dt());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            return;
        }
        try {
            a(bVar, this.bfo.Dt());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(com.ss.android.socialbase.downloader.f.b bVar) {
        a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ss.android.socialbase.downloader.f.c cVar, SQLiteStatement sQLiteStatement) {
        if (cVar == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                cVar.a(sQLiteStatement);
                sQLiteStatement.executeInsert();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ss.android.socialbase.downloader.f.b bVar, SQLiteStatement sQLiteStatement) {
        if (bVar == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                bVar.a(sQLiteStatement);
                sQLiteStatement.executeInsert();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(final int i, final int i2, final long j) {
        e();
        if (i == 0 || i2 < 0 || j < 0 || bfm == null || this.bfo == null) {
            return;
        }
        if (com.ss.android.socialbase.downloader.j.d.e()) {
            ExecutorService executorServiceDF = com.ss.android.socialbase.downloader.downloader.b.DF();
            if (executorServiceDF == null) {
                return;
            }
            executorServiceDF.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.b.c.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        c.this.a(i, i2, j, c.this.bfo.Dv());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            return;
        }
        try {
            a(i, i2, j, this.bfo.Dv());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(final int i, final int i2, final int i3, final long j) {
        e();
        if (i == 0 || i2 < 0 || i3 < 0 || j < 0 || bfm == null || this.bfo == null) {
            return;
        }
        if (com.ss.android.socialbase.downloader.j.d.e()) {
            ExecutorService executorServiceDF = com.ss.android.socialbase.downloader.downloader.b.DF();
            if (executorServiceDF == null) {
                return;
            }
            executorServiceDF.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.b.c.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        c.this.a(i, i2, i3, j, c.this.bfo.Dv());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            return;
        }
        try {
            a(i, i2, i3, j, this.bfo.Dv());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(final int i, final int i2, final int i3, final int i4) {
        e();
        if (i == 0 || i3 < 0 || i4 == i2 || i4 < 0 || bfm == null || this.bfo == null) {
            return;
        }
        if (com.ss.android.socialbase.downloader.j.d.e()) {
            ExecutorService executorServiceDF = com.ss.android.socialbase.downloader.downloader.b.DF();
            if (executorServiceDF == null) {
                return;
            }
            executorServiceDF.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.b.c.10
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        c.this.a(i, i2, i3, i4, c.this.bfo.Dv());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            return;
        }
        try {
            a(i, i2, i3, i4, this.bfo.Dv());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, int i3, int i4, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("chunkIndex", Integer.valueOf(i4));
                    bfm.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ? AND hostChunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2), Integer.toString(i3)});
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, long j, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("curOffset", Long.valueOf(j));
                bfm.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2)});
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, int i3, long j, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("curOffset", Long.valueOf(j));
                    bfm.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ? AND hostChunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2), Integer.toString(i3)});
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void b(com.ss.android.socialbase.downloader.f.c cVar, SQLiteStatement sQLiteStatement) {
        if (cVar == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                cVar.a(sQLiteStatement);
                sQLiteStatement.bindLong(cVar.f() + 1, cVar.g());
                sQLiteStatement.execute();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c bh(int i, int i2) {
        e();
        if (bfm == null) {
            return null;
        }
        int i3 = 10;
        while (bfm.isDbLockedByCurrentThread() && (i3 = i3 - 1) >= 0) {
            try {
                try {
                    Thread.sleep(5L);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("chunkCount", Integer.valueOf(i2));
        bfm.update("downloader", contentValues, "_id = ? ", new String[]{Integer.toString(i)});
        return null;
    }

    private void h(final com.ss.android.socialbase.downloader.f.c cVar) {
        e();
        if (bfm == null || this.bfn == null) {
            return;
        }
        if (com.ss.android.socialbase.downloader.j.d.e()) {
            ExecutorService executorServiceDF = com.ss.android.socialbase.downloader.downloader.b.DF();
            if (executorServiceDF == null) {
                return;
            }
            executorServiceDF.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.b.c.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        c.this.a(cVar, c.this.bfn.Dt());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            return;
        }
        try {
            a(cVar, this.bfn.Dt());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean c(final com.ss.android.socialbase.downloader.f.c cVar) {
        e();
        if (cVar == null || bfm == null) {
            return false;
        }
        if (com.ss.android.socialbase.downloader.j.d.e()) {
            ExecutorService executorServiceDF = com.ss.android.socialbase.downloader.downloader.b.DF();
            if (executorServiceDF == null) {
                return false;
            }
            executorServiceDF.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.b.c.2
                @Override // java.lang.Runnable
                public void run() {
                    c.this.i(cVar);
                }
            });
            return true;
        }
        i(cVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return;
        }
        try {
            if (!b(cVar.g())) {
                h(cVar);
            } else {
                if (this.bfn == null) {
                    return;
                }
                try {
                    b(cVar, this.bfn.Dv());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void g() {
        try {
            if (bfm == null || !bfm.inTransaction()) {
                return;
            }
            bfm.endTransaction();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean gD(int i) {
        d dVar;
        e();
        if (bfm == null || (dVar = this.bfn) == null) {
            return false;
        }
        try {
            a(i, dVar.Du());
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean gH(final int i) {
        if (com.ss.android.socialbase.downloader.j.d.e()) {
            ExecutorService executorServiceDF = com.ss.android.socialbase.downloader.downloader.b.DF();
            if (executorServiceDF == null) {
                return false;
            }
            executorServiceDF.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.b.c.3
                @Override // java.lang.Runnable
                public void run() {
                    c.this.gD(i);
                    c.this.e(i);
                }
            });
            return true;
        }
        gD(i);
        e(i);
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b() {
        e();
        if (bfm == null) {
            return;
        }
        if (com.ss.android.socialbase.downloader.j.d.e()) {
            ExecutorService executorServiceDF = com.ss.android.socialbase.downloader.downloader.b.DF();
            if (executorServiceDF == null) {
                return;
            }
            executorServiceDF.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.b.c.4
                @Override // java.lang.Runnable
                public void run() {
                    c.this.h();
                }
            });
            return;
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void h() {
        try {
            try {
                f();
                bfm.delete("downloader", null, null);
                bfm.delete("downloadChunk", null, null);
                bfm.setTransactionSuccessful();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            g();
        } catch (Throwable th2) {
            g();
            throw th2;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c a(int i, long j, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 3);
        contentValues.put("totalBytes", Long.valueOf(j));
        contentValues.put("eTag", str);
        if (!TextUtils.isEmpty(str2)) {
            contentValues.put("name", str2);
        }
        b(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c i(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 4);
        contentValues.put("curBytes", Long.valueOf(j));
        b(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c j(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-1));
        contentValues.put("curBytes", Long.valueOf(j));
        if (j > 0) {
            contentValues.put("isFirstDownload", (Integer) 0);
        }
        b(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gI(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 5);
        contentValues.put("isFirstDownload", (Integer) 0);
        b(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c k(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-3));
        contentValues.put("curBytes", Long.valueOf(j));
        contentValues.put("isFirstDownload", (Integer) 0);
        contentValues.put("isFirstSuccess", (Integer) 0);
        b(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c l(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-2));
        contentValues.put("curBytes", Long.valueOf(j));
        b(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gJ(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 1);
        b(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c gK(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-7));
        b(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean c() {
        return this.d;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(int i, List<com.ss.android.socialbase.downloader.f.b> list) {
        try {
            e(i);
            if (list != null) {
                for (com.ss.android.socialbase.downloader.f.b bVar : list) {
                    if (bVar != null) {
                        a(bVar);
                        if (bVar.g()) {
                            Iterator<com.ss.android.socialbase.downloader.f.b> it = bVar.h().iterator();
                            while (it.hasNext()) {
                                a(it.next());
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void b(final int i, final ContentValues contentValues) {
        e();
        if (bfm == null) {
            return;
        }
        if (com.ss.android.socialbase.downloader.j.d.e()) {
            ExecutorService executorServiceDF = com.ss.android.socialbase.downloader.downloader.b.DF();
            if (executorServiceDF == null) {
                return;
            }
            executorServiceDF.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.b.c.5
                @Override // java.lang.Runnable
                public void run() {
                    c.this.c(i, contentValues);
                }
            });
            return;
        }
        c(i, contentValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i, ContentValues contentValues) {
        int i2 = 10;
        while (bfm.isDbLockedByCurrentThread() && (i2 = i2 - 1) >= 0) {
            try {
                try {
                    Thread.sleep(5L);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
        try {
            bfm.update("downloader", contentValues, "_id = ? ", new String[]{String.valueOf(i)});
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }
}
