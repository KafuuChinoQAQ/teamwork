package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.pgl.sys.ces.out.StcSDKLiteFactory;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static s f1819a;
    private String d;
    private volatile boolean c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ISdkLite f1820b = StcSDKLiteFactory.getSDK(n.a(), "df979cdb-05a7-448c-bece-92d5005a1247", 0);

    private s(String str) {
        this.d = null;
        this.d = str;
        if (!TextUtils.isEmpty(this.d)) {
            this.f1820b.setParams(str, null);
        }
        if (h.b().d() != null) {
            HashMap<String, Object> map = new HashMap<>();
            map.put(Constants.APP_ID, h.b().d());
            this.f1820b.setCustomInfo(map);
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(this.d)) {
            this.d = str;
            this.f1820b.setParams(this.d, null);
        }
        if (h.b().d() != null) {
            HashMap<String, Object> map = new HashMap<>();
            map.put(Constants.APP_ID, h.b().d());
            this.f1820b.setCustomInfo(map);
        }
    }

    public static s b(String str) {
        if (f1819a == null) {
            synchronized (s.class) {
                if (f1819a == null) {
                    f1819a = new s(str);
                }
            }
        }
        return f1819a;
    }

    public void c(String str) {
        if (this.c) {
            return;
        }
        this.f1820b.reportNow(str);
        this.c = true;
    }

    public String a() {
        try {
            String strPullSg = this.f1820b.pullSg();
            if (e(strPullSg)) {
                return strPullSg.toUpperCase();
            }
            String strA = com.bytedance.sdk.openadsdk.utils.e.a(n.a());
            return e(strA) ? strA.toUpperCase() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    private boolean e(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split(Constants.COLON_SEPARATOR)) == null || strArrSplit.length < 20) {
            return false;
        }
        for (String str2 : strArrSplit) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strA = com.bytedance.sdk.openadsdk.utils.j.a(str);
        return TextUtils.isEmpty(strA) ? "" : this.f1820b.pullVer(strA);
    }
}
