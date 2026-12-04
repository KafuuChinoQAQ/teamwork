package com.ximalaya.ting.android.hybridview.e.a;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.model.ConfigArgs;
import com.ximalaya.ting.android.hybridview.t;
import com.ximalaya.ting.android.hybridview.z;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.d {
    public static final String cIc = "appId";
    public static final String cId = "apiList";
    public static final String cIe = "signature";
    public static final String cIf = "timestamp";
    public static final String cIg = "nonce";

    @Override // com.ximalaya.ting.android.hybridview.e.d
    public void a(l lVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, String str) {
        super.a(lVar, jSONObject, aVar, str);
        if (lVar != null) {
            b.akm().a(lVar, true);
        }
        t.ajh().ajj().c(lVar);
        String strOptString = jSONObject.optString("uri");
        if (!TextUtils.isEmpty(strOptString) && !"null".equals(strOptString)) {
            str = strOptString;
        }
        b(lVar, jSONObject, aVar, str);
    }

    private void b(l lVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, String str) {
        String strOptString = jSONObject.optString(cIc);
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(-1L, "appId is required"));
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(cId);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            aVar.b(z.g(-1L, "apiList is required"));
            return;
        }
        String strE = e(jSONArrayOptJSONArray);
        if (TextUtils.isEmpty(strE)) {
            aVar.b(z.g(-1L, "jsAppList is required"));
            return;
        }
        if (t.ajh().aji().a(lVar, str)) {
            d.ako().c(lVar, t.ajh().ajj().b(lVar, str), strOptString, strE);
            aVar.b(z.ajq());
            return;
        }
        ConfigArgs configArgs = new ConfigArgs();
        configArgs.appKey = strOptString;
        configArgs.jsApiList = strE;
        configArgs.domain = str;
        try {
            configArgs.signature = jSONObject.optString(cIe);
            configArgs.timestamp = jSONObject.optLong(cIf);
            configArgs.nonce = jSONObject.optString(cIg);
        } catch (Exception e) {
            e.printStackTrace();
        }
        d.ako().a(lVar, str, configArgs, aVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.d, com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
    public void b(l lVar) {
        if (lVar != null) {
            b.akm().a(lVar, false);
        }
        t.ajh().ajj().d(lVar);
        super.b(lVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.d, com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
    public void a(l lVar) {
        if (lVar != null) {
            b.akm().h(lVar);
        }
        super.a(lVar);
    }

    private String e(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.optString(i));
        }
        return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
    }
}
