package com.xiaomi.push;

import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4550a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f199a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4551b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f201b;
    public int c;
    public int d;
    public int e;
    public String h;

    public ce() {
    }

    public ce(ce ceVar) {
        this.f199a = ceVar.f199a;
        this.f4550a = ceVar.f4550a;
        this.h = ceVar.h;
        this.f4551b = ceVar.f4551b;
        this.c = ceVar.c;
        this.f201b = ceVar.f201b;
        this.d = ceVar.d;
        this.f200a = ceVar.f200a;
        this.e = ceVar.e;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putLong("id", this.f199a);
        bundle.putInt("showType", this.f4550a);
        bundle.putInt("nonsense", this.f4551b);
        bundle.putInt("receiveUpperBound", this.c);
        bundle.putLong("lastShowTime", this.f201b);
        bundle.putInt("multi", this.e);
        return bundle;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m163a() {
        return this.f200a;
    }

    public void a(String str) {
        this.f200a = str;
    }

    public void a(JSONObject jSONObject) {
        this.f199a = jSONObject.optLong("id");
        this.f4550a = jSONObject.optInt("showType");
        this.f4551b = jSONObject.optInt("nonsense");
        this.c = jSONObject.optInt("receiveUpperBound");
        this.f201b = jSONObject.optLong("lastShowTime");
        this.e = jSONObject.optInt("multi");
    }

    public String toString() {
        return "";
    }
}
