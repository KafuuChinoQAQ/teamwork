package com.sdk.base.framework.g.j;

import android.content.Context;
import com.sdk.base.framework.d.f;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.sdk.base.framework.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3064a = "com.sdk.base.framework.g.j.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f3065b = f.f3030b;
    private static String c = "a6Hy5Hb8IfX46D1f";

    public static String a(int i) {
        String str = "";
        Random random = new Random();
        for (int i2 = 0; i2 < i; i2++) {
            String str2 = random.nextInt(2) % 2 == 0 ? "char" : "num";
            if ("char".equalsIgnoreCase(str2)) {
                str = str + ((char) (random.nextInt(26) + (random.nextInt(2) % 2 == 0 ? 65 : 97)));
            } else if ("num".equalsIgnoreCase(str2)) {
                str = str + String.valueOf(random.nextInt(10));
            }
        }
        return str;
    }

    public static String a(Context context) {
        String strB = com.sdk.base.framework.g.b.a.b(context, f.f3029a);
        if (!com.sdk.base.framework.b.a.c.a(strB).booleanValue()) {
            return strB;
        }
        String strA = a(16);
        com.sdk.base.framework.g.b.a.b(context, f.f3029a, strA);
        return strA;
    }

    public static String a(String str, String str2) {
        return b(str, str2, c);
    }

    public static String a(String str, String str2, String str3) {
        if (str != null) {
            try {
                if (str.length() != 0 && str.trim().length() != 0) {
                    if (str2 == null) {
                        a(f3064a, "EncryptCbcIv", "encrypt key is null", f3065b);
                        return null;
                    }
                    if (str2.length() != 16) {
                        a(f3064a, "EncryptCbcIv", "encrypt key length error", f3065b);
                        return null;
                    }
                    if (str3.length() != 16) {
                        a(f3064a, "EncryptCbcIv", "ivStr length error", f3065b);
                        return null;
                    }
                    Cipher cipher = Cipher.getInstance(com.coloros.mcssdk.c.a.f2792a);
                    cipher.init(1, new SecretKeySpec(str2.getBytes("utf-8"), com.coloros.mcssdk.c.a.f2793b), new IvParameterSpec(str3.getBytes("utf-8")));
                    return c.a(cipher.doFinal(str.getBytes("utf-8")));
                }
            } catch (Exception e) {
                a(f3064a, "EncryptCbcIv", e.getMessage(), f3065b);
                return null;
            }
        }
        a(f3064a, "EncryptCbcIv", "encrypt content is null", f3065b);
        return null;
    }

    public static String b(String str, String str2, String str3) throws Exception {
        if (str == null) {
            return null;
        }
        try {
            if (str.length() != 0 && str.trim().length() != 0) {
                if (str2 == null) {
                    throw new Exception("decrypt key is null");
                }
                if (str2.length() != 16) {
                    throw new Exception("decrypt key length error");
                }
                if (str3.length() != 16) {
                    throw new Exception(" iv decrypt key length error");
                }
                byte[] bArrA = c.a(str);
                Cipher cipher = Cipher.getInstance(com.coloros.mcssdk.c.a.f2792a);
                cipher.init(2, new SecretKeySpec(str2.getBytes("utf-8"), com.coloros.mcssdk.c.a.f2793b), new IvParameterSpec(str3.getBytes("utf-8")));
                return new String(cipher.doFinal(bArrA), "utf-8");
            }
            return null;
        } catch (Exception e) {
            throw new Exception("decrypt errot", e);
        }
    }
}
