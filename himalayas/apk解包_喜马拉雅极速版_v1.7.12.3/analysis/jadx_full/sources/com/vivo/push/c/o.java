package com.vivo.push.c;

import android.text.TextUtils;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.model.UnvarnishedMessage;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
final class o extends aa {
    o(com.vivo.push.y yVar) {
        super(yVar);
    }

    @Override // com.vivo.push.v
    protected final void a(com.vivo.push.y yVar) {
        com.vivo.push.b.o oVar = (com.vivo.push.b.o) yVar;
        com.vivo.push.p.a().a(new com.vivo.push.b.i(String.valueOf(oVar.f())));
        if (!ClientConfigManagerImpl.getInstance(this.f4386a).isEnablePush()) {
            com.vivo.push.util.o.d("OnMessageTask", "command  " + yVar + " is ignore by disable push ");
            com.vivo.push.b.y yVar2 = new com.vivo.push.b.y(1020L);
            HashMap<String, String> map = new HashMap<>();
            map.put("messageID", String.valueOf(oVar.f()));
            String strB = com.vivo.push.util.y.b(this.f4386a, this.f4386a.getPackageName());
            if (!TextUtils.isEmpty(strB)) {
                map.put("remoteAppId", strB);
            }
            yVar2.a(map);
            com.vivo.push.p.a().a(yVar2);
            return;
        }
        if (com.vivo.push.p.a().g() && !a(com.vivo.push.util.y.d(this.f4386a), oVar.d(), oVar.i())) {
            com.vivo.push.b.y yVar3 = new com.vivo.push.b.y(1021L);
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("messageID", String.valueOf(oVar.f()));
            String strB2 = com.vivo.push.util.y.b(this.f4386a, this.f4386a.getPackageName());
            if (!TextUtils.isEmpty(strB2)) {
                map2.put("remoteAppId", strB2);
            }
            yVar3.a(map2);
            com.vivo.push.p.a().a(yVar3);
            return;
        }
        UnvarnishedMessage unvarnishedMessageE = oVar.e();
        if (unvarnishedMessageE != null) {
            com.vivo.push.util.o.d("OnMessageTask", "tragetType is " + unvarnishedMessageE.getTargetType() + " ; target is " + unvarnishedMessageE.getTragetContent());
            com.vivo.push.w.b(new p(this, unvarnishedMessageE));
            return;
        }
        com.vivo.push.util.o.a("OnMessageTask", " message is null");
    }
}
