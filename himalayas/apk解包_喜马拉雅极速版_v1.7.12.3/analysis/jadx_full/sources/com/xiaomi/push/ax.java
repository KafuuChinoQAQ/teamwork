package com.xiaomi.push;

import com.tencent.smtt.sdk.TbsListener;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public class ax {
    private static String a(byte b2) {
        int i = (b2 & 127) + (b2 < 0 ? TbsListener.ErrorCode.DOWNLOAD_INTERRUPT : 0);
        StringBuilder sb = new StringBuilder();
        sb.append(i < 16 ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : "");
        sb.append(Integer.toHexString(i).toLowerCase());
        return sb.toString();
    }

    public static String a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            StringBuffer stringBuffer = new StringBuffer();
            messageDigest.update(str.getBytes(), 0, str.length());
            for (byte b2 : messageDigest.digest()) {
                stringBuffer.append(a(b2));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static String b(String str) {
        return a(str).subSequence(8, 24).toString();
    }
}
