package com.ximalaya.ting.android.host.hybrid.providerSdk.e;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends a {
    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.e.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.h.a, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("id");
        boolean zOptBoolean = jSONObject.optBoolean("usePlayList", false);
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(-1L, "参数错误"));
            return;
        }
        try {
            long j = Long.parseLong(strOptString);
            com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(pVar.getActivityContext());
            if (zOptBoolean) {
                List<Track> listAlo = aVarES.alo();
                if (listAlo == null) {
                    aVar.b(z.g(-1L, "playlist is empty"));
                    return;
                }
                int i = -1;
                for (int i2 = 0; i2 < listAlo.size(); i2++) {
                    if (listAlo.get(i2) != null && listAlo.get(i2).getDataId() == j) {
                        i = i2;
                    }
                }
                if (i != -1) {
                    aVarES.play(i);
                    aVar.b(d(pVar.getActivityContext(), "playing", j));
                    return;
                } else {
                    aVar.b(z.g(-1L, "track id is not in play list"));
                    return;
                }
            }
            a(j, aVar, pVar);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            aVar.b(z.g(-1L, "id format error"));
        }
    }

    private void a(long j, final com.ximalaya.ting.android.hybridview.e.d.a aVar, final p pVar) {
        final Track track = new Track();
        track.setDataId(j);
        track.setPlaySource(19);
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmPlayResource();
        final com.ximalaya.ting.android.framework.view.dialog.j jVar = new com.ximalaya.ting.android.framework.view.dialog.j(pVar.getActivityContext());
        jVar.setIndeterminate(true);
        jVar.setCancelable(true);
        jVar.setMessage("加载声音详情中...");
        jVar.Lk();
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
        CommonRequestM.getTrackInfoDetail(map, new com.ximalaya.ting.android.opensdk.b.c<TrackM>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.e.d.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(TrackM trackM) {
                com.ximalaya.ting.android.framework.view.dialog.j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.dismiss();
                }
                trackM.setPlaySource(track.getPlaySource());
                com.ximalaya.ting.android.host.util.c.d.a((Context) pVar.getActivityContext(), (Track) trackM, false, (View) null);
                aVar.b(d.this.d(pVar.getActivityContext(), "playing", trackM.getDataId()));
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                com.ximalaya.ting.android.framework.view.dialog.j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.dismiss();
                }
                aVar.b(z.g(-1L, "获取声音详情失败"));
            }
        });
    }
}
