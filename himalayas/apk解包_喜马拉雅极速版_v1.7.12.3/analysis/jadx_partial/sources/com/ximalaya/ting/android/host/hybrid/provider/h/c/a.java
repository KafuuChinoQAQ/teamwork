package com.ximalaya.ting.android.host.hybrid.provider.h.c;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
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
        String strOptString = jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        String strOptString2 = jSONObject.optString("id");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            aVar.b(z.g(-1L, "参数异常"));
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            try {
                ((BaseFragment2) pVar.getAttachFragment()).F(com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UM().UK().c(strOptString, 2, strOptString2, ""));
                return;
            } catch (Exception e) {
                e.printStackTrace();
                aVar.b(z.ajr());
                return;
            }
        }
        com.ximalaya.ting.android.host.manager.a.c.dd(pVar.getActivityContext());
        aVar.b(z.g(-1L, "请先登录"));
    }
}
