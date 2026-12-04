package com.ximalaya.ting.android.framework.c;

import android.text.TextUtils;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.g.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class o {
    private static o buO;
    private int seqId = 0;
    private List<com.ximalaya.ting.android.opensdk.model.xdcs.d> events = new ArrayList();
    private ExecutorService buP = Executors.newCachedThreadPool();

    private o() {
    }

    public static o JV() {
        if (buO == null) {
            synchronized (o.class) {
                if (buO == null) {
                    buO = new o();
                }
            }
        }
        return buO;
    }

    public static void O(String str, String str2) {
        com.ximalaya.ting.android.opensdk.model.xdcs.d dVar = new com.ximalaya.ting.android.opensdk.model.xdcs.d();
        HashMap map = new HashMap();
        map.put("module", str);
        map.put("ts", System.currentTimeMillis() + "");
        map.put("type", "ERROR");
        if (BaseApplication.getMyApplicationContext() != null) {
            map.put("exceptionReason", "VersionName=" + u.cA(BaseApplication.getMyApplicationContext()) + str2);
        } else {
            map.put("exceptionReason", str2);
        }
        dVar.props = map;
        dVar.setType("ERROR");
        dVar.setTs(System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
        if (bVar != null) {
            bVar.a(com.ximalaya.ting.android.opensdk.model.xdcs.e.createXdcsRecord(arrayList));
        }
    }

    public void c(final String str, final String str2, final Map<String, String> map) {
        this.buP.submit(new Runnable() { // from class: com.ximalaya.ting.android.framework.c.o.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.opensdk.model.xdcs.d dVar = new com.ximalaya.ting.android.opensdk.model.xdcs.d();
                if (!TextUtils.isEmpty(str)) {
                    dVar.getProps().put("appName", str);
                }
                if (!TextUtils.isEmpty(str2)) {
                    dVar.getProps().put("serviceId", str2);
                }
                Map map2 = map;
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        if (!TextUtils.isEmpty((CharSequence) entry.getValue())) {
                            dVar.getProps().put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                dVar.setTs(System.currentTimeMillis());
                ArrayList arrayList = new ArrayList();
                arrayList.add(dVar);
                com.ximalaya.ting.android.opensdk.model.xdcs.e eVarCreateXdcsRecord = com.ximalaya.ting.android.opensdk.model.xdcs.e.createXdcsRecord(arrayList);
                com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                if (bVar != null) {
                    bVar.a(eVarCreateXdcsRecord, false);
                }
            }
        });
    }
}
