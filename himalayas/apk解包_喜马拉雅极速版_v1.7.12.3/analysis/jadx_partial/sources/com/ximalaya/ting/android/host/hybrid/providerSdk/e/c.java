package com.ximalaya.ting.android.host.hybrid.providerSdk.e;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends a {
    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.e.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.h.a, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(pVar.getActivityContext());
        PlayableModel playableModelAlh = aVarES.alh();
        if (playableModelAlh == null) {
            aVar.b(z.g(-1L, "请先开始播放"));
        } else if (aVarES.alg() != 3) {
            aVar.b(z.g(-1L, "请先开始播放"));
        } else {
            com.ximalaya.ting.android.opensdk.player.a.eS(pVar.getActivityContext()).pause();
            aVar.b(d(pVar.getActivityContext(), "paused", playableModelAlh.getDataId()));
        }
    }
}
