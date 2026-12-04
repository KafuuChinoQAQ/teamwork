package com.alipay.sdk.e;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1158b;

    public b(String str, String str2) {
        this.f1157a = str;
        this.f1158b = str2;
    }

    public String a() {
        return this.f1157a;
    }

    public String b() {
        return this.f1158b;
    }

    public JSONObject c() {
        if (TextUtils.isEmpty(this.f1158b)) {
            return null;
        }
        try {
            return new JSONObject(this.f1158b);
        } catch (Exception e) {
            com.alipay.sdk.i.d.a(e);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f1157a, this.f1158b);
    }
}
