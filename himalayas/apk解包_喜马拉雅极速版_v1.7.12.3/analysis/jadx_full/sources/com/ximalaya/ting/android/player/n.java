package com.ximalaya.ting.android.player;

import android.text.TextUtils;
import java.math.BigInteger;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    public static String t(byte[] bArr) {
        String string = "";
        if (bArr != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr);
                string = new BigInteger(1, messageDigest.digest()).toString(16);
                while (string.length() < 32) {
                    string = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + string;
                }
            } catch (Exception e) {
                m.log("md5加密出错" + e.getMessage());
            }
        }
        return string;
    }

    public static String jr(String str) {
        if (str != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(str.getBytes());
                str = new BigInteger(1, messageDigest.digest()).toString(16);
                while (str.length() < 32) {
                    str = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + str;
                }
            } catch (Exception e) {
                m.log("md5加密出错" + e.getMessage());
            }
        }
        return str;
    }

    public static String ma(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iIndexOf = str.indexOf("?");
        int iIndexOf2 = str.indexOf("/", 7);
        if (iIndexOf == -1) {
            iIndexOf = str.length();
        }
        return jr(str.substring(iIndexOf2, iIndexOf));
    }
}
