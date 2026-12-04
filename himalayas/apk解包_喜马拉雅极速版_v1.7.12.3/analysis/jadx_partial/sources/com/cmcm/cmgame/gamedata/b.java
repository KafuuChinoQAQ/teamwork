package com.cmcm.cmgame.gamedata;

import android.text.TextUtils;
import android.util.Log;
import com.cmcm.cmgame.utils.ag;
import com.cmcm.cmgame.utils.s;
import com.google.gson.Gson;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b aOc = new b();

    private b() {
    }

    public static final com.cmcm.cmgame.gamedata.b.b xZ() {
        com.cmcm.cmgame.gamedata.b.b bVarYa = aOc.ya();
        if ((bVarYa != null ? bVarYa.getAdConfig() : null) != null) {
            Map<String, Map<String, Map<String, com.cmcm.cmgame.gamedata.b.m>>> adConfig = bVarYa.getAdConfig();
            if (adConfig == null) {
                a.b.b.c.aBz();
            }
            if (!adConfig.isEmpty()) {
                Log.d("gamesdk_AdPool", "getAdConfig from saved data");
                return bVarYa;
            }
        }
        String strA = com.cmcm.cmgame.utils.d.a(com.cmcm.cmgame.utils.m.a(), "cmgamesdk_ad_config.json");
        if (TextUtils.isEmpty(strA)) {
            Log.d("gamesdk_AdPool", "getAdConfig asset file data not found");
            return null;
        }
        try {
            com.cmcm.cmgame.gamedata.b.b bVar = (com.cmcm.cmgame.gamedata.b.b) new Gson().fromJson(strA, com.cmcm.cmgame.gamedata.b.b.class);
            Log.d("gamesdk_AdPool", "getAdConfig assets data " + bVar);
            return bVar;
        } catch (Exception e) {
            Log.e("gamesdk_AdPool", "getAdConfig parse assets data error", e);
            return null;
        }
    }

    private final com.cmcm.cmgame.gamedata.b.b ya() throws Throwable {
        StringBuilder sb = new StringBuilder();
        File fileA = s.aPx.a(com.cmcm.cmgame.utils.m.a());
        sb.append(ag.a(fileA != null ? fileA.getPath() : null));
        sb.append("cmgamenet_ad_config.json");
        String strA = s.aPx.a(sb.toString());
        if (TextUtils.isEmpty(strA)) {
            Log.d("gamesdk_AdPool", "external data empty");
            return null;
        }
        try {
            return (com.cmcm.cmgame.gamedata.b.b) new Gson().fromJson(strA, com.cmcm.cmgame.gamedata.b.b.class);
        } catch (Exception e) {
            Log.e("gamesdk_AdPool", "parse external data error", e);
            return null;
        }
    }
}
