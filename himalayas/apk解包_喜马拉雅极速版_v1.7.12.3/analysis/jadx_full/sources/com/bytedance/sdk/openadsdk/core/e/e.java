package com.bytedance.sdk.openadsdk.core.e;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f1656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f1657b;
    private final int[] c;
    private final int[] d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;
    private final long i;
    private final long j;
    private final int k;
    private final int l;
    private final int m;

    private e(a aVar) {
        this.f1656a = aVar.h;
        this.f1657b = aVar.i;
        this.d = aVar.j;
        this.c = aVar.g;
        this.e = aVar.f;
        this.f = aVar.e;
        this.g = aVar.d;
        this.h = aVar.c;
        this.i = aVar.f1659b;
        this.j = aVar.f1658a;
        this.k = aVar.k;
        this.l = aVar.l;
        this.m = aVar.m;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f1656a != null && this.f1656a.length == 2) {
                jSONObject.putOpt("ad_x", Integer.valueOf(this.f1656a[0])).putOpt("ad_y", Integer.valueOf(this.f1656a[1]));
            }
            if (this.f1657b != null && this.f1657b.length == 2) {
                jSONObject.putOpt("width", Integer.valueOf(this.f1657b[0])).putOpt("height", Integer.valueOf(this.f1657b[1]));
            }
            if (this.c != null && this.c.length == 2) {
                jSONObject.putOpt("button_x", Integer.valueOf(this.c[0])).putOpt("button_y", Integer.valueOf(this.c[1]));
            }
            if (this.d != null && this.d.length == 2) {
                jSONObject.putOpt("button_width", Integer.valueOf(this.d[0])).putOpt("button_height", Integer.valueOf(this.d[1]));
            }
            jSONObject.putOpt("down_x", Integer.valueOf(this.e)).putOpt("down_y", Integer.valueOf(this.f)).putOpt("up_x", Integer.valueOf(this.g)).putOpt("up_y", Integer.valueOf(this.h)).putOpt("down_time", Long.valueOf(this.i)).putOpt("up_time", Long.valueOf(this.j)).putOpt("toolType", Integer.valueOf(this.k)).putOpt("deviceId", Integer.valueOf(this.l)).putOpt("source", Integer.valueOf(this.m));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f1658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f1659b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int[] g;
        private int[] h;
        private int[] i;
        private int[] j;
        private int k;
        private int l;
        private int m;

        public a a(long j) {
            this.f1658a = j;
            return this;
        }

        public a b(long j) {
            this.f1659b = j;
            return this;
        }

        public a a(int i) {
            this.c = i;
            return this;
        }

        public a b(int i) {
            this.d = i;
            return this;
        }

        public a c(int i) {
            this.e = i;
            return this;
        }

        public a d(int i) {
            this.f = i;
            return this;
        }

        public a a(int[] iArr) {
            this.g = iArr;
            return this;
        }

        public a b(int[] iArr) {
            this.h = iArr;
            return this;
        }

        public a c(int[] iArr) {
            this.i = iArr;
            return this;
        }

        public a d(int[] iArr) {
            this.j = iArr;
            return this;
        }

        public a e(int i) {
            this.k = i;
            return this;
        }

        public a f(int i) {
            this.l = i;
            return this;
        }

        public a g(int i) {
            this.m = i;
            return this;
        }

        public e a() {
            return new e(this);
        }
    }
}
