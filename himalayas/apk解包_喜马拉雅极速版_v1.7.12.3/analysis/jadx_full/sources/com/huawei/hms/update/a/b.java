package com.huawei.hms.update.a;

import com.tencent.smtt.sdk.TbsVideoCacheTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2892b = "";
    private String c = "";

    public b(String str) {
        this.f2891a = str;
    }

    public String a() {
        String str;
        if (!com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(this.f2892b) || (str = this.c) == null || str.isEmpty()) {
            return null;
        }
        return b(this.c);
    }

    public String toString() {
        try {
            return new JSONObject(this.f2891a).toString(2);
        } catch (JSONException unused) {
            return this.f2891a;
        }
    }

    public static b a(String str) {
        b bVar = new b(str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            bVar.f2892b = jSONObject.getString("status");
            if (com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(bVar.f2892b)) {
                JSONArray jSONArray = jSONObject.getJSONArray("components");
                if (jSONArray.length() > 0) {
                    bVar.c = jSONArray.getJSONObject(0).getString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
                }
            }
            return bVar;
        } catch (JSONException e) {
            com.huawei.hms.support.log.a.d("CheckResponse", "In parseResponse, Failed to parse json for check-update response." + e.getMessage());
            return new b(str);
        }
    }

    private static String b(String str) {
        int i = -1;
        for (int length = str.length(); length > 0 && str.charAt(length - 1) == '/'; length--) {
            i = length;
        }
        if (i == -1) {
            return str + "/";
        }
        return str.substring(0, i);
    }
}
