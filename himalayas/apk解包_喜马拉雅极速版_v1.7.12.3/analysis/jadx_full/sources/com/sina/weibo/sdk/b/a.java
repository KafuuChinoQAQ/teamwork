package com.sina.weibo.sdk.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.sina.weibo.sdk.network.IRequestParam;
import com.sina.weibo.sdk.network.impl.RequestParam;
import com.sina.weibo.sdk.network.impl.RequestService;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static a aXS;
    private static String aXX;
    private String IF;
    private C0122a aXT;
    private c aXV;
    private String aXW;
    private String mAppKey;
    private Context mContext;
    private volatile ReentrantLock aXU = new ReentrantLock(true);
    private ArrayList<m> zp = new ArrayList<>();

    public interface b {
        void b(C0122a c0122a);

        void g(Exception exc);
    }

    private static class c extends Handler {
        private WeakReference<b> aYb;

        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            b bVar = this.aYb.get();
            switch (message.what) {
                case CommonCode.StatusCode.API_CLIENT_EXPIRED /* 1001 */:
                    if (bVar != null) {
                        bVar.b(((C0122a) message.obj).AP());
                    }
                    break;
                case 1002:
                    if (bVar != null) {
                        bVar.g((com.sina.weibo.sdk.a.a) message.obj);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.sina.weibo.sdk.b.a$a, reason: collision with other inner class name */
    public static final class C0122a {
        private String aXZ;
        private String aYa;

        public String getAid() {
            return this.aXZ;
        }

        public static C0122a cH(String str) throws com.sina.weibo.sdk.a.a {
            C0122a c0122a = new C0122a();
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("error") || jSONObject.has("error_code")) {
                    e.d("AidTask", "loadAidFromNet has error !!!");
                    throw new com.sina.weibo.sdk.a.a("loadAidFromNet has error !!!");
                }
                c0122a.aXZ = jSONObject.optString("aid", "");
                c0122a.aYa = jSONObject.optString("sub", "");
                return c0122a;
            } catch (Exception e) {
                e.d("AidTask", "loadAidFromNet JSONException Msg : " + e.getMessage());
                throw new com.sina.weibo.sdk.a.a("loadAidFromNet has error !!!");
            }
        }

        C0122a AP() {
            C0122a c0122a = new C0122a();
            c0122a.aXZ = this.aXZ;
            c0122a.aYa = this.aYa;
            return c0122a;
        }
    }

    public synchronized void cC(String str) {
        this.mAppKey = str;
    }

    private a(Context context) {
        if (context == null) {
            return;
        }
        this.mContext = context.getApplicationContext();
        this.aXV = new c(this.mContext.getMainLooper());
        new Thread(new Runnable() { // from class: com.sina.weibo.sdk.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                for (int i = 0; i < 1; i++) {
                    try {
                        a.this.gd(i).delete();
                    } catch (Exception unused) {
                    }
                }
            }
        }).start();
    }

    public static synchronized a aU(Context context) {
        if (aXS == null) {
            aXS = new a(context);
        }
        return aXS;
    }

    public void cD(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        e.e("AidTask", "aidTaskInit ");
        cE(str);
    }

    public void h(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mAppKey = str;
        this.IF = str2;
        this.aXW = str3;
        new Thread(new Runnable() { // from class: com.sina.weibo.sdk.b.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (!a.this.aXU.tryLock()) {
                    e.e("AidTask", "tryLock : false, return");
                    return;
                }
                C0122a c0122aAI = a.this.AI();
                e.e("AidTask", "loadAidInfoFromCache" + c0122aAI);
                if (c0122aAI == null) {
                    int i = 1;
                    do {
                        i++;
                        try {
                            String strAK = a.this.AK();
                            if (!TextUtils.isEmpty(strAK)) {
                                C0122a c0122aCH = C0122a.cH(strAK);
                                a.this.cF(strAK);
                                a.this.aXT = c0122aCH;
                                a.this.a(a.this.aXT);
                                break;
                            }
                            return;
                        } catch (Exception e) {
                            e.e("AidTask", "AidTaskInit WeiboException Msg : " + e.getMessage());
                        }
                    } while (i < 3);
                } else {
                    a.this.aXT = c0122aAI;
                }
                a.this.aXU.unlock();
            }
        }).start();
    }

    private void cE(String str) {
        h(str, null, null);
    }

    protected synchronized C0122a AI() {
        FileInputStream fileInputStream;
        try {
            try {
                fileInputStream = new FileInputStream(gd(1));
                try {
                    byte[] bArr = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr);
                    C0122a c0122aCH = C0122a.cH(new String(bArr));
                    try {
                        fileInputStream.close();
                    } catch (IOException unused) {
                    }
                    return c0122aCH;
                } catch (Exception unused2) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Exception unused5) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    public String AJ() {
        C0122a c0122aAI = AI();
        return (c0122aAI == null || c0122aAI.getAid() == null) ? "" : c0122aAI.getAid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File gd(int i) {
        return new File(this.mContext.getFilesDir(), "weibo_sdk_aid" + i);
    }

    public String AK() throws com.sina.weibo.sdk.a.a {
        String packageName = this.IF;
        if (packageName == null) {
            packageName = this.mContext.getPackageName();
        }
        String strI = this.aXW;
        if (strI == null) {
            strI = k.I(this.mContext, packageName);
        }
        String strAV = aV(this.mContext);
        RequestParam.Builder builder = new RequestParam.Builder(this.mContext);
        builder.setRequestType(IRequestParam.RequestType.GET);
        builder.setShortUrl("https://api.weibo.com/oauth2/getaid.json");
        builder.addGetParam("appkey", this.mAppKey);
        builder.addGetParam("mfp", strAV);
        builder.addGetParam("packagename", packageName);
        builder.addGetParam("key_hash", strI);
        builder.setNeedIntercept(false);
        try {
            return RequestService.getInstance().request(builder.build()).getResponse().toString();
        } catch (Exception e) {
            e.v("AidTask", e.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void cF(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(gd(1));
                try {
                    fileOutputStream2.write(str.getBytes());
                    fileOutputStream2.close();
                } catch (Exception unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
            }
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String aV(Context context) {
        String str = "";
        try {
            str = new String(aW(context).getBytes(), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
        }
        try {
            return z(str, "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDHHM0Fi2Z6+QYKXqFUX2Cy6AaWq3cPi+GSn9oeAwQbPZR75JB7Netm0HtBVVbtPhzT7UO2p1JhFUKWqrqoYuAjkgMVPmA0sFrQohns5EE44Y86XQopD4ZO+dE5KjUZFE6vrPO3rWW3np2BqlgKpjnYZri6TJApmIpGcQg9/G/3zQIDAQAB");
        } catch (Exception e) {
            e.e("AidTask", e.getMessage());
            return "";
        }
    }

    private static String aW(Context context) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject = new JSONObject();
        try {
            String strAL = AL();
            if (!TextUtils.isEmpty(strAL)) {
                jSONObject.put("1", strAL);
            }
            String imei = getImei(context);
            if (!TextUtils.isEmpty(imei)) {
                jSONObject.put("2", imei);
            }
            String strAX = aX(context);
            if (!TextUtils.isEmpty(strAX)) {
                jSONObject.put(Event.VALUE_TYPE_SOURCE_MODULE, strAX);
            }
            String imsi = getImsi(context);
            if (!TextUtils.isEmpty(imsi)) {
                jSONObject.put("4", imsi);
            }
            String mac = getMac(context);
            if (!TextUtils.isEmpty(mac)) {
                jSONObject.put("5", mac);
            }
            String strAY = aY(context);
            if (!TextUtils.isEmpty(strAY)) {
                jSONObject.put("6", strAY);
            }
            String serialNo = getSerialNo();
            if (!TextUtils.isEmpty(serialNo)) {
                jSONObject.put("7", serialNo);
            }
            String androidId = getAndroidId(context);
            if (!TextUtils.isEmpty(androidId)) {
                jSONObject.put("10", androidId);
            }
            String strAN = AN();
            if (!TextUtils.isEmpty(strAN)) {
                jSONObject.put("13", strAN);
            }
            String model = getModel();
            if (!TextUtils.isEmpty(model)) {
                jSONObject.put("14", model);
            }
            String strAO = AO();
            if (!TextUtils.isEmpty(strAO)) {
                jSONObject.put("15", strAO);
            }
            String strAZ = aZ(context);
            if (!TextUtils.isEmpty(strAZ)) {
                jSONObject.put("16", strAZ);
            }
            String strBa = ba(context);
            if (!TextUtils.isEmpty(strBa)) {
                jSONObject.put("17", strBa);
            }
            String deviceName = getDeviceName();
            if (!TextUtils.isEmpty(deviceName)) {
                jSONObject.put("18", deviceName);
            }
            String strBb = bb(context);
            if (!TextUtils.isEmpty(strBb)) {
                jSONObject.put("19", strBb);
            }
            String strBd = "";
            try {
                strBd = k.bd(context);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!TextUtils.isEmpty(strBd)) {
                jSONObject.put("20", strBd);
            }
            if (!TextUtils.isEmpty(aXX) && (jSONArrayOptJSONArray = new JSONObject(aXX).optJSONArray("extras")) != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    String string = jSONObject2.getString("extra_key");
                    String string2 = jSONObject2.getString("extra_value");
                    if (!TextUtils.isEmpty(string2)) {
                        jSONObject.put(string, string2);
                    }
                }
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static String z(String str, String str2) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream;
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, cG(str2));
        byte[] bytes = str.getBytes("UTF-8");
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 0;
            while (true) {
                try {
                    int iE = e(bytes, i, 117);
                    if (iE == -1) {
                        break;
                    }
                    byte[] bArrDoFinal = cipher.doFinal(bytes, i, iE);
                    byteArrayOutputStream.write(bArrDoFinal);
                    e.d("AidTask", "encryptRsa offset = " + i + "     len = " + iE + "     enBytes len = " + bArrDoFinal.length);
                    i += iE;
                } catch (Throwable th) {
                    th = th;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            }
            byteArrayOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            e.d("AidTask", "encryptRsa total enBytes len = " + byteArray.length);
            byte[] bArrH = com.sina.weibo.sdk.b.b.h(byteArray);
            e.d("AidTask", "encryptRsa total base64byte len = " + bArrH.length);
            String str3 = "01" + new String(bArrH, "UTF-8");
            e.d("AidTask", "encryptRsa total base64string : " + str3);
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused2) {
            }
            return str3;
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
    }

    private static int e(byte[] bArr, int i, int i2) {
        if (i >= bArr.length) {
            return -1;
        }
        return Math.min(bArr.length - i, i2);
    }

    private static PublicKey cG(String str) throws Exception {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(com.sina.weibo.sdk.b.b.decode(str.getBytes())));
    }

    private static String AL() {
        try {
            return "Android " + Build.VERSION.RELEASE;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getImei(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Exception unused) {
            return "";
        }
    }

    private static String aX(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Exception unused) {
            return "";
        }
    }

    private static String getImsi(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Exception unused) {
            return "";
        }
    }

    private static String getMac(Context context) {
        WifiInfo connectionInfo;
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            return (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) ? "" : connectionInfo.getMacAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    private static String aY(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSimSerialNumber();
        } catch (Exception unused) {
            return "";
        }
    }

    private static String getSerialNo() {
        if (Build.VERSION.SDK_INT >= 26) {
            return AM();
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.serialno", "unknown");
        } catch (Exception e) {
            e.v("weibosdk ", "getSerialNo" + e.toString());
            return "";
        }
    }

    @TargetApi(26)
    private static String AM() {
        try {
            return Build.getSerial();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private static String getAndroidId(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
            return "";
        }
    }

    private static String AN() {
        try {
            return Build.CPU_ABI;
        } catch (Exception unused) {
            return "";
        }
    }

    private static String getModel() {
        try {
            return Build.MODEL;
        } catch (Exception unused) {
            return "";
        }
    }

    private static String AO() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return Long.toString(((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()));
        } catch (Exception unused) {
            return "";
        }
    }

    private static String aZ(Context context) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            return String.valueOf(displayMetrics.widthPixels) + "*" + String.valueOf(displayMetrics.heightPixels);
        } catch (Exception unused) {
            return "";
        }
    }

    private static String ba(Context context) {
        try {
            WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
            return connectionInfo != null ? connectionInfo.getSSID() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    private static String getDeviceName() {
        try {
            return Build.BRAND;
        } catch (Exception unused) {
            return "";
        }
    }

    private static String bb(Context context) {
        String str = "none";
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.getType() == 0) {
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            str = "2G";
                            break;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            str = "3G";
                            break;
                        case 13:
                            str = "4G";
                            break;
                        default:
                            str = "none";
                            break;
                    }
                } else if (activeNetworkInfo.getType() == 1) {
                    str = "wifi";
                }
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(C0122a c0122a) {
        Bundle bundle = new Bundle();
        if (c0122a != null) {
            bundle.putString("weibo_aid_value", c0122a.getAid());
        }
        try {
            if (this.zp == null || this.zp.size() <= 0) {
                return;
            }
            for (int i = 0; i < this.zp.size(); i++) {
                this.zp.get(i).u(bundle);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
