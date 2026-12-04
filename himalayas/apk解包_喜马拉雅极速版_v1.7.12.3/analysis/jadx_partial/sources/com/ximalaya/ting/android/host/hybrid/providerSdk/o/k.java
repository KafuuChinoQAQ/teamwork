package com.ximalaya.ting.android.host.hybrid.providerSdk.o;

import android.view.Window;
import android.view.WindowManager;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class k extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    protected boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        if (jSONObject.has("brightness")) {
            int iOptInt = jSONObject.optInt("brightness");
            if (iOptInt < 0) {
                iOptInt = 0;
            }
            if (iOptInt > 100) {
                iOptInt = 100;
            }
            a(pVar, iOptInt);
            aVar.b(z.ajq());
            return;
        }
        aVar.b(z.g(-1L, "参数错误"));
    }

    private void a(com.ximalaya.ting.android.hybridview.p pVar, int i) {
        if (pVar.getActivityContext() == null || pVar.getActivityContext().getWindow() == null) {
            return;
        }
        Window window = pVar.getActivityContext().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = (i * 1.0f) / 100.0f;
        window.setAttributes(attributes);
    }
}
