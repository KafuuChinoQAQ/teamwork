package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static volatile d cab;
    public Map<String, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a> caa = new HashMap();

    private d() {
    }

    public static d Uy() {
        if (cab == null) {
            synchronized (d.class) {
                if (cab == null) {
                    cab = new d();
                }
            }
        }
        return cab;
    }

    public void a(String str, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a aVar) {
        this.caa.put(str, aVar);
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.d.b Uz() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.d.b) this.caa.get("fragment_action");
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.d.a UA() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.d.a) this.caa.get("funtion_action");
    }
}
