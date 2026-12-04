package com.ximalaya.ting.android.opensdk.util;

import com.umeng.commonsdk.proguard.ap;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static final char[] bSY = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    static MessageDigest lF(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    protected static String p(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = bSY;
            cArr[i] = cArr2[(bArr[i2] & 240) >>> 4];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & ap.m];
        }
        return new String(cArr);
    }

    public static byte[] q(byte[] bArr) {
        return lF("MD5").digest(bArr);
    }

    public static String lG(String str) {
        return p(q(lH(str)));
    }

    private static byte[] lH(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static String lI(String str) {
        return new String(p(lJ(str)));
    }

    public static byte[] lJ(String str) {
        return r(lH(str));
    }

    public static byte[] r(byte[] bArr) {
        return lF("SHA-1").digest(bArr);
    }
}
