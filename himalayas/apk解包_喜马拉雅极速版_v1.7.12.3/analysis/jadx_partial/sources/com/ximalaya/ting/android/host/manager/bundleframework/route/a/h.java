package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static volatile h caf;
    public Map<String, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a> caa = new HashMap();

    private h() {
    }

    public static h UJ() {
        if (caf == null) {
            synchronized (h.class) {
                if (caf == null) {
                    caf = new h();
                }
            }
        }
        return caf;
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.i.a UK() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.i.a) this.caa.get("fragment_action");
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.i.b UL() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.i.b) this.caa.get("funtion_action");
    }
}
