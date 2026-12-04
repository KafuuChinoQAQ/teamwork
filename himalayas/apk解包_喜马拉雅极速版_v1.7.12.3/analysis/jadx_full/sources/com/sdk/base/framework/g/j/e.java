package com.sdk.base.framework.g.j;

import com.sdk.base.framework.d.f;
import com.umeng.commonsdk.proguard.ap;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class e extends com.sdk.base.framework.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3071a = "com.sdk.base.framework.g.j.e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f3072b = f.f3030b;
    private static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(String str) {
        if (com.sdk.base.framework.b.a.c.a(str).booleanValue()) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(Charset.defaultCharset()));
            return new String(a(messageDigest.digest()));
        } catch (Exception e) {
            a(f3071a, "encrypt", e.getMessage(), f3072b);
            return null;
        }
    }

    private static char[] a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = c;
            cArr[i] = cArr2[(bArr[i2] & 240) >>> 4];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & ap.m];
        }
        return cArr;
    }
}
