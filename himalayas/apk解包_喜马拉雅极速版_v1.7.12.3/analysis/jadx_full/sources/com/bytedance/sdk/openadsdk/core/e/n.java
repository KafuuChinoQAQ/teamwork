package com.bytedance.sdk.openadsdk.core.e;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f1680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f1681b;
    private a c;

    public n(a aVar, k kVar, byte[] bArr) {
        this.c = aVar;
        this.f1680a = kVar;
        this.f1681b = bArr;
    }

    public k a() {
        return this.f1680a;
    }

    public void a(k kVar) {
        this.f1680a = kVar;
        k kVar2 = this.f1680a;
        if (kVar2 != null) {
            kVar2.c(true);
        }
    }

    public byte[] b() {
        return this.f1681b;
    }

    public void a(byte[] bArr) {
        this.f1681b = bArr;
    }

    public a c() {
        return this.c;
    }
}
