package com.ximalaya.ting.android.host.hybrid.provider.c;

import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmutil.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        byte b2;
        super.a(pVar, jSONObject, aVar, component, str);
        String name = f.fM(MainApplication.getMyApplicationContext()).getName();
        int iHashCode = name.hashCode();
        if (iHashCode != 1653) {
            if (iHashCode != 1684) {
                if (iHashCode != 3649301) {
                    if (iHashCode == 1001110960 && name.equals("no_network")) {
                        b2 = 0;
                    } else {
                        b2 = -1;
                    }
                } else if (name.equals("wifi")) {
                    b2 = 3;
                } else {
                    b2 = -1;
                }
            } else if (name.equals("3g")) {
                b2 = 2;
            } else {
                b2 = -1;
            }
        } else if (name.equals("2g")) {
            b2 = 1;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            name = "offline";
        }
        aVar.b(z.bp(name));
    }
}
