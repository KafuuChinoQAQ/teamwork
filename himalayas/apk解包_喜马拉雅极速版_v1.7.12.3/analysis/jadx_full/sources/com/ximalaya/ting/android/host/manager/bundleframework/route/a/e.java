package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static volatile e cac;
    public Map<String, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a> caa = new HashMap();

    private e() {
    }

    public static e UB() {
        if (cac == null) {
            synchronized (e.class) {
                if (cac == null) {
                    cac = new e();
                }
            }
        }
        return cac;
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.e.a UC() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.e.a) this.caa.get("funtion_action");
    }
}
