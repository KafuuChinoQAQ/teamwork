package com.vivo.push.c;

import android.text.TextUtils;
import com.vivo.push.util.NotifyAdapterUtil;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
final class ag extends aa {
    ag(com.vivo.push.y yVar) {
        super(yVar);
    }

    @Override // com.vivo.push.v
    protected final void a(com.vivo.push.y yVar) {
        com.vivo.push.b.u uVar = (com.vivo.push.b.u) yVar;
        if (com.vivo.push.p.a().g() && !a(com.vivo.push.util.y.d(this.f4386a), uVar.e(), uVar.i())) {
            com.vivo.push.util.o.d("OnUndoMsgTask", " vertify msg is error ");
            com.vivo.push.b.y yVar2 = new com.vivo.push.b.y(1021L);
            HashMap<String, String> map = new HashMap<>();
            map.put("messageID", String.valueOf(uVar.f()));
            String strB = com.vivo.push.util.y.b(this.f4386a, this.f4386a.getPackageName());
            if (!TextUtils.isEmpty(strB)) {
                map.put("remoteAppId", strB);
            }
            yVar2.a(map);
            com.vivo.push.p.a().a(yVar2);
            return;
        }
        NotifyAdapterUtil.repealNotifyById(this.f4386a, (int) uVar.d());
    }
}
