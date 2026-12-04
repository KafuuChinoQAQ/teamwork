package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.util.g;
import com.vivo.push.util.o;
import com.vivo.push.util.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f4312a = {34, 32, 33, 37, 33, 34, 32, 33, 33, 33, 34, 41, 35, 32, 32, 32};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f4313b = {33, 34, 35, 36, 37, 38, 39, 40, 41, 32, 38, 37, 36, 35, 34, 33};
    protected static final Object c = new Object();
    protected List<T> d = new ArrayList();
    protected Context e;

    protected abstract String a();

    protected abstract List<T> a(String str);

    abstract String b(String str) throws Exception;

    protected d(Context context) {
        this.e = context.getApplicationContext();
        c();
    }

    public final void c() {
        synchronized (c) {
            g.a(a());
            this.d.clear();
            String strA = x.b(this.e).a(a(), null);
            if (TextUtils.isEmpty(strA)) {
                o.d("CacheSettings", "ClientManager init " + a() + " strApps empty.");
            } else if (strA.length() > 10000) {
                o.d("CacheSettings", "sync " + a() + " strApps lenght too large");
                d();
            } else {
                try {
                    o.d("CacheSettings", "ClientManager init " + a() + " strApps : " + strA);
                    List<T> listA = a(b(strA));
                    if (listA != null) {
                        this.d.addAll(listA);
                    }
                } catch (Exception e) {
                    d();
                    o.d("CacheSettings", o.a(e));
                }
            }
        }
    }

    public final void d() {
        synchronized (c) {
            this.d.clear();
            x.b(this.e).b(a(), "");
            o.d("CacheSettings", "clear " + a() + " strApps");
        }
    }
}
