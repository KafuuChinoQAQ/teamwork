package com.alipay.b.a.a.a.a;

import com.tencent.smtt.sdk.TbsListener;
import com.umeng.commonsdk.proguard.ap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f1113a = new String("idnjfhncnsfuobcnt847y929o449u474w7j3h22aoddc98euk#%&&)*&^%#");

    public static String a() {
        String str = new String();
        for (int i = 0; i < f1113a.length() - 1; i += 4) {
            str = str + f1113a.charAt(i);
        }
        return str;
    }

    public static String a(String str, String str2) {
        try {
            try {
                PBEKeySpec pBEKeySpecAN = aN(str);
                byte[] bytes = str2.getBytes();
                SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(pBEKeySpecAN).getEncoded(), com.coloros.mcssdk.c.a.f2793b);
                Cipher cipher = Cipher.getInstance(com.coloros.mcssdk.c.a.f2792a);
                cipher.init(1, secretKeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
                byte[] salt = pBEKeySpecAN.getSalt();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(salt.length + cipher.getOutputSize(bytes.length));
                byteBufferAllocate.put(salt);
                cipher.doFinal(ByteBuffer.wrap(bytes), byteBufferAllocate);
                return b(byteBufferAllocate.array());
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return b(a(a(str.getBytes()), str2.getBytes()));
        }
    }

    private static byte[] a(byte[] bArr) throws IllegalAccessException, NoSuchMethodException, NoSuchAlgorithmException, ClassNotFoundException, InvocationTargetException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(com.coloros.mcssdk.c.a.f2793b);
        Class<?> cls = Class.forName(new String(a.a("amF2YS5zZWN1cml0eS5TZWN1cmVSYW5kb20=")));
        Object objInvoke = cls.getMethod("getInstance", String.class, String.class).invoke(null, com.coloros.mcssdk.c.a.c, com.coloros.mcssdk.c.a.d);
        Method method = cls.getMethod("setSeed", bArr.getClass());
        method.setAccessible(true);
        method.invoke(objInvoke, bArr);
        KeyGenerator.class.getMethod("init", Integer.TYPE, cls).invoke(keyGenerator, Integer.valueOf(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT), objInvoke);
        return keyGenerator.generateKey().getEncoded();
    }

    private static byte[] a(byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, com.coloros.mcssdk.c.a.f2793b);
            Cipher cipher = Cipher.getInstance(com.coloros.mcssdk.c.a.f2792a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
            return cipher.doFinal(bArr2);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static PBEKeySpec aN(String str) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        Class<?> cls = Class.forName(new String(a.a("amF2YS5zZWN1cml0eS5TZWN1cmVSYW5kb20=")));
        Object objNewInstance = cls.newInstance();
        byte[] bArr = new byte[16];
        Method method = cls.getMethod("nextBytes", bArr.getClass());
        method.setAccessible(true);
        method.invoke(objNewInstance, bArr);
        return new PBEKeySpec(str.toCharArray(), bArr, 10, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
    }

    public static String b(String str, String str2) {
        byte[] bArrDoFinal;
        try {
            PBEKeySpec pBEKeySpecAN = aN(str);
            byte[] bArrB = b(str2);
            if (bArrB.length <= 16) {
                bArrDoFinal = null;
            } else {
                SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(pBEKeySpecAN.getPassword(), Arrays.copyOf(bArrB, 16), 10, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT)).getEncoded(), com.coloros.mcssdk.c.a.f2793b);
                Cipher cipher = Cipher.getInstance(com.coloros.mcssdk.c.a.f2792a);
                cipher.init(2, secretKeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
                bArrDoFinal = cipher.doFinal(bArrB, 16, bArrB.length - 16);
            }
            if (bArrDoFinal == null) {
                throw new Exception();
            }
            String str3 = new String(bArrDoFinal);
            if (com.alipay.b.a.a.a.a.c(str3)) {
                return str3;
            }
            try {
                byte[] bArrA = a(str.getBytes());
                byte[] bArrB2 = b(str2);
                SecretKeySpec secretKeySpec2 = new SecretKeySpec(bArrA, com.coloros.mcssdk.c.a.f2793b);
                Cipher cipher2 = Cipher.getInstance(com.coloros.mcssdk.c.a.f2792a);
                cipher2.init(2, secretKeySpec2, new IvParameterSpec(new byte[cipher2.getBlockSize()]));
                String str4 = new String(cipher2.doFinal(bArrB2));
                if (com.alipay.b.a.a.a.a.c(str4)) {
                    return str4;
                }
                return null;
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
    }

    private static String b(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b2 : bArr) {
            stringBuffer.append(com.coloros.mcssdk.c.a.f.charAt((b2 >> 4) & 15));
            stringBuffer.append(com.coloros.mcssdk.c.a.f.charAt(b2 & ap.m));
        }
        return stringBuffer.toString();
    }

    private static byte[] b(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }
}
