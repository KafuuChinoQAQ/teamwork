package com.cm.base.infoc.a;

import com.tencent.smtt.sdk.TbsListener;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f2497a = new Object();
    private KeyGenerator aKu;
    private b aKv;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PublicKey f2498b;
    private int e;
    private long f;

    public static int b() {
        return 1;
    }

    private a() {
        SecureRandom secureRandom = new SecureRandom();
        this.f2498b = KeyFactory.getInstance("RSA").generatePublic(wX());
        this.aKu = KeyGenerator.getInstance(com.coloros.mcssdk.c.a.f2793b);
        this.aKu.init(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT, secureRandom);
        this.e = 0;
        this.f = 0L;
    }

    static a wV() {
        return new a();
    }

    public final b wW() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        b bVar;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        synchronized (f2497a) {
            if (jCurrentTimeMillis - this.f < 1200 && this.e < 1000) {
                this.e++;
                return this.aKv;
            }
            SecretKey secretKeyGenerateKey = this.aKu.generateKey();
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPwithSHA-256andMGF1Padding");
            cipher.init(1, this.f2498b);
            b bVar2 = new b(secretKeyGenerateKey, cipher.doFinal(secretKeyGenerateKey.getEncoded()));
            synchronized (f2497a) {
                if (jCurrentTimeMillis - this.f >= 1200 || this.e >= 1000) {
                    this.aKv = bVar2;
                    this.f = jCurrentTimeMillis;
                    this.e = 0;
                }
                this.e++;
                bVar = this.aKv;
            }
            return bVar;
        }
    }

    private static X509EncodedKeySpec wX() {
        byte[] bArr = new byte[TbsListener.ErrorCode.STARTDOWNLOAD_3];
        for (int i = 0; i < 324; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit("30819f300d06092a864886f70d010101050003818d0030818902818100b646df99e524554bcb6eb8ad331f94cd142a79546abae324cb52afe5551ad9db5ae41c2ea1fd62a23c3ef137f581274fab30475b55a68142775f8b1d80bf4548e0d10d9d866b7d0af7a52f75cafda3a22fcdafc99740915960dcec35e893f3c202b580b1e8dd2e9b43395d2bf36a1a9b51d5506be8fa56ccbed79d3558d356cf0203010001".charAt(i), 16) << 4) + Character.digit("30819f300d06092a864886f70d010101050003818d0030818902818100b646df99e524554bcb6eb8ad331f94cd142a79546abae324cb52afe5551ad9db5ae41c2ea1fd62a23c3ef137f581274fab30475b55a68142775f8b1d80bf4548e0d10d9d866b7d0af7a52f75cafda3a22fcdafc99740915960dcec35e893f3c202b580b1e8dd2e9b43395d2bf36a1a9b51d5506be8fa56ccbed79d3558d356cf0203010001".charAt(i + 1), 16));
        }
        return new X509EncodedKeySpec(bArr);
    }
}
