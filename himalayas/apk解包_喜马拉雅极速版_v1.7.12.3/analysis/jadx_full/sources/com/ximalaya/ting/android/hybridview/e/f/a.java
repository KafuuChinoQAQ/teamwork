package com.ximalaya.ting.android.hybridview.e.f;

import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodManager;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    protected abstract void e(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str);

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public final void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        if (!pVar.aiU()) {
            aVar.b(z.g(50012L, "get context error"));
            return;
        }
        if (TextUtils.isEmpty(jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, ""))) {
            aVar.b(z.g(50001L, "url is empty"));
            return;
        }
        super.a(pVar, jSONObject, aVar, component, str);
        e(pVar, jSONObject, aVar, component, str);
        try {
            FragmentActivity activityContext = pVar.getActivityContext();
            InputMethodManager inputMethodManager = (InputMethodManager) activityContext.getSystemService("input_method");
            if (inputMethodManager == null || activityContext.getCurrentFocus() == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(activityContext.getCurrentFocus().getWindowToken(), 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
