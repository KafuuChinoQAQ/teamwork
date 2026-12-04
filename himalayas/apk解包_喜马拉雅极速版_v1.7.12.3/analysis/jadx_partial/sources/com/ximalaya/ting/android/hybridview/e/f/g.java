package com.ximalaya.ting.android.hybridview.e.f;

import android.content.Intent;
import android.net.Uri;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g extends a {
    @Override // com.ximalaya.ting.android.hybridview.e.f.a
    protected void e(p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        p.a aVar2 = new p.a() { // from class: com.ximalaya.ting.android.hybridview.e.f.g.1
            @Override // com.ximalaya.ting.android.hybridview.p.a
            public int a(z zVar) {
                aVar.b(zVar);
                return 0;
            }
        };
        String strOptString = jSONObject.optString("overlay", "");
        int iOptInt = jSONObject.optInt("fullscreen", 0);
        String strOptString2 = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY, "");
        String strOptString3 = jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, "");
        Intent intent = new Intent();
        intent.putExtra("fullscreen", iOptInt == 1);
        intent.putExtra(com.ximalaya.ting.android.hybridview.e.a.KEY, strOptString2);
        intent.putExtra("overlay", strOptString);
        intent.setData(Uri.parse(strOptString3));
        pVar.a(intent, aVar2);
    }
}
