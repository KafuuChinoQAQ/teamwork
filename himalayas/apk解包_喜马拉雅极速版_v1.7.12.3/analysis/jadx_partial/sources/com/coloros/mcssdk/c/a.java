package com.coloros.mcssdk.c;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.commonsdk.proguard.ap;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2792a = "AES/CBC/PKCS5Padding";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f2793b = "AES";
    public static final String c = "SHA1PRNG";
    public static final String d = "Crypto";
    public static final String e = "AndroidOpenSSL";
    public static final String f = "0123456789ABCDEF";
    public static final String g = "com.coloros.crypto.seed.defalut";
    public static byte[] h;

    static {
        try {
            h = c(g.getBytes(Charset.defaultCharset()), e);
        } catch (Exception e2) {
            e2.printStackTrace();
            d.b("getRawKey--Exception;" + e2.getMessage());
        }
    }

    private static String a(String str) {
        return b(str.getBytes(Charset.defaultCharset()));
    }

    private static String a(String str, String str2) {
        byte[] bArrA = null;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            bArrA = a(a(str.getBytes(Charset.defaultCharset())), str2.getBytes(Charset.defaultCharset()));
        } catch (Exception e2) {
            e2.printStackTrace();
            try {
                bArrA = a(c(str.getBytes(Charset.defaultCharset()), e), str2.getBytes(Charset.defaultCharset()));
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return b(bArrA);
    }

    private static String a(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return b(a(bArr, str.getBytes(Charset.defaultCharset())));
    }

    private static void a(StringBuffer stringBuffer, byte b2) {
        stringBuffer.append(f.charAt((b2 >> 4) & 15));
        stringBuffer.append(f.charAt(b2 & ap.m));
    }

    private static byte[] a(byte[] bArr) throws NoSuchAlgorithmException, NoSuchProviderException {
        SecureRandom secureRandom;
        KeyGenerator keyGenerator = KeyGenerator.getInstance(f2793b);
        try {
            secureRandom = SecureRandom.getInstance(c, d);
        } catch (Exception e2) {
            SecureRandom secureRandom2 = SecureRandom.getInstance(c, e);
            d.a("getRawKey exception:" + e2.getMessage());
            secureRandom = secureRandom2;
        }
        secureRandom.setSeed(bArr);
        keyGenerator.init(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT, secureRandom);
        return keyGenerator.generateKey().getEncoded();
    }

    private static byte[] a(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, f2793b);
        Cipher cipher = Cipher.getInstance(f2792a);
        cipher.init(1, secretKeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
        return cipher.doFinal(bArr2);
    }

    private static String b(String str) {
        return new String(c(str), Charset.defaultCharset());
    }

    private static String b(String str, String str2) {
        byte[] bArrB = null;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            try {
                bArrB = b(a(str.getBytes(Charset.defaultCharset())), c(str2));
            } catch (Exception unused) {
                bArrB = b(c(str.getBytes(Charset.defaultCharset()), e), c(str2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new String(bArrB, Charset.defaultCharset());
    }

    private static String b(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b2 : bArr) {
            stringBuffer.append(f.charAt((b2 >> 4) & 15));
            stringBuffer.append(f.charAt(b2 & ap.m));
        }
        return stringBuffer.toString();
    }

    private static String b(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new String(b(bArr, c(str)), Charset.defaultCharset());
    }

    private static byte[] b(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, f2793b);
        Cipher cipher = Cipher.getInstance(f2792a);
        cipher.init(2, secretKeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
        return cipher.doFinal(bArr2);
    }

    private static byte[] c(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    private static byte[] c(byte[] bArr, String str) throws NoSuchAlgorithmException, NoSuchProviderException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(f2793b);
        SecureRandom secureRandom = SecureRandom.getInstance(c, str);
        secureRandom.setSeed(bArr);
        keyGenerator.init(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT, secureRandom);
        return keyGenerator.generateKey().getEncoded();
    }
}
