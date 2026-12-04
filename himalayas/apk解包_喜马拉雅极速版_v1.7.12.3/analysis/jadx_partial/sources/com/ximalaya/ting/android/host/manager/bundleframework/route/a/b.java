package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static volatile b bZY;
    private Map<String, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a> bVz = new HashMap();

    private b() {
    }

    public static b Uu() {
        if (bZY == null) {
            synchronized (b.class) {
                if (bZY == null) {
                    bZY = new b();
                }
            }
        }
        return bZY;
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a Uv() {
        return this.bVz.get("fragment_action");
    }
}
