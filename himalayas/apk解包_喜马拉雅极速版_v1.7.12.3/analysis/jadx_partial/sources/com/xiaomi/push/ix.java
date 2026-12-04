package com.xiaomi.push;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class ix {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private jc f4801a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final jj f801a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ByteArrayOutputStream f802a;

    public ix() {
        this(new iy.a());
    }

    public ix(je jeVar) {
        this.f802a = new ByteArrayOutputStream();
        this.f801a = new jj(this.f802a);
        this.f4801a = jeVar.a(this.f801a);
    }

    public byte[] a(ir irVar) {
        this.f802a.reset();
        irVar.b(this.f4801a);
        return this.f802a.toByteArray();
    }
}
