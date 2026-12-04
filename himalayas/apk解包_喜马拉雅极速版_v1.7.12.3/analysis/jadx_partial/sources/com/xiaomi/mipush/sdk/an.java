package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.Cif;
import com.xiaomi.push.hg;
import com.xiaomi.push.hm;
import com.xiaomi.push.hq;
import com.xiaomi.push.ht;
import com.xiaomi.push.hy;
import com.xiaomi.push.iq;

/* JADX INFO: loaded from: classes.dex */
public class an extends com.xiaomi.push.ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4426a;

    public an(Context context) {
        this.f4426a = context;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.push.service.ag agVarA = com.xiaomi.push.service.ag.a(this.f4426a);
        hy hyVar = new hy();
        hyVar.a(com.xiaomi.push.service.ah.a(agVarA, hm.MISC_CONFIG));
        hyVar.b(com.xiaomi.push.service.ah.a(agVarA, hm.PLUGIN_CONFIG));
        Cif cif = new Cif("-1", false);
        cif.c(hq.DailyCheckClientConfig.f511a);
        cif.a(iq.a(hyVar));
        ay.a(this.f4426a).a(cif, hg.Notification, (ht) null);
    }
}
