package com.alipay.sdk.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.TextView;
import com.alipay.mobilesecuritysdk.face.SecurityClientMobile;
import com.alipay.sdk.app.j;
import com.alipay.sdk.i.o;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static c aBG;
    private String e;
    private String f = "sdk-and-lite";
    private String g;

    private String e() {
        return "1";
    }

    private String f() {
        return "-1;-1";
    }

    private c() {
        String strA = j.a();
        if (j.b()) {
            return;
        }
        this.f += '_' + strA;
    }

    public static synchronized c ue() {
        if (aBG == null) {
            aBG = new c();
        }
        return aBG;
    }

    public synchronized void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PreferenceManager.getDefaultSharedPreferences(com.alipay.sdk.g.b.uh().b()).edit().putString("trideskey", str).commit();
        com.alipay.sdk.a.a.c = str;
    }

    private String b(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    public String a(com.alipay.sdk.h.b bVar) {
        Context contextB = com.alipay.sdk.g.b.uh().b();
        com.alipay.sdk.i.b bVarAh = com.alipay.sdk.i.b.ah(contextB);
        if (TextUtils.isEmpty(this.e)) {
            this.e = "Msp/15.6.4 (" + o.b() + ";" + o.c() + ";" + o.d(contextB) + ";" + o.f(contextB) + ";" + o.e(contextB) + ";" + b(contextB);
        }
        String strB = com.alipay.sdk.i.b.ai(contextB).b();
        String strG = o.g(contextB);
        String strE = e();
        String strA = bVarAh.a();
        String strB2 = bVarAh.b();
        String strD = d();
        String strC = c();
        if (bVar != null) {
            this.g = bVar.b();
        }
        String strReplace = Build.MANUFACTURER.replace(";", " ");
        String strReplace2 = Build.MODEL.replace(";", " ");
        boolean zD = com.alipay.sdk.g.b.d();
        String strD2 = bVarAh.d();
        String strC2 = c(contextB);
        String strD3 = d(contextB);
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append(";");
        sb.append(strB);
        sb.append(";");
        sb.append(strG);
        sb.append(";");
        sb.append(strE);
        sb.append(";");
        sb.append(strA);
        sb.append(";");
        sb.append(strB2);
        sb.append(";");
        sb.append(this.g);
        sb.append(";");
        sb.append(strReplace);
        sb.append(";");
        sb.append(strReplace2);
        sb.append(";");
        sb.append(zD);
        sb.append(";");
        sb.append(strD2);
        sb.append(";");
        sb.append(f());
        sb.append(";");
        sb.append(this.f);
        sb.append(";");
        sb.append(strD);
        sb.append(";");
        sb.append(strC);
        sb.append(";");
        sb.append(strC2);
        sb.append(";");
        sb.append(strD3);
        if (bVar != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("tid", com.alipay.sdk.h.b.ag(contextB).a());
            map.put("utdid", com.alipay.sdk.g.b.uh().e());
            String strE2 = e(contextB, map);
            if (!TextUtils.isEmpty(strE2)) {
                sb.append(";");
                sb.append(strE2);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public String c() {
        Context contextB = com.alipay.sdk.g.b.uh().b();
        SharedPreferences sharedPreferences = contextB.getSharedPreferences("virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imei", null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(com.alipay.sdk.h.b.ag(contextB).a())) {
                string = g();
            } else {
                string = com.alipay.sdk.i.b.ah(contextB).b();
            }
            sharedPreferences.edit().putString("virtual_imei", string).commit();
        }
        return string;
    }

    public String d() {
        String strSubstring;
        Context contextB = com.alipay.sdk.g.b.uh().b();
        SharedPreferences sharedPreferences = contextB.getSharedPreferences("virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imsi", null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(com.alipay.sdk.h.b.ag(contextB).a())) {
                String strE = com.alipay.sdk.g.b.uh().e();
                if (TextUtils.isEmpty(strE)) {
                    strSubstring = g();
                } else {
                    strSubstring = strE.substring(3, 18);
                }
                string = strSubstring;
            } else {
                string = com.alipay.sdk.i.b.ah(contextB).a();
            }
            sharedPreferences.edit().putString("virtual_imsi", string).commit();
        }
        return string;
    }

    private String g() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(9000) + 1000);
    }

    private String c(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : "-1";
    }

    private String d(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : "00";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(Context context, HashMap<String, String> map) {
        String strGetApdid = "";
        try {
            strGetApdid = SecurityClientMobile.GetApdid(context, map);
        } catch (Throwable th) {
            com.alipay.sdk.i.d.a(th);
            com.alipay.sdk.app.a.a.a("third", "GetApdidEx", th);
        }
        if (TextUtils.isEmpty(strGetApdid)) {
            com.alipay.sdk.app.a.a.a("third", "GetApdidNull", "apdid == null");
        }
        com.alipay.sdk.i.d.d("msp", "apdid:" + strGetApdid);
        return strGetApdid;
    }

    private String e(Context context, HashMap<String, String> map) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new d(this, context, map)).get(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            com.alipay.sdk.app.a.a.a("third", "GetApdidTimeout", th);
            return "";
        }
    }

    public String a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            sb.append("(");
            sb.append(packageName);
            sb.append(";");
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
