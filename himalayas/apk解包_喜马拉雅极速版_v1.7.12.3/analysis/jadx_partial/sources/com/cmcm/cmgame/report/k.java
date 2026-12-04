package com.cmcm.cmgame.report;

/* JADX INFO: loaded from: classes.dex */
public class k extends b {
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

    public k() {
        super("gamemoneysdk_sdk_gametime");
    }

    public k yy() {
        a("network", (byte) com.cmcm.cmgame.utils.b.aF(com.cmcm.cmgame.utils.m.a()));
        return this;
    }

    public k bO(String str) {
        set("gamename", str);
        return this;
    }

    public k bP(String str) {
        set("scene", str);
        return this;
    }

    public k fR(int i) {
        set("spantime", i);
        return this;
    }

    public k d(short s) {
        a("x5", s);
        return this;
    }

    public k bQ(String str) {
        set("game_ver", str);
        return this;
    }

    public void a(String str, String str2, int i, short s, String str3) {
        yy().bO(str).bP(str2).fR(i).d(s).bQ(str3).yv();
    }
}
