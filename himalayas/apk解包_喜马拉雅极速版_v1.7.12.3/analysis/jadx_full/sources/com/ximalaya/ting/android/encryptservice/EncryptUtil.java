package com.ximalaya.ting.android.encryptservice;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.xmutil.d;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class EncryptUtil {
    public static boolean bqs = true;
    private static boolean bqt = false;

    private native byte[] decryptByPublicKey2(Context context, byte[] bArr) throws Exception;

    private native String decryptRc4ByPublicKey(Context context, String str) throws Exception;

    private native String getGiftSignatureNative(Context context, String[] strArr, String[] strArr2, int i);

    private native String getJsSdkSignatureNative(Context context, Map<String, String> map);

    private native String getPaySignatureNative(Context context, String[] strArr, String[] strArr2, int i);

    private native String getPlaySignatureNative(Context context, String[] strArr, String[] strArr2, int i);

    private native String getRecordSignatureNative(Context context, String[] strArr, String[] strArr2, int i);

    public native byte[] decryptByPublicKey2Weike(Context context, byte[] bArr) throws Exception;

    public native String decryptByPublicKey3(Context context, String str) throws Exception;

    public native String decryptRc4ByPublicKeyWeike(Context context, String str) throws Exception;

    public native String encryptByPublicKeyNative(String str);

    public native String encryptByRc6Native(String str);

    public native String getDInfoNative(Context context);

    public native String getLoginParamsSign(Context context, boolean z, String str);

    public native String getPInfoNative(Context context);

    public native String getSNative(Context context, String str);

    public native int getTracerPid();

    public native String getXIDNative(Context context);

    /* JADX INFO: loaded from: classes2.dex */
    private static class a {
        private static final EncryptUtil bqu = new EncryptUtil();
    }

    private EncryptUtil() {
    }

    public void a(Context context, com.ximalaya.ting.android.encryptservice.a aVar) {
        if (context == null || bqt) {
            return;
        }
        bqt = true;
        if (aVar != null) {
            aVar.ab(context, "encrypt");
        } else {
            System.loadLibrary("encrypt");
        }
    }

    public static synchronized EncryptUtil bH(Context context) {
        return a.bqu;
    }

    public String d(Context context, Map<String, String> map) {
        return a(context, map, 0);
    }

    public String e(Context context, Map<String, String> map) {
        return a(context, map, 2);
    }

    public String f(Context context, Map<String, String> map) {
        return a(context, map, 5);
    }

    public String g(Context context, Map<String, String> map) {
        return a(context, map, 4);
    }

    public void h(Context context, Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put("sig", getJsSdkSignatureNative(context, map));
    }

    public void i(Context context, Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, j(context, map));
    }

    public byte[] b(Context context, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        try {
            return decryptByPublicKey2(context, bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return bArr2;
        }
    }

    public String ad(Context context, String str) {
        try {
            return decryptRc4ByPublicKey(context, str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] c(Context context, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        try {
            return decryptByPublicKey2Weike(context, bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return bArr2;
        }
    }

    public String ae(Context context, String str) {
        try {
            return decryptRc4ByPublicKeyWeike(context, str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String bI(Context context) {
        return getPInfoNative(context);
    }

    public String bJ(Context context) {
        return getXIDNative(context);
    }

    public String getDInfo(Context context) {
        return getDInfoNative(context);
    }

    private String a(Context context, Map<String, String> map, int i) {
        HashMap map2 = new HashMap(map);
        int size = map2.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i2 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                strArr[i2] = str;
                strArr2[i2] = str2;
                i2++;
            }
        }
        String playSignatureNative = null;
        switch (i) {
            case 0:
            case 2:
                playSignatureNative = getPlaySignatureNative(context, strArr, strArr2, i2);
                break;
            case 1:
                playSignatureNative = getPaySignatureNative(context, strArr, strArr2, i2);
                break;
            case 3:
            case 4:
                playSignatureNative = getRecordSignatureNative(context, strArr, strArr2, i2);
                break;
            case 5:
                playSignatureNative = getGiftSignatureNative(context, strArr, strArr2, i2);
                break;
        }
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, playSignatureNative);
        return playSignatureNative;
    }

    public String j(Context context, Map<String, String> map) {
        if (map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String[] strArr = new String[map.size()];
        map.keySet().toArray(strArr);
        List listAsList = Arrays.asList(strArr);
        Collections.sort(listAsList);
        for (int i = 0; i < listAsList.size(); i++) {
            String str = (String) listAsList.get(i);
            String str2 = map.get(str);
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                sb.append(str);
                sb.append("=");
                sb.append(str2);
                if (i != listAsList.size() - 1) {
                    sb.append("&");
                }
            }
        }
        String string = sb.toString();
        d.i("MainActivityLog", "paramsStr:" + string);
        return getSNative(context, string);
    }

    public String createLoginParamSign(Context context, boolean z, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        TreeMap treeMap = new TreeMap(map);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : treeMap.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append((String) entry.getValue());
            sb.append("&");
        }
        return getLoginParamsSign(context, z, sb.toString());
    }
}
