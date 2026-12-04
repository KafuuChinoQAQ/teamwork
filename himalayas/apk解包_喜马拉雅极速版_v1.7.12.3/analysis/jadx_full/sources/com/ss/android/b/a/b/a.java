package com.ss.android.b.a.b;

import com.ss.android.a.a.b.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f3145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3146b;
    private JSONObject bbW;
    private String c;
    private int d;
    private String e;
    private int f;
    private String g;
    private boolean h;
    private long i;
    private long k;
    private boolean l;

    public a() {
        this.d = 1;
        this.h = true;
    }

    public a(c cVar, boolean z, long j) {
        this.d = 1;
        this.h = true;
        this.f3145a = cVar.b();
        this.f3146b = cVar.c();
        this.c = cVar.o();
        this.e = cVar.p();
        this.i = System.currentTimeMillis();
        this.bbW = cVar.s();
        this.h = cVar.n();
        this.f = cVar.l();
        this.g = cVar.m();
        this.k = j;
        this.l = z;
    }

    public long a() {
        return this.f3145a;
    }

    public void a(long j) {
        this.f3145a = j;
    }

    public long b() {
        return this.f3146b;
    }

    public void b(long j) {
        this.f3146b = j;
    }

    public int c() {
        return this.d;
    }

    public void a(int i) {
        this.d = i;
    }

    public String d() {
        return this.e;
    }

    public void a(String str) {
        this.e = str;
    }

    public long e() {
        return this.i;
    }

    public void c(long j) {
        this.i = j;
    }

    public String f() {
        return this.c;
    }

    public void b(String str) {
        this.c = str;
    }

    public boolean g() {
        return this.h;
    }

    public void a(boolean z) {
        this.h = z;
    }

    public JSONObject h() {
        return this.bbW;
    }

    public void a(JSONObject jSONObject) {
        this.bbW = jSONObject;
    }

    public void b(int i) {
        this.f = i;
    }

    public void c(String str) {
        this.g = str;
    }

    public int i() {
        return this.f;
    }

    public String j() {
        return this.g;
    }

    public void d(long j) {
        this.k = j;
    }

    public long k() {
        return this.k;
    }

    public void b(boolean z) {
        this.l = z;
    }

    public boolean l() {
        return this.l;
    }

    public JSONObject m() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mId", this.f3145a);
            jSONObject.put("mExtValue", this.f3146b);
            jSONObject.put("mLogExtra", this.c);
            jSONObject.put("mDownloadStatus", this.d);
            jSONObject.put("mPackageName", this.e);
            jSONObject.put("mIsAd", this.h);
            jSONObject.put("mTimeStamp", this.i);
            jSONObject.put("mExtras", this.bbW);
            jSONObject.put("mVersionCode", this.f);
            jSONObject.put("mVersionName", this.g);
            jSONObject.put("mDownloadId", this.k);
            jSONObject.put("mIsV3Event", this.l);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public static a A(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        a aVar = new a();
        try {
            aVar.a(com.ss.android.a.a.d.a.d(jSONObject, "mId"));
            aVar.b(com.ss.android.a.a.d.a.d(jSONObject, "mExtValue"));
            aVar.b(jSONObject.optString("mLogExtra"));
            aVar.a(jSONObject.optInt("mDownloadStatus"));
            aVar.a(jSONObject.optString("mPackageName"));
            aVar.a(jSONObject.optBoolean("mIsAd"));
            aVar.c(com.ss.android.a.a.d.a.d(jSONObject, "mTimeStamp"));
            aVar.b(jSONObject.optInt("mVersionCode"));
            aVar.c(jSONObject.optString("mVersionName"));
            aVar.d(com.ss.android.a.a.d.a.d(jSONObject, "mDownloadId"));
            aVar.b(jSONObject.getBoolean("mIsV3Event"));
            try {
                aVar.a(jSONObject.optJSONObject("mExtras"));
            } catch (Exception unused) {
                aVar.a((JSONObject) null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return aVar;
    }

    public static JSONObject a(a aVar) {
        if (aVar != null && aVar.h() != null) {
            return aVar.h();
        }
        return new JSONObject();
    }
}
