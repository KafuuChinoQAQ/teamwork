package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.statistics.common.ULog;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f4029b = "BaseStationUtils";
    private static boolean c = false;
    private static Context d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    PhoneStateListener f4030a;
    private TelephonyManager e;

    private b(Context context) {
        this.f4030a = new PhoneStateListener() { // from class: com.umeng.commonsdk.internal.utils.b.1
            @Override // android.telephony.PhoneStateListener
            public void onSignalStrengthsChanged(SignalStrength signalStrength) throws Throwable {
                String str;
                super.onSignalStrengthsChanged(signalStrength);
                ULog.e(b.f4029b, "base station onSignalStrengthsChanged");
                try {
                    b.this.e = (TelephonyManager) b.d.getSystemService("phone");
                    String[] strArrSplit = signalStrength.toString().split(" ");
                    if (b.this.e == null || b.this.e.getNetworkType() != 13) {
                        if (b.this.e != null && (b.this.e.getNetworkType() == 8 || b.this.e.getNetworkType() == 10 || b.this.e.getNetworkType() == 9 || b.this.e.getNetworkType() == 3)) {
                            String strE = b.this.e();
                            if (!TextUtils.isEmpty(strE) && strE.equals("中国移动")) {
                                str = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                            } else if (!TextUtils.isEmpty(strE) && strE.equals("中国联通")) {
                                str = signalStrength.getCdmaDbm() + "";
                            } else if (TextUtils.isEmpty(strE) || !strE.equals("中国电信")) {
                                str = null;
                            } else {
                                str = signalStrength.getEvdoDbm() + "";
                            }
                        } else {
                            str = ((signalStrength.getGsmSignalStrength() * 2) - 113) + "";
                        }
                    } else {
                        str = "" + Integer.parseInt(strArrSplit[9]);
                    }
                    ULog.e(b.f4029b, "stationStrength is " + str);
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            UMWorkDispatch.sendEvent(b.d, com.umeng.commonsdk.internal.a.h, com.umeng.commonsdk.internal.b.a(b.d).a(), str);
                        } catch (Throwable unused) {
                        }
                    }
                    b.this.c();
                } catch (Exception unused2) {
                }
            }
        };
        if (context != null) {
            try {
                this.e = (TelephonyManager) context.getSystemService("phone");
            } catch (Throwable unused) {
            }
        }
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f4032a = new b(b.d);

        private a() {
        }
    }

    public static b a(Context context) {
        if (d == null && context != null) {
            d = context.getApplicationContext();
        }
        return a.f4032a;
    }

    public synchronized boolean a() {
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) d.getSystemService("phone");
            if (telephonyManager == null) {
                return null;
            }
            String simOperator = telephonyManager.getSimOperator();
            if (TextUtils.isEmpty(simOperator)) {
                return null;
            }
            if (!simOperator.equals("46000") && !simOperator.equals("46002")) {
                if (simOperator.equals("46001")) {
                    return "中国联通";
                }
                if (simOperator.equals("46003")) {
                    return "中国电信";
                }
                return null;
            }
            return "中国移动";
        } catch (Throwable unused) {
            return null;
        }
    }

    public synchronized void b() {
        ULog.e(f4029b, "base station registerListener");
        try {
            if (this.e != null) {
                this.e.listen(this.f4030a, 256);
            }
            c = true;
        } catch (Throwable unused) {
        }
    }

    public synchronized void c() {
        ULog.e(f4029b, "base station unRegisterListener");
        try {
            if (this.e != null) {
                this.e.listen(this.f4030a, 0);
            }
            c = false;
        } catch (Throwable unused) {
        }
    }
}
