package com.cmcm.cmgame.report;

/* JADX INFO: loaded from: classes.dex */
public class e extends b {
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

    public e() {
        super("gamemoneysdk_sdk_ad_action");
        c();
    }

    private void c() {
        yw();
        yx();
        bt("app_h5");
        bu("");
        bv("");
        bw("");
        i((byte) 0);
        j((byte) 1);
        fJ(0);
        fK(0);
        bx("");
        by("");
        bz("");
        bA("");
        bB("");
    }

    public e yw() {
        d("uptime2", System.currentTimeMillis() / 1000);
        return this;
    }

    public e bt(String str) {
        set("posid", str);
        return this;
    }

    public e bu(String str) {
        set("rawid", str);
        return this;
    }

    public e bv(String str) {
        set("adtitle", str);
        return this;
    }

    public e bw(String str) {
        set("apname", str);
        return this;
    }

    public e i(byte b2) {
        a("position", b2);
        return this;
    }

    public e j(byte b2) {
        a(com.ximalaya.ting.android.hybridview.e.a.cHK, b2);
        return this;
    }

    public e fJ(int i) {
        set(com.ximalaya.ting.android.hybridview.e.a.ACTION, i);
        return this;
    }

    public e fK(int i) {
        set("errcode", i);
        return this;
    }

    public e yx() {
        set("network", com.cmcm.cmgame.utils.b.aF(com.cmcm.cmgame.utils.m.a()));
        return this;
    }

    public e bx(String str) {
        set("pagetype", str);
        return this;
    }

    public e by(String str) {
        set("pagename", str);
        return this;
    }

    public e bz(String str) {
        set("adstyle", str);
        return this;
    }

    public e bA(String str) {
        set("adchannel", str);
        return this;
    }

    public e bB(String str) {
        set("sdk_ver", str);
        return this;
    }

    public void a(String str, String str2, String str3, byte b2, String str4, String str5, String str6, String str7) {
        yx().bw(str).bu(str2).bv(str3).fJ(b2).bx(str4).by(str5).bz(str6).bA(str7).yv();
    }
}
