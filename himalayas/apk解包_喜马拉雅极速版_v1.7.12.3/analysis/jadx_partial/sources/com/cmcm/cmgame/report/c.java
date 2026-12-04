package com.cmcm.cmgame.report;

/* JADX INFO: loaded from: classes.dex */
public class c extends b {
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

    public c() {
        super("gamemoneysdk_game_exit");
        a();
    }

    private void a() {
        g((byte) 0);
        h((byte) 0);
        bp("");
    }

    private c g(byte b2) {
        a(com.ximalaya.ting.android.hybridview.e.a.ACTION, b2);
        return this;
    }

    private c h(byte b2) {
        a("type_name", b2);
        return this;
    }

    private c bp(String str) {
        set("gamename", str);
        return this;
    }

    public void a(byte b2, byte b3, String str) {
        g(b2).h(b3).bp(str).yv();
    }
}
