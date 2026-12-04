package com.ximalaya.ting.android.hybridview.a.b;

import android.content.Context;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.component.PresetComponent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.ximalaya.ting.android.hybridview.a.d {
    private com.ximalaya.ting.android.hybridview.a.c cFT;
    private com.ximalaya.ting.android.hybridview.a.c cFU;
    private a cGE;
    private Object cGF = new Object();
    private Context context;

    public j(Context context, com.ximalaya.ting.android.hybridview.a.c cVar, com.ximalaya.ting.android.hybridview.a.c cVar2, com.ximalaya.ting.android.hybridview.a.b bVar) {
        this.context = context;
        this.cFU = cVar;
        this.cFT = cVar2;
        this.cGE = new a(context, bVar);
    }

    public void a(com.ximalaya.ting.android.hybridview.a.d.a aVar) {
        b(null, aVar);
    }

    public void b(String str, com.ximalaya.ting.android.hybridview.a.d.a aVar) {
        if (str != null) {
            g.ajJ().a((PresetComponent) this.cFU.kJ(str), aVar, true);
        }
        List<Component> listAjD = this.cFU.ajD();
        if (listAjD != null) {
            for (Component component : listAjD) {
                if (component != null && !component.getID().equals(str)) {
                    g.ajJ().a((PresetComponent) component, aVar, false);
                }
            }
        }
    }
}
