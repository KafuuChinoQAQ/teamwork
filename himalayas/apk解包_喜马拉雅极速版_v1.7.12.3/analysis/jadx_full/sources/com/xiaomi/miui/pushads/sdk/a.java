package com.xiaomi.miui.pushads.sdk;

import android.os.Bundle;
import com.xiaomi.push.ce;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a extends ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4474a;

    @Override // com.xiaomi.push.ce
    public Bundle a() {
        Bundle bundleA = super.a();
        bundleA.putString("content", this.f4474a);
        return bundleA;
    }

    @Override // com.xiaomi.push.ce
    public void a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.f4474a = jSONObject.optString("content");
    }

    @Override // com.xiaomi.push.ce
    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.f199a);
            jSONObject.put("showType", this.f4550a);
            jSONObject.put("lastShowTime", this.f201b);
            jSONObject.put("content", this.f4474a);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
