package com.chuanglan.shanyan_sdk.b;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2432a;

    public e() {
        this("utf-8");
    }

    private e(String str) {
        this.f2432a = null;
        this.f2432a = str;
    }

    protected abstract void a(String str);

    @Override // com.chuanglan.shanyan_sdk.b.b
    public void a(byte[] bArr) {
        try {
            a(new String(bArr, this.f2432a));
        } catch (UnsupportedEncodingException e) {
            a(e.toString(), e.getClass().getName());
        }
    }
}
