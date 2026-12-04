package com.sina.weibo.sdk.b;

import com.umeng.commonsdk.proguard.ap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final char[] aYf = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String cJ(String str) {
        try {
            return i(str.getBytes());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String i(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr = new char[32];
            int i = 0;
            for (int i2 = 0; i2 < 16; i2++) {
                byte b2 = bArrDigest[i2];
                int i3 = i + 1;
                cArr[i] = aYf[(b2 >>> 4) & 15];
                i = i3 + 1;
                cArr[i3] = aYf[b2 & ap.m];
            }
            return new String(cArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
