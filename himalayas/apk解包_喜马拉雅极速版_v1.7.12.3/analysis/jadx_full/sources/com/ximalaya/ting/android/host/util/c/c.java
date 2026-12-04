package com.ximalaya.ting.android.host.util.c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.sina.util.dnscache.g;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmutil.f;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static String cpq = null;
    public static boolean cpr = false;

    public interface a {
        void VE();

        void VF();
    }

    public static String ey(Context context) {
        return "NetworkAvaliable:" + eB(context) + "|" + eE(context) + "|" + eG(context);
    }

    public static String afW() {
        Class<?> cls;
        Method method;
        String str;
        try {
            cls = Class.forName("android.os.SystemProperties");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            cls = null;
        }
        if (cls == null) {
            return "";
        }
        try {
            method = cls.getMethod("get", String.class);
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            method = null;
        }
        if (method == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : new String[]{"net.dns1", "net.dns2", "net.dns3", "net.dns4"}) {
            try {
                str = (String) method.invoke(null, str2);
            } catch (IllegalAccessException e3) {
                e3.printStackTrace();
                str = null;
            } catch (InvocationTargetException e4) {
                e4.printStackTrace();
                str = null;
            }
            if (str != null && !"".equals(str)) {
                sb.append(str);
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    public static int ez(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null) {
            return -1;
        }
        NetworkInfo activeNetworkInfo = null;
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception e) {
            CrashReport.postCatchedException(e);
            connectivityManager = null;
        }
        if (connectivityManager == null) {
            return -1;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception unused) {
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return -1;
        }
        return activeNetworkInfo.getType() == 1 ? 1 : 0;
    }

    public static String eA(Context context) {
        return f.fM(context).getName();
    }

    public static boolean eB(Context context) {
        return -1 != ez(context);
    }

    public static String eC(Context context) {
        if (!TextUtils.isEmpty(cpq)) {
            return cpq;
        }
        int iEz = ez(context);
        if (iEz == 0) {
            cpq = afX();
        } else if (iEz == 1) {
            cpq = eD(context);
        }
        return TextUtils.isEmpty(cpq) ? "192.168.1.1" : cpq;
    }

    private static String afX() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && g.cn(inetAddressNextElement.getHostAddress())) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return null;
        } catch (SocketException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String eD(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (wifiManager == null) {
            return "";
        }
        WifiInfo connectionInfo = null;
        try {
            connectionInfo = wifiManager.getConnectionInfo();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return connectionInfo == null ? "" : kZ(connectionInfo.getIpAddress());
    }

    private static String kZ(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    public static String eE(Context context) {
        if (context == null) {
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                throw new NullPointerException();
            }
            return "";
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return "";
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1) {
                return "WIFI";
            }
            switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return "3G";
                case 13:
                    return "4G";
                default:
                    return "";
            }
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    public static int eF(Context context) {
        String simOperator;
        byte b2;
        try {
            simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
        } catch (Exception e) {
            e.printStackTrace();
            simOperator = null;
        }
        if (simOperator == null) {
            return 3;
        }
        switch (simOperator.hashCode()) {
            case 49679470:
                if (!simOperator.equals("46000")) {
                    b2 = -1;
                } else {
                    b2 = 0;
                }
                break;
            case 49679471:
                if (!simOperator.equals("46001")) {
                    b2 = -1;
                } else {
                    b2 = 3;
                }
                break;
            case 49679472:
                if (!simOperator.equals("46002")) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
                break;
            case 49679473:
                if (!simOperator.equals("46003")) {
                    b2 = -1;
                } else {
                    b2 = 4;
                }
                break;
            case 49679474:
            case 49679476:
            default:
                b2 = -1;
                break;
            case 49679475:
                if (!simOperator.equals("46005")) {
                    b2 = -1;
                } else {
                    b2 = 5;
                }
                break;
            case 49679477:
                if (!simOperator.equals("46007")) {
                    b2 = -1;
                } else {
                    b2 = 2;
                }
                break;
        }
        switch (b2) {
            case 0:
            case 1:
            case 2:
                return 0;
            case 3:
                return 1;
            case 4:
            case 5:
                return 2;
            default:
                return 3;
        }
    }

    public static String eG(Context context) {
        switch (eF(context)) {
            case 0:
                return "中国移动";
            case 1:
                return "中国联通";
            case 2:
                return "中国电信";
            default:
                return "未知";
        }
    }

    public static String eH(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return null;
        }
        return activeNetworkInfo.getType() == 1 ? "WIFI" : activeNetworkInfo.getExtraInfo();
    }

    public static boolean la(int i) {
        return d(false, i);
    }

    public static boolean d(boolean z, int i) {
        f.a aVarFM;
        if (MainApplication.getMyApplicationContext() == null || (aVarFM = f.fM(MainApplication.getMyApplicationContext())) == f.a.NETWORKTYPE_INVALID || aVarFM == f.a.NETWORKTYPE_WIFI) {
            return false;
        }
        return i == 1 ? true : true;
    }

    public static void a(final a aVar, boolean z, int i) {
        if (!la(i)) {
            if (aVar != null) {
                aVar.VE();
            }
        } else {
            com.ximalaya.ting.android.host.util.c.a.C0258a c0258a = new com.ximalaya.ting.android.host.util.c.a.C0258a();
            c0258a.isPlaying = true;
            c0258a.coZ = z;
            c0258a.cpb = false;
            c0258a.playType = i;
            com.ximalaya.ting.android.host.util.c.a.a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.util.c.c.1
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.VE();
                    }
                }
            }, new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.util.c.c.2
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.VF();
                    }
                }
            }, c0258a);
        }
    }

    public static void a(final a aVar, boolean z) {
        if (d(true, 0)) {
            com.ximalaya.ting.android.host.util.c.a.a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.util.c.c.3
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.VE();
                    }
                }
            }, new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.util.c.c.4
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.VF();
                    }
                }
            }, true, z, true);
        } else if (aVar != null) {
            aVar.VE();
        }
    }

    public static int g(PlayableModel playableModel) {
        return ((playableModel instanceof Track) && ((Track) playableModel).getType() == 5) ? 1 : 0;
    }
}
