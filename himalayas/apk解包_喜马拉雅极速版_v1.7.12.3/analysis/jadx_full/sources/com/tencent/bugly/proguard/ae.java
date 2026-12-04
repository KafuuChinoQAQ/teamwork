package com.tencent.bugly.proguard;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class ae implements ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3442a = null;

    @Override // com.tencent.bugly.proguard.ag
    public final byte[] a(byte[] bArr) throws Exception {
        if (this.f3442a == null || bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            stringBuffer.append(((int) b2) + " ");
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f3442a.getBytes(), com.coloros.mcssdk.c.a.f2793b);
        Cipher cipher = Cipher.getInstance(com.coloros.mcssdk.c.a.f2792a);
        cipher.init(2, secretKeySpec, new IvParameterSpec(this.f3442a.getBytes()));
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        StringBuffer stringBuffer2 = new StringBuffer();
        for (byte b3 : bArrDoFinal) {
            stringBuffer2.append(((int) b3) + " ");
        }
        return bArrDoFinal;
    }

    @Override // com.tencent.bugly.proguard.ag
    public final byte[] b(byte[] bArr) throws Exception {
        if (this.f3442a == null || bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            stringBuffer.append(((int) b2) + " ");
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f3442a.getBytes(), com.coloros.mcssdk.c.a.f2793b);
        Cipher cipher = Cipher.getInstance(com.coloros.mcssdk.c.a.f2792a);
        cipher.init(1, secretKeySpec, new IvParameterSpec(this.f3442a.getBytes()));
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        StringBuffer stringBuffer2 = new StringBuffer();
        for (byte b3 : bArrDoFinal) {
            stringBuffer2.append(((int) b3) + " ");
        }
        return bArrDoFinal;
    }

    @Override // com.tencent.bugly.proguard.ag
    public final void a(String str) {
        if (str != null) {
            for (int length = str.length(); length < 16; length++) {
                str = str + com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
            }
            this.f3442a = str.substring(0, 16);
        }
    }
}
