package com.cmcm.cmgame.a;

import a.b.b.c;
import android.text.TextUtils;
import com.cmcm.cmgame.gamedata.b.b;
import com.cmcm.cmgame.gamedata.b.d;
import com.cmcm.cmgame.gamedata.b.e;
import com.cmcm.cmgame.gamedata.b.f;
import com.cmcm.cmgame.gamedata.b.g;
import com.cmcm.cmgame.gamedata.b.i;
import com.cmcm.cmgame.gamedata.b.m;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static f aLY;
    private static e aLZ;
    private static b aMa;
    private static g aMb;
    public static final a aMc = new a();

    private a() {
    }

    public final synchronized void a(f fVar) {
        if (fVar != null) {
            List<i> gameList = fVar.getGameList();
            if (gameList != null && gameList.size() > 0 && (aLY == null || fVar.isFromRemote())) {
                aLY = fVar;
            }
        }
    }

    public final f xr() {
        return aLY;
    }

    public final synchronized void a(e eVar) {
        if (eVar != null) {
            List<d> tabs = eVar.getTabs();
            if (tabs != null && tabs.size() > 0 && (aLZ == null || eVar.isFromRemote())) {
                aLZ = eVar;
            }
        }
    }

    public final e xs() {
        return aLZ;
    }

    public final synchronized void a(b bVar) {
        if (bVar != null) {
            Map<String, Map<String, Map<String, m>>> adConfig = bVar.getAdConfig();
            if (adConfig != null && adConfig.size() > 0 && (aMa == null || bVar.isFromRemote())) {
                aMa = bVar;
            }
        }
    }

    public final b xt() {
        return aMa;
    }

    public final synchronized void a(g gVar) {
        if (gVar == null) {
            return;
        }
        if (aMb == null || gVar.isFromRemote()) {
            aMb = gVar;
        }
    }

    public static final List<g.a> d() {
        g gVar = aMb;
        if (gVar != null) {
            if (gVar == null) {
                c.aBz();
            }
            if (gVar.getQuitGameList() != null) {
                g gVar2 = aMb;
                if (gVar2 == null) {
                    c.aBz();
                }
                if (gVar2.getQuitGameList().size() > 0) {
                    g gVar3 = aMb;
                    if (gVar3 == null) {
                        c.aBz();
                    }
                    return gVar3.getQuitGameList();
                }
            }
        }
        List<g.a> listB = com.cmcm.cmgame.gamedata.m.aOr.b();
        g gVar4 = new g();
        gVar4.setQuitGameList(listB);
        aMc.a(gVar4);
        g gVar5 = aMb;
        if (gVar5 != null) {
            return gVar5.getQuitGameList();
        }
        return null;
    }

    public final i bk(String str) {
        c.i(str, "gameId");
        if (com.cmcm.cmgame.a.aLz.xp() == null) {
            return null;
        }
        List<i> listXp = com.cmcm.cmgame.a.aLz.xp();
        if (listXp == null) {
            c.aBz();
        }
        for (i iVar : listXp) {
            if (TextUtils.equals(str, iVar.getGameId())) {
                return iVar;
            }
        }
        return null;
    }
}
