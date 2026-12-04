package com.ss.android.socialbase.downloader.f;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.ss.android.socialbase.downloader.a.g;
import com.ss.android.socialbase.downloader.a.i;
import com.ss.android.socialbase.downloader.a.j;
import com.ss.android.socialbase.downloader.downloader.k;
import com.tencent.smtt.sdk.TbsReaderView;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new Parcelable.Creator<c>() { // from class: com.ss.android.socialbase.downloader.f.c.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: hq, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i) {
            return new c[i];
        }
    };
    private String A;
    private int B;
    private j C;
    private boolean D;
    private com.ss.android.socialbase.downloader.a.a E;
    private boolean F;
    private boolean G;
    private boolean H;
    private String I;
    private int J;
    private int K;
    private int L;
    private AtomicLong M;
    private long N;
    private AtomicInteger O;
    private boolean P;
    private boolean Q;
    private long R;
    private boolean S;
    private boolean T;
    private long U;
    private StringBuffer V;
    private int W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3292a;
    private List<String> aa;
    private com.ss.android.socialbase.downloader.a.b ab;
    private boolean ac;
    private g ad;
    private String ae;
    private int af;
    private String ag;
    private AtomicLong ah;
    private volatile boolean ai;
    private volatile List<com.ss.android.socialbase.downloader.c.d> aj;
    private boolean ak;
    private boolean al;
    private boolean am;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3293b;
    private String c;
    private String d;
    private String e;
    private String f;
    private boolean g;
    private String h;
    private List<e> i;
    private int j;
    private String[] k;
    private int[] l;
    private int m;
    private boolean n;
    private boolean o;
    private int p;
    private int q;
    private List<String> r;
    private boolean s;
    private String t;
    private boolean u;
    private String v;
    private String w;
    private boolean x;
    private boolean y;
    private boolean z;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public c() {
        this.C = j.DELAY_RETRY_NONE;
        this.D = false;
        this.E = com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_NONE;
        this.L = 1;
        this.P = true;
        this.Q = true;
        this.ab = com.ss.android.socialbase.downloader.a.b.BYTE_INVALID_RETRY_STATUS_NONE;
        this.ad = g.ENQUEUE_NONE;
        this.ah = new AtomicLong(0L);
        this.al = true;
    }

    private c(a aVar) {
        this.C = j.DELAY_RETRY_NONE;
        this.D = false;
        this.E = com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_NONE;
        this.L = 1;
        this.P = true;
        this.Q = true;
        this.ab = com.ss.android.socialbase.downloader.a.b.BYTE_INVALID_RETRY_STATUS_NONE;
        this.ad = g.ENQUEUE_NONE;
        this.ah = new AtomicLong(0L);
        this.al = true;
        if (aVar == null) {
            return;
        }
        this.f3293b = aVar.f3294a;
        this.c = aVar.f3295b;
        this.d = aVar.c;
        this.e = aVar.d;
        this.f = aVar.e;
        this.O = new AtomicInteger(0);
        this.M = new AtomicLong(0L);
        this.h = aVar.g;
        this.g = aVar.f;
        this.i = aVar.h;
        this.j = aVar.i;
        this.m = aVar.l;
        this.n = aVar.m;
        this.k = aVar.bgB;
        this.l = aVar.k;
        this.o = aVar.n;
        this.p = aVar.o;
        this.q = aVar.p;
        this.r = aVar.bgC;
        this.s = aVar.r;
        this.t = aVar.s;
        this.u = aVar.t;
        this.x = aVar.A;
        this.X = aVar.u;
        this.Y = aVar.v;
        this.y = aVar.w;
        this.z = aVar.x;
        this.v = aVar.y;
        this.w = aVar.z;
        this.D = aVar.B;
        this.ac = aVar.C;
        this.ad = aVar.bee;
        this.F = aVar.E;
        this.G = aVar.F;
        this.al = aVar.G;
        this.am = aVar.H;
    }

    public void a(Parcel parcel) {
        this.f3292a = parcel.readInt();
        this.f3293b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readByte() != 0;
        this.h = parcel.readString();
        this.i = parcel.createTypedArrayList(e.CREATOR);
        this.j = parcel.readInt();
        this.k = parcel.createStringArray();
        this.l = parcel.createIntArray();
        this.m = parcel.readInt();
        this.n = parcel.readByte() != 0;
        this.o = parcel.readByte() != 0;
        this.p = parcel.readInt();
        this.q = parcel.readInt();
        this.r = parcel.createStringArrayList();
        this.s = parcel.readByte() != 0;
        this.t = parcel.readString();
        this.u = parcel.readByte() != 0;
        this.v = parcel.readString();
        this.w = parcel.readString();
        this.x = parcel.readByte() != 0;
        this.y = parcel.readByte() != 0;
        this.z = parcel.readByte() != 0;
        this.A = parcel.readString();
        this.B = parcel.readInt();
        h(parcel.readInt());
        this.D = parcel.readByte() != 0;
        this.H = parcel.readByte() != 0;
        this.I = parcel.readString();
        this.J = parcel.readInt();
        this.K = parcel.readInt();
        this.L = parcel.readInt();
        a(parcel.readLong());
        this.N = parcel.readLong();
        a(parcel.readInt());
        this.R = parcel.readLong();
        this.S = parcel.readByte() != 0;
        this.T = parcel.readByte() != 0;
        try {
            if (this.V == null) {
                this.V = new StringBuffer(parcel.readString());
            } else {
                this.V.delete(0, this.V.length()).append(parcel.readString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.X = parcel.readByte() != 0;
        this.Y = parcel.readByte() != 0;
        this.Z = parcel.readByte() != 0;
        this.aa = parcel.createStringArrayList();
        this.ac = parcel.readByte() != 0;
        g(parcel.readInt());
        this.F = parcel.readByte() != 0;
        this.af = parcel.readInt();
        this.ag = parcel.readString();
        this.ai = parcel.readByte() != 0;
        this.ak = parcel.readByte() != 0;
        this.al = parcel.readByte() != 0;
        this.am = parcel.readByte() != 0;
    }

    public boolean a() {
        long j = this.ah.get();
        return j == 0 || SystemClock.uptimeMillis() - j > 20;
    }

    public void b() {
        this.ah.set(SystemClock.uptimeMillis());
    }

    public String c() {
        return this.ae;
    }

    public void a(String str) {
        this.ae = str;
    }

    protected c(Parcel parcel) {
        this.C = j.DELAY_RETRY_NONE;
        this.D = false;
        this.E = com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_NONE;
        this.L = 1;
        this.P = true;
        this.Q = true;
        this.ab = com.ss.android.socialbase.downloader.a.b.BYTE_INVALID_RETRY_STATUS_NONE;
        this.ad = g.ENQUEUE_NONE;
        this.ah = new AtomicLong(0L);
        this.al = true;
        a(parcel);
    }

    private void g(int i) {
        if (i == g.ENQUEUE_HEAD.ordinal()) {
            this.ad = g.ENQUEUE_HEAD;
        } else if (i == g.ENQUEUE_TAIL.ordinal()) {
            this.ad = g.ENQUEUE_TAIL;
        } else {
            this.ad = g.ENQUEUE_NONE;
        }
    }

    private void h(int i) {
        if (i == j.DELAY_RETRY_WAITING.ordinal()) {
            this.C = j.DELAY_RETRY_WAITING;
            return;
        }
        if (i == j.DELAY_RETRY_DOWNLOADING.ordinal()) {
            this.C = j.DELAY_RETRY_DOWNLOADING;
        } else if (i == j.DELAY_RETRY_DOWNLOADED.ordinal()) {
            this.C = j.DELAY_RETRY_DOWNLOADED;
        } else {
            this.C = j.DELAY_RETRY_NONE;
        }
    }

    public String d() {
        StringBuffer stringBuffer = this.V;
        return (stringBuffer == null || stringBuffer.length() == 0) ? "" : this.V.toString();
    }

    public c(Cursor cursor) {
        this.C = j.DELAY_RETRY_NONE;
        this.D = false;
        this.E = com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_NONE;
        this.L = 1;
        this.P = true;
        this.Q = true;
        this.ab = com.ss.android.socialbase.downloader.a.b.BYTE_INVALID_RETRY_STATUS_NONE;
        this.ad = g.ENQUEUE_NONE;
        this.ah = new AtomicLong(0L);
        this.al = true;
        if (cursor == null) {
            return;
        }
        try {
            int columnIndex = cursor.getColumnIndex("_id");
            if (columnIndex != -1) {
                this.f3292a = cursor.getInt(columnIndex);
            }
            int columnIndex2 = cursor.getColumnIndex("name");
            if (columnIndex2 != -1) {
                this.f3293b = cursor.getString(columnIndex2);
            }
            int columnIndex3 = cursor.getColumnIndex(Message.TITLE);
            if (columnIndex3 != -1) {
                this.c = cursor.getString(columnIndex3);
            }
            int columnIndex4 = cursor.getColumnIndex(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
            if (columnIndex4 != -1) {
                this.d = cursor.getString(columnIndex4);
            }
            int columnIndex5 = cursor.getColumnIndex("savePath");
            if (columnIndex5 != -1) {
                this.e = cursor.getString(columnIndex5);
            }
            int columnIndex6 = cursor.getColumnIndex(TbsReaderView.KEY_TEMP_PATH);
            if (columnIndex6 != -1) {
                this.f = cursor.getString(columnIndex6);
            }
            int columnIndex7 = cursor.getColumnIndex("chunkCount");
            if (columnIndex7 != -1) {
                this.L = cursor.getInt(columnIndex7);
            }
            int columnIndex8 = cursor.getColumnIndex("status");
            if (columnIndex8 != -1) {
                this.O = new AtomicInteger(cursor.getInt(columnIndex8));
            } else {
                this.O = new AtomicInteger(0);
            }
            int columnIndex9 = cursor.getColumnIndex("curBytes");
            if (columnIndex9 != -1) {
                this.M = new AtomicLong(cursor.getLong(columnIndex9));
            } else {
                this.M = new AtomicLong(0L);
            }
            int columnIndex10 = cursor.getColumnIndex("totalBytes");
            if (columnIndex10 != -1) {
                this.N = cursor.getLong(columnIndex10);
            }
            int columnIndex11 = cursor.getColumnIndex("eTag");
            if (columnIndex11 != -1) {
                this.A = cursor.getString(columnIndex11);
            }
            int columnIndex12 = cursor.getColumnIndex("onlyWifi");
            if (columnIndex12 != -1) {
                this.g = cursor.getInt(columnIndex12) != 0;
            }
            int columnIndex13 = cursor.getColumnIndex("force");
            if (columnIndex13 != -1) {
                this.n = cursor.getInt(columnIndex13) != 0;
            }
            int columnIndex14 = cursor.getColumnIndex("retryCount");
            if (columnIndex14 != -1) {
                this.m = cursor.getInt(columnIndex14);
            }
            int columnIndex15 = cursor.getColumnIndex("extra");
            if (columnIndex15 != -1) {
                this.h = cursor.getString(columnIndex15);
            }
            int columnIndex16 = cursor.getColumnIndex("mimeType");
            if (columnIndex16 != -1) {
                this.t = cursor.getString(columnIndex16);
            }
            int columnIndex17 = cursor.getColumnIndex("notificationEnable");
            if (columnIndex17 != -1) {
                this.s = cursor.getInt(columnIndex17) != 0;
            }
            int columnIndex18 = cursor.getColumnIndex("notificationVisibility");
            if (columnIndex18 != -1) {
                this.K = cursor.getInt(columnIndex18);
            }
            int columnIndex19 = cursor.getColumnIndex("isFirstDownload");
            if (columnIndex19 != -1) {
                this.P = cursor.getInt(columnIndex19) == 1;
            }
            int columnIndex20 = cursor.getColumnIndex("isFirstSuccess");
            if (columnIndex20 != -1) {
                this.Q = cursor.getInt(columnIndex20) == 1;
            }
            int columnIndex21 = cursor.getColumnIndex("needHttpsToHttpRetry");
            if (columnIndex21 != -1) {
                this.u = cursor.getInt(columnIndex21) == 1;
            }
            int columnIndex22 = cursor.getColumnIndex("downloadTime");
            if (columnIndex22 != -1) {
                this.R = cursor.getLong(columnIndex22);
            }
            int columnIndex23 = cursor.getColumnIndex("packageName");
            if (columnIndex23 != -1) {
                this.v = cursor.getString(columnIndex23);
            }
            int columnIndex24 = cursor.getColumnIndex("md5");
            if (columnIndex24 != -1) {
                this.w = cursor.getString(columnIndex24);
            }
            int columnIndex25 = cursor.getColumnIndex("retryDelay");
            if (columnIndex25 != -1) {
                this.x = cursor.getInt(columnIndex25) == 1;
            }
            int columnIndex26 = cursor.getColumnIndex("curRetryTime");
            if (columnIndex26 != -1) {
                this.B = cursor.getInt(columnIndex26);
            }
            int columnIndex27 = cursor.getColumnIndex("retryDelayStatus");
            if (columnIndex27 != -1) {
                int i = cursor.getInt(columnIndex27);
                if (i == j.DELAY_RETRY_WAITING.ordinal()) {
                    this.C = j.DELAY_RETRY_WAITING;
                } else if (i == j.DELAY_RETRY_DOWNLOADING.ordinal()) {
                    this.C = j.DELAY_RETRY_DOWNLOADING;
                } else if (i == j.DELAY_RETRY_DOWNLOADED.ordinal()) {
                    this.C = j.DELAY_RETRY_DOWNLOADED;
                } else {
                    this.C = j.DELAY_RETRY_NONE;
                }
            }
            int columnIndex28 = cursor.getColumnIndex("defaultHttpServiceBackUp");
            if (columnIndex28 != -1) {
                this.y = cursor.getInt(columnIndex28) == 1;
            }
            int columnIndex29 = cursor.getColumnIndex("chunkRunnableReuse");
            if (columnIndex29 != -1) {
                this.z = cursor.getInt(columnIndex29) == 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ContentValues Es() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Integer.valueOf(this.f3292a));
        contentValues.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, this.d);
        contentValues.put("savePath", this.e);
        contentValues.put(TbsReaderView.KEY_TEMP_PATH, this.f);
        contentValues.put("name", this.f3293b);
        contentValues.put("chunkCount", Integer.valueOf(this.L));
        contentValues.put("status", Integer.valueOf(q()));
        contentValues.put("curBytes", Long.valueOf(Q()));
        contentValues.put("totalBytes", Long.valueOf(this.N));
        contentValues.put("eTag", this.A);
        contentValues.put("onlyWifi", Integer.valueOf(this.g ? 1 : 0));
        contentValues.put("force", Integer.valueOf(this.n ? 1 : 0));
        contentValues.put("retryCount", Integer.valueOf(this.m));
        contentValues.put("extra", this.h);
        contentValues.put("mimeType", this.t);
        contentValues.put(Message.TITLE, this.c);
        contentValues.put("notificationEnable", Integer.valueOf(this.s ? 1 : 0));
        contentValues.put("notificationVisibility", Integer.valueOf(this.K));
        contentValues.put("isFirstDownload", Integer.valueOf(this.P ? 1 : 0));
        contentValues.put("isFirstSuccess", Integer.valueOf(this.Q ? 1 : 0));
        contentValues.put("needHttpsToHttpRetry", Integer.valueOf(this.u ? 1 : 0));
        contentValues.put("downloadTime", Long.valueOf(this.R));
        contentValues.put("packageName", this.v);
        contentValues.put("md5", this.w);
        contentValues.put("retryDelay", Integer.valueOf(this.x ? 1 : 0));
        contentValues.put("curRetryTime", Integer.valueOf(this.B));
        contentValues.put("retryDelayStatus", Integer.valueOf(this.C.ordinal()));
        contentValues.put("defaultHttpServiceBackUp", Integer.valueOf(this.y ? 1 : 0));
        contentValues.put("chunkRunnableReuse", Integer.valueOf(this.z ? 1 : 0));
        return contentValues;
    }

    public void a(SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement == null) {
            return;
        }
        this.W = 0;
        sQLiteStatement.clearBindings();
        int i = this.W + 1;
        this.W = i;
        sQLiteStatement.bindLong(i, this.f3292a);
        int i2 = this.W + 1;
        this.W = i2;
        String str = this.d;
        if (str == null) {
            str = "";
        }
        sQLiteStatement.bindString(i2, str);
        int i3 = this.W + 1;
        this.W = i3;
        String str2 = this.e;
        if (str2 == null) {
            str2 = "";
        }
        sQLiteStatement.bindString(i3, str2);
        int i4 = this.W + 1;
        this.W = i4;
        String str3 = this.f;
        if (str3 == null) {
            str3 = "";
        }
        sQLiteStatement.bindString(i4, str3);
        int i5 = this.W + 1;
        this.W = i5;
        String str4 = this.f3293b;
        if (str4 == null) {
            str4 = "";
        }
        sQLiteStatement.bindString(i5, str4);
        int i6 = this.W + 1;
        this.W = i6;
        sQLiteStatement.bindLong(i6, this.L);
        int i7 = this.W + 1;
        this.W = i7;
        sQLiteStatement.bindLong(i7, q());
        int i8 = this.W + 1;
        this.W = i8;
        sQLiteStatement.bindLong(i8, Q());
        int i9 = this.W + 1;
        this.W = i9;
        sQLiteStatement.bindLong(i9, this.N);
        int i10 = this.W + 1;
        this.W = i10;
        String str5 = this.A;
        if (str5 == null) {
            str5 = "";
        }
        sQLiteStatement.bindString(i10, str5);
        int i11 = this.W + 1;
        this.W = i11;
        sQLiteStatement.bindLong(i11, this.g ? 1L : 0L);
        int i12 = this.W + 1;
        this.W = i12;
        sQLiteStatement.bindLong(i12, this.n ? 1L : 0L);
        int i13 = this.W + 1;
        this.W = i13;
        sQLiteStatement.bindLong(i13, this.m);
        int i14 = this.W + 1;
        this.W = i14;
        String str6 = this.h;
        if (str6 == null) {
            str6 = "";
        }
        sQLiteStatement.bindString(i14, str6);
        int i15 = this.W + 1;
        this.W = i15;
        String str7 = this.t;
        if (str7 == null) {
            str7 = "";
        }
        sQLiteStatement.bindString(i15, str7);
        int i16 = this.W + 1;
        this.W = i16;
        String str8 = this.c;
        if (str8 == null) {
            str8 = "";
        }
        sQLiteStatement.bindString(i16, str8);
        int i17 = this.W + 1;
        this.W = i17;
        sQLiteStatement.bindLong(i17, this.s ? 1L : 0L);
        int i18 = this.W + 1;
        this.W = i18;
        sQLiteStatement.bindLong(i18, this.K);
        int i19 = this.W + 1;
        this.W = i19;
        sQLiteStatement.bindLong(i19, this.P ? 1L : 0L);
        int i20 = this.W + 1;
        this.W = i20;
        sQLiteStatement.bindLong(i20, this.Q ? 1L : 0L);
        int i21 = this.W + 1;
        this.W = i21;
        sQLiteStatement.bindLong(i21, this.u ? 1L : 0L);
        int i22 = this.W + 1;
        this.W = i22;
        sQLiteStatement.bindLong(i22, this.R);
        int i23 = this.W + 1;
        this.W = i23;
        String str9 = this.v;
        if (str9 == null) {
            str9 = "";
        }
        sQLiteStatement.bindString(i23, str9);
        int i24 = this.W + 1;
        this.W = i24;
        String str10 = this.w;
        if (str10 == null) {
            str10 = "";
        }
        sQLiteStatement.bindString(i24, str10);
        int i25 = this.W + 1;
        this.W = i25;
        sQLiteStatement.bindLong(i25, this.x ? 1L : 0L);
        int i26 = this.W + 1;
        this.W = i26;
        sQLiteStatement.bindLong(i26, this.B);
        int i27 = this.W + 1;
        this.W = i27;
        sQLiteStatement.bindLong(i27, this.C.ordinal());
        int i28 = this.W + 1;
        this.W = i28;
        sQLiteStatement.bindLong(i28, this.y ? 1L : 0L);
        int i29 = this.W + 1;
        this.W = i29;
        sQLiteStatement.bindLong(i29, this.z ? 1L : 0L);
    }

    public int f() {
        return this.W;
    }

    public int g() {
        if (this.f3292a == 0) {
            this.f3292a = com.ss.android.socialbase.downloader.downloader.b.s(this);
        }
        return this.f3292a;
    }

    public String h() {
        return this.f3293b;
    }

    public String i() {
        if (TextUtils.isEmpty(this.c)) {
            return this.f3293b;
        }
        return this.c;
    }

    public String j() {
        return this.d;
    }

    public String k() {
        return this.e;
    }

    public String l() {
        return com.ss.android.socialbase.downloader.j.d.c(this.e, this.f);
    }

    public String m() {
        return com.ss.android.socialbase.downloader.j.d.a(this.f3293b);
    }

    public String n() {
        return com.ss.android.socialbase.downloader.j.d.b(this.e, this.f3293b);
    }

    public boolean o() {
        return this.y;
    }

    public boolean p() {
        return this.z;
    }

    public int q() {
        AtomicInteger atomicInteger = this.O;
        if (atomicInteger == null) {
            return 0;
        }
        int i = atomicInteger.get();
        if (i == -5) {
            return -2;
        }
        return i;
    }

    public g Et() {
        return this.ad;
    }

    public int s() {
        return this.J;
    }

    public boolean t() {
        return this.T;
    }

    public boolean u() {
        return this.X;
    }

    public void a(boolean z) {
        this.X = z;
    }

    public boolean v() {
        return this.Z;
    }

    public void b(boolean z) {
        this.Z = z;
    }

    public int w() {
        AtomicInteger atomicInteger = this.O;
        if (atomicInteger != null) {
            return atomicInteger.get();
        }
        return 0;
    }

    public boolean x() {
        return this.g;
    }

    public String y() {
        return this.h;
    }

    public String z() {
        return this.v;
    }

    public String A() {
        return this.w;
    }

    public List<e> Eu() {
        return this.i;
    }

    public int C() {
        return this.j;
    }

    public int D() {
        return this.m;
    }

    public List<String> E() {
        return this.aa;
    }

    public void a(List<String> list) {
        this.aa = list;
        aK();
    }

    private void aK() {
        List<String> list = this.aa;
        if (list != null) {
            if (list.size() > 1) {
                List<String> list2 = this.r;
                if (list2 == null) {
                    this.r = new ArrayList();
                } else {
                    list2.clear();
                }
                this.S = false;
                this.J = 0;
                for (int i = 1; i < this.aa.size(); i++) {
                    this.r.add(this.aa.get(i));
                }
            }
        }
    }

    public String Ev() {
        List<String> list;
        int i;
        List<String> list2;
        String str = this.d;
        if (q() == 8 && (list2 = this.aa) != null && !list2.isEmpty() && !this.S) {
            return this.aa.get(0);
        }
        if (!this.S || (list = this.r) == null || list.size() <= 0 || (i = this.J) < 0 || i >= this.r.size()) {
            return (!TextUtils.isEmpty(this.d) && this.d.startsWith("https") && this.u && this.T) ? this.d.replaceFirst("https", "http") : str;
        }
        String str2 = this.r.get(this.J);
        return !TextUtils.isEmpty(str2) ? str2 : str;
    }

    public boolean Ew() {
        return this.S;
    }

    public void H() {
        this.U = SystemClock.uptimeMillis();
    }

    public void I() {
        if (this.U == 0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.U;
        if (this.R < 0) {
            this.R = 0L;
        }
        if (jUptimeMillis > 0) {
            this.R = jUptimeMillis;
        }
    }

    public boolean J() {
        return this.D;
    }

    public boolean Ex() {
        return this.ac;
    }

    public boolean Ey() {
        return this.F;
    }

    public boolean M() {
        return this.G;
    }

    public boolean Ez() {
        return this.al;
    }

    public boolean EA() {
        return this.am;
    }

    public boolean EB() {
        return this.n;
    }

    public long Q() {
        AtomicLong atomicLong = this.M;
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    public void a(long j) {
        AtomicLong atomicLong = this.M;
        if (atomicLong != null) {
            atomicLong.set(j);
        } else {
            this.M = new AtomicLong(j);
        }
    }

    public void a(long j, boolean z) {
        if (z) {
            a(j);
        } else if (j > Q()) {
            a(j);
        }
    }

    public com.ss.android.socialbase.downloader.a.b EC() {
        return this.ab;
    }

    public void a(com.ss.android.socialbase.downloader.a.b bVar) {
        this.ab = bVar;
    }

    public void c(boolean z) {
        this.P = z;
    }

    public void d(boolean z) {
        this.Q = z;
    }

    public void b(long j) {
        this.M.addAndGet(j);
    }

    public void b(String str) {
        this.A = str;
    }

    public void c(String str) {
        this.f3293b = str;
    }

    public void c(long j) {
        this.N = j;
    }

    public void a(int i) {
        AtomicInteger atomicInteger = this.O;
        if (atomicInteger != null) {
            atomicInteger.set(i);
        } else {
            this.O = new AtomicInteger(i);
        }
    }

    public long ED() {
        return this.N;
    }

    public String T() {
        return this.A;
    }

    public String EE() {
        return this.I;
    }

    public void d(String str) {
        this.I = str;
    }

    public void b(int i) {
        this.L = i;
    }

    public int EF() {
        return this.K;
    }

    public void c(int i) {
        this.K = i;
    }

    public boolean W() {
        return this.H;
    }

    public void e(boolean z) {
        this.H = z;
    }

    public void d(int i) {
        this.af = i;
    }

    public void e(String str) {
        this.ag = str;
    }

    public boolean EG() {
        return (!this.X && this.s) || (this.X && (this.Y || this.Z));
    }

    public boolean Y() {
        return this.s;
    }

    public String EH() {
        return this.t;
    }

    public boolean EI() {
        return this.u;
    }

    public boolean EJ() {
        return this.x;
    }

    public int EK() {
        return this.B;
    }

    public boolean EL() {
        return this.ak;
    }

    public void EM() {
        this.ak = true;
    }

    public j EN() {
        return this.C;
    }

    public com.ss.android.socialbase.downloader.a.a EO() {
        return this.E;
    }

    public boolean EP() {
        int iQ = q();
        return iQ == 7 || this.C == j.DELAY_RETRY_WAITING || iQ == 8 || this.E == com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_WAITING || this.E == com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_RESTART || this.ab == com.ss.android.socialbase.downloader.a.b.BYTE_INVALID_RETRY_STATUS_RESTART;
    }

    public void EQ() {
        int iQ = q();
        if (iQ == 7 || this.C == j.DELAY_RETRY_WAITING) {
            a(j.DELAY_RETRY_DOWNLOADING);
        }
        if (iQ == 8 || this.E == com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_WAITING || this.E == com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_RESTART) {
            a(com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_DOWNLOADING);
        }
        if (this.ab == com.ss.android.socialbase.downloader.a.b.BYTE_INVALID_RETRY_STATUS_RESTART) {
            a(com.ss.android.socialbase.downloader.a.b.BYTE_INVALID_RETRY_STATUS_DOWNLOADING);
        }
    }

    public boolean ER() {
        return this.x && q() != -3 && this.C == j.DELAY_RETRY_WAITING;
    }

    public void a(j jVar) {
        this.C = jVar;
    }

    public boolean ES() {
        return q() != -3 && this.E == com.ss.android.socialbase.downloader.a.a.ASYNC_HANDLE_WAITING;
    }

    public void a(com.ss.android.socialbase.downloader.a.a aVar) {
        this.E = aVar;
    }

    public void e(int i) {
        this.B = this.m - i;
        if (this.B < 0) {
            this.B = 0;
        }
    }

    public long ET() {
        return this.R;
    }

    public void a(c cVar, boolean z) {
        if (cVar == null) {
            return;
        }
        b(cVar.Fr());
        c(cVar.ED());
        a(cVar.Q(), true);
        if (!cVar.EP() && !EP()) {
            this.B = 0;
            this.ak = false;
        } else {
            this.B = cVar.EK();
        }
        b(cVar.T());
        if (z) {
            a(cVar.q());
        }
        this.P = cVar.EU();
        this.Q = cVar.EV();
        this.C = cVar.EN();
    }

    public boolean EU() {
        return this.P;
    }

    public boolean EV() {
        return this.Q;
    }

    public boolean c(c cVar) {
        String str;
        String str2;
        return (cVar == null || (str = this.d) == null || !str.equals(cVar.j()) || (str2 = this.e) == null || !str2.equals(cVar.k())) ? false : true;
    }

    public void f(int i) {
        this.f3292a = i;
    }

    public boolean EW() {
        return !x() || com.ss.android.socialbase.downloader.j.d.a(com.ss.android.socialbase.downloader.downloader.b.DQ());
    }

    public boolean EX() {
        return com.ss.android.socialbase.downloader.a.f.a(q());
    }

    public List<String> EY() {
        return this.r;
    }

    public boolean EZ() {
        return com.ss.android.socialbase.downloader.j.d.a(this.N);
    }

    public boolean Fa() {
        return this.o;
    }

    public int Fb() {
        return this.p;
    }

    public long d(long j) {
        int i = this.p;
        if (i <= 0) {
            i = 100;
        }
        long j2 = j / ((long) (i + 1));
        return j2 <= 0 ? Config.DEFAULT_MAX_FILE_LENGTH : j2;
    }

    public int Fc() {
        int i = this.q;
        if (i < 1000) {
            return 1000;
        }
        return i;
    }

    public boolean Fd() {
        return TextUtils.isEmpty(this.d) || TextUtils.isEmpty(this.f3293b) || TextUtils.isEmpty(this.e);
    }

    public boolean Fe() {
        return com.ss.android.socialbase.downloader.j.d.d(this);
    }

    public boolean Ff() {
        if (this.S) {
            this.J++;
        }
        List<String> list = this.r;
        if (list == null || list.size() == 0 || this.J < 0) {
            return false;
        }
        while (this.J < this.r.size()) {
            if (!TextUtils.isEmpty(this.r.get(this.J))) {
                this.S = true;
                return true;
            }
            this.J++;
        }
        return false;
    }

    public boolean Fg() {
        int i;
        List<String> list = this.r;
        return list != null && list.size() > 0 && (!this.S || ((i = this.J) >= 0 && i < this.r.size()));
    }

    public boolean Fh() {
        return !TextUtils.isEmpty(this.d) && this.d.startsWith("https") && this.u && !this.T;
    }

    public void f(boolean z) {
        this.T = z;
    }

    public synchronized void a(com.ss.android.socialbase.downloader.c.d dVar) {
        if (dVar == null) {
            return;
        }
        try {
            com.ss.android.socialbase.downloader.e.a.b("DownloadInfo", "registerTempFileSaveCallback");
            if (this.aj == null) {
                this.aj = new ArrayList();
            }
            if (!this.aj.contains(dVar)) {
                this.aj.add(dVar);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            dVar.b(new com.ss.android.socialbase.downloader.d.a(1038, com.ss.android.socialbase.downloader.j.d.b(th, "registerTempFileSaveCallback")));
        }
    }

    public void f(String str) {
        a(0L, true);
        c(0L);
        b(str);
        b(1);
        this.R = 0L;
    }

    public void Fi() {
        a(0L, true);
        this.N = 0L;
        this.L = 1;
        this.R = 0L;
    }

    public boolean Fj() {
        if (Fd()) {
            return false;
        }
        File file = new File(l(), m());
        boolean zExists = file.exists();
        boolean zIsDirectory = file.isDirectory();
        if (!zExists || zIsDirectory) {
            return false;
        }
        long length = file.length();
        long jQ = Q();
        if (length > 0 && jQ > 0) {
            long j = this.N;
            if (j > 0 && this.L > 0 && length >= jQ && length <= j && jQ < j) {
                return true;
            }
        }
        return false;
    }

    public boolean Fk() {
        k kVarDI;
        if (this.L > 1 && (kVarDI = com.ss.android.socialbase.downloader.downloader.b.DI()) != null) {
            List<b> listGG = kVarDI.gG(g());
            if (listGG == null || listGG.size() != this.L) {
                return false;
            }
            long jP = 0;
            for (b bVar : listGG) {
                if (bVar != null) {
                    jP += bVar.p();
                }
            }
            if (jP != Q()) {
                a(jP);
            }
        }
        return true;
    }

    public synchronized boolean Fl() {
        return this.ai;
    }

    public synchronized void g(boolean z) {
        this.ai = z;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(boolean z, com.ss.android.socialbase.downloader.d.a aVar) {
        this.ai = false;
        if (this.aj == null) {
            return;
        }
        com.ss.android.socialbase.downloader.e.a.b("DownloadInfo", "handleTempSaveCallback isSuccess " + z + " callback size:" + this.aj.size());
        for (com.ss.android.socialbase.downloader.c.d dVar : this.aj) {
            if (dVar != null) {
                if (z) {
                    dVar.a();
                } else {
                    dVar.b(aVar);
                }
            }
        }
    }

    public boolean Fm() {
        if (Fj()) {
            return Fk();
        }
        return false;
    }

    public boolean Fn() {
        if (!this.P || TextUtils.isEmpty(l()) || TextUtils.isEmpty(m())) {
            return false;
        }
        return !new File(l(), m()).exists();
    }

    public i Fo() {
        return com.ss.android.socialbase.downloader.j.d.i(k(), h(), this.w);
    }

    public boolean Fp() {
        int iQ = q();
        if (iQ == 4 || iQ == 3 || iQ == -1 || iQ == 5) {
            return true;
        }
        return (iQ == 1 || iQ == 2) && Q() > 0;
    }

    public boolean Fq() {
        return q() == 0;
    }

    public int Fr() {
        return this.L;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3292a);
        parcel.writeString(this.f3293b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeString(this.h);
        parcel.writeTypedList(this.i);
        parcel.writeInt(this.j);
        parcel.writeStringArray(this.k);
        parcel.writeIntArray(this.l);
        parcel.writeInt(this.m);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
        parcel.writeStringList(this.r);
        parcel.writeByte(this.s ? (byte) 1 : (byte) 0);
        parcel.writeString(this.t);
        parcel.writeByte(this.u ? (byte) 1 : (byte) 0);
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        parcel.writeByte(this.x ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.y ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.z ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C.ordinal());
        parcel.writeByte(this.D ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.H ? (byte) 1 : (byte) 0);
        parcel.writeString(this.I);
        parcel.writeInt(this.J);
        parcel.writeInt(this.K);
        parcel.writeInt(this.L);
        parcel.writeLong(Q());
        parcel.writeLong(this.N);
        parcel.writeInt(w());
        parcel.writeLong(this.R);
        parcel.writeByte(this.S ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.T ? (byte) 1 : (byte) 0);
        StringBuffer stringBuffer = this.V;
        parcel.writeString(stringBuffer != null ? stringBuffer.toString() : "");
        parcel.writeByte(this.X ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.Y ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.Z ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.aa);
        parcel.writeByte(this.ac ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.ad.ordinal());
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.af);
        parcel.writeString(this.ag);
        parcel.writeByte(this.ai ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.ak ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.al ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.am ? (byte) 1 : (byte) 0);
    }

    public static class a {
        private boolean A;
        private boolean B;
        private boolean C;
        private boolean E;
        private boolean F;
        private boolean H;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3295b;
        private String[] bgB;
        private List<String> bgC;
        private String c;
        private String d;
        private String e;
        private boolean f;
        private String g;
        private List<e> h;
        private int i;
        private int[] k;
        private int l;
        private boolean m;
        private int o;
        private int p;
        private boolean r;
        private String s;
        private boolean t;
        private boolean u;
        private boolean v;
        private boolean w;
        private boolean x;
        private String y;
        private String z;
        private boolean n = true;
        private g bee = g.ENQUEUE_NONE;
        private boolean G = true;

        public a() {
        }

        public a(String str) {
            this.c = str;
        }

        public a ed(String str) {
            this.f3294a = str;
            return this;
        }

        public a ee(String str) {
            this.f3295b = str;
            return this;
        }

        public a ef(String str) {
            this.c = str;
            return this;
        }

        public a eg(String str) {
            this.d = str;
            return this;
        }

        public a eh(String str) {
            this.g = str;
            return this;
        }

        public a cc(boolean z) {
            this.f = z;
            return this;
        }

        public a C(List<e> list) {
            this.h = list;
            return this;
        }

        public a hr(int i) {
            this.l = i;
            return this;
        }

        public a cd(boolean z) {
            this.m = z;
            return this;
        }

        public a hs(int i) {
            this.o = i;
            return this;
        }

        public a ht(int i) {
            this.p = i;
            return this;
        }

        public a ei(String str) {
            this.s = str;
            return this;
        }

        public a ce(boolean z) {
            this.t = z;
            return this;
        }

        public a cf(boolean z) {
            this.r = z;
            return this;
        }

        public a cg(boolean z) {
            this.u = z;
            return this;
        }

        public a ch(boolean z) {
            this.v = z;
            return this;
        }

        public a ci(boolean z) {
            this.w = z;
            return this;
        }

        public a cj(boolean z) {
            this.x = z;
            return this;
        }

        public a ej(String str) {
            this.y = str;
            return this;
        }

        public a ek(String str) {
            this.z = str;
            return this;
        }

        public a ck(boolean z) {
            this.A = z;
            return this;
        }

        public a cl(boolean z) {
            this.B = z;
            return this;
        }

        public a cm(boolean z) {
            this.C = z;
            return this;
        }

        public a b(g gVar) {
            this.bee = gVar;
            return this;
        }

        public a cn(boolean z) {
            this.E = z;
            return this;
        }

        public c Ed() {
            return new c(this);
        }
    }
}
