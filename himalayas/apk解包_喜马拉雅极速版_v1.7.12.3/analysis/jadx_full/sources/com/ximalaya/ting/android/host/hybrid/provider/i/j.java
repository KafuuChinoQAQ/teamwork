package com.ximalaya.ting.android.host.hybrid.provider.i;

import android.text.TextUtils;
import android.util.Log;
import com.ximalaya.ting.android.host.hybrid.provider.ui.fadetitle.DefaultFadeTitleView;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.ximalaya.ting.android.host.hybrid.provider.i.a.a {
    @Override // com.ximalaya.ting.android.host.hybrid.provider.i.a.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, final JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, final Component component, final String str) throws JSONException {
        String str2;
        final String str3;
        String str4;
        String strA;
        String string;
        String string2;
        super.a(pVar, jSONObject, aVar, component, str);
        if (pVar.getTitleView() == null) {
            Log.e("UIProvider", "titleView is null!!");
            if (com.ximalaya.ting.android.hybridview.f.isDebug()) {
                com.ximalaya.ting.android.framework.g.a.c.a(pVar.getActivityContext(), "titleView is null!!", 0).show();
                return;
            }
            return;
        }
        boolean z = pVar.getTitleView() instanceof DefaultFadeTitleView;
        final com.ximalaya.ting.android.hybridview.view.h titleView = pVar.getTitleView();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("itemList");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            try {
                titleView.gU("default_more");
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (jSONArrayOptJSONArray.length() == 1) {
            str2 = null;
            try {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(0);
                string2 = jSONObject2.getString(com.ximalaya.ting.android.hybridview.e.a.KEY);
                String string3 = jSONObject2.getString("icon");
                string = jSONObject2.getString("text");
                str2 = string3;
            } catch (JSONException e) {
                e.printStackTrace();
                string = null;
                string2 = null;
            }
            if (TextUtils.isEmpty(string2)) {
                return;
            }
            try {
                titleView.gU("default_more");
            } catch (Exception unused2) {
            }
            str4 = string;
            str3 = string2;
        } else {
            str2 = "more";
            str3 = "default_more";
            str4 = com.ximalaya.ting.android.hybridview.e.a.ACTION;
        }
        int iOptInt = jSONObject.has("style") ? jSONObject.optInt("style") : -1;
        if (z) {
            strA = b(str2, component, pVar.getActivityContext());
        } else {
            strA = a(str2, component, pVar.getActivityContext());
        }
        if (TextUtils.isEmpty(strA) || com.ximalaya.ting.android.hybridview.f.aC(strA, "drawable") > 0 || com.ximalaya.ting.android.host.hybrid.b.d.hj(strA)) {
            final String str5 = str3;
            titleView.a(new com.ximalaya.ting.android.hybridview.view.c(str3, str4, strA, iOptInt, new com.ximalaya.ting.android.hybridview.view.c.a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.i.j.1
                @Override // com.ximalaya.ting.android.hybridview.view.c.a
                public void NT() {
                    if ("default_more".equals(str5)) {
                        j.this.a(pVar, "ui", "showActionSheet", jSONObject, component, str, aVar);
                    } else {
                        aVar.b(z.bp(str5));
                    }
                }
            }));
            titleView.Qk();
            pVar.a(new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.i.j.2
                @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
                public void b(l lVar) {
                    titleView.gU(str3);
                }
            });
        }
    }
}
