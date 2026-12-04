package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static volatile g cae;
    public Map<String, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a> caa = new HashMap();

    private g() {
    }

    public static g UH() {
        if (cae == null) {
            synchronized (g.class) {
                if (cae == null) {
                    cae = new g();
                }
            }
        }
        return cae;
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.g.a UI() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.g.a) this.caa.get("funtion_action");
    }
}
