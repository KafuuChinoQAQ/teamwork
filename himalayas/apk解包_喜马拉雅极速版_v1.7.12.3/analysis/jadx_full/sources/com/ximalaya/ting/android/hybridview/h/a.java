package com.ximalaya.ting.android.hybridview.h;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static MessageDigest cIU;
    private static SecureRandom cIV;

    static {
        try {
            cIU = MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        cIV = new SecureRandom();
    }

    public static String kU(String str) {
        byte[] bArrDigest = cIU.digest(str.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArrDigest) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                hexString = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
}
