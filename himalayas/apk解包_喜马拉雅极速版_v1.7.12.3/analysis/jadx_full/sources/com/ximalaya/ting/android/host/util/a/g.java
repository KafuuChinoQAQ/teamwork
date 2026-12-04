package com.ximalaya.ting.android.host.util.a;

import com.google.gson.Gson;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g extends com.ximalaya.ting.android.opensdk.util.j<Object, Void, String> {
    private a cnj;

    public interface a {
        void hs(String str);
    }

    public static void a(Object obj, a aVar) {
        g gVar = new g();
        gVar.a(aVar);
        gVar.o(obj);
    }

    public static Object a(Class cls, JSONObject jSONObject, String... strArr) {
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                if (jSONObject.has(str)) {
                    if (cls == String.class) {
                        return jSONObject == null ? "" : jSONObject.optString(str);
                    }
                    if (cls == JSONObject.class) {
                        if (jSONObject == null) {
                            return null;
                        }
                        return jSONObject.optJSONObject(str);
                    }
                    if (cls == JSONArray.class) {
                        if (jSONObject == null) {
                            return null;
                        }
                        return jSONObject.optJSONArray(str);
                    }
                    if (cls == Boolean.class) {
                        return Boolean.valueOf(jSONObject != null ? jSONObject.optBoolean(str) : false);
                    }
                    if (cls == Long.class) {
                        return Long.valueOf(jSONObject == null ? 0L : jSONObject.optLong(str));
                    }
                    if (cls == Double.class) {
                        return Double.valueOf(jSONObject != null ? jSONObject.optDouble(str, 0.0d) : 0.0d);
                    }
                    if (cls == Integer.class) {
                        return Integer.valueOf(jSONObject != null ? jSONObject.optInt(str) : 0);
                    }
                    if (jSONObject == null) {
                        return null;
                    }
                    return jSONObject.opt(str);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return "";
        }
        try {
            return new Gson().toJson(objArr[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: gP, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        super.onPostExecute(str);
        a aVar = this.cnj;
        if (aVar != null) {
            aVar.hs(str);
        }
    }

    public void a(a aVar) {
        this.cnj = aVar;
    }
}
