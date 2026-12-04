package com.ximalaya.ting.android.host.hybrid.providerSdk.o;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class p extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        final String strOptString = jSONObject.optString("icon");
        final String strOptString2 = jSONObject.optString("text");
        final int iOptInt = jSONObject.optInt("duration", 0);
        int iOptInt2 = jSONObject.optInt("delay", 0);
        if (TextUtils.isEmpty(strOptString2)) {
            aVar.b(z.g(-1L, "text must not null"));
        }
        final Handler handler = new Handler(Looper.getMainLooper());
        if (iOptInt2 > 0) {
            handler.postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.p.1
                @Override // java.lang.Runnable
                public void run() {
                    p.this.c(strOptString, strOptString2, iOptInt);
                }
            }, iOptInt2);
        } else {
            c(strOptString, strOptString2, iOptInt);
        }
        pVar.a(new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.p.2
            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void a(com.ximalaya.ting.android.hybridview.l lVar) {
                handler.removeCallbacksAndMessages(null);
                com.ximalaya.ting.android.framework.g.g.dismiss();
                super.a(lVar);
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void b(com.ximalaya.ting.android.hybridview.l lVar) {
                handler.removeCallbacksAndMessages(null);
                com.ximalaya.ting.android.framework.g.g.dismiss();
                super.b(lVar);
            }
        });
        aVar.b(z.ajq());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, String str2, long j) {
        if ("success".equals(str)) {
            com.ximalaya.ting.android.framework.g.g.g(str2, j);
        } else if ("error".equals(str)) {
            com.ximalaya.ting.android.framework.g.g.h(str2, j);
        } else {
            com.ximalaya.ting.android.framework.g.g.i(str2, j);
        }
    }
}
