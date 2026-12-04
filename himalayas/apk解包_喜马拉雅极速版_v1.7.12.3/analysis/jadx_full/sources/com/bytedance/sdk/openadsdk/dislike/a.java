package com.bytedance.sdk.openadsdk.dislike;

import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f1979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o<com.bytedance.sdk.openadsdk.c.a> f1980b = n.f();

    private a() {
    }

    public static a a() {
        if (f1979a == null) {
            synchronized (a.class) {
                if (f1979a == null) {
                    f1979a = new a();
                }
            }
        }
        return f1979a;
    }

    public void a(k kVar, List<FilterWord> list) {
        this.f1980b.a(kVar, list);
    }
}
