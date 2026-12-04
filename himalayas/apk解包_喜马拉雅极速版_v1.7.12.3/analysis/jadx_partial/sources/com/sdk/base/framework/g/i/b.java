package com.sdk.base.framework.g.i;

import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.f;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.sdk.base.framework.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3063a = "RSA/ECB/PKCS1Padding";

    static {
        b.class.getSimpleName();
        Boolean.valueOf(f.f3030b);
    }

    public static String a(String str, String str2) throws Exception {
        RSAPublicKey rSAPublicKey = (RSAPublicKey) a.a(str2);
        if (c.a(str).booleanValue()) {
            throw new Exception("rsaAes key is null");
        }
        return new String(a(rSAPublicKey, com.sdk.base.framework.g.j.c.a(str)), Charset.defaultCharset()).trim();
    }

    private static byte[] a(RSAPublicKey rSAPublicKey, byte[] bArr) throws Exception {
        if (rSAPublicKey == null) {
            throw new Exception("解密公钥为空, 请设置");
        }
        try {
            Cipher cipher = Cipher.getInstance(f3063a);
            cipher.init(2, rSAPublicKey);
            return cipher.doFinal(bArr);
        } catch (InvalidKeyException unused) {
            throw new InvalidKeyException("解密公钥非法,请检查");
        } catch (NoSuchAlgorithmException unused2) {
            throw new NoSuchAlgorithmException("无此解密算法");
        } catch (BadPaddingException unused3) {
            throw new BadPaddingException("密文数据已损坏");
        } catch (IllegalBlockSizeException unused4) {
            throw new IllegalBlockSizeException("密文长度非法");
        } catch (NoSuchPaddingException unused5) {
            throw new NoSuchPaddingException("解密出错！不支持该填充机制");
        }
    }

    public static String b(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyA = a.a(str);
        Cipher cipher = Cipher.getInstance(f3063a);
        cipher.init(1, publicKeyA);
        return com.sdk.base.framework.g.j.c.a(cipher.doFinal(str2.getBytes(Charset.defaultCharset()))).toString();
    }
}
