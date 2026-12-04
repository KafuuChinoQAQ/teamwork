package com.bytedance.sdk.a.g;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    void a();

    void a(String str, a aVar);

    a aV(String str);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f1310b;
        public String c;
        public long d;
        public long e;
        public long f;
        public long g;
        public Map<String, String> h = Collections.emptyMap();
        public List<com.bytedance.sdk.a.d.a> i;

        public boolean a() {
            return this.f < System.currentTimeMillis();
        }

        public boolean b() {
            return this.g < System.currentTimeMillis();
        }
    }
}
