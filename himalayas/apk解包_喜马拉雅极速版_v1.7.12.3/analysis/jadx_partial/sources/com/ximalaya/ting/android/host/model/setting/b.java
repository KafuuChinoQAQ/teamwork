package com.ximalaya.ting.android.host.model.setting;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.ximalaya.ting.android.host.util.a.l;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final String TAG = "SkinInfo";
    private static SharedPreferences sSp;
    public long end;
    public String localUrl;
    public String skinUrl;
    public long start;

    public static b fromJsonStr(String str) {
        JSONObject jSONObjectJN = l.jN(str);
        if (jSONObjectJN == null) {
            return null;
        }
        String strOptString = jSONObjectJN.optString("android");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        return fromJsonStr2(strOptString);
    }

    private static b fromJsonStr2(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            b bVar = new b();
            bVar.start = jSONObject.optLong("start");
            bVar.end = jSONObject.optLong("end");
            bVar.skinUrl = jSONObject.optString("skinUrl");
            bVar.localUrl = jSONObject.optString("localUrl");
            return bVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static b getCachedData(Context context) {
        b bVarFromJsonStr2;
        synchronized (b.class) {
            if (sSp == null) {
                sSp = context.getSharedPreferences(TAG, 0);
            }
        }
        String string = sSp.getString("skin", "");
        if (TextUtils.isEmpty(string) || (bVarFromJsonStr2 = fromJsonStr2(string)) == null) {
            return null;
        }
        if (bVarFromJsonStr2.end >= System.currentTimeMillis() && !TextUtils.isEmpty(bVarFromJsonStr2.localUrl) && new File(bVarFromJsonStr2.localUrl).exists()) {
            return bVarFromJsonStr2;
        }
        sSp.edit().clear().apply();
        if (!TextUtils.isEmpty(bVarFromJsonStr2.localUrl) && new File(bVarFromJsonStr2.localUrl).exists()) {
            new File(bVarFromJsonStr2.localUrl).delete();
        }
        return null;
    }

    public static void clear(Context context) {
        synchronized (b.class) {
            if (sSp == null) {
                sSp = context.getSharedPreferences(TAG, 0);
            }
        }
        sSp.edit().clear().apply();
        sSp = null;
    }

    public static void saveToCache(Context context, b bVar) {
        if (bVar != null) {
            synchronized (b.class) {
                if (sSp == null) {
                    sSp = context.getSharedPreferences(TAG, 0);
                }
            }
            sSp.edit().putString("skin", new Gson().toJson(bVar)).apply();
        }
    }

    public void dump() {
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            Log.d(TAG, toString());
        }
    }

    public String toString() {
        return "SkinInfo{start=" + this.start + ", end=" + this.end + ", skinUrl='" + this.skinUrl + "', localUrl='" + this.localUrl + "'}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (bVar.skinUrl == null && this.skinUrl == null) {
            return true;
        }
        String str = this.skinUrl;
        return str != null && str.equals(bVar.skinUrl) && bVar.start == this.start && bVar.end == this.end;
    }

    public int hashCode() {
        if (this.skinUrl != null) {
            return (this.skinUrl + this.start + this.end).hashCode();
        }
        return super.hashCode();
    }
}
