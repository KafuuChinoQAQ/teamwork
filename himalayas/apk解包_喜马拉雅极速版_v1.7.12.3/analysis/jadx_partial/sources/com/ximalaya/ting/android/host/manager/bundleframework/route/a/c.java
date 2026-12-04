package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static volatile c bZZ;
    public Map<String, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a> caa = new HashMap();

    private c() {
    }

    public static c Uw() {
        if (bZZ == null) {
            synchronized (c.class) {
                if (bZZ == null) {
                    bZZ = new c();
                }
            }
        }
        return bZZ;
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.c.a Ux() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.c.a) this.caa.get("fragment_action");
    }
}
