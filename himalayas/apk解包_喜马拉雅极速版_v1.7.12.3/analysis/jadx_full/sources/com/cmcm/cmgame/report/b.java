package com.cmcm.cmgame.report;

import android.content.ContentValues;
import android.text.TextUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2611a;
    private ContentValues aPb = new ContentValues();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2612b;

    public b(String str) {
        this.f2611a = str;
    }

    private b yu() {
        this.f2612b = true;
        return this;
    }

    public void d(String str, long j) {
        this.aPb.put(str, String.valueOf(j));
    }

    public void set(String str, int i) {
        this.aPb.put(str, String.valueOf(i));
    }

    public void a(String str, short s) {
        this.aPb.put(str, String.valueOf((int) s));
    }

    public void a(String str, byte b2) {
        this.aPb.put(str, String.valueOf((int) b2));
    }

    public void d(String str, boolean z) {
        set(str, z ? 1 : 0);
    }

    public void set(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            str2 = str2.replace("&", "_");
        }
        this.aPb.put(str, str2);
    }

    public final void yv() {
        if (!TextUtils.isEmpty(this.f2611a)) {
            this.aPb.size();
        }
        yu();
        com.cm.base.infoc.a.a(this.f2611a, this.aPb, this.f2612b);
    }

    public final void bo(String str) {
        yu();
        com.cm.base.infoc.a.c(this.f2611a, str, this.f2612b);
    }
}
