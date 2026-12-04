package com.ximalaya.ting.android.hybridview.a.c;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.h;
import com.google.gson.n;
import com.google.gson.o;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.hybridview.a.b;
import com.ximalaya.ting.android.hybridview.component.CompPage;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.component.PresetComponent;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static List<Component> kN(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                str = jSONObjectOptJSONObject.optJSONArray("comps");
            } else {
                str = jSONObject.optJSONArray("comps");
            }
        } catch (JSONException unused) {
            str = new JSONArray(str);
        }
        if (str == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < str.length(); i++) {
            Component componentF = f(str.getJSONObject(i), null);
            if (componentF != null) {
                arrayList.add(componentF);
            }
        }
        return arrayList;
    }

    public static List<Component> a(h hVar) throws o {
        if (hVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = hVar.size();
        for (int i = 0; i < size; i++) {
            Component componentA = a(hVar.fU(i).zc(), (String) null);
            if (componentA != null) {
                arrayList.add(componentA);
            }
        }
        return arrayList;
    }

    public static Component f(JSONObject jSONObject, String str) throws JSONException {
        if (!TextUtils.isEmpty(jSONObject.optString("files"))) {
            return new PresetComponent(jSONObject, str);
        }
        return new Component(jSONObject, str);
    }

    public static Component a(n nVar, String str) throws o {
        if (!TextUtils.isEmpty(com.ximalaya.ting.android.hybridview.component.a.a.b(nVar, "files"))) {
            return new PresetComponent(nVar, str);
        }
        return new Component(nVar, str);
    }

    public static Pair<Component, CompPage> a(Intent intent, Bundle bundle) {
        Uri data;
        String queryParameter;
        String queryParameter2;
        if (intent == null || (data = intent.getData()) == null) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(data.getQueryParameter(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL))) {
                queryParameter = intent.getStringExtra("_fromComp");
                queryParameter2 = null;
            } else {
                queryParameter = data.getQueryParameter("compId");
                queryParameter2 = data.getQueryParameter("compPage");
            }
            if ((TextUtils.isEmpty(queryParameter) || TextUtils.isEmpty(queryParameter2)) && bundle != null) {
                queryParameter = bundle.getString("compId");
                queryParameter2 = bundle.getString("compPage");
            }
            Component componentKD = b.ajv().kD(queryParameter);
            return new Pair<>(componentKD, componentKD != null ? componentKD.kO(queryParameter2) : null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String b(Intent intent, Bundle bundle) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null) {
            return null;
        }
        String queryParameter = data.getQueryParameter(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        if (!TextUtils.isEmpty(queryParameter)) {
            return queryParameter;
        }
        String string = data.toString();
        StringBuilder sb = new StringBuilder(string);
        if (!string.contains("?")) {
            sb.append("?");
        }
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                sb.append("&");
                sb.append(str);
                sb.append("=");
                sb.append(Uri.encode(obj == null ? "" : obj.toString()));
            }
        }
        return sb.toString();
    }
}
