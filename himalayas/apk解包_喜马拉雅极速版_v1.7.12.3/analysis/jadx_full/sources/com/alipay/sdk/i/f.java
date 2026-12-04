package com.alipay.sdk.i;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Binder;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.AlipayResultActivity;
import com.vivo.push.PushClientConstants;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private Activity aCm;
    private IAlixPay aCn;
    private a aCo;
    private boolean f;
    private final Object e = IAlixPay.class;
    private ServiceConnection aCp = new g(this);
    private String i = null;
    private IRemoteServiceCallback aCq = new i(this);

    public interface a {
        void a();

        void b();
    }

    public f(Activity activity, a aVar) {
        this.aCm = activity;
        this.aCo = aVar;
    }

    public String a(String str) {
        String strA = "";
        int i = 0;
        try {
            List<com.alipay.sdk.b.a.C0043a> listF = com.alipay.sdk.b.a.ud().f();
            if (!com.alipay.sdk.b.a.ud().q || listF == null) {
                listF = com.alipay.sdk.app.j.f1143a;
            }
            o.a aVarC = o.c(this.aCm, listF);
            if (aVarC == null || aVarC.a() || aVarC.b() || o.c(aVarC.aCt)) {
                return "failed";
            }
            if (aVarC.aCt == null || "com.eg.android.AlipayGphone".equals(aVarC.aCt.packageName)) {
                strA = o.a();
            } else {
                strA = aVarC.aCt.packageName;
            }
            i = aVarC.aCt != null ? aVarC.aCt.versionCode : 0;
            a(aVarC);
        } catch (Throwable th) {
            com.alipay.sdk.app.a.a.a("biz", "CheckClientSignEx", th);
        }
        return a(str, strA, i);
    }

    private void a(o.a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar == null || (packageInfo = aVar.aCt) == null) {
            return;
        }
        String str = packageInfo.packageName;
        Intent intent = new Intent();
        intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
        try {
            this.aCm.startActivity(intent);
        } catch (Throwable th) {
            com.alipay.sdk.app.a.a.a("biz", "StartLaunchAppTransEx", th);
        }
        Thread.sleep(200L);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    private String a(String str, String str2, int i) {
        String str3;
        JSONObject jSONObject;
        String strA = a(str, str2);
        boolean zB = com.alipay.sdk.b.a.ud().b();
        if ("failed".equals(strA) && "com.eg.android.AlipayGphone".equals(str2) && i > 125 && !zB) {
            com.alipay.sdk.app.a.a.a("biz", "BSPNotStartByConfig", "");
        }
        if (!"failed".equals(strA) || !"com.eg.android.AlipayGphone".equals(str2) || i <= 125 || !zB) {
            return strA;
        }
        Activity activity = this.aCm;
        if (activity == null || !b(str2, activity)) {
            return "scheme_failed";
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String strA2 = o.a(32);
        com.alipay.sdk.app.a.a.a("biz", "BSPStart", strA2);
        AlipayResultActivity.f1124a.put(strA2, new h(this, countDownLatch));
        try {
            try {
                try {
                    String[] strArrSplit = str.split("&", -1);
                    String strSubstring = "";
                    String strSubstring2 = "";
                    int length = strArrSplit.length;
                    int i2 = 0;
                    while (true) {
                        str3 = null;
                        if (i2 >= length) {
                            jSONObject = null;
                            break;
                        }
                        str3 = strArrSplit[i2];
                        if (str3.startsWith("bizcontext=")) {
                            String strSubstring3 = str3.substring(str3.indexOf("{"), str3.lastIndexOf("}") + 1);
                            int iIndexOf = str3.indexOf(strSubstring3);
                            strSubstring = str3.substring(0, iIndexOf);
                            strSubstring2 = str3.substring(iIndexOf + strSubstring3.length());
                            jSONObject = new JSONObject(strSubstring3);
                            if (jSONObject.optString("sc").equals("h5tonative")) {
                                jSONObject.put("sc", "h5tonative_scheme");
                                break;
                            }
                            jSONObject.put("sc", "h5tonative_sdkscheme");
                            break;
                        }
                        i2++;
                    }
                    if (TextUtils.isEmpty(str3)) {
                        throw new RuntimeException("empty ctx_args");
                    }
                    if (str.indexOf(str3) != str.lastIndexOf(str3)) {
                        throw new RuntimeException("multi ctx_args");
                    }
                    str = str.replace(str3, strSubstring + jSONObject.toString() + strSubstring2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("sourcePid", Binder.getCallingPid());
                    jSONObject2.put("external_info", str);
                    jSONObject2.put(PushClientConstants.TAG_PKG_NAME, this.aCm.getPackageName());
                    jSONObject2.put(com.umeng.analytics.pro.b.at, strA2);
                    String str4 = "alipays://platformapi/startapp?appId=20000125&mqpSchemePay=" + Uri.encode(Base64.encodeToString(jSONObject2.toString().getBytes("UTF-8"), 2));
                    Intent intent = new Intent();
                    intent.setPackage(str2);
                    intent.addFlags(268435456);
                    intent.setData(Uri.parse(str4));
                    this.aCm.startActivity(intent);
                    com.alipay.sdk.b.a.ud().a(this.aCm.getApplicationContext());
                    countDownLatch.await();
                    String str5 = this.i;
                    String str6 = "unknown";
                    try {
                        String str7 = m.aJ(str5).get("resultStatus");
                        if (str7 == null) {
                            str7 = "null";
                        }
                        str6 = str7;
                    } catch (Throwable th) {
                        com.alipay.sdk.app.a.a.a("biz", "BSPStatEx", th);
                    }
                    com.alipay.sdk.app.a.a.a("biz", "BSPDone-" + str6, "");
                    if (!TextUtils.isEmpty(str5)) {
                        return str5;
                    }
                    com.alipay.sdk.app.a.a.a("biz", "BSPEmpty", "");
                    return "scheme_failed";
                } catch (Exception e) {
                    com.alipay.sdk.app.a.a.a("biz", "BSPSCReplaceEx", e, Base64.encodeToString(str.getBytes(), 2));
                }
            } catch (Throwable th2) {
                com.alipay.sdk.app.a.a.a("biz", "BSPEx", th2);
                return "scheme_failed";
            }
        } catch (InterruptedException e2) {
            com.alipay.sdk.app.a.a.a("biz", "BSPWaiting", e2);
            return com.alipay.sdk.app.k.a(com.alipay.sdk.app.l.PAY_WAITTING.a(), com.alipay.sdk.app.l.PAY_WAITTING.b(), "");
        }
    }

    private static boolean b(String str, Context context) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            com.alipay.sdk.app.a.a.a("biz", "BSPDetectFail", "");
            return false;
        } catch (Throwable th) {
            com.alipay.sdk.app.a.a.a("biz", "BSPDetectFail", th);
            return false;
        }
    }

    private String a(String str, String str2) {
        String strC;
        Activity activity;
        Activity activity2;
        Activity activity3;
        Intent intent = new Intent();
        intent.setPackage(str2);
        intent.setAction(o.a(str2));
        String strA = o.a(this.aCm, str2);
        try {
            if (!this.aCm.getApplicationContext().bindService(intent, this.aCp, 1)) {
                throw new Throwable("bindService fail");
            }
            synchronized (this.e) {
                if (this.aCn == null) {
                    try {
                        this.e.wait(com.alipay.sdk.b.a.ud().a());
                    } catch (InterruptedException e) {
                        com.alipay.sdk.app.a.a.a("biz", "BindWaitTimeoutEx", e);
                    }
                }
            }
            try {
                try {
                    if (this.aCn == null) {
                        com.alipay.sdk.app.a.a.a("biz", "ClientBindFailed", strA + "|" + o.a(this.aCm, str2));
                        try {
                            this.aCn.unregisterCallback(this.aCq);
                        } catch (Throwable th) {
                            d.a(th);
                        }
                        try {
                            this.aCm.getApplicationContext().unbindService(this.aCp);
                        } catch (Throwable th2) {
                            d.a(th2);
                        }
                        this.aCo = null;
                        this.aCq = null;
                        this.aCp = null;
                        this.aCn = null;
                        if (this.f && (activity3 = this.aCm) != null) {
                            activity3.setRequestedOrientation(0);
                            this.f = false;
                        }
                        return "failed";
                    }
                    if (this.aCo != null) {
                        this.aCo.a();
                    }
                    if (this.aCm.getRequestedOrientation() == 0) {
                        this.aCm.setRequestedOrientation(1);
                        this.f = true;
                    }
                    this.aCn.registerCallback(this.aCq);
                    strC = this.aCn.Pay(str);
                    try {
                        this.aCn.unregisterCallback(this.aCq);
                    } catch (Throwable th3) {
                        d.a(th3);
                    }
                    try {
                        this.aCm.getApplicationContext().unbindService(this.aCp);
                    } catch (Throwable th4) {
                        d.a(th4);
                    }
                    this.aCo = null;
                    this.aCq = null;
                    this.aCp = null;
                    this.aCn = null;
                    if (this.f && (activity = this.aCm) != null) {
                        activity.setRequestedOrientation(0);
                        this.f = false;
                    }
                    return strC;
                } catch (Throwable th5) {
                    try {
                        this.aCn.unregisterCallback(this.aCq);
                    } catch (Throwable th6) {
                        d.a(th6);
                    }
                    try {
                        this.aCm.getApplicationContext().unbindService(this.aCp);
                    } catch (Throwable th7) {
                        d.a(th7);
                    }
                    this.aCo = null;
                    this.aCq = null;
                    this.aCp = null;
                    this.aCn = null;
                    if (!this.f || (activity2 = this.aCm) == null) {
                        throw th5;
                    }
                    activity2.setRequestedOrientation(0);
                    this.f = false;
                    throw th5;
                }
            } catch (Throwable th8) {
                com.alipay.sdk.app.a.a.a("biz", "ClientBindException", th8);
                strC = com.alipay.sdk.app.k.c();
                try {
                    this.aCn.unregisterCallback(this.aCq);
                } catch (Throwable th9) {
                    d.a(th9);
                }
                try {
                    this.aCm.getApplicationContext().unbindService(this.aCp);
                } catch (Throwable th10) {
                    d.a(th10);
                }
                this.aCo = null;
                this.aCq = null;
                this.aCp = null;
                this.aCn = null;
                if (this.f && (activity = this.aCm) != null) {
                }
            }
        } catch (Throwable th11) {
            com.alipay.sdk.app.a.a.a("biz", "ClientBindServiceFailed", th11);
            return "failed";
        }
    }

    public void a() {
        this.aCm = null;
    }
}
