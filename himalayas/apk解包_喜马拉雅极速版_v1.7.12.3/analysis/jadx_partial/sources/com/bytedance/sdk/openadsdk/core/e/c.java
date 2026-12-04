package com.bytedance.sdk.openadsdk.core.e;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1653b;
    private Map<String, String> c;

    public void a(String str) {
        this.f1652a = str;
    }

    public void b(String str) {
        this.f1653b = str;
    }

    public void a(Map<String, String> map) {
        this.c = map;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(this.f1652a) || TextUtils.isEmpty(this.f1653b)) {
            return jSONObject;
        }
        try {
            jSONObject.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, this.f1652a);
            jSONObject.put("html", this.f1653b);
            JSONObject jSONObject2 = new JSONObject();
            if (this.c != null && this.c.size() > 0) {
                for (Map.Entry<String, String> entry : this.c.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("headers", jSONObject2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
