package com.cmcm.cmgame.report;

import com.tencent.smtt.sdk.TbsVideoCacheTask;

/* JADX INFO: loaded from: classes.dex */
public class h extends b {
    @Override // com.cmcm.cmgame.report.b
    public /* bridge */ /* synthetic */ void a(String str, byte b2) {
        super.a(str, b2);
    }

    @Override // com.cmcm.cmgame.report.b
    public /* bridge */ /* synthetic */ void a(String str, short s) {
        super.a(str, s);
    }

    @Override // com.cmcm.cmgame.report.b
    public /* bridge */ /* synthetic */ void d(String str, long j) {
        super.d(str, j);
    }

    @Override // com.cmcm.cmgame.report.b
    public /* bridge */ /* synthetic */ void d(String str, boolean z) {
        super.d(str, z);
    }

    @Override // com.cmcm.cmgame.report.b
    public /* bridge */ /* synthetic */ void set(String str, int i) {
        super.set(str, i);
    }

    @Override // com.cmcm.cmgame.report.b
    public /* bridge */ /* synthetic */ void set(String str, String str2) {
        super.set(str, str2);
    }

    private h() {
        super("gamemoneysdk_load_web_view");
        fL(0);
        bC("");
        a();
        be(false);
        bD("");
        bE("");
        bF("");
    }

    private void a() {
        a("network", (byte) com.cmcm.cmgame.utils.b.aF(com.cmcm.cmgame.utils.m.a()));
    }

    private h fL(int i) {
        set("op", i);
        return this;
    }

    private h bC(String str) {
        set("error_code", str);
        return this;
    }

    private h bD(String str) {
        set("game_name", str);
        return this;
    }

    private h be(boolean z) {
        d("x5", z);
        return this;
    }

    private h bE(String str) {
        set(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str);
        return this;
    }

    private h bF(String str) {
        set("error_detail", str);
        return this;
    }

    public static void a(int i, String str, String str2, boolean z) {
        new h().fL(i).bD(str).bE(str2).be(z).yv();
    }

    public static void b(int i, String str, String str2, String str3, String str4, boolean z) {
        new h().fL(i).bD(str).bE(str2).bF(str3).bC(str4).be(z).yv();
    }
}
