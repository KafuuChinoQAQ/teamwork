package com.bytedance.tea.crash.upload;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bytedance.tea.crash.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile a aHf;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Context f2405b;

    public static a vA() {
        if (aHf == null) {
            aHf = new a(h.d());
        }
        return aHf;
    }

    private a(Context context) {
        this.f2405b = context;
    }

    public String p(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        try {
            return com.bytedance.tea.crash.g.d.a(com.bytedance.tea.crash.g.h.a(this.f2405b), com.bytedance.tea.crash.g.h.a(), b.a(h.vv().a()), jSONObject, b.a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String strA = b.a(h.vv().a());
            String strA2 = com.bytedance.tea.crash.g.d.a(com.bytedance.tea.crash.g.h.a(this.f2405b), com.bytedance.tea.crash.g.h.b(), strA, jSONObject, b.b());
            jSONObject.put("upload_scene", "direct");
            if (b.m(strA, jSONObject.toString()).a()) {
                com.bytedance.tea.crash.g.d.a(strA2);
            }
        } catch (Throwable unused) {
        }
    }
}
