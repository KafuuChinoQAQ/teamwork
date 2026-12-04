package com.umeng.commonsdk.proguard;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f4118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final au f4119b;
    private ai c;

    public s() {
        this(new ac.a());
    }

    public s(ak akVar) {
        this.f4118a = new ByteArrayOutputStream();
        this.f4119b = new au(this.f4118a);
        this.c = akVar.a(this.f4119b);
    }

    public byte[] a(j jVar) throws p {
        this.f4118a.reset();
        jVar.write(this.c);
        return this.f4118a.toByteArray();
    }

    public String a(j jVar, String str) throws p {
        try {
            return new String(a(jVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new p("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }

    public String b(j jVar) throws p {
        return new String(a(jVar));
    }
}
