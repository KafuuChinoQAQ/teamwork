package com.ximalaya.ting.android.host.hybrid.provider.i;

import android.widget.ProgressBar;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class k extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        com.ximalaya.ting.android.hybridview.view.h titleView;
        ProgressBar progressBar;
        super.a(pVar, jSONObject, aVar, component, str);
        int iOptInt = jSONObject.optInt("progress", 0);
        if (pVar != null && (titleView = pVar.getTitleView()) != null && (progressBar = titleView.getProgressBar()) != null) {
            progressBar.setVisibility(0);
            progressBar.setProgress(iOptInt);
        }
        aVar.b(z.ajq());
    }
}
