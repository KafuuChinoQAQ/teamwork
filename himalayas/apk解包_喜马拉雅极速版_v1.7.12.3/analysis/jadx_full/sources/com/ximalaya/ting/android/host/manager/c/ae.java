package com.ximalaya.ting.android.host.manager.c;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    void a(Activity activity, z zVar) {
        if (zVar == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(zVar);
        ViewGroup viewGroupTq = zVar.Tq();
        View viewTr = zVar.Tr();
        if (viewGroupTq == null || viewTr == null) {
            return;
        }
        new com.c.a.a.c.a(activity, viewGroupTq, viewTr, "1105972338", "6070153943139639", new com.c.a.a.c.b() { // from class: com.ximalaya.ting.android.host.manager.c.ae.1
            @Override // com.c.a.a.c.b
            public void a(com.c.a.b.a.a aVar) {
                if (weakReference.get() != null) {
                    ((z) weakReference.get()).Ts();
                }
            }
        }, 3000);
    }
}
