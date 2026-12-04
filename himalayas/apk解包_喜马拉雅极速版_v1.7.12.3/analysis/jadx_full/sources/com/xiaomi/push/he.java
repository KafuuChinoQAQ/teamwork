package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class he {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static he f4728a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Context f471a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, hf> f472a = new HashMap();

    private he(Context context) {
        this.f471a = context;
    }

    public static he a(Context context) {
        if (context == null) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]:mContext is null, TinyDataManager.getInstance(Context) failed.");
            return null;
        }
        if (f4728a == null) {
            synchronized (he.class) {
                if (f4728a == null) {
                    f4728a = new he(context);
                }
            }
        }
        return f4728a;
    }

    private boolean a(String str, String str2, String str3, String str4, long j, String str5) {
        hk hkVar = new hk();
        hkVar.d(str3);
        hkVar.c(str4);
        hkVar.a(j);
        hkVar.b(str5);
        hkVar.a(true);
        hkVar.a("push_sdk_channel");
        hkVar.e(str2);
        com.xiaomi.channel.commonutils.logger.b.m17a("TinyData TinyDataManager.upload item:" + hkVar.d() + "   ts:" + System.currentTimeMillis());
        return a(hkVar, str);
    }

    hf a() {
        hf hfVar = this.f472a.get("UPLOADER_PUSH_CHANNEL");
        if (hfVar != null) {
            return hfVar;
        }
        hf hfVar2 = this.f472a.get("UPLOADER_HTTP");
        if (hfVar2 != null) {
            return hfVar2;
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    Map<String, hf> m358a() {
        return this.f472a;
    }

    public void a(hf hfVar, String str) {
        if (hfVar == null) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]: please do not add null mUploader to TinyDataManager.");
        } else if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]: can not add a provider from unkown resource.");
        } else {
            m358a().put(str, hfVar);
        }
    }

    public boolean a(hk hkVar, String str) {
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("pkgName is null or empty, upload ClientUploadDataItem failed.");
            return false;
        }
        if (com.xiaomi.push.service.be.a(hkVar, false)) {
            return false;
        }
        if (TextUtils.isEmpty(hkVar.d())) {
            hkVar.f(com.xiaomi.push.service.be.a());
        }
        hkVar.g(str);
        com.xiaomi.push.service.bf.a(this.f471a, hkVar);
        return true;
    }

    public boolean a(String str, String str2, long j, String str3) {
        return a(this.f471a.getPackageName(), this.f471a.getPackageName(), str, str2, j, str3);
    }
}
