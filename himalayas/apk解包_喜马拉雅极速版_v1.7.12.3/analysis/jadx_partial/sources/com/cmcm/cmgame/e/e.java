package com.cmcm.cmgame.e;

import android.text.TextUtils;
import android.util.Log;
import com.cmcm.cmgame.c.f;
import com.cmcm.cmgame.report.m;
import com.cmcm.cmgame.utils.ai;
import com.cmcm.cmgame.utils.h;
import com.cmcm.cmgame.utils.v;
import com.cmcm.cmgame.utils.y;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f2565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f2566b;

    public static String a() {
        if (TextUtils.isEmpty(a.aNL.a())) {
            a.aNL.e();
            return null;
        }
        String strA = ai.a("cmcp", (String) null);
        long jB = ai.b("cmcp-expire-time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Log.d("gamesdk_token", "getGameToken isLogin: " + a.aNL.d() + " gameToken: " + strA + " expireTime: " + jB + " curTimeSecs: " + jCurrentTimeMillis);
        if (TextUtils.isEmpty(strA) || d()) {
            b();
        }
        return strA;
    }

    private static boolean d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = f2566b;
        return j == 0 || jCurrentTimeMillis - j > TimeUnit.HOURS.toMillis(1L);
    }

    public static void b() {
        String strA = ai.a("cmcp", "");
        long jB = ai.b("cmcp-expire-time", -1L);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        final String strA2 = a.aNL.a();
        final boolean z = jB - 2592000 > jCurrentTimeMillis;
        if (TextUtils.isEmpty(strA2)) {
            Log.d("gamesdk_token", "requestH5GameToken token is null and isTempGameToken: " + z + " savedGameToken: " + strA);
            return;
        }
        h.a(new h.a() { // from class: com.cmcm.cmgame.e.e.1
            @Override // com.cmcm.cmgame.utils.h.a
            public String a() {
                return "initGameAccountInfo";
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = new f();
                fVar.setApp_id(com.cmcm.cmgame.a.aLz.xi().getAppId());
                fVar.setToken(strA2);
                ArrayList arrayList = new ArrayList();
                arrayList.add("cmcp");
                fVar.setChannel_id(arrayList);
                String strA3 = y.a(fVar);
                String strA4 = c.aNT.a();
                try {
                    Log.d("gamesdk_token", "getTokenUrl: " + strA4 + " request params: " + strA3);
                    com.cmcm.cmgame.c.a aVar = null;
                    String strB = v.b(strA4, null, strA3);
                    com.cmcm.cmgame.c.e eVar = (com.cmcm.cmgame.c.e) y.a(new com.google.gson.c.a<com.cmcm.cmgame.c.e>() { // from class: com.cmcm.cmgame.e.e.1.1
                    }, strB);
                    if (eVar != null && eVar.isSuccess()) {
                        Map<String, com.cmcm.cmgame.c.a> data = eVar.getData();
                        if (data != null) {
                            aVar = data.get("cmcp");
                        }
                        if (aVar != null) {
                            Log.d("gamesdk_token", "saveGameTokenToLocal isTempGameToken: " + z + " game_token: " + aVar.getGame_token() + " expire_time: " + aVar.getExpire_time() + " response: " + strB);
                            e.a(aVar);
                            long unused = e.f2566b = System.currentTimeMillis();
                            return;
                        }
                        Log.d("gamesdk_token", "initGameAccountInfo fail response: " + strB);
                        new m().a(3, 2, "请求到的数据为空");
                        e.e();
                        return;
                    }
                    Log.d("gamesdk_token", "initGameAccountInfo fail2 response: " + strB);
                    e.e();
                    new m().a(3, 1, "请求失败");
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.d("gamesdk_token", "initGameAccountInfo fail3 e: " + e.getMessage());
                    e.e();
                    new m().a(3, 3, "请求异常");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e() {
        int i = f2565a;
        if (i < 3) {
            f2565a = i + 1;
            b();
        } else {
            f2565a = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(com.cmcm.cmgame.c.a aVar) {
        if (aVar == null) {
            return;
        }
        ai.b("cmcp", aVar.getGame_token());
        ai.a("cmcp-expire-time", aVar.getExpire_time());
    }
}
