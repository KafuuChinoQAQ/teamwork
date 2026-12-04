package com.ximalaya.ting.android.host.util.a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.webkit.WebView;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.encryptservice.DeviceTokenUtil;
import com.ximalaya.ting.android.framework.g.r;
import com.ximalaya.ting.android.framework.g.u;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.model.statistic.RecordModel;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmutil.BaseDeviceUtil;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URLEncoder;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c extends BaseDeviceUtil {
    private static final String TAG = "c";
    public static String cmI;
    private static String cmJ;
    private static String cmK;
    private static String cmL;
    public static String cmM;
    public static String cmN;
    public static String cmO;
    public static final String[] cmP = {"PCT-AL10", "PCT-TL10", "PCT-L29", "VCE-AL00", "VCE-TL00", "VCE-L22"};
    private static String deviceToken;
    public static String mAndroidId;

    public static String ee(Context context) {
        m.fr(context).jW("TINGMAIN_KEY_MAC_ADDRESS");
        return getLocalMacAddress(context);
    }

    public static String ef(Context context) {
        if (!TextUtils.isEmpty(cmI)) {
            return cmI;
        }
        String localMacAddress = getLocalMacAddress(context);
        if (TextUtils.isEmpty(localMacAddress)) {
            return localMacAddress;
        }
        cmI = com.ximalaya.ting.android.opensdk.httputil.util.a.o(j.jJ(localMacAddress.replace(Constants.COLON_SEPARATOR, "")));
        return cmI;
    }

    public static String eg(Context context) {
        if (TextUtils.isEmpty(cmJ)) {
            String strZU = l.ZU();
            if (TextUtils.isEmpty(strZU)) {
                strZU = getChannelInApk(context);
            }
            cmJ = strZU;
        }
        return cmJ;
    }

    public static String eh(Context context) {
        if (cmK == null) {
            cmK = l.ZU();
            if (cmK == null) {
                cmK = "";
            }
        }
        return cmK;
    }

    public static String ei(Context context) {
        if (TextUtils.isEmpty(cmL)) {
            cmL = getChannelInApk(context);
            if (!TextUtils.isEmpty(cmL) && cmL.startsWith("xxl")) {
                m.fr(context).av("key_xxl_channel", cmL);
            }
        }
        return cmL;
    }

    public static String ej(Context context) {
        String[] strArrSplit;
        String strCA = u.cA(context);
        if (TextUtils.isEmpty(strCA) || (strArrSplit = strCA.split("\\.")) == null || strArrSplit.length <= 3) {
            return strCA;
        }
        StringBuilder sb = null;
        for (int i = 0; i < 4; i++) {
            if (sb == null) {
                sb = new StringBuilder();
                sb.append(strArrSplit[i]);
            } else {
                sb.append(".");
                sb.append(strArrSplit[i]);
            }
        }
        return sb != null ? sb.toString() : strCA;
    }

    public static String getVersion(Context context) {
        String[] strArrSplit;
        String strCA = u.cA(context);
        if (TextUtils.isEmpty(strCA) || (strArrSplit = strCA.split("\\.")) == null || strArrSplit.length <= 3) {
            return strCA;
        }
        StringBuilder sb = null;
        for (int i = 0; i < 3; i++) {
            if (sb == null) {
                sb = new StringBuilder();
                sb.append(strArrSplit[i]);
            } else {
                sb.append(".");
                sb.append(strArrSplit[i]);
            }
        }
        return sb != null ? sb.toString() : strCA;
    }

    public static String getAndroidId(Context context) {
        if (context == null) {
            return null;
        }
        if (!TextUtils.isEmpty(mAndroidId)) {
            return mAndroidId;
        }
        try {
            mAndroidId = Settings.Secure.getString(context.getContentResolver(), "android_id");
            return mAndroidId;
        } catch (NullPointerException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getPackageName(Context context) {
        Context myApplicationContext = MainApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            myApplicationContext = context.getApplicationContext();
        }
        return myApplicationContext.getPackageName();
    }

    public static int a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice.getAddress().startsWith("C9:32:")) {
            return 1;
        }
        if (bluetoothDevice.getAddress().startsWith("00:58:50") || bluetoothDevice.getAddress().startsWith("01:58:50")) {
            return 3;
        }
        if (bluetoothDevice.getAddress().startsWith("00:58:51")) {
            return 2;
        }
        if (bluetoothDevice.getAddress().startsWith("00:88:66")) {
            return 10;
        }
        return bluetoothDevice.getAddress().startsWith("00:58:52") ? 9 : 8;
    }

    public static void a(final Context context, final BluetoothDevice bluetoothDevice, boolean z) {
        boolean zUr;
        boolean zUq;
        com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "DeviceUtil.initAfterGetDevice");
        int iA = a(bluetoothDevice);
        com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "deviceType: " + iA);
        i.cnk = iA;
        boolean zUq2 = false;
        if (iA != 8) {
            com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "该蓝牙设备是喜马拉雅的设备");
            a(context, bluetoothDevice);
            try {
                zUq = ((com.ximalaya.ting.android.host.manager.bundleframework.route.action.k.a) com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.US().Vb()).Uq();
            } catch (Exception e) {
                e.printStackTrace();
                zUq = false;
            }
            com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "needContinuePlay: " + zUq);
            if (zUq) {
                com.ximalaya.ting.android.host.util.c.d.p(context, true);
            }
        } else {
            com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "该蓝牙设备不是喜马拉雅的设备");
        }
        if (iA == 1 || iA == 9 || iA == 2 || iA == 10) {
            com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "该设备是随车听");
            try {
                zUr = ((com.ximalaya.ting.android.host.manager.bundleframework.route.action.k.a) com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.US().Vb()).Ur();
            } catch (Exception e2) {
                e2.printStackTrace();
                zUr = false;
            }
            if (zUr) {
                com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "连接自动播放");
                if (z) {
                    new Thread(new Runnable() { // from class: com.ximalaya.ting.android.host.util.a.c.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException e3) {
                                e3.printStackTrace();
                            }
                            for (int i = 0; i < 400; i++) {
                                try {
                                    Thread.sleep(150L);
                                } catch (InterruptedException e4) {
                                    e4.printStackTrace();
                                }
                                if (c.b(bluetoothDevice)) {
                                    com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "A2DP Connected");
                                    AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                                    audioManager.setStreamVolume(3, audioManager.getStreamMaxVolume(3), 0);
                                    c.o(context, true);
                                    return;
                                }
                            }
                        }
                    }, "conn-device").start();
                }
            } else {
                com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "连接不自动播放");
            }
            try {
                zUq2 = ((com.ximalaya.ting.android.host.manager.bundleframework.route.action.k.a) com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.US().Vb()).Uq();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            if (zUq2) {
                com.ximalaya.ting.android.host.util.c.d.p(context, true);
            }
        }
    }

    private static void a(Context context, BluetoothDevice bluetoothDevice) {
        com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "initRecordModel");
        int iA = a(bluetoothDevice);
        RecordModel recordModel = new RecordModel();
        boolean z = true;
        recordModel.setType(1);
        if (iA != 9) {
            switch (iA) {
                case 1:
                    recordModel.setDevice(1);
                    break;
                case 2:
                    recordModel.setDevice(6);
                    break;
                case 3:
                    recordModel.setDevice(3);
                    break;
                default:
                    z = false;
                    break;
            }
        } else {
            recordModel.setDevice(7);
        }
        if (z) {
            com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "是需要记录的设备：随车听／喜猫");
            recordModel.setDeviceName(bluetoothDevice.getAddress());
            com.ximalaya.ting.android.host.util.c.d.a(context, recordModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(Context context, boolean z) {
        boolean zUq;
        com.ximalaya.ting.android.xmutil.d.d("Bluetooth", "toMainAppPlay");
        try {
            zUq = ((com.ximalaya.ting.android.host.manager.bundleframework.route.action.k.a) com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.US().Vb()).Uq();
        } catch (Exception e) {
            e.printStackTrace();
            zUq = false;
        }
        if (zUq) {
            com.ximalaya.ting.android.host.util.c.d.p(context, true);
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        if (z) {
            intent.putExtra("PLAYINGNOW", "PLAYINGNOW");
        }
        intent.setData(Uri.parse("iting://open"));
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static String ek(final Context context) {
        if (!TextUtils.isEmpty(cmM)) {
            return cmM;
        }
        if (l.cs(context)) {
            String property = System.getProperty("http.agent");
            if (!TextUtils.isEmpty(property)) {
                cmM = property;
            }
            return cmM;
        }
        String string = m.fr(context).getString("TINGMAIN_KEY_WEBVIEW_USEAGENT");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                WebView webView = new WebView(context.getApplicationContext());
                String userAgentString = webView.getSettings().getUserAgentString();
                webView.destroy();
                m.fr(context).av("TINGMAIN_KEY_WEBVIEW_USEAGENT", userAgentString);
                return userAgentString;
            }
            com.ximalaya.ting.android.host.manager.p.a.Xs().post(new Runnable() { // from class: com.ximalaya.ting.android.host.util.a.c.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        WebView webView2 = new WebView(context.getApplicationContext());
                        m.fr(context).av("TINGMAIN_KEY_WEBVIEW_USEAGENT", webView2.getSettings().getUserAgentString());
                        webView2.destroy();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            return string;
        } catch (Exception e) {
            e.printStackTrace();
            try {
                return CommonRequestM.getInstanse().getUserAgent();
            } catch (com.ximalaya.ting.android.opensdk.httputil.m e2) {
                e2.printStackTrace();
                return "";
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return CommonRequestM.getInstanse().getUserAgent();
        }
    }

    public static void el(Context context) {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 9) {
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            Uri uriFromParts = Uri.fromParts("package", context.getPackageName(), null);
            intent.setFlags(268435456);
            intent.setData(uriFromParts);
        }
        context.startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(final Activity activity, final Uri uri, final int i) {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            com.ximalaya.ting.android.framework.g.g.fz("手机没有SD卡");
        } else if (activity instanceof IMainFunctionAction.d) {
            try {
                com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(activity, (IMainFunctionAction.d) activity, new HashMap<String, Integer>() { // from class: com.ximalaya.ting.android.host.util.a.c.3
                    {
                        put("android.permission.CAMERA", Integer.valueOf(com.ximalaya.ting.android.host.a.h.host_deny_perm_camera));
                    }
                }, new IMainFunctionAction.b() { // from class: com.ximalaya.ting.android.host.util.a.c.4
                    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
                    public void v(Map<String, Integer> map) {
                    }

                    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
                    public void MW() {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            intent.putExtra("output", com.ximalaya.ting.android.framework.g.j.m(uri));
                            activity.startActivityForResult(intent, i);
                        } catch (Exception e) {
                            com.ximalaya.ting.android.framework.g.g.fz("此设备没有照相功能");
                            e.printStackTrace();
                        }
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, final IMainFunctionAction.b bVar) {
        if (activity instanceof IMainFunctionAction.d) {
            try {
                com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(activity, (IMainFunctionAction.d) activity, new HashMap<String, Integer>() { // from class: com.ximalaya.ting.android.host.util.a.c.5
                    {
                        put("android.permission.WRITE_CALENDAR", Integer.valueOf(com.ximalaya.ting.android.host.a.h.host_deny_perm_write_calendar));
                    }
                }, new IMainFunctionAction.b() { // from class: com.ximalaya.ting.android.host.util.a.c.6
                    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
                    public void MW() {
                        IMainFunctionAction.b bVar2 = bVar;
                        if (bVar2 != null) {
                            bVar2.MW();
                        }
                    }

                    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
                    public void v(Map<String, Integer> map) {
                        IMainFunctionAction.b bVar2 = bVar;
                        if (bVar2 != null) {
                            bVar2.v(map);
                        }
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @TargetApi(14)
    public static boolean b(BluetoothDevice bluetoothDevice) {
        try {
            if (BluetoothAdapter.getDefaultAdapter() == null) {
                return false;
            }
            return Build.VERSION.SDK_INT < 11 || BluetoothAdapter.getDefaultAdapter().getProfileConnectionState(2) == 2;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String em(Context context) {
        if (!TextUtils.isEmpty(cmN)) {
            return cmN;
        }
        try {
            cmN = URLEncoder.encode(com.ximalaya.ting.android.framework.g.b.cm(context) + Constants.ACCEPT_TIME_SEPARATOR_SP + com.ximalaya.ting.android.framework.g.b.cn(context), "utf-8");
            return cmN;
        } catch (UnsupportedEncodingException unused) {
            return cmN;
        }
    }

    public static String getManufacturer() {
        if (!TextUtils.isEmpty(cmO)) {
            return cmO;
        }
        try {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str)) {
                cmO = URLEncoder.encode(str, "utf-8");
            }
        } catch (Exception unused) {
        }
        return cmO;
    }

    public static boolean ZI() {
        return Build.VERSION.SDK_INT >= 18;
    }

    public static String en(Context context) {
        return formatIpAddress(((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getIpAddress());
    }

    private static String formatIpAddress(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    public static String ZJ() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress()) {
                        return inetAddressNextElement.getHostAddress().toString();
                    }
                }
            }
            return null;
        } catch (SocketException unused) {
            return null;
        }
    }

    public static boolean N(Activity activity) {
        int iO = O(activity);
        return iO == 0 || iO == 8;
    }

    public static int O(Activity activity) {
        if (activity == null || activity.getWindowManager() == null) {
            return 1;
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        int rotation = defaultDisplay.getRotation();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int iT = displayMetrics.widthPixels;
        int iU = displayMetrics.heightPixels;
        if (r.cy(activity)) {
            iT = r.t(activity);
            iU = r.u(activity);
        }
        if (((rotation == 0 || rotation == 2) && iU > iT) || ((rotation == 1 || rotation == 3) && iT > iU)) {
            switch (rotation) {
                case 0:
                default:
                    return 1;
                case 1:
                    return 0;
                case 2:
                    return 9;
                case 3:
                    return 8;
            }
        }
        switch (rotation) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 8;
            case 3:
                return 9;
            default:
                return 0;
        }
    }

    public static String getDeviceToken(Context context) {
        if (!TextUtils.isEmpty(deviceToken)) {
            return deviceToken;
        }
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            String string = m.fr(context).getString("uuid_for_test");
            if (!TextUtils.isEmpty(string)) {
                deviceToken = string;
                return deviceToken;
            }
        }
        deviceToken = DeviceTokenUtil.getDeviceToken(context);
        return deviceToken;
    }

    public static String eo(Context context) {
        try {
            String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            if (TextUtils.isEmpty(simOperator)) {
                return "None";
            }
            if (!simOperator.equals("46000") && !simOperator.equals("46002")) {
                if (simOperator.equals("46001")) {
                    return "Unicom";
                }
                return simOperator.equals("46003") ? "Telecom" : "";
            }
            return "Mobile";
        } catch (Exception e) {
            e.printStackTrace();
            return "None";
        }
    }

    public static String getIMEI(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                return telephonyManager.getDeviceId();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String ep(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return "NETWORK_TYPE_UNKNOWN";
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return "NETWORK_TYPE_WIFI";
                }
                if (activeNetworkInfo.getType() != 0) {
                    return "NETWORK_TYPE_UNKNOWN";
                }
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return "NETWORK_TYPE_2G";
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 15:
                        return "NETWORK_TYPE_3G";
                    case 12:
                    case 14:
                    default:
                        return "NETWORK_TYPE_UNKNOWN";
                    case 13:
                        return "NETWORK_TYPE_4G";
                }
            }
            return "NETWORK_TYPE_UNCONNECTED";
        } catch (Exception e) {
            e.printStackTrace();
            return "NETWORK_TYPE_UNCONNECTED";
        }
    }
}
