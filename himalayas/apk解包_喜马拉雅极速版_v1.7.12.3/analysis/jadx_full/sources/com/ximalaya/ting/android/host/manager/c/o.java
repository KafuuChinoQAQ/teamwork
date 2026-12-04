package com.ximalaya.ting.android.host.manager.c;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.advertis.AdvertisList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class o implements com.ximalaya.ting.android.opensdk.player.a.a {
    private static volatile o bXI;
    private Context mContext;

    private o(Context context) {
        this.mContext = context;
    }

    public static o Tb() {
        if (bXI == null) {
            synchronized (o.class) {
                if (bXI == null) {
                    bXI = new o(BaseApplication.getMyApplicationContext());
                }
            }
        }
        return bXI;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.a
    public String c(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<AdvertisList> cVar) throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("getAdsData 开始获取广告" + System.currentTimeMillis());
        com.ximalaya.ting.android.xmutil.f.fN(this.mContext);
        cVar.onError(0, "无网络");
        return null;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.a
    public void a(com.ximalaya.ting.android.opensdk.player.a.d.e eVar) {
        Advertis advertis;
        com.ximalaya.ting.android.xmutil.d.i("AdsDataHandler", "uploadAdsLog 上传广告展示信息");
        if (eVar == null || eVar.track == null || eVar.cMc == null || eVar.cMc.getAdvertisList() == null || eVar.cMc.getAdvertisList().isEmpty() || (advertis = eVar.cMc.getAdvertisList().get(eVar.playIndex)) == null) {
            return;
        }
        if (!com.ximalaya.ting.android.host.util.a.j.H(advertis.getSoundUrl()) || (eVar.adDuration > 0 && eVar.cMh)) {
            boolean z = eVar.track != null && "track".equals(eVar.track.getKind());
            advertis.setResponseId(eVar.cMc.getResponseId());
            if (!com.ximalaya.ting.android.host.util.a.l.c(advertis.getShowTokens()) && !TextUtils.isEmpty(advertis.getTempToken())) {
                advertis.getShowTokens().add(0, advertis.getTempToken());
            }
            com.ximalaya.ting.android.host.model.ad.d.a aVar = new com.ximalaya.ting.android.host.model.ad.d.a(eVar.cMg ? "soundComplete" : "soundShow", z ? "sound_patch" : "sound_patch_broadcast");
            aVar.isDisplayedInScreen(com.ximalaya.ting.android.opensdk.player.a.d.cLF ? 1 : 0);
            if (advertis.getSoundType() == 9 || advertis.getSoundType() == 10) {
                aVar.showType(1);
            }
            if (eVar.cMg) {
                aVar.adDurationAndBreakPoint(eVar.adDuration, eVar.breakPoint);
                if (advertis.getSoundType() == 14) {
                    eVar.cMg = false;
                }
            }
            a.b(this.mContext, advertis, aVar.build());
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.a
    public void hB(String str) {
        if (str != null) {
            com.ximalaya.ting.android.opensdk.httputil.b.akQ().la(str);
        }
    }
}
