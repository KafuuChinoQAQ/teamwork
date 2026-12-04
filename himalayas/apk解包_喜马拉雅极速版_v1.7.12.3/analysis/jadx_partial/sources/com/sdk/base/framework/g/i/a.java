package com.sdk.base.framework.g.i;

import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3061a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f3062b = Boolean.valueOf(f.f3030b);

    public static PublicKey a(String str) {
        try {
            com.sdk.base.framework.f.a aVar = new com.sdk.base.framework.f.a();
            byte[] bArr = new byte[str.length()];
            str.getBytes(0, str.length(), bArr, 0);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            aVar.a(byteArrayInputStream, byteArrayOutputStream);
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(byteArrayOutputStream.toByteArray()));
        } catch (Exception e) {
            c.b(f3061a, e.toString(), f3062b);
            return null;
        }
    }
}
