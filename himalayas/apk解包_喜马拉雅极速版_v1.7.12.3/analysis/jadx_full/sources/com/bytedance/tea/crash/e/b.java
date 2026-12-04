package com.bytedance.tea.crash.e;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static com.bytedance.tea.b.a.a.a aGL;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2382a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2383b = "http://apmlog.snssdk.com/apm/collect/crash/";
    private int c = WXMediaMessage.TITLE_LENGTH_LIMIT;
    private int d = 1;
    private boolean e = false;
    private boolean f = false;

    public String a() {
        return this.f2383b;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }

    public boolean d() {
        return this.f;
    }
}
