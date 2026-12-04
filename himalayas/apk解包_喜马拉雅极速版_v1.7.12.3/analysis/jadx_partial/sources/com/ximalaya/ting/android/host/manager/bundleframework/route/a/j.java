package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile j cai;
    private Map<String, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a> bVz = new HashMap();

    public static j UX() {
        if (cai == null) {
            synchronized (j.class) {
                if (cai == null) {
                    cai = new j();
                }
            }
        }
        return cai;
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.a UY() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.a) this.bVz.get("fragment_action");
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.b UZ() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.j.b) this.bVz.get("funtion_action");
    }

    public void c(String str, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a aVar) {
        this.bVz.put(str, aVar);
    }
}
