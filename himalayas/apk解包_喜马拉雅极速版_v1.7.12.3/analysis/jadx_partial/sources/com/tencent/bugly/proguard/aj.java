package com.tencent.bugly.proguard;

/* JADX INFO: loaded from: classes.dex */
public final class aj extends k implements Cloneable {
    private static byte[] d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f3448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3449b;
    private byte[] c;

    @Override // com.tencent.bugly.proguard.k
    public final void a(StringBuilder sb, int i) {
    }

    public aj() {
        this.f3448a = (byte) 0;
        this.f3449b = "";
        this.c = null;
    }

    public aj(byte b2, String str, byte[] bArr) {
        this.f3448a = (byte) 0;
        this.f3449b = "";
        this.c = null;
        this.f3448a = b2;
        this.f3449b = str;
        this.c = bArr;
    }

    @Override // com.tencent.bugly.proguard.k
    public final void a(j jVar) {
        jVar.a(this.f3448a, 0);
        jVar.a(this.f3449b, 1);
        byte[] bArr = this.c;
        if (bArr != null) {
            jVar.a(bArr, 2);
        }
    }

    @Override // com.tencent.bugly.proguard.k
    public final void a(i iVar) {
        this.f3448a = iVar.a(this.f3448a, 0, true);
        this.f3449b = iVar.b(1, true);
        if (d == null) {
            d = new byte[]{0};
        }
        byte[] bArr = d;
        this.c = iVar.c(2, false);
    }
}
