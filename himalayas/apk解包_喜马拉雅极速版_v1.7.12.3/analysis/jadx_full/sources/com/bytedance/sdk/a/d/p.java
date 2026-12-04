package com.bytedance.sdk.a.d;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f1294a;
    public final com.bytedance.sdk.a.g.b.a aFQ;
    public final com.bytedance.sdk.a.f.a aFR;
    public boolean d;
    public long e;
    public long f;
    public Map<String, Object> g;
    public long h;

    public interface a<T> {
        void a(p<T> pVar);

        void b(p<T> pVar);
    }

    public static <T> p<T> a(T t, com.bytedance.sdk.a.g.b.a aVar) {
        return new p<>(t, aVar);
    }

    public static <T> p<T> c(com.bytedance.sdk.a.f.a aVar) {
        return new p<>(aVar);
    }

    public Object a(String str) {
        Map<String, Object> map;
        if (TextUtils.isEmpty(str) || (map = this.g) == null) {
            return null;
        }
        return map.get(str);
    }

    public boolean a() {
        return this.aFR == null;
    }

    private p(T t, com.bytedance.sdk.a.g.b.a aVar) {
        this.d = false;
        this.e = 0L;
        this.f = 0L;
        this.h = 0L;
        this.f1294a = t;
        this.aFQ = aVar;
        this.aFR = null;
    }

    private p(com.bytedance.sdk.a.f.a aVar) {
        this.d = false;
        this.e = 0L;
        this.f = 0L;
        this.h = 0L;
        this.f1294a = null;
        this.aFQ = null;
        this.aFR = aVar;
        if (this.h != 0 || aVar == null || aVar.aFZ == null) {
            return;
        }
        this.h = aVar.aFZ.f1290a;
    }

    public p x(long j) {
        this.e = j;
        return this;
    }

    public p y(long j) {
        this.f = j;
        return this;
    }

    public String a(String str, String str2) {
        String str3;
        com.bytedance.sdk.a.g.b.a aVar = this.aFQ;
        return (aVar == null || aVar.h == null || (str3 = this.aFQ.h.get(str)) == null) ? str2 : str3;
    }
}
