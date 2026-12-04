package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private static final Map<String, List<a>> cag = new ConcurrentHashMap();
    private static com.ximalaya.ting.android.host.manager.b cah = new com.ximalaya.ting.android.host.manager.b(new Handler(Looper.getMainLooper()));

    public interface a {
        void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar);
    }

    public static void a(String str, a aVar) {
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (cag) {
            com.ximalaya.ting.android.xmutil.d.i("Router", "addBundleInstallListener name : " + str);
            List<a> copyOnWriteArrayList = cag.get(str);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            }
            if (!copyOnWriteArrayList.contains(aVar)) {
                copyOnWriteArrayList.add(aVar);
            }
            cag.put(str, copyOnWriteArrayList);
        }
    }

    @Deprecated
    public static synchronized void a(a aVar) {
    }

    public static void b(a aVar) {
        if (aVar != null) {
            aVar.a(com.ximalaya.ting.android.host.manager.bundleframework.a.bZs);
        }
    }

    public static h UM() throws Exception {
        return h.UJ();
    }

    public static j UN() throws Exception {
        return j.UX();
    }

    public static void c(a aVar) {
        if (aVar != null) {
            aVar.a(com.ximalaya.ting.android.host.manager.bundleframework.a.bZH);
        }
    }

    public static c UO() throws Exception {
        return c.Uw();
    }

    public static d UP() throws Exception {
        return d.Uy();
    }

    public static void d(a aVar) {
        if (aVar != null) {
            aVar.a(com.ximalaya.ting.android.host.manager.bundleframework.a.bZq);
        }
    }

    public static e UQ() throws Exception {
        return e.UB();
    }

    public static b UR() throws Exception {
        return b.Uu();
    }

    public static k US() throws Exception {
        return k.Va();
    }

    public static void e(a aVar) {
        if (aVar != null) {
            aVar.a(com.ximalaya.ting.android.host.manager.bundleframework.a.bZz);
        }
    }

    public static l UT() throws Exception {
        return l.Vc();
    }

    public static void f(a aVar) {
        if (aVar != null) {
            aVar.a(com.ximalaya.ting.android.host.manager.bundleframework.a.bZp);
        }
    }

    public static f UU() throws Exception {
        return f.UD();
    }

    public static void g(a aVar) {
        if (aVar != null) {
            aVar.a(com.ximalaya.ting.android.host.manager.bundleframework.a.bZD);
        }
    }

    public static com.ximalaya.ting.android.host.manager.bundleframework.route.a.a UV() throws Exception {
        return com.ximalaya.ting.android.host.manager.bundleframework.route.a.a.Us();
    }

    public static g UW() throws Exception {
        return g.UH();
    }
}
