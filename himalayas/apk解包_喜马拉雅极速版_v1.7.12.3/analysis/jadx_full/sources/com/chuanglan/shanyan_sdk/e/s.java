package com.chuanglan.shanyan_sdk.e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes.dex */
public class s {
    private static volatile s aJL;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2476b;
    private String c = "-1";
    private int d = 0;
    private String e = "";
    private String f = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    private TelephonyManager aJM = null;
    private PhoneStateListener aJN = new PhoneStateListener() { // from class: com.chuanglan.shanyan_sdk.e.s.1
        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            s sVar;
            String str;
            super.onSignalStrengthsChanged(signalStrength);
            try {
                switch (s.this.aJM.getNetworkType()) {
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        try {
                            s.this.d = ((Integer) signalStrength.getClass().getMethod("getGsmDbm", new Class[0]).invoke(signalStrength, new Object[0])).intValue();
                        } catch (Exception unused) {
                            s.this.d = -1000;
                        }
                        switch (s.this.aJM.getNetworkType()) {
                            case 3:
                                sVar = s.this;
                                str = "UMTS";
                                break;
                            case 4:
                            case 7:
                            case 11:
                            case 13:
                            default:
                                break;
                            case 5:
                                sVar = s.this;
                                str = "EVDO0";
                                break;
                            case 6:
                                sVar = s.this;
                                str = "EVDOA";
                                break;
                            case 8:
                                sVar = s.this;
                                str = "HSDPA";
                                break;
                            case 9:
                                sVar = s.this;
                                str = "HSUPA";
                                break;
                            case 10:
                                sVar = s.this;
                                str = "HSPA";
                                break;
                            case 12:
                                sVar = s.this;
                                str = "EVDOB";
                                break;
                            case 14:
                                sVar = s.this;
                                str = "EHRPD";
                                break;
                            case 15:
                                sVar = s.this;
                                str = "HSPAP";
                                break;
                        }
                        sVar.e = str;
                        break;
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                    default:
                        s.this.d = signalStrength.getGsmSignalStrength();
                        int networkType = s.this.aJM.getNetworkType();
                        if (networkType == 4) {
                            sVar = s.this;
                            str = "CDMA";
                        } else if (networkType == 7) {
                            sVar = s.this;
                            str = "1xRTT";
                        } else if (networkType == 11) {
                            sVar = s.this;
                            str = "IDEN";
                        } else if (networkType == 16) {
                            sVar = s.this;
                            str = "GMS";
                        } else if (networkType != 18) {
                            switch (networkType) {
                                case 1:
                                    sVar = s.this;
                                    str = "GPRS";
                                    break;
                                case 2:
                                    sVar = s.this;
                                    str = "EDGE";
                                    break;
                                default:
                                    sVar = s.this;
                                    str = "UNKNOWN";
                                    break;
                            }
                        } else {
                            sVar = s.this;
                            str = "IWLAN";
                        }
                        sVar.e = str;
                        break;
                    case 13:
                    case 18:
                    case 19:
                        try {
                            s.this.d = ((Integer) signalStrength.getClass().getMethod("getDbm", new Class[0]).invoke(signalStrength, new Object[0])).intValue();
                        } catch (Exception unused2) {
                            s.this.d = -1000;
                        }
                        int networkType2 = s.this.aJM.getNetworkType();
                        if (networkType2 != 13) {
                            switch (networkType2) {
                                case 18:
                                    sVar = s.this;
                                    str = "IWLAN";
                                    break;
                                case 19:
                                    sVar = s.this;
                                    str = "LTE_CA";
                                    break;
                                default:
                                    break;
                            }
                        } else {
                            sVar = s.this;
                            str = "LTE";
                        }
                        sVar.e = str;
                        break;
                    case 17:
                        try {
                            s.this.d = ((Integer) signalStrength.getClass().getMethod("getTdScdmaDbm", new Class[0]).invoke(signalStrength, new Object[0])).intValue();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        sVar = s.this;
                        str = "TD_SCDMA";
                        sVar.e = str;
                        break;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    };

    public static String a(Context context, int i) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return (String) telephonyManager.getClass().getMethod("getImei", Integer.TYPE).invoke(telephonyManager, Integer.valueOf(i));
        } catch (Exception unused) {
            return "";
        }
    }

    private String f() {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        try {
            if (this.f2476b != null && (wifiManager = (WifiManager) this.f2476b.getApplicationContext().getSystemService("wifi")) != null && (connectionInfo = wifiManager.getConnectionInfo()) != null && connectionInfo.getBSSID() != null) {
                this.f = String.valueOf(WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 100));
            }
            return this.f;
        } catch (Exception e) {
            e.printStackTrace();
            this.f = "-1000";
            return this.f;
        }
    }

    public static s wO() {
        if (aJL == null) {
            synchronized (s.class) {
                if (aJL == null) {
                    aJL = new s();
                }
            }
        }
        return aJL;
    }

    public void a(Context context) {
        this.f2476b = context;
        if (this.aJM == null) {
            this.aJM = (TelephonyManager) context.getSystemService("phone");
        }
        TelephonyManager telephonyManager = this.aJM;
        if (telephonyManager != null) {
            telephonyManager.listen(this.aJN, 256);
        }
    }

    public String b() {
        return this.e;
    }

    public String c() {
        try {
            this.f = com.chuanglan.shanyan_sdk.c.e.a(this.f2476b) ? f() : "-1";
            return this.f;
        } catch (Exception e) {
            e.printStackTrace();
            return "-1000";
        }
    }

    public int d() {
        try {
            if (!com.chuanglan.shanyan_sdk.c.e.a(this.f2476b, null)) {
                this.d = -1;
            } else if (this.d > 0) {
                this.d = 0;
            }
            return this.d;
        } catch (Exception e) {
            e.printStackTrace();
            com.chuanglan.shanyan_sdk.c.j.b("ExceptionTask", "getItedbm()Exception == " + e.toString());
            return -1000;
        }
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    public String e() {
        try {
            if (this.aJM != null) {
                this.c = Build.VERSION.SDK_INT >= 26 ? this.aJM.getImei() : a(this.f2476b, 0);
            }
            return this.c;
        } catch (Exception unused) {
            return "";
        }
    }
}
