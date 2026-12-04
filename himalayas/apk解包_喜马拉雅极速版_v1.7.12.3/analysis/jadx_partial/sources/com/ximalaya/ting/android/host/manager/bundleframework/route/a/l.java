package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    private static l cak;
    public Map<String, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a> bVz = new HashMap();

    private l() {
    }

    public static l Vc() {
        if (cak == null) {
            synchronized (l.class) {
                if (cak == null) {
                    cak = new l();
                }
            }
        }
        return cak;
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.l.a Vd() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.l.a) this.bVz.get("funtion_action");
    }
}
