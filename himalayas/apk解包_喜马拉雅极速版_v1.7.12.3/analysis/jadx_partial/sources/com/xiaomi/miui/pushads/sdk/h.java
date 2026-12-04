package com.xiaomi.miui.pushads.sdk;

import android.os.Bundle;
import com.xiaomi.push.ce;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h extends ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4477b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public h() {
    }

    public h(h hVar) {
        super(hVar);
        this.f4476a = hVar.f4476a;
        this.f4477b = hVar.f4477b;
        this.c = hVar.c;
        this.d = hVar.d;
        this.e = hVar.e;
        this.f = hVar.f;
        this.g = hVar.g;
    }

    @Override // com.xiaomi.push.ce
    public Bundle a() {
        Bundle bundleA = super.a();
        bundleA.putString("actionUrl", this.f4476a);
        bundleA.putString("imgUrl", this.f4477b);
        bundleA.putString("titText", this.c);
        bundleA.putString("priText", this.d);
        bundleA.putString("secText", this.e);
        bundleA.putString("type", this.f);
        bundleA.putString("actionText", this.g);
        return bundleA;
    }

    @Override // com.xiaomi.push.ce
    public void a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.f4476a = jSONObject.optString("actionUrl");
        this.f4477b = jSONObject.optString("imgUrl");
        this.c = jSONObject.optString("titText");
        this.d = jSONObject.optString("priText");
        this.e = jSONObject.optString("secText");
        this.f = jSONObject.optString("type");
        this.g = jSONObject.optString("actionText");
    }

    @Override // com.xiaomi.push.ce
    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("showType", this.f4550a);
            jSONObject.put("lastShowTime", this.f201b);
            jSONObject.put("actionUrl", this.f4476a);
            jSONObject.put("type", this.f);
            jSONObject.put("imgUrl", this.f4477b);
            jSONObject.put("receiveUpperBound", this.c);
            jSONObject.put("downloadedPath", a());
            jSONObject.put("titText", this.c);
            jSONObject.put("priText", this.d);
            jSONObject.put("secText", this.e);
            jSONObject.put("actionText", this.g);
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
