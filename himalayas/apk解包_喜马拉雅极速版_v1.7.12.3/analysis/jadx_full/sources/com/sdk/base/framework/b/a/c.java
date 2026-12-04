package com.sdk.base.framework.b.a;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.coloros.mcssdk.mode.Message;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.Reader;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<K, V> f2978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2979b;
    private int c;
    private b<K, Long> d;

    public c(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.c = i;
        this.f2978a = new LinkedHashMap<>(0, 0.75f, true);
        this.d = new b<>(0, 0.75f);
    }

    public static int a(String str, String str2, Boolean bool) {
        if (str2 == null) {
            str2 = "";
        }
        if (bool.booleanValue()) {
            return Log.i(str, str2);
        }
        return -1;
    }

    public static long a(String str, String str2) {
        long length = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        int length2 = str.length();
        if (length2 < 100) {
            return str.getBytes(str2).length;
        }
        int i = 0;
        while (i < length2) {
            int i2 = i + 100;
            length += (long) new String(str.substring(i, i2 < length2 ? i2 : length2)).getBytes(str2).length;
            i = i2;
        }
        return length;
    }

    public static Boolean a(String str) {
        return Boolean.valueOf(str == null || str.length() == 0 || str.trim().length() == 0 || str.equals("null") || str.equals(""));
    }

    private static String a() {
        try {
            byte[] hardwareAddress = NetworkInterface.getByInetAddress(b()).getHardwareAddress();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < hardwareAddress.length; i++) {
                if (i != 0) {
                    stringBuffer.append(':');
                }
                String hexString = Integer.toHexString(hardwareAddress[i] & 255);
                if (hexString.length() == 1) {
                    hexString = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + hexString;
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString().toUpperCase();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getMacAddress();
        }
        if (Build.VERSION.SDK_INT < 24 && Build.VERSION.SDK_INT >= 23) {
            return b(context);
        }
        if (Build.VERSION.SDK_INT < 24) {
            return "02:00:00:00:00:00";
        }
        if (b(a()).booleanValue()) {
            return a();
        }
        if (b(c()).booleanValue()) {
            return c();
        }
        String strB = b("busybox ifconfig", "HWaddr");
        if (strB == null) {
            return "";
        }
        return (strB.length() <= 0 || !strB.contains("HWaddr")) ? strB : strB.substring(strB.indexOf("HWaddr") + 6, strB.length() - 1);
    }

    private static String a(Reader reader) {
        StringBuilder sb = new StringBuilder();
        char[] cArr = new char[Message.MESSAGE_BASE];
        while (true) {
            try {
                int i = reader.read(cArr);
                if (i < 0) {
                    break;
                }
                sb.append(cArr, 0, i);
            } catch (IOException unused) {
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void a(int i) {
        while (true) {
            synchronized (this) {
                if (this.f2979b <= i || this.f2978a.isEmpty()) {
                    break;
                    break;
                }
                Map.Entry<K, V> next = this.f2978a.entrySet().iterator().next();
                K key = next.getKey();
                V value = next.getValue();
                this.f2978a.remove(key);
                this.d.remove(key);
                this.f2979b -= b(key, value);
            }
        }
    }

    public static boolean a(String... strArr) {
        if (strArr == null) {
            return true;
        }
        for (String str : strArr) {
            if ((str == null || str.length() <= 0) && a(str).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private int b(K k, V v) {
        int iA = a(k, v);
        if (iA <= 0) {
            this.f2979b = 0;
            for (Map.Entry<K, V> entry : this.f2978a.entrySet()) {
                this.f2979b += a(entry.getKey(), entry.getValue());
            }
        }
        return iA;
    }

    public static int b(String str, String str2, Boolean bool) {
        if (str2 == null) {
            str2 = "";
        }
        if (bool.booleanValue()) {
            return Log.e(str, str2);
        }
        return -1;
    }

    public static Boolean b(String str) {
        return Boolean.valueOf((str == null || str.length() == 0 || str.trim().length() == 0 || str.equals("null") || str.equals("")) ? false : true);
    }

    private V b(K k) {
        V vRemove;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            vRemove = this.f2978a.remove(k);
            this.d.remove(k);
            if (vRemove != null) {
                this.f2979b -= b(k, vRemove);
            }
        }
        return vRemove;
    }

    private static String b(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            String strC = c(context);
            if (b(strC).booleanValue()) {
                return strC;
            }
        }
        String line = "";
        String strTrim = "";
        try {
            LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(Runtime.getRuntime().exec("cat /sys/class/net/wlan0/address").getInputStream()));
            while (line != null) {
                line = lineNumberReader.readLine();
                if (line != null) {
                    strTrim = line.trim();
                    break;
                }
            }
        } catch (Exception unused) {
        }
        if (strTrim == null || "".equals(strTrim)) {
            String strC2 = c("/sys/class/net/eth0/address");
            if (b(strC2).booleanValue()) {
                return strC2.toUpperCase().substring(0, 17);
            }
        }
        return strTrim;
    }

    private static String b(String str, String str2) {
        String str3 = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(str).getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null || line.contains(str2)) {
                    return line;
                }
                str3 = str3 + line;
            }
        } catch (Exception unused) {
            return "";
        }
    }

    private static InetAddress b() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            InetAddress inetAddress = null;
            do {
                try {
                    if (!networkInterfaces.hasMoreElements()) {
                        return inetAddress;
                    }
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        try {
                            if (!inetAddressNextElement.isLoopbackAddress() && inetAddressNextElement.getHostAddress().indexOf(Constants.COLON_SEPARATOR) == -1) {
                                inetAddress = inetAddressNextElement;
                                break;
                            }
                            inetAddress = null;
                        } catch (SocketException unused) {
                            return inetAddressNextElement;
                        }
                    }
                } catch (SocketException unused2) {
                    return inetAddress;
                }
            } while (inetAddress == null);
            return inetAddress;
        } catch (SocketException unused3) {
            return null;
        }
    }

    public static int c(String str, String str2, Boolean bool) {
        if (str2 == null) {
            str2 = "";
        }
        if (bool.booleanValue()) {
            return Log.w(str, str2);
        }
        return -1;
    }

    private static String c() {
        Enumeration<NetworkInterface> networkInterfaces;
        try {
            networkInterfaces = NetworkInterface.getNetworkInterfaces();
        } catch (SocketException unused) {
            networkInterfaces = null;
        }
        if (networkInterfaces == null) {
            return null;
        }
        String string = null;
        while (networkInterfaces.hasMoreElements()) {
            try {
                byte[] hardwareAddress = networkInterfaces.nextElement().getHardwareAddress();
                if (hardwareAddress == null || hardwareAddress.length == 0) {
                    string = null;
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b2)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    string = sb.toString();
                }
                if (string != null) {
                    break;
                }
            } catch (SocketException unused2) {
            }
        }
        return string;
    }

    private static String c(Context context) {
        if (!(context.checkCallingOrSelfPermission("android.permission.ACCESS_WIFI_STATE") == 0)) {
            return "";
        }
        try {
            return ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getMacAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    private static String c(String str) {
        String strA = null;
        try {
            FileReader fileReader = new FileReader(str);
            strA = a((Reader) fileReader);
            fileReader.close();
            return strA;
        } catch (FileNotFoundException | IOException | Exception unused) {
            return strA;
        }
    }

    protected int a(K k, V v) {
        return 1;
    }

    public final V a(K k) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            if (!this.d.containsKey(k)) {
                b(k);
                return null;
            }
            V v = this.f2978a.get(k);
            if (v != null) {
                return v;
            }
            return null;
        }
    }

    public final V a(K k, V v, long j) {
        V vPut;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f2979b += b(k, v);
            vPut = this.f2978a.put(k, v);
            this.d.put(k, Long.valueOf(j));
            if (vPut != null) {
                this.f2979b -= b(k, vPut);
            }
        }
        a(this.c);
        return vPut;
    }
}
