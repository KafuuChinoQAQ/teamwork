package com.ximalaya.ting.android.host.hybrid.provider.i;

import android.os.Handler;
import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        final String strOptString = jSONObject.optString("from", "");
        if (pVar != null) {
            final WeakReference weakReference = new WeakReference(pVar);
            new Handler().postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.provider.i.a.1
                @Override // java.lang.Runnable
                public void run() {
                    p pVar2 = (p) weakReference.get();
                    if (pVar2 == null || !pVar2.aiU()) {
                        return;
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        pVar2.d(false, strOptString);
                    } else {
                        pVar2.eN(false);
                    }
                }
            }, 400L);
        }
        aVar.b(z.ajq());
    }
}
