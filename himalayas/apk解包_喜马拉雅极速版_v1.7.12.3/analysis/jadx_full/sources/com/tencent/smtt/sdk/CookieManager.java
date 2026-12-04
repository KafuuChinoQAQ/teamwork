package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.smtt.utils.TbsLog;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CookieManager {
    public static String LOGTAG = "CookieManager";
    private static CookieManager d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<b> f3578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f3579b;
    a c = a.MODE_NONE;
    private boolean e = false;
    private boolean f = false;

    public enum a {
        MODE_NONE,
        MODE_KEYS,
        MODE_ALL
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f3583b;
        String c;
        ValueCallback<Boolean> d;

        b() {
        }
    }

    private CookieManager() {
    }

    public static CookieManager getInstance() {
        if (d == null) {
            synchronized (CookieManager.class) {
                if (d == null) {
                    d = new CookieManager();
                }
            }
        }
        return d;
    }

    public static int getROMCookieDBVersion(Context context) {
        String str;
        int i;
        if (Build.VERSION.SDK_INT >= 11) {
            str = "cookiedb_info";
            i = 4;
        } else {
            str = "cookiedb_info";
            i = 0;
        }
        return context.getSharedPreferences(str, i).getInt("db_version", -1);
    }

    public static void setROMCookieDBVersion(Context context, int i) {
        String str;
        int i2;
        if (Build.VERSION.SDK_INT >= 11) {
            str = "cookiedb_info";
            i2 = 4;
        } else {
            str = "cookiedb_info";
            i2 = 0;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, i2).edit();
        editorEdit.putInt("db_version", i);
        editorEdit.commit();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    synchronized void a() {
        this.f = true;
        if (this.f3578a != null && this.f3578a.size() != 0) {
            ca caVarA = ca.a();
            if (caVarA != null && caVarA.b()) {
                for (b bVar : this.f3578a) {
                    switch (bVar.f3582a) {
                        case 1:
                            setCookie(bVar.f3583b, bVar.c, bVar.d);
                            break;
                        case 2:
                            setCookie(bVar.f3583b, bVar.c);
                            break;
                    }
                }
            } else {
                for (b bVar2 : this.f3578a) {
                    switch (bVar2.f3582a) {
                        case 1:
                            if (Build.VERSION.SDK_INT >= 21) {
                                com.tencent.smtt.utils.r.a(android.webkit.CookieManager.getInstance(), "setCookie", (Class<?>[]) new Class[]{String.class, String.class, android.webkit.ValueCallback.class}, bVar2.f3583b, bVar2.c, bVar2.d);
                            }
                            break;
                        case 2:
                            android.webkit.CookieManager.getInstance().setCookie(bVar2.f3583b, bVar2.c);
                            break;
                    }
                }
            }
            this.f3578a.clear();
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ea A[PHI: r6
      0x00ea: PHI (r6v12 int) = (r6v11 int), (r6v11 int), (r6v11 int), (r6v14 int) binds: [B:46:0x00d3, B:48:0x00e3, B:69:0x00ea, B:41:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    protected synchronized void a(Context context, boolean z, boolean z2) {
        int iD;
        int rOMCookieDBVersion;
        if (this.c != a.MODE_NONE && context != null && TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME) && !this.e) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = 0;
            TbsLog.i(LOGTAG, "compatiableCookieDatabaseIfNeed,isX5Inited:" + z + ",useX5:" + z2);
            if (!z && !QbSdk.getIsSysWebViewForcedByOuter() && !QbSdk.f3598a) {
                ca.a().a(context);
                return;
            }
            boolean z3 = false;
            if (QbSdk.getIsSysWebViewForcedByOuter() || QbSdk.f3598a) {
                z2 = false;
            }
            boolean zCanUseFunction = TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.USEX5_FILE_NAME);
            TbsLog.i(LOGTAG, "usex5 : mUseX5LastProcess->" + zCanUseFunction + ",useX5:" + z2);
            TbsExtensionFunctionManager.getInstance().setFunctionEnable(context, TbsExtensionFunctionManager.USEX5_FILE_NAME, z2);
            if (zCanUseFunction == z2) {
                return;
            }
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
            if (TextUtils.isEmpty(this.f3579b)) {
                tbsLogInfo.setErrorCode(701);
                iD = 0;
                rOMCookieDBVersion = 0;
            } else {
                if (aq.a().i(context) > 0 && aq.a().i(context) < 36001) {
                    return;
                }
                if (zCanUseFunction) {
                    iD = ab.d(context);
                    if (iD > 0) {
                        rOMCookieDBVersion = getROMCookieDBVersion(context);
                        if (rOMCookieDBVersion <= 0) {
                            z3 = true;
                        }
                    } else {
                        rOMCookieDBVersion = 0;
                    }
                } else {
                    iD = ab.d(context);
                    if (iD > 0) {
                        String strD = aq.a().d(context, "cookies_database_version");
                        if (TextUtils.isEmpty(strD)) {
                            rOMCookieDBVersion = 0;
                        } else {
                            try {
                                rOMCookieDBVersion = Integer.parseInt(strD);
                            } catch (Exception unused) {
                                rOMCookieDBVersion = 0;
                            }
                        }
                    } else {
                        rOMCookieDBVersion = 0;
                    }
                }
                if (!z3 && (iD <= 0 || rOMCookieDBVersion <= 0)) {
                    tbsLogInfo.setErrorCode(702);
                } else if (rOMCookieDBVersion >= iD) {
                    tbsLogInfo.setErrorCode(703);
                } else {
                    ab.a(context, this.c, this.f3579b, z3, z2);
                    tbsLogInfo.setErrorCode(TbsListener.ErrorCode.INFO_COOKIE_SWITCH_TRANSFER);
                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                }
            }
            tbsLogInfo.setFailDetail("x5->sys:" + zCanUseFunction + " from:" + iD + " to:" + rOMCookieDBVersion + ",timeused:" + jCurrentTimeMillis2);
            TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_COOKIE_DB_SWITCH, tbsLogInfo);
        }
    }

    public boolean acceptCookie() {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.CookieManager.getInstance().acceptCookie() : caVarA.c().d();
    }

    public synchronized boolean acceptThirdPartyCookies(WebView webView) {
        ca caVarA = ca.a();
        if (caVarA != null && caVarA.b()) {
            Object objInvokeStaticMethod = caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_acceptThirdPartyCookies", new Class[]{Object.class}, webView.getView());
            if (objInvokeStaticMethod == null) {
                return true;
            }
            return ((Boolean) objInvokeStaticMethod).booleanValue();
        }
        if (Build.VERSION.SDK_INT < 21) {
            return true;
        }
        Object objA = com.tencent.smtt.utils.r.a(android.webkit.CookieManager.getInstance(), "acceptThirdPartyCookies", (Class<?>[]) new Class[]{android.webkit.WebView.class}, webView.getView());
        if (objA == null) {
            return false;
        }
        return ((Boolean) objA).booleanValue();
    }

    public void flush() {
        ca caVarA = ca.a();
        if (caVarA != null && caVarA.b()) {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_flush", new Class[0], new Object[0]);
        } else {
            if (Build.VERSION.SDK_INT < 21) {
                return;
            }
            com.tencent.smtt.utils.r.a(android.webkit.CookieManager.getInstance(), "flush", (Class<?>[]) new Class[0], new Object[0]);
        }
    }

    public String getCookie(String str) {
        ca caVarA = ca.a();
        if (caVarA != null && caVarA.b()) {
            return caVarA.c().a(str);
        }
        try {
            return android.webkit.CookieManager.getInstance().getCookie(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public boolean hasCookies() {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? android.webkit.CookieManager.getInstance().hasCookies() : caVarA.c().h();
    }

    public void removeAllCookie() {
        ArrayList<b> arrayList = this.f3578a;
        if (arrayList != null) {
            arrayList.clear();
        }
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.CookieManager.getInstance().removeAllCookie();
        } else {
            caVarA.c().e();
        }
    }

    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        ArrayList<b> arrayList = this.f3578a;
        if (arrayList != null) {
            arrayList.clear();
        }
        ca caVarA = ca.a();
        if (caVarA != null && caVarA.b()) {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeAllCookies", new Class[]{android.webkit.ValueCallback.class}, valueCallback);
        } else {
            if (Build.VERSION.SDK_INT < 21) {
                return;
            }
            com.tencent.smtt.utils.r.a(android.webkit.CookieManager.getInstance(), "removeAllCookies", (Class<?>[]) new Class[]{android.webkit.ValueCallback.class}, valueCallback);
        }
    }

    public void removeExpiredCookie() {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.CookieManager.getInstance().removeExpiredCookie();
        } else {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeExpiredCookie", new Class[0], new Object[0]);
        }
    }

    public void removeSessionCookie() {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.CookieManager.getInstance().removeSessionCookie();
        } else {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookie", new Class[0], new Object[0]);
        }
    }

    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        ca caVarA = ca.a();
        if (caVarA != null && caVarA.b()) {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookies", new Class[]{android.webkit.ValueCallback.class}, valueCallback);
        } else {
            if (Build.VERSION.SDK_INT < 21) {
                return;
            }
            com.tencent.smtt.utils.r.a(android.webkit.CookieManager.getInstance(), "removeSessionCookies", (Class<?>[]) new Class[]{android.webkit.ValueCallback.class}, valueCallback);
        }
    }

    public synchronized void setAcceptCookie(boolean z) {
        try {
            ca caVarA = ca.a();
            if (caVarA == null || !caVarA.b()) {
                try {
                    android.webkit.CookieManager.getInstance().setAcceptCookie(z);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } else {
                caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptCookie", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        ca caVarA = ca.a();
        if (caVarA != null && caVarA.b()) {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptThirdPartyCookies", new Class[]{Object.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        } else if (Build.VERSION.SDK_INT < 21) {
        } else {
            com.tencent.smtt.utils.r.a(android.webkit.CookieManager.getInstance(), "setAcceptThirdPartyCookies", (Class<?>[]) new Class[]{android.webkit.WebView.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
        }
    }

    public synchronized void setCookie(String str, String str2) {
        setCookie(str, str2, false);
    }

    public synchronized void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            if (!ca.a().d()) {
                b bVar = new b();
                bVar.f3582a = 1;
                bVar.f3583b = str;
                bVar.c = str2;
                bVar.d = valueCallback;
                if (this.f3578a == null) {
                    this.f3578a = new ArrayList<>();
                }
                this.f3578a.add(bVar);
            }
            if (this.f) {
                if (Build.VERSION.SDK_INT < 21) {
                } else {
                    com.tencent.smtt.utils.r.a(android.webkit.CookieManager.getInstance(), "setCookie", (Class<?>[]) new Class[]{String.class, String.class, android.webkit.ValueCallback.class}, str, str2, valueCallback);
                }
            }
        } else {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class, android.webkit.ValueCallback.class}, str, str2, valueCallback);
        }
    }

    public synchronized void setCookie(String str, String str2, boolean z) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            if (this.f || z) {
                android.webkit.CookieManager.getInstance().setCookie(str, str2);
            }
            if (!ca.a().d()) {
                b bVar = new b();
                bVar.f3582a = 2;
                bVar.f3583b = str;
                bVar.c = str2;
                bVar.d = null;
                if (this.f3578a == null) {
                    this.f3578a = new ArrayList<>();
                }
                this.f3578a.add(bVar);
            }
        } else {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class}, str, str2);
        }
    }

    public boolean setCookieCompatialbeMode(Context context, a aVar, String str, boolean z) {
        System.currentTimeMillis();
        if (context == null || !TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME)) {
            return false;
        }
        this.c = aVar;
        if (str != null) {
            this.f3579b = str;
        }
        if (this.c == a.MODE_NONE || !z || ca.a().d()) {
            return true;
        }
        ca.a().a(context);
        return true;
    }

    public void setCookies(Map<String, String[]> map) {
        ca caVarA = ca.a();
        if ((caVarA == null || !caVarA.b()) ? false : caVarA.c().a(map)) {
            return;
        }
        for (String str : map.keySet()) {
            for (String str2 : map.get(str)) {
                setCookie(str, str2);
            }
        }
    }
}
