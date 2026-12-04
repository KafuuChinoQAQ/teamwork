package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private static volatile f cad;
    public Map<String, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a> caa = new HashMap();

    private f() {
    }

    public static f UD() {
        if (cad == null) {
            synchronized (f.class) {
                if (cad == null) {
                    cad = new f();
                }
            }
        }
        return cad;
    }

    public void b(String str, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a aVar) {
        this.caa.put(str, aVar);
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.b UE() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.b) this.caa.get("fragment_action");
    }

    public IMainFunctionAction UF() {
        return (IMainFunctionAction) this.caa.get("funtion_action");
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.a UG() {
        return (com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.a) this.caa.get("activity_action");
    }
}
