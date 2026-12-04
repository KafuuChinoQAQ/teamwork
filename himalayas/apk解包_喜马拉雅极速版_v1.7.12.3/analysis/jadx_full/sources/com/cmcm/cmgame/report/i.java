package com.cmcm.cmgame.report;

import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i extends b {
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

    public i() {
        super("gamemoneysdk_sdk_game_main");
        a();
    }

    private void a() {
        bI("");
        bJ("");
        fO(0);
        b((short) 0);
        c((short) 0);
        bK("");
        bL(com.cmcm.cmgame.a.aLz.getVersion());
        bH("");
        bG("");
        fN(0);
        fM(0);
        fP(0);
        fQ(0);
        bM("");
        com.cmcm.cmgame.gamedata.b.e eVarXs = com.cmcm.cmgame.a.a.aMc.xs();
        if (eVarXs != null) {
            bN(Integer.toString(eVarXs.getOrderVersion()));
        } else {
            bN(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        }
    }

    private i fM(int i) {
        set("game_state", i);
        return this;
    }

    private i fN(int i) {
        set("theme_style", i);
        return this;
    }

    private i bG(String str) {
        set("theme_name", str);
        return this;
    }

    private i bH(String str) {
        set("type_name", str);
        return this;
    }

    private i bI(String str) {
        set("gamename", str);
        return this;
    }

    private i bJ(String str) {
        set("tab", str);
        return this;
    }

    private i b(short s) {
        a(com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu, s);
        return this;
    }

    private i c(short s) {
        a("y", s);
        return this;
    }

    private i fO(int i) {
        set(com.ximalaya.ting.android.hybridview.e.a.ACTION, i);
        return this;
    }

    public i bK(String str) {
        set("game_type", str);
        return this;
    }

    public i bL(String str) {
        set("sdk_ver", str);
        return this;
    }

    public i fP(int i) {
        set("page", i);
        return this;
    }

    public i fQ(int i) {
        set("main_style", i);
        return this;
    }

    public i bM(String str) {
        set("banner", str);
        return this;
    }

    public i bN(String str) {
        set("config_ver", str);
        return this;
    }

    public void a(String str, String str2, int i, short s, short s2, int i2) {
        Log.d("gamemoneysdk_game_main", "gameName=" + str + ", x=" + ((int) s) + ", y=" + ((int) s2));
        try {
            bI(str).fO(i).b(s).c(s2).bL("").bK(str2).fQ(i2).yv();
        } catch (Exception unused) {
        }
    }

    public void a(String str, int i) {
        Log.d("gamemoneysdk_game_main", "tab=" + str + ", action=" + i);
        bJ(str).fO(i).yv();
    }

    public void a(int i, String str, int i2, int i3, String str2, String str3, int i4, int i5) {
        fO(2);
        fM(2);
        fQ(i);
        bI(str).b((short) i2).c((short) i3).bK(str2).bG(str3).fN(i4).fP(i5).yv();
    }

    public void a(int i, String str, int i2, int i3, String str2) {
        fO(2);
        fM(1);
        fQ(i);
        bI(str).b((short) i2).c((short) i3).bK(str2).yv();
    }

    public void a(String str, int i, int i2, String str2, String str3, int i3, int i4, int i5, int i6) {
        fO(6);
        bI(str).b((short) i).c((short) i2).bK(str2).bG(str3).fN(i3).fM(i4).fQ(i5).fP(i6).yv();
    }

    public static String a(List<String> list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            if (sb.length() != 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(str);
        }
        return sb.toString();
    }
}
