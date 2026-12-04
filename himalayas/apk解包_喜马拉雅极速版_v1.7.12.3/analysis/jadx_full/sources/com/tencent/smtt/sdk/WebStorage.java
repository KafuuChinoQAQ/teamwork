package com.tencent.smtt.sdk;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class WebStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WebStorage f3662a;

    @Deprecated
    public interface QuotaUpdater {
        void updateQuota(long j);
    }

    private static synchronized WebStorage a() {
        if (f3662a == null) {
            f3662a = new WebStorage();
        }
        return f3662a;
    }

    public static WebStorage getInstance() {
        return a();
    }

    public void deleteAllData() {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebStorage.getInstance().deleteAllData();
        } else {
            caVarA.c().n();
        }
    }

    public void deleteOrigin(String str) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebStorage.getInstance().deleteOrigin(str);
        } else {
            caVarA.c().e(str);
        }
    }

    public void getOrigins(ValueCallback<Map> valueCallback) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebStorage.getInstance().getOrigins(valueCallback);
        } else {
            caVarA.c().a(valueCallback);
        }
    }

    public void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebStorage.getInstance().getQuotaForOrigin(str, valueCallback);
        } else {
            caVarA.c().b(str, valueCallback);
        }
    }

    public void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebStorage.getInstance().getUsageForOrigin(str, valueCallback);
        } else {
            caVarA.c().a(str, valueCallback);
        }
    }

    @Deprecated
    public void setQuotaForOrigin(String str, long j) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.WebStorage.getInstance().setQuotaForOrigin(str, j);
        } else {
            caVarA.c().a(str, j);
        }
    }
}
