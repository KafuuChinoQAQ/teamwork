package com.cmic.sso.sdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2768a = "p";
    private static p c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2769b;

    private p(Context context) {
        this.f2769b = context;
    }

    public static final p a(Context context) {
        if (c == null) {
            c = new p(context);
        }
        return c;
    }

    @SuppressLint({"MissingPermission"})
    public String a() {
        try {
            com.cmic.sso.sdk.a.b.C0103b c0103bB = com.cmic.sso.sdk.a.b.a().b();
            return c0103bB.g(c0103bB.f());
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:66:0x0100  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public String a(boolean z) {
        TelephonyManager telephonyManager;
        com.cmic.sso.sdk.a.b.C0103b c0103bB = com.cmic.sso.sdk.a.b.a().b();
        String strI = c0103bB.i(c0103bB.f());
        byte b2 = 0;
        if (TextUtils.isEmpty(strI) && v.b(this.f2769b) && (telephonyManager = (TelephonyManager) this.f2769b.getSystemService("phone")) != null) {
            strI = telephonyManager.getSimOperator();
            if (TextUtils.isEmpty(strI) && l.a(this.f2769b, "android.permission.READ_PHONE_STATE") && v.d()) {
                String subscriberId = null;
                try {
                    subscriberId = telephonyManager.getSubscriberId();
                } catch (Exception unused) {
                    g.a(f2768a, "getOperator失败");
                }
                if (!TextUtils.isEmpty(subscriberId) && subscriberId.length() >= 5) {
                    strI = subscriberId.substring(0, 5);
                }
            }
        }
        g.b(f2768a, "operator: " + strI);
        if (TextUtils.isEmpty(strI)) {
            return z ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : "";
        }
        int iHashCode = strI.hashCode();
        if (iHashCode != 49679479) {
            if (iHashCode != 49679502) {
                switch (iHashCode) {
                    case 49679470:
                        if (!strI.equals("46000")) {
                            b2 = -1;
                        }
                        break;
                    case 49679471:
                        if (!strI.equals("46001")) {
                            b2 = -1;
                        } else {
                            b2 = 4;
                        }
                        break;
                    case 49679472:
                        if (!strI.equals("46002")) {
                            b2 = -1;
                        } else {
                            b2 = 1;
                        }
                        break;
                    case 49679473:
                        if (!strI.equals("46003")) {
                            b2 = -1;
                        } else {
                            b2 = 7;
                        }
                        break;
                    case 49679474:
                        if (!strI.equals("46004")) {
                            b2 = -1;
                        } else {
                            b2 = 3;
                        }
                        break;
                    case 49679475:
                        if (!strI.equals("46005")) {
                            b2 = -1;
                        } else {
                            b2 = 8;
                        }
                        break;
                    case 49679476:
                        if (!strI.equals("46006")) {
                            b2 = -1;
                        } else {
                            b2 = 5;
                        }
                        break;
                    case 49679477:
                        if (!strI.equals("46007")) {
                            b2 = -1;
                        } else {
                            b2 = 2;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
            } else if (strI.equals("46011")) {
                b2 = 9;
            } else {
                b2 = -1;
            }
        } else if (strI.equals("46009")) {
            b2 = 6;
        } else {
            b2 = -1;
        }
        switch (b2) {
            case 0:
            case 1:
            case 2:
            case 3:
                g.a(f2768a, "中国移动");
                return "1";
            case 4:
            case 5:
            case 6:
                g.a(f2768a, "中国联通");
                return "2";
            case 7:
            case 8:
            case 9:
                g.a(f2768a, "中国电信");
                return Event.VALUE_TYPE_SOURCE_MODULE;
            default:
                return com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        }
    }

    public String b() {
        try {
            com.cmic.sso.sdk.a.b.C0103b c0103bB = com.cmic.sso.sdk.a.b.a().b();
            String strG = c0103bB.g((c0103bB.f() + 1) % 2);
            return strG == null ? "" : strG;
        } catch (Exception unused) {
            return "";
        }
    }

    public String c() {
        try {
            com.cmic.sso.sdk.a.b.C0103b c0103bB = com.cmic.sso.sdk.a.b.a().b();
            String strH = c0103bB.h(c0103bB.f());
            g.b("UMC_SDK", "imei is " + strH);
            return strH == null ? "none" : strH;
        } catch (Exception unused) {
            return "none";
        }
    }

    @SuppressLint({"MissingPermission"})
    public String d() {
        com.cmic.sso.sdk.a.b.C0103b c0103bB = com.cmic.sso.sdk.a.b.a().b();
        return c0103bB.a(c0103bB.f());
    }
}
