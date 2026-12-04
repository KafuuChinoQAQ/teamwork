package com.cmcm.cmgame.report;

/* JADX INFO: loaded from: classes.dex */
public class m extends b {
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

    public m() {
        super("gamemoneysdk_token_err");
    }

    public m fS(int i) {
        set("scene", i);
        return this;
    }

    public m fT(int i) {
        set("errcode", i);
        return this;
    }

    public m bR(String str) {
        set("msg", str);
        return this;
    }

    public void a(int i, int i2, String str) {
        fS(i).fT(i2).bR(str).yv();
    }
}
