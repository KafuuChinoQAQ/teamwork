package com.a.a.a.a;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static String a(Context context) {
        String strB;
        StringBuffer stringBuffer = new StringBuffer("1.0");
        String strA = com.a.a.b.a.a.a(context);
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            com.a.a.b.a.a.h();
            return null;
        }
        Configuration configuration = context.getResources().getConfiguration();
        String string = "";
        if (configuration != null && configuration.locale != null) {
            string = configuration.locale.toString();
        }
        String strB2 = "";
        try {
            strB2 = com.a.a.b.a.a.b(telephonyManager.getDeviceId());
        } catch (SecurityException e) {
            e.printStackTrace();
        }
        String strE = com.a.a.b.a.a.e(context);
        if (com.a.a.b.a.a.f(context)) {
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append("Android" + Build.VERSION.RELEASE);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(string);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(Build.MODEL);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(Build.DISPLAY);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(strE);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(strB2);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(strA);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            strB = com.a.a.b.a.a.b(context);
        } else {
            stringBuffer.append(",,,,,");
            stringBuffer.append(strE);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(strB2);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(strA);
            strB = Constants.ACCEPT_TIME_SEPARATOR_SP;
        }
        stringBuffer.append(strB);
        com.a.a.b.a.a.h();
        return stringBuffer.toString();
    }
}
