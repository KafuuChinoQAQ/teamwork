package com.bytedance.sdk.a.d;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1262a;
    private final InputStream aFn;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f1263b;
    private final int c;

    public b(int i, List<a> list) {
        this(i, list, -1, null);
    }

    public b(int i, List<a> list, int i2, InputStream inputStream) {
        this.f1262a = i;
        this.f1263b = list;
        this.c = i2;
        this.aFn = inputStream;
    }

    public final int getStatusCode() {
        return this.f1262a;
    }

    public final List<a> uZ() {
        return Collections.unmodifiableList(this.f1263b);
    }

    public final int getContentLength() {
        return this.c;
    }

    public final InputStream getContent() {
        return this.aFn;
    }
}
