package com.ximalaya.ting.android.host.hybrid.provider.d;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.ximalaya.ting.android.framework.g.u;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.httputil.m;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static String appVersion;
    private static String bNq;
    private static String deviceId;
    private static int screenHeight;
    private static int screenWidth;

    public static String PS() {
        return "";
    }

    public static String PF() {
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    public static String PG() {
        return "Android" + Build.VERSION.SDK_INT;
    }

    public static String PH() {
        return "" + Build.VERSION.SDK_INT;
    }

    public static String PI() {
        if (TextUtils.isEmpty(appVersion)) {
            appVersion = com.ximalaya.ting.android.host.util.a.c.getVersion(MainApplication.getMyApplicationContext());
        }
        return appVersion;
    }

    public static String PJ() {
        return Build.BRAND;
    }

    @SuppressLint({"NewApi"})
    private static void PK() {
        if (screenWidth == 0 || screenHeight == 0) {
            Display defaultDisplay = ((WindowManager) MainApplication.getMyApplicationContext().getSystemService("window")).getDefaultDisplay();
            if (Build.VERSION.SDK_INT >= 13) {
                Point point = new Point();
                defaultDisplay.getSize(point);
                screenWidth = point.x;
                screenHeight = point.y;
                return;
            }
            screenWidth = defaultDisplay.getWidth();
            screenHeight = defaultDisplay.getHeight();
        }
    }

    public static int PL() {
        if (screenWidth == 0) {
            PK();
        }
        return screenWidth;
    }

    public static int PM() {
        if (screenHeight == 0) {
            PK();
        }
        return screenHeight;
    }

    public static String PN() {
        if (TextUtils.isEmpty(deviceId)) {
            deviceId = com.ximalaya.ting.android.host.util.a.c.getDeviceToken(MainApplication.getMyApplicationContext());
        }
        return deviceId;
    }

    public static String PO() {
        if (TextUtils.isEmpty(bNq)) {
            bNq = MainApplication.getMyApplicationContext().getResources().getDisplayMetrics().density + "";
        }
        return bNq;
    }

    public static String getChannel() {
        try {
            return CommonRequestM.getInstanse().getUmengChannel();
        } catch (m e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getPackageName() {
        return MainApplication.getMyApplicationContext().getPackageName();
    }

    public static String getMacAddress() {
        return com.ximalaya.ting.android.host.util.a.c.ef(MainApplication.getMyApplicationContext());
    }

    public static String PP() {
        try {
            String imei = u.getIMEI(MainApplication.getMyApplicationContext());
            return !TextUtils.isEmpty(imei) ? String.valueOf(Long.toHexString(Long.valueOf(imei).longValue())) : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String PQ() {
        try {
            String strEncode = URLEncoder.encode(CommonRequestM.getInstanse().getMobileOperatorName(), "utf-8");
            return !TextUtils.isEmpty(strEncode) ? strEncode : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String PR() {
        StringBuilder sb = new StringBuilder();
        sb.append(com.ximalaya.ting.android.host.util.b.c.bzr ? "androidpad" : "android");
        sb.append("&");
        String deviceToken = com.ximalaya.ting.android.host.util.a.c.getDeviceToken(MainApplication.getMyApplicationContext());
        if (!TextUtils.isEmpty(deviceToken)) {
            sb.append(deviceToken);
        }
        sb.append("&");
        String strPI = PI();
        if (!TextUtils.isEmpty(strPI)) {
            sb.append(strPI);
        }
        return sb.toString();
    }

    public static String PT() {
        return com.ximalaya.ting.android.host.util.c.c.eE(MainApplication.getMyApplicationContext()).toUpperCase();
    }
}
