package com.ximalaya.ting.android.host.hybrid.provider.c;

import android.content.Intent;
import android.support.v4.app.Fragment;
import android.util.Log;
import com.ximalaya.ting.android.host.hybrid.HybridFragment;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        Fragment attachFragment = pVar.getAttachFragment();
        if (attachFragment != null && (attachFragment instanceof HybridFragment)) {
            HybridFragment hybridFragment = (HybridFragment) attachFragment;
            Intent intent = new Intent();
            try {
                intent.putExtra("_fragment", i.UU().UE().Ue());
                intent.putExtra("_fragment_name", "qrcode");
                hybridFragment.a(intent, new p.a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.c.d.1
                    @Override // com.ximalaya.ting.android.hybridview.p.a
                    public int a(z zVar) {
                        aVar.b(zVar);
                        return 0;
                    }
                });
                return;
            } catch (Exception unused) {
                Log.e("ScanCode", "router error");
                return;
            }
        }
        aVar.b(z.ajr());
    }
}
