package com.ximalaya.ting.android.host.hybrid.providerSdk.p.a;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.h.g;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c implements b.InterfaceC0223b {
    private b.a bSy;

    public c(b.a aVar) {
        this.bSy = aVar;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.p.a.b.InterfaceC0223b
    public void a(final Map<String, String> map, final com.ximalaya.ting.android.opensdk.b.c<Map<String, String>> cVar) {
        if (this.bSy == null) {
            cVar.onError(-1, "not find encrypt method");
        } else {
            g.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.a.c.1
                /* JADX WARN: Code duplicated, block: B:15:0x0051  */
                @Override // java.lang.Runnable
                public void run() {
                    String strHh;
                    Map map2 = map;
                    if (map2 == null || map2.size() == 0) {
                        cVar.onError(-1, "no encrypt data");
                        return;
                    }
                    HashMap map3 = new HashMap(map.size());
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        if (TextUtils.isEmpty(str2)) {
                            strHh = "";
                        } else {
                            strHh = c.this.bSy.hh(str2);
                            if (TextUtils.isEmpty(strHh)) {
                                strHh = "";
                            }
                        }
                        map3.put(str, strHh);
                    }
                    cVar.onSuccess(map3);
                }
            });
        }
    }
}
