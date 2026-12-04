package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
public class iv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jc f4800a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final jl f800a;

    public iv() {
        this(new iy.a());
    }

    public iv(je jeVar) {
        this.f800a = new jl();
        this.f4800a = jeVar.a(this.f800a);
    }

    public void a(ir irVar, byte[] bArr) {
        try {
            this.f800a.a(bArr);
            irVar.a(this.f4800a);
        } finally {
            this.f4800a.k();
        }
    }
}
