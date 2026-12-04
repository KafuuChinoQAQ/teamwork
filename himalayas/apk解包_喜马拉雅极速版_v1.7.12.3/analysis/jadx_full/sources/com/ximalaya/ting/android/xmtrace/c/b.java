package com.ximalaya.ting.android.xmtrace.c;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static byte[] encrypt(String str, String str2) {
        byte[] bytes = new byte[0];
        try {
            bytes = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        byte[] bytes2 = new byte[0];
        try {
            bytes2 = str2.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            bytes[i] = (byte) (bytes2[i % bytes2.length] ^ bytes[i]);
        }
        return bytes;
    }

    public static byte[] e(byte[] bArr, String str) throws UnsupportedEncodingException {
        byte[] bytes = str.getBytes("UTF-8");
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (bytes[i % bytes.length] ^ bArr[i]);
        }
        return bArr;
    }
}
