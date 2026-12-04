package com.ximalaya.ting.android.xmlogmanager.uploadlog;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static String bg(String str, String str2) {
        byte[] bArr = new byte[0];
        byte[] bArr2 = new byte[0];
        try {
            byte[] bytes = str.getBytes("UTF-8");
            byte[] bytes2 = str2.getBytes("UTF-8");
            int length = bytes.length;
            for (int i = 0; i < length; i++) {
                bytes[i] = (byte) (bytes2[i % bytes2.length] ^ bytes[i]);
            }
            return new String(bytes, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static byte[] d(byte[] bArr, String str) {
        byte[] bArr2 = new byte[0];
        try {
            byte[] bytes = str.getBytes("UTF-8");
            int length = bArr.length;
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) (bytes[i % bytes.length] ^ bArr[i]);
            }
            return bArr;
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return bArr;
        }
    }
}
