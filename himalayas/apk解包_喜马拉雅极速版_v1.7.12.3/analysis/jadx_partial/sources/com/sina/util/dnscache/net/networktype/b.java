package com.sina.util.dnscache.net.networktype;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class b extends com.sina.util.dnscache.net.networktype.a {
    private static b aXo;
    private static final Pattern aXw = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
    public int aXp = -1111;
    public String aXq = "-1111";
    public int aXr = -1111;
    public String aXs = "-1111";
    public String aXt = "-1111";
    public String aXu = "-1111";
    public String aXv = "-1111";

    private b() {
    }

    public static b Ax() {
        if (aXo == null) {
            synchronized (b.class) {
                if (aXo == null) {
                    aXo = new b();
                    aXo.init();
                }
            }
        }
        return aXo;
    }

    public void init() {
        new Thread(new Runnable() { // from class: com.sina.util.dnscache.net.networktype.b.1
            @Override // java.lang.Runnable
            public void run() {
                Thread.currentThread().setName("Net Work Manager Init");
                b.this.aXp = a.getNetworkType();
                switch (b.this.aXp) {
                    case 1:
                        b.this.aXt = a.Az();
                        b.this.aXu = a.AA();
                        b.this.aXr = a.AC();
                        break;
                    case 2:
                    case 3:
                    case 4:
                        b.this.aXr = a.AB();
                        break;
                }
                b bVar = b.this;
                bVar.aXq = com.sina.util.dnscache.net.networktype.a.gb(bVar.aXp);
                if (b.this.aXp != 1) {
                    b bVar2 = b.this;
                    bVar2.aXs = com.sina.util.dnscache.net.networktype.a.gc(bVar2.aXr);
                } else if (com.sina.util.dnscache.a.sContext != null) {
                    b.this.aXs = a.getWifiSSID(com.sina.util.dnscache.a.sContext);
                }
            }
        }).start();
    }

    public String toString() {
        return (((((("当前网络类型ID:" + this.aXp + "\n") + "当前网络类型名字:" + this.aXq + "\n\n") + "当前服务商类型ID:" + this.aXr + "\n") + "当前服务商类型名字:" + this.aXs + "\n\n") + "内网IP:" + this.aXt + "\n") + "公网IP:" + this.aXv + "\n") + "当前MAC:" + this.aXu + "\n\n";
    }

    public String Ay() {
        if (this.aXp == 1) {
            if (!TextUtils.isEmpty(this.aXs) && this.aXs.startsWith("\"") && this.aXs.endsWith("\"")) {
                String str = this.aXs;
                this.aXs = str.substring(1, str.length() - 1);
            }
            return this.aXs;
        }
        String strValueOf = String.valueOf(this.aXr);
        if (strValueOf.startsWith("\"") && strValueOf.endsWith("\"")) {
            strValueOf.substring(1, strValueOf.length() - 1);
        }
        return String.valueOf(this.aXr);
    }

    public static class a {
        public static int AC() {
            return 0;
        }

        public static String Az() {
            try {
                Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
                while (it.hasNext()) {
                    for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                        if (!inetAddress.isLoopbackAddress()) {
                            String hostAddress = inetAddress.getHostAddress();
                            if (b.isIPv4Address(hostAddress)) {
                                return hostAddress;
                            }
                        }
                    }
                }
                return com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
            } catch (Exception e) {
                e.printStackTrace();
                return com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
            }
        }

        public static String AA() {
            if (com.sina.util.dnscache.a.sContext == null) {
                return com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
            }
            try {
                WifiInfo connectionInfo = ((WifiManager) com.sina.util.dnscache.a.sContext.getSystemService("wifi")).getConnectionInfo();
                return connectionInfo == null ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : connectionInfo.getBSSID();
            } catch (Exception e) {
                e.printStackTrace();
                return com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
            }
        }

        public static int AB() {
            if (com.sina.util.dnscache.a.sContext == null) {
                return 0;
            }
            try {
                String simOperator = ((TelephonyManager) com.sina.util.dnscache.a.sContext.getSystemService("phone")).getSimOperator();
                if (simOperator == null) {
                    return 0;
                }
                if (!simOperator.equals("46000") && !simOperator.equals("46002") && !simOperator.equals("46007") && !simOperator.equals("46020")) {
                    if (!simOperator.equals("46001") && !simOperator.equals("46006")) {
                        return (simOperator.equals("46003") || simOperator.equals("46005")) ? 3 : 0;
                    }
                    return 5;
                }
                return 4;
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }

        public static int getNetworkType() {
            try {
                if (com.sina.util.dnscache.a.sContext != null) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) com.sina.util.dnscache.a.sContext.getSystemService("connectivity");
                    if (connectivityManager == null) {
                        return 0;
                    }
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
                        if (activeNetworkInfo.getType() == 1) {
                            return 1;
                        }
                        if (activeNetworkInfo.getType() != 0) {
                            return 0;
                        }
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                            case 11:
                                return 2;
                            case 3:
                            case 5:
                            case 6:
                            case 8:
                            case 9:
                            case 10:
                            case 15:
                                return 3;
                            case 12:
                            case 14:
                            default:
                                return 0;
                            case 13:
                                return 4;
                        }
                    }
                    return -1;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return -1;
        }

        public static String getWifiSSID(Context context) {
            try {
                WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
                return connectionInfo != null ? connectionInfo.getSSID() : null;
            } catch (Exception unused) {
                return "";
            }
        }
    }

    public static boolean isIPv4Address(String str) {
        return aXw.matcher(str).matches();
    }
}
