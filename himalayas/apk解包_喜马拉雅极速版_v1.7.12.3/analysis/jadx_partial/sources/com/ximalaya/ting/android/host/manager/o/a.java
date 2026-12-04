package com.ximalaya.ting.android.host.manager.o;

import android.app.Application;
import android.util.Log;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static void e(Application application) {
        com.cmcm.cmgame.gamedata.a aVar = new com.cmcm.cmgame.gamedata.a();
        aVar.setAppId("himalayas_speed");
        aVar.bl("https://xmly-speed-xyx-sdk-svc.beike.cn");
        aVar.bc(true);
        aVar.bb(false);
        com.cmcm.cmgame.gamedata.a.c cVar = new com.cmcm.cmgame.gamedata.a.c();
        cVar.setRewardVideoId(com.ximalaya.ting.android.host.manager.c.a.b.TM().s("cm_game_video", Advertis.AD_SOURCE_CSJ));
        cVar.setFullVideoId("929027005");
        cVar.setExpressInteractionId("929027449");
        aVar.a(cVar);
        com.cmcm.cmgame.a.aLz.a(application, aVar, new b(), com.ximalaya.ting.android.opensdk.a.b.isDebug);
        Log.d("cmgamesdk", "current sdk version : " + com.cmcm.cmgame.a.aLz.getVersion());
    }

    public static void xl() {
        com.cmcm.cmgame.a.aLz.xl();
    }
}
