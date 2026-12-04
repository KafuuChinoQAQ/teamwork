package com.ximalaya.ting.android.host.hybrid.b;

import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.opensdk.util.j;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static void QK() {
        j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.ximalaya.ting.android.xmutil.d.e("ComponentUtil", "clearAllLocalComp start " + jCurrentTimeMillis);
                List<Component> listAjz = com.ximalaya.ting.android.hybridview.a.b.ajv().ajz();
                if (listAjz != null && listAjz.size() > 0) {
                    for (Component component : listAjz) {
                        if (k.fB(component.akc())) {
                            com.ximalaya.ting.android.hybridview.a.b.ajv().kE(component.getID());
                        }
                    }
                }
                com.ximalaya.ting.android.xmutil.d.e("ComponentUtil", "clearAllLocalComp duration " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        });
    }
}
