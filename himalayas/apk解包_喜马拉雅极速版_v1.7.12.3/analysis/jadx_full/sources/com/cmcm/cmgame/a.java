package com.cmcm.cmgame;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.util.Log;
import com.cmcm.cmgame.activity.H5GameActivity;
import com.cmcm.cmgame.utils.ab;
import com.cmcm.cmgame.utils.z;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static com.cmcm.cmgame.gamedata.a aLx;
    private static com.cmcm.cmgame.view.a aLy;
    public static final a aLz;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f2536b;

    public final String getVersion() {
        return "1.1.5_20191008165935_ADMIN";
    }

    static {
        a aVar = new a();
        aLz = aVar;
        aLx = aVar.xk();
    }

    private a() {
    }

    public final com.cmcm.cmgame.gamedata.a xi() {
        return aLx;
    }

    public final void a(com.cmcm.cmgame.view.a aVar) {
        aLy = aVar;
    }

    public final com.cmcm.cmgame.view.a xj() {
        return aLy;
    }

    private final com.cmcm.cmgame.gamedata.a xk() {
        com.cmcm.cmgame.gamedata.a aVar = new com.cmcm.cmgame.gamedata.a();
        aVar.a(new com.cmcm.cmgame.gamedata.a.C0093a());
        aVar.a(new com.cmcm.cmgame.gamedata.a.c());
        return aVar;
    }

    public final void a(Application application, com.cmcm.cmgame.gamedata.a aVar, k kVar, boolean z) {
        a.b.b.c.i(application, "app");
        a.b.b.c.i(aVar, "cmGameAppInfo");
        a.b.b.c.i(kVar, "imageLoader");
        if (TextUtils.isEmpty(aVar.getAppId())) {
            throw new IllegalArgumentException("you must supply app_id");
        }
        if (TextUtils.isEmpty(aVar.xP())) {
            throw new IllegalArgumentException("you must supply base url");
        }
        Log.i("gamesdk_start", "initCmGameSdk");
        C0085a c0085a = new C0085a(application, application);
        String strA = com.cmcm.cmgame.utils.g.a(aVar.getAppId(), new char[]{' ', '/'});
        a.b.b.c.h(strA, "TextFormatUtil.clearTail…Id, charArrayOf(' ','/'))");
        aVar.setAppId(strA);
        com.cmcm.cmgame.utils.m.a(aVar.getAppId());
        String strA2 = com.cmcm.cmgame.utils.g.a(aVar.xP(), new char[]{' ', '/'});
        a.b.b.c.h(strA2, "TextFormatUtil.clearTail…st, charArrayOf(' ','/'))");
        aVar.bl(strA2);
        com.cmcm.cmgame.utils.m.b(aVar.xP());
        C0085a c0085a2 = c0085a;
        com.cmcm.cmgame.utils.m.a(c0085a2);
        com.cmcm.cmgame.utils.m.a(z);
        com.cmcm.cmgame.utils.m.c(aVar.xT());
        com.cmcm.cmgame.utils.m.b(aVar.xR());
        com.cmcm.cmgame.utils.m.a(application);
        com.cmcm.cmgame.utils.m.a(kVar);
        z.a(new ab(c0085a2));
        aLx = aVar;
        f2536b = true;
        r.a(application);
        c();
    }

    /* JADX INFO: renamed from: com.cmcm.cmgame.a$a, reason: collision with other inner class name */
    public static final class C0085a extends ContextWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f2537a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0085a(Application application, Context context) {
            super(context);
            this.f2537a = application;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Context getApplicationContext() {
            return this.f2537a;
        }
    }

    public final void xl() {
        if (!f2536b) {
            Log.e("gamesdk_start", "please call[init Account] after init");
            return;
        }
        Log.i("gamesdk_start", "initCmGameAccount");
        com.cmcm.cmgame.e.a.aNL.e();
        com.cmcm.cmgame.e.a.aNL.h();
        b();
    }

    private final void b() {
        com.cmcm.cmgame.e.d.aNU.a();
        com.cmcm.cmgame.e.d.aNU.b();
        com.cmcm.cmgame.e.d.aNU.a(aLx.getAppId(), aLx.xQ());
        com.cmcm.cmgame.e.d.c(aLx.getAppId(), aLx.xQ());
    }

    public final void a(f fVar) {
        a.b.b.c.i(fVar, "appCallBack");
        com.cmcm.cmgame.utils.m.b(fVar);
    }

    public final void xm() {
        com.cmcm.cmgame.utils.m.b((f) null);
    }

    public final void a(j jVar) {
        com.cmcm.cmgame.utils.m.b(jVar);
    }

    public final void xn() {
        com.cmcm.cmgame.utils.m.b((j) null);
    }

    public final void a(i iVar) {
        com.cmcm.cmgame.utils.m.b(iVar);
    }

    public final void xo() {
        com.cmcm.cmgame.utils.m.b((i) null);
    }

    public final List<com.cmcm.cmgame.gamedata.b.i> xp() {
        List<com.cmcm.cmgame.gamedata.b.i> gameList;
        com.cmcm.cmgame.gamedata.b.f fVarXr = com.cmcm.cmgame.a.a.aMc.xr();
        if (fVarXr != null && (gameList = fVarXr.getGameList()) != null) {
            return gameList;
        }
        com.cmcm.cmgame.a.a.aMc.a(com.cmcm.cmgame.gamedata.m.aOr.yd());
        com.cmcm.cmgame.gamedata.b.f fVarXr2 = com.cmcm.cmgame.a.a.aMc.xr();
        if (fVarXr2 != null) {
            return fVarXr2.getGameList();
        }
        return null;
    }

    public final com.cmcm.cmgame.gamedata.b.i bg(String str) {
        a.b.b.c.i(str, "gameId");
        List<com.cmcm.cmgame.gamedata.b.i> listXp = xp();
        if (listXp == null) {
            return null;
        }
        for (com.cmcm.cmgame.gamedata.b.i iVar : listXp) {
            if (TextUtils.equals(str, iVar.getGameId())) {
                return iVar;
            }
        }
        return null;
    }

    public final List<com.cmcm.cmgame.gamedata.b.d> xq() {
        List<com.cmcm.cmgame.gamedata.b.d> tabs;
        com.cmcm.cmgame.gamedata.b.e eVarXs = com.cmcm.cmgame.a.a.aMc.xs();
        if (eVarXs != null && (tabs = eVarXs.getTabs()) != null) {
            return tabs;
        }
        com.cmcm.cmgame.a.a.aMc.a(com.cmcm.cmgame.gamedata.m.aOr.yh());
        com.cmcm.cmgame.gamedata.b.e eVarXs2 = com.cmcm.cmgame.a.a.aMc.xs();
        if (eVarXs2 != null) {
            return eVarXs2.getTabs();
        }
        return null;
    }

    public final void a(com.cmcm.cmgame.gamedata.b.i iVar) {
        a.b.b.c.i(iVar, "gameInfo");
        if (com.cmcm.cmgame.utils.m.yE() == null || com.cmcm.cmgame.utils.m.a() == null) {
            throw new IllegalStateException("initCmGameSdk failed, check");
        }
        com.cmcm.cmgame.e.a.aNL.f();
        com.cmcm.cmgame.e.a.aNL.h();
        H5GameActivity.b(com.cmcm.cmgame.utils.m.a(), iVar, null);
    }

    public final void bh(String str) {
        a.b.b.c.i(str, "gameId");
        com.cmcm.cmgame.gamedata.b.i iVarBg = bg(str);
        if (iVarBg == null) {
            throw new IllegalStateException("game[" + str + "] not found");
        }
        a(iVarBg);
    }

    private final void c() {
        com.cmcm.cmgame.utils.c.d(com.cmcm.cmgame.utils.m.yE());
    }
}
