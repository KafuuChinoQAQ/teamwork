package com.ximalaya.ting.android.host.manager.l.a;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.opensdk.util.m;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static volatile a ccR = null;
    private static String ccS = "cm_game_reward_config";
    private com.ximalaya.ting.android.host.model.earn.e ccT;
    private boolean ccU = false;
    private long ccV = -1;

    public static a Wx() {
        if (ccR == null) {
            synchronized (a.class) {
                if (ccR == null) {
                    ccR = new a();
                }
            }
        }
        return ccR;
    }

    public void Wy() {
        if (this.ccU && System.currentTimeMillis() - this.ccV < 3600000) {
            com.ximalaya.ting.android.host.c.e.log("请求游戏配置中接口，时间没有达到");
        } else {
            CommonRequestM.getGameRewardConfig(new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.e>() { // from class: com.ximalaya.ting.android.host.manager.l.a.a.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(final com.ximalaya.ting.android.host.model.earn.e eVar) {
                    if (eVar == null) {
                        return;
                    }
                    com.ximalaya.ting.android.host.c.e.log("请求游戏配置中接口，设置成功");
                    a.this.ccU = true;
                    a.this.ccT = eVar;
                    a.this.ccV = System.currentTimeMillis();
                    j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.l.a.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            m.fr(BaseApplication.getMyApplicationContext()).av(a.ccS, new Gson().toJson(eVar));
                        }
                    });
                }
            });
        }
    }

    public com.ximalaya.ting.android.host.model.earn.e Wz() {
        com.ximalaya.ting.android.host.model.earn.e eVar = this.ccT;
        if (eVar != null) {
            return eVar;
        }
        String string = m.fr(BaseApplication.getMyApplicationContext()).getString(ccS);
        if (!TextUtils.isEmpty(string)) {
            try {
                com.ximalaya.ting.android.host.model.earn.e eVar2 = (com.ximalaya.ting.android.host.model.earn.e) new Gson().fromJson(string, com.ximalaya.ting.android.host.model.earn.e.class);
                if (eVar2 != null) {
                    this.ccT = eVar2;
                }
                return this.ccT;
            } catch (Exception unused) {
            }
        }
        return new com.ximalaya.ting.android.host.model.earn.e();
    }
}
