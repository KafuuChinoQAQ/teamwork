package com.ss.android.socialbase.downloader.f;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new Parcelable.Creator<b>() { // from class: com.ss.android.socialbase.downloader.f.b.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ho, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i) {
            return new b[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3288a = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3289b;
    private long c;
    private AtomicLong d;
    private long e;
    private long f;
    private int g;
    private AtomicInteger h;
    private long i;
    private List<b> j;
    private b k;
    private int l;
    private boolean m;
    private AtomicBoolean n;
    private com.ss.android.socialbase.downloader.i.b o;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private b(a aVar) {
        if (aVar == null) {
            return;
        }
        this.f3289b = aVar.f3290a;
        this.c = aVar.f3291b;
        this.d = new AtomicLong(aVar.c);
        this.e = aVar.d;
        this.f = aVar.e;
        this.g = aVar.f;
        this.i = aVar.g;
        this.h = new AtomicInteger(-1);
        a(aVar.bgA);
        this.n = new AtomicBoolean(false);
    }

    public b(Cursor cursor) {
        if (cursor == null) {
            return;
        }
        this.f3289b = cursor.getInt(cursor.getColumnIndex("_id"));
        this.g = cursor.getInt(cursor.getColumnIndex("chunkIndex"));
        this.c = cursor.getLong(cursor.getColumnIndex("startOffset"));
        int columnIndex = cursor.getColumnIndex("curOffset");
        if (columnIndex != -1) {
            this.d = new AtomicLong(cursor.getLong(columnIndex));
        } else {
            this.d = new AtomicLong(0L);
        }
        this.e = cursor.getLong(cursor.getColumnIndex("endOffset"));
        int columnIndex2 = cursor.getColumnIndex("hostChunkIndex");
        if (columnIndex2 != -1) {
            this.h = new AtomicInteger(cursor.getInt(columnIndex2));
        } else {
            this.h = new AtomicInteger(-1);
        }
        int columnIndex3 = cursor.getColumnIndex("chunkContentLen");
        if (columnIndex3 != -1) {
            this.f = cursor.getLong(columnIndex3);
        }
        this.n = new AtomicBoolean(false);
    }

    protected b(Parcel parcel) {
        this.f3289b = parcel.readInt();
        this.c = parcel.readLong();
        this.d = new AtomicLong(parcel.readLong());
        this.e = parcel.readLong();
        this.f = parcel.readLong();
        this.g = parcel.readInt();
        this.h = new AtomicInteger(parcel.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3289b);
        parcel.writeLong(this.c);
        AtomicLong atomicLong = this.d;
        parcel.writeLong(atomicLong != null ? atomicLong.get() : 0L);
        parcel.writeLong(this.e);
        parcel.writeLong(this.f);
        parcel.writeInt(this.g);
        AtomicInteger atomicInteger = this.h;
        parcel.writeInt(atomicInteger != null ? atomicInteger.get() : -1);
    }

    public ContentValues Eo() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Integer.valueOf(this.f3289b));
        contentValues.put("chunkIndex", Integer.valueOf(this.g));
        contentValues.put("startOffset", Long.valueOf(this.c));
        contentValues.put("curOffset", Long.valueOf(o()));
        contentValues.put("endOffset", Long.valueOf(this.e));
        contentValues.put("chunkContentLen", Long.valueOf(this.f));
        contentValues.put("hostChunkIndex", Integer.valueOf(b()));
        return contentValues;
    }

    public void a(SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement == null) {
            return;
        }
        this.l = 0;
        sQLiteStatement.clearBindings();
        int i = this.l + 1;
        this.l = i;
        sQLiteStatement.bindLong(i, this.f3289b);
        int i2 = this.l + 1;
        this.l = i2;
        sQLiteStatement.bindLong(i2, this.g);
        int i3 = this.l + 1;
        this.l = i3;
        sQLiteStatement.bindLong(i3, this.c);
        int i4 = this.l + 1;
        this.l = i4;
        sQLiteStatement.bindLong(i4, o());
        int i5 = this.l + 1;
        this.l = i5;
        sQLiteStatement.bindLong(i5, this.e);
        int i6 = this.l + 1;
        this.l = i6;
        sQLiteStatement.bindLong(i6, this.f);
        int i7 = this.l + 1;
        this.l = i7;
        sQLiteStatement.bindLong(i7, b());
    }

    public int b() {
        AtomicInteger atomicInteger = this.h;
        if (atomicInteger == null) {
            return -1;
        }
        return atomicInteger.get();
    }

    public void a(int i) {
        AtomicInteger atomicInteger = this.h;
        if (atomicInteger == null) {
            this.h = new AtomicInteger(i);
        } else {
            atomicInteger.set(i);
        }
    }

    public boolean c() {
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean == null) {
            return false;
        }
        return atomicBoolean.get();
    }

    public void a(com.ss.android.socialbase.downloader.i.b bVar) {
        this.o = bVar;
        s();
    }

    public void a(boolean z) {
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean == null) {
            this.n = new AtomicBoolean(z);
        } else {
            atomicBoolean.set(z);
        }
        this.o = null;
    }

    public void a(b bVar) {
        this.k = bVar;
        b bVar2 = this.k;
        if (bVar2 != null) {
            a(bVar2.t());
        }
    }

    public b Ep() {
        return this.k;
    }

    public boolean e() {
        return b() == -1;
    }

    public b Eq() {
        b bVar = !e() ? this.k : this;
        if (bVar == null || !bVar.g()) {
            return null;
        }
        return bVar.h().get(0);
    }

    public boolean g() {
        List<b> list = this.j;
        return list != null && list.size() > 0;
    }

    public void a(List<b> list) {
        this.j = list;
    }

    public List<b> h() {
        return this.j;
    }

    public boolean i() {
        b bVar = this.k;
        if (bVar == null) {
            return true;
        }
        if (!bVar.g()) {
            return false;
        }
        for (int i = 0; i < this.k.h().size(); i++) {
            b bVar2 = this.k.h().get(i);
            if (bVar2 != null) {
                int iIndexOf = this.k.h().indexOf(this);
                if (iIndexOf > i && !bVar2.j()) {
                    return false;
                }
                if (iIndexOf == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void b(boolean z) {
        this.m = z;
    }

    public boolean j() {
        long j = this.c;
        if (e()) {
            long j2 = this.i;
            if (j2 > this.c) {
                j = j2;
            }
        }
        return o() - j >= this.f;
    }

    public long k() {
        b bVar = this.k;
        if (bVar == null || bVar.h() == null) {
            return -1L;
        }
        int iIndexOf = this.k.h().indexOf(this);
        boolean z = false;
        for (int i = 0; i < this.k.h().size(); i++) {
            b bVar2 = this.k.h().get(i);
            if (bVar2 != null) {
                if (z) {
                    return bVar2.o();
                }
                if (iIndexOf == i) {
                    z = true;
                }
            }
        }
        return -1L;
    }

    public void b(int i) {
        this.f3289b = i;
    }

    public void c(int i) {
        this.g = i;
    }

    public void a(long j) {
        this.f = j;
    }

    public int l() {
        return this.f3289b;
    }

    public long m() {
        return this.c;
    }

    public long n() {
        AtomicLong atomicLong = this.d;
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    public long o() {
        if (e() && g()) {
            long jN = 0;
            for (int i = 0; i < this.j.size(); i++) {
                b bVar = this.j.get(i);
                if (bVar != null) {
                    if (!bVar.j()) {
                        return bVar.n();
                    }
                    if (jN < bVar.n()) {
                        jN = bVar.n();
                    }
                }
            }
            return jN;
        }
        return n();
    }

    public void b(long j) {
        AtomicLong atomicLong = this.d;
        if (atomicLong != null) {
            atomicLong.set(j);
        } else {
            this.d = new AtomicLong(j);
        }
    }

    public long p() {
        long jO = o() - this.c;
        if (g()) {
            jO = 0;
            for (int i = 0; i < this.j.size(); i++) {
                b bVar = this.j.get(i);
                if (bVar != null) {
                    jO += bVar.o() - bVar.m();
                }
            }
        }
        return jO;
    }

    public long q() {
        return this.e;
    }

    public long r() {
        return this.f;
    }

    public void s() {
        this.i = o();
    }

    public long cb(boolean z) {
        long jO = o();
        long j = this.f;
        long j2 = this.i;
        long j3 = j - (jO - j2);
        if (!z && jO == j2) {
            j3 = j - (jO - this.c);
        }
        com.ss.android.socialbase.downloader.e.a.b("DownloadChunk", "contentLength:" + this.f + " curOffset:" + o() + " oldOffset:" + this.i + " retainLen:" + j3);
        if (j3 < 0) {
            return 0L;
        }
        return j3;
    }

    public List<b> m(int i, long j) {
        long jQ;
        long j2;
        long jM;
        long j3;
        if (!e() || g()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long jN = n();
        int i2 = 1;
        long jCb = cb(true);
        long j4 = jCb / ((long) i);
        com.ss.android.socialbase.downloader.e.a.b(f3288a, "retainLen:" + jCb + " divideChunkForReuse chunkSize:" + j4 + " current host downloadChunk index:" + this.g);
        long j5 = jN;
        int i3 = 0;
        while (i3 < i) {
            if (i3 == 0) {
                j2 = j4;
                jM = m();
                j3 = (j5 + j4) - 1;
            } else {
                int i4 = i - 1;
                if (i3 == i4) {
                    long jQ2 = q();
                    if (jQ2 > j5) {
                        j2 = 1 + (jQ2 - j5);
                        j3 = jQ2;
                        jM = j5;
                    } else {
                        j2 = jCb - (((long) i4) * j4);
                        j3 = jQ2;
                        jM = j5;
                    }
                } else {
                    j2 = j4;
                    jM = j5;
                    j3 = (j5 + j4) - 1;
                }
            }
            a aVarAa = new a(this.f3289b).hp((-i3) - i2).W(jM).X(j5).aa(j5);
            long j6 = j3;
            long j7 = j5;
            long j8 = j2;
            b bVarEr = aVarAa.Y(j6).Z(j8).c(this).Er();
            com.ss.android.socialbase.downloader.e.a.b(f3288a, "divide sub chunk : " + i3 + " startOffset:" + jM + " curOffset:" + j7 + " endOffset:" + j6 + " contentLen:" + j8);
            arrayList.add(bVarEr);
            j5 = j7 + j4;
            i3++;
            jCb = jCb;
            i2 = 1;
        }
        long jR = 0;
        for (int size = arrayList.size() - 1; size > 0; size--) {
            b bVar = arrayList.get(size);
            if (bVar != null) {
                jR += bVar.r();
            }
        }
        com.ss.android.socialbase.downloader.e.a.b(f3288a, "reuseChunkContentLen:" + jR);
        b bVar2 = arrayList.get(0);
        if (bVar2 != null) {
            if (q() == 0) {
                jQ = j - m();
            } else {
                jQ = (q() - m()) + 1;
            }
            bVar2.a(jQ - jR);
            bVar2.c(this.g);
            com.ss.android.socialbase.downloader.i.b bVar3 = this.o;
            if (bVar3 != null) {
                bVar3.a(bVar2.q(), r() - jR);
            }
        }
        a(arrayList);
        return arrayList;
    }

    public int t() {
        return this.g;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3291b;
        private b bgA;
        private long c;
        private long d;
        private long e;
        private int f;
        private long g;

        public a(int i) {
            this.f3290a = i;
        }

        public a W(long j) {
            this.f3291b = j;
            return this;
        }

        public a X(long j) {
            this.c = j;
            return this;
        }

        public a Y(long j) {
            this.d = j;
            return this;
        }

        public a Z(long j) {
            this.e = j;
            return this;
        }

        public a hp(int i) {
            this.f = i;
            return this;
        }

        public a c(b bVar) {
            this.bgA = bVar;
            return this;
        }

        public a aa(long j) {
            this.g = j;
            return this;
        }

        public b Er() {
            return new b(this);
        }
    }
}
