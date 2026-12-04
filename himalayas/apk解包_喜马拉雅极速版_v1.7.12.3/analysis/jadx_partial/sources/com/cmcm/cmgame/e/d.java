package com.cmcm.cmgame.e;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.cmcm.cmgame.gamedata.b.g;
import com.cmcm.cmgame.utils.ag;
import com.cmcm.cmgame.utils.h;
import com.cmcm.cmgame.utils.m;
import com.cmcm.cmgame.utils.s;
import com.cmcm.cmgame.utils.v;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d aNU = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2562b = m.g() + "/xyx_sdk/config/get_game_info";
    private static final String c = m.g() + "/xyx_sdk/config/get_classify_tabs";

    private d() {
    }

    public static final /* synthetic */ String a(d dVar) {
        return f2562b;
    }

    public static final /* synthetic */ String b(d dVar) {
        return c;
    }

    public static final class c implements h.a {
        @Override // com.cmcm.cmgame.utils.h.a
        public String a() {
            return "getGameData";
        }

        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                String strF = m.f();
                a.b.b.c.h(strF, "CmGameSdkConstant.getAppId()");
                map.put(Constants.APP_ID, strF);
                map.put("ver", 0);
                com.cmcm.cmgame.gamedata.a.c cVar = (com.cmcm.cmgame.gamedata.a.c) v.a(d.a(d.aNU), map, com.cmcm.cmgame.gamedata.a.c.class);
                if (cVar != null && cVar.b()) {
                    cVar.yd().setFromRemote(true);
                    com.cmcm.cmgame.a.a.aMc.a(cVar.yd());
                    StringBuilder sb = new StringBuilder();
                    File fileA = s.aPx.a(m.a());
                    sb.append(ag.a(fileA != null ? fileA.getPath() : null));
                    sb.append("cmgamenetinfo.json");
                    String string = sb.toString();
                    s sVar = s.aPx;
                    String json = new Gson().toJson(cVar.yd());
                    a.b.b.c.h(json, "Gson().toJson(getGameListRes.cmGameSdkInfo)");
                    sVar.a(string, json);
                    android.support.v4.content.c.N(m.a()).f(new Intent("action_game_info_update"));
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Request ");
                sb2.append(d.a(d.aNU));
                sb2.append(" error and ret:");
                a.b.b.c.h(cVar, "getGameListRes");
                com.cmcm.cmgame.gamedata.a.a.C0094a c0094aYb = cVar.yb();
                a.b.b.c.h(c0094aYb, "getGameListRes.respCommon");
                sb2.append(c0094aYb.a());
                Log.e("gamesdk_GameData", sb2.toString());
            } catch (Exception e) {
                Log.e("gamesdk_GameData", "GetGameData error", e);
            }
        }
    }

    public final void a() {
        h.a(new c());
    }

    public static final class b implements h.a {
        @Override // com.cmcm.cmgame.utils.h.a
        public String a() {
            return "getGameClassifyData";
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap map = new HashMap();
                String strF = m.f();
                a.b.b.c.h(strF, "CmGameSdkConstant.getAppId()");
                map.put(Constants.APP_ID, strF);
                map.put("ver", 0);
                com.cmcm.cmgame.gamedata.a.b bVar = (com.cmcm.cmgame.gamedata.a.b) v.a(d.b(d.aNU), map, com.cmcm.cmgame.gamedata.a.b.class);
                if (bVar != null && bVar.b()) {
                    bVar.yc().setFromRemote(true);
                    com.cmcm.cmgame.a.a.aMc.a(bVar.yc());
                    StringBuilder sb = new StringBuilder();
                    File fileA = s.aPx.a(m.a());
                    sb.append(ag.a(fileA != null ? fileA.getPath() : null));
                    sb.append("cmgamenet_classify_info.json");
                    String string = sb.toString();
                    s sVar = s.aPx;
                    String json = new Gson().toJson(bVar.yc());
                    a.b.b.c.h(json, "Gson().toJson(getGameLis…s.cmGameClassifyTabsInfo)");
                    sVar.a(string, json);
                    android.support.v4.content.c.N(m.a()).f(new Intent("action_game_classify_tabs_info_update"));
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Request ");
                sb2.append(d.b(d.aNU));
                sb2.append(" error and ret:");
                a.b.b.c.h(bVar, "getGameListRes");
                com.cmcm.cmgame.gamedata.a.a.C0094a c0094aYb = bVar.yb();
                a.b.b.c.h(c0094aYb, "getGameListRes.respCommon");
                sb2.append(c0094aYb.a());
                Log.e("gamesdk_GameData", sb2.toString());
            } catch (Exception e) {
                Log.e("gamesdk_GameData", "GetGameClassifyData error", e);
            }
        }
    }

    public final void b() {
        h.a(new b());
    }

    public final void a(String str, boolean z) {
        String str2;
        if (z) {
            str2 = "https://superman.cmcm.com/gamesdk/default/cmgamesdk_ad_config.json";
        } else {
            str2 = "https://superman.cmcm.com/gamesdk/" + str + "/cmgamesdk_ad_config.json";
        }
        h.a(new a(str2));
    }

    public static final class a implements h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2563a;

        @Override // com.cmcm.cmgame.utils.h.a
        public String a() {
            return "getGameAdConfigData";
        }

        a(String str) {
            this.f2563a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strA = v.a(this.f2563a, null, null, null);
            StringBuilder sb = new StringBuilder();
            sb.append("getGameAdConfigData got response ");
            sb.append(strA != null ? Integer.valueOf(strA.length()) : null);
            Log.i("gamesdk_GameData", sb.toString());
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            try {
                com.cmcm.cmgame.gamedata.b.b bVar = (com.cmcm.cmgame.gamedata.b.b) new Gson().fromJson(strA, com.cmcm.cmgame.gamedata.b.b.class);
                bVar.setFromRemote(true);
                com.cmcm.cmgame.a.a.aMc.a(bVar);
                StringBuilder sb2 = new StringBuilder();
                File fileA = s.aPx.a(m.a());
                sb2.append(ag.a(fileA != null ? fileA.getPath() : null));
                sb2.append("cmgamenet_ad_config.json");
                String string = sb2.toString();
                s sVar = s.aPx;
                a.b.b.c.h(strA, "response");
                sVar.a(string, strA);
            } catch (Exception e) {
                Log.e("gamesdk_GameData", "parse net data error", e);
            }
        }
    }

    public static final void c(String str, boolean z) {
        String str2;
        if (m.n()) {
            if (z) {
                str2 = "https://superman.cmcm.com/gamesdk/default/cmgamesdk_quit_recommend_info.json";
            } else {
                str2 = "https://superman.cmcm.com/gamesdk/" + str + "/cmgamesdk_quit_recommend_info.json";
            }
            h.a(new C0090d(str2));
        }
    }

    /* JADX INFO: renamed from: com.cmcm.cmgame.e.d$d, reason: collision with other inner class name */
    public static final class C0090d implements h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2564a;

        @Override // com.cmcm.cmgame.utils.h.a
        public String a() {
            return "getQuitRecommendInfoData";
        }

        C0090d(String str) {
            this.f2564a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strA = v.a(this.f2564a, null, null, null);
            StringBuilder sb = new StringBuilder();
            sb.append("getQuitRecommendInfoData got response ");
            sb.append(strA != null ? Integer.valueOf(strA.length()) : null);
            Log.i("gamesdk_GameData", sb.toString());
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            try {
                Object objFromJson = new Gson().fromJson(strA, new a().getType());
                a.b.b.c.h(objFromJson, "Gson().fromJson(response…mendItemBean>>() {}.type)");
                g gVar = new g();
                gVar.setFromRemote(true);
                gVar.setQuitGameList((List) objFromJson);
                com.cmcm.cmgame.a.a.aMc.a(gVar);
                StringBuilder sb2 = new StringBuilder();
                File fileA = s.aPx.a(m.a());
                sb2.append(ag.a(fileA != null ? fileA.getPath() : null));
                sb2.append("cmgamenet_quit_recommend_info.json");
                String string = sb2.toString();
                s sVar = s.aPx;
                a.b.b.c.h(strA, "response");
                sVar.a(string, strA);
            } catch (Exception e) {
                Log.e("gamesdk_GameData", "parse net data error", e);
            }
        }

        /* JADX INFO: renamed from: com.cmcm.cmgame.e.d$d$a */
        public static final class a extends com.google.gson.c.a<List<? extends g.a>> {
            a() {
            }
        }
    }
}
