package com.cmcm.cmgame.activity;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f2550a = 0;

    public void setStartTime(long j) {
        this.f2550a = j;
    }

    public void c(String str, String str2, String str3, boolean z) {
        if (this.f2550a > 0) {
            new com.cmcm.cmgame.report.k().a(str, str3, (int) (System.currentTimeMillis() - this.f2550a), z ? (short) 2 : (short) 1, str2);
            this.f2550a = 0L;
        }
    }
}
