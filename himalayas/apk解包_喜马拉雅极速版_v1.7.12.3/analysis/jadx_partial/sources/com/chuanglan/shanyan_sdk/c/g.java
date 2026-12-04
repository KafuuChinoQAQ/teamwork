package com.chuanglan.shanyan_sdk.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static String a() {
        return Build.MANUFACTURER;
    }

    private static String a(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    @SuppressLint({"MissingPermission"})
    public static String a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return (telephonyManager != null ? telephonyManager.getSubscriberId() : null) != null ? telephonyManager.getSubscriberId() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    private static String a(WifiManager wifiManager) {
        String strA;
        try {
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            return (connectionInfo == null || (strA = a(connectionInfo.getIpAddress())) == null) ? "" : strA;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String b() {
        return Build.DEVICE;
    }

    public static String b(Context context) {
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            if (wifiManager != null) {
                return wifiManager.isWifiEnabled() ? a(wifiManager) : d();
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String c() {
        try {
            return f.b(Build.DISPLAY) ? Build.DISPLAY : "";
        } catch (Exception e) {
            e.printStackTrace();
            j.b("ExceptionTask", "getDisplayVersion()Exception == " + e.toString());
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    public static String c(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return (telephonyManager != null ? telephonyManager.getSimSerialNumber() : null) != null ? telephonyManager.getSimSerialNumber() : "1";
        } catch (Exception e) {
            e.printStackTrace();
            j.b("ExceptionTask", "getSIMSerial()Exception == " + e.toString());
            return "1";
        }
    }

    private static String d() {
        String hostAddress = "";
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        hostAddress = inetAddress.getHostAddress();
                    }
                }
            }
            return hostAddress;
        } catch (SocketException unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0122  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String d(Context context) {
        try {
            String strOptString = AuthnHelper.getInstance(context).getNetworkType(context).optString("operatorType");
            String str = (String) q.b(context, "cmccfn", "1");
            String strF = f(context);
            if ("2".contentEquals(str)) {
                switch (strOptString) {
                    case "1":
                        return "CMCC";
                    case "2":
                        return "CUCC";
                    case "3":
                        return "CTCC";
                    default:
                        return "Unknown_Operator";
                }
            }
            byte b2 = 9;
            if (!"1".contentEquals(str)) {
                if (strF == null) {
                    return "Unknown_Operator";
                }
                int iHashCode = strF.hashCode();
                if (iHashCode != 49679479) {
                    if (iHashCode != 49679502) {
                        switch (iHashCode) {
                            case 49679470:
                                if (!strF.equals("46000")) {
                                    b2 = -1;
                                } else {
                                    b2 = 0;
                                }
                                break;
                            case 49679471:
                                if (!strF.equals("46001")) {
                                    b2 = -1;
                                } else {
                                    b2 = 4;
                                }
                                break;
                            case 49679472:
                                if (!strF.equals("46002")) {
                                    b2 = -1;
                                } else {
                                    b2 = 1;
                                }
                                break;
                            case 49679473:
                                if (!strF.equals("46003")) {
                                    b2 = -1;
                                } else {
                                    b2 = 7;
                                }
                                break;
                            case 49679474:
                                if (!strF.equals("46004")) {
                                    b2 = -1;
                                } else {
                                    b2 = 2;
                                }
                                break;
                            case 49679475:
                                if (!strF.equals("46005")) {
                                    b2 = -1;
                                } else {
                                    b2 = 8;
                                }
                                break;
                            case 49679476:
                                if (!strF.equals("46006")) {
                                    b2 = -1;
                                } else {
                                    b2 = 5;
                                }
                                break;
                            case 49679477:
                                if (!strF.equals("46007")) {
                                    b2 = -1;
                                } else {
                                    b2 = 3;
                                }
                                break;
                            default:
                                b2 = -1;
                                break;
                        }
                    } else if (!strF.equals("46011")) {
                        b2 = -1;
                    }
                } else if (strF.equals("46009")) {
                    b2 = 6;
                } else {
                    b2 = -1;
                }
                switch (b2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                        return "CMCC";
                    case 4:
                    case 5:
                    case 6:
                        return "CUCC";
                    case 7:
                    case 8:
                    case 9:
                        return "CTCC";
                    default:
                        return "Unknown_Operator";
                }
            }
            if (f.b(strOptString)) {
                switch (strOptString.hashCode()) {
                    case 49:
                        if (!strOptString.equals("1")) {
                        }
                        break;
                    case 50:
                        if (!strOptString.equals("2")) {
                        }
                        break;
                    case 51:
                        if (!strOptString.equals(Event.VALUE_TYPE_SOURCE_MODULE)) {
                        }
                        break;
                    default:
                        break;
                }
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Switch insn not found in header
                    	at java.base/java.util.Objects.requireNonNull(Unknown Source)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                    */
                /*
                    Method dump skipped, instruction units count: 604
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.chuanglan.shanyan_sdk.c.g.d(android.content.Context):java.lang.String");
            }

            public static synchronized String e(Context context) {
                try {
                } catch (Exception e) {
                    e.printStackTrace();
                    j.b("ExceptionTask", "getAppName()Exception == " + e.toString());
                    return null;
                }
                return context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
            }

            private static String f(Context context) {
                String subscriberId;
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager == null || telephonyManager.getSimState() != 5) {
                    return "-2";
                }
                String simOperator = telephonyManager.getSimOperator();
                if (simOperator == null) {
                    simOperator = "-1";
                }
                if (simOperator == null || !simOperator.equals("-1") || (subscriberId = telephonyManager.getSubscriberId()) == null || subscriberId.equals("")) {
                    return simOperator;
                }
                if (subscriberId.startsWith("46000")) {
                    return "46000";
                }
                if (subscriberId.startsWith("46002")) {
                    return "46002";
                }
                if (subscriberId.startsWith("46004")) {
                    return "46004";
                }
                if (subscriberId.startsWith("46007")) {
                    return "46007";
                }
                if (subscriberId.startsWith("46001")) {
                    return "46001";
                }
                if (subscriberId.startsWith("46006")) {
                    return "46006";
                }
                if (subscriberId.startsWith("46009")) {
                    return "46009";
                }
                if (subscriberId.startsWith("46003")) {
                    return "46003";
                }
                if (subscriberId.startsWith("46005")) {
                    return "46005";
                }
                return subscriberId.startsWith("46011") ? "46011" : simOperator;
            }
        }
