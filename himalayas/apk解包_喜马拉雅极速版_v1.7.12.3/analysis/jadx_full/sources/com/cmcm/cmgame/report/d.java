package com.cmcm.cmgame.report;

/* JADX INFO: loaded from: classes.dex */
public class d extends b {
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

    public d() {
        super("gamemoneysdk_gameplaytime");
    }

    public d bq(String str) {
        set("sdk_ver", str);
        return this;
    }

    public d br(String str) {
        set("game_ver", str);
        return this;
    }

    public d bs(String str) {
        set("game_name", str);
        return this;
    }

    public d fI(int i) {
        set("game_time", i);
        return this;
    }
}
