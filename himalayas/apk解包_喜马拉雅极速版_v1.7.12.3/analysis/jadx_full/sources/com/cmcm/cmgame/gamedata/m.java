package com.cmcm.cmgame.gamedata;

import android.text.TextUtils;
import android.util.Log;
import com.cmcm.cmgame.utils.ag;
import com.cmcm.cmgame.utils.s;
import com.google.gson.Gson;
import java.io.File;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final m aOr = new m();

    private m() {
    }

    public final com.cmcm.cmgame.gamedata.b.e yh() throws Throwable {
        com.cmcm.cmgame.gamedata.b.e eVarYk = yk();
        if (eVarYk != null) {
            if (eVarYk.getTabs() != null) {
                List<com.cmcm.cmgame.gamedata.b.d> tabs = eVarYk.getTabs();
                if (tabs == null) {
                    a.b.b.c.aBz();
                }
                if (!tabs.isEmpty()) {
                    Log.d("gamesdk_GameData", "GameClassifyInfo from net file $ " + eVarYk);
                    return eVarYk;
                }
            }
            Log.d("gamesdk_GameData", "GameClassifyInfo from net file gameList is null");
        }
        String strA = com.cmcm.cmgame.utils.d.a(com.cmcm.cmgame.utils.m.a(), "cmgamesdk_classify_tabs.json");
        if (TextUtils.isEmpty(strA)) {
            Log.d("gamesdk_GameData", "GameClassifyInfo assets file data not found");
            return null;
        }
        try {
            com.cmcm.cmgame.gamedata.b.e eVar = (com.cmcm.cmgame.gamedata.b.e) new Gson().fromJson(strA, com.cmcm.cmgame.gamedata.b.e.class);
            Log.d("gamesdk_GameData", "GameClassifyInfo assets data " + eVar);
            return eVar;
        } catch (Exception e) {
            Log.e("gamesdk_GameData", "GameClassifyInfo parse  assets CmGameClassifyInfo data error", e);
            return null;
        }
    }

    public static final class a extends com.google.gson.c.a<List<? extends com.cmcm.cmgame.gamedata.b.g.a>> {
        a() {
        }
    }

    public final List<com.cmcm.cmgame.gamedata.b.g.a> b() {
        Type type = new a().getType();
        a.b.b.c.h(type, "object : TypeToken<List<…{\n\n                }.type");
        List<com.cmcm.cmgame.gamedata.b.g.a> list = (List) a("cmgamenet_quit_recommend_info.json", type);
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        Log.d("gamesdk_GameData", "RecommendInfo from net file $ $quitRecommendList");
        return list;
    }

    private final com.cmcm.cmgame.gamedata.b.f yi() throws Throwable {
        com.cmcm.cmgame.gamedata.b.f fVarYj = yj();
        if (fVarYj != null) {
            if (fVarYj.getGameList() != null) {
                List<com.cmcm.cmgame.gamedata.b.i> gameList = fVarYj.getGameList();
                if (gameList == null) {
                    a.b.b.c.aBz();
                }
                if (!gameList.isEmpty()) {
                    Log.d("gamesdk_GameData", "GameInfo from net file $ " + fVarYj);
                    return fVarYj;
                }
            }
            Log.d("gamesdk_GameData", "GameInfo from net file gameList is null");
        }
        String strA = com.cmcm.cmgame.utils.d.a(com.cmcm.cmgame.utils.m.a(), "cmgamesdkinfo.json");
        if (TextUtils.isEmpty(strA)) {
            Log.d("gamesdk_GameData", "GameInfo assets data not found");
            return null;
        }
        try {
            com.cmcm.cmgame.gamedata.b.f fVar = (com.cmcm.cmgame.gamedata.b.f) new Gson().fromJson(strA, com.cmcm.cmgame.gamedata.b.f.class);
            Log.d("gamesdk_GameData", "GameInfo assets data " + fVar);
            return fVar;
        } catch (Exception e) {
            Log.e("gamesdk_GameData", "GameInfo parse assets data error", e);
            return null;
        }
    }

    private final com.cmcm.cmgame.gamedata.b.f yj() throws Throwable {
        StringBuilder sb = new StringBuilder();
        File fileA = s.aPx.a(com.cmcm.cmgame.utils.m.a());
        sb.append(ag.a(fileA != null ? fileA.getPath() : null));
        sb.append("cmgamenetinfo.json");
        String strA = s.aPx.a(sb.toString());
        if (TextUtils.isEmpty(strA)) {
            Log.d("gamesdk_GameData", "GameInfoFromSavedFile external data empty");
            return null;
        }
        try {
            return (com.cmcm.cmgame.gamedata.b.f) new Gson().fromJson(strA, com.cmcm.cmgame.gamedata.b.f.class);
        } catch (Exception e) {
            Log.e("gamesdk_GameData", "GameInfoFromSavedFile parse external data error", e);
            return null;
        }
    }

    private final com.cmcm.cmgame.gamedata.b.e yk() throws Throwable {
        StringBuilder sb = new StringBuilder();
        File fileA = s.aPx.a(com.cmcm.cmgame.utils.m.a());
        sb.append(ag.a(fileA != null ? fileA.getPath() : null));
        sb.append("cmgamenet_classify_info.json");
        String strA = s.aPx.a(sb.toString());
        if (TextUtils.isEmpty(strA)) {
            Log.d("gamesdk_GameData", "GameInfoFromSavedFile external data empty");
            return null;
        }
        try {
            return (com.cmcm.cmgame.gamedata.b.e) new Gson().fromJson(strA, com.cmcm.cmgame.gamedata.b.e.class);
        } catch (Exception e) {
            Log.e("gamesdk_GameData", "GameInfoFromSavedFile parse external data error", e);
            return null;
        }
    }

    public final com.cmcm.cmgame.gamedata.b.f yd() {
        return yi();
    }

    private final <DataBean> DataBean a(String str, Type type) throws Throwable {
        StringBuilder sb = new StringBuilder();
        File fileA = s.aPx.a(com.cmcm.cmgame.utils.m.a());
        if (fileA == null) {
            a.b.b.c.aBz();
        }
        sb.append(ag.a(fileA.getPath()));
        sb.append(str);
        String strA = s.aPx.a(sb.toString());
        if (TextUtils.isEmpty(strA)) {
            Log.d("gamesdk_GameData", "DataFromSavedFile external data empty");
            return null;
        }
        try {
            return (DataBean) new Gson().fromJson(strA, type);
        } catch (Exception e) {
            Log.e("gamesdk_GameData", "DataFromSavedFile parse external data error", e);
            return null;
        }
    }
}
