package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static a bZX;
    public Map<String, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a> bVz = new HashMap();

    private a() {
    }

    public static a Us() {
        if (bZX == null) {
            synchronized (a.class) {
                if (bZX == null) {
                    bZX = new a();
                }
            }
        }
        return bZX;
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.f.b Ut() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.f.b) this.bVz.get("funtion_action");
    }
}
