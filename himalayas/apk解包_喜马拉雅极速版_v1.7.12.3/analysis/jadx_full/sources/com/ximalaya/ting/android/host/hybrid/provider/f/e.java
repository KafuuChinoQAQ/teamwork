package com.ximalaya.ting.android.host.hybrid.provider.f;

import android.content.Context;
import android.content.Intent;
import com.ximalaya.ting.android.framework.g.j;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e extends a {
    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            aVar.b(z.ajr());
            return;
        }
        com.ximalaya.ting.android.host.model.v.a aVarFromJsonObj = com.ximalaya.ting.android.host.model.v.a.fromJsonObj(jSONObjectOptJSONObject.toString());
        Context applicationContext = pVar.getActivityContext().getApplicationContext();
        String str2 = null;
        if (com.ximalaya.ting.android.host.util.p.ZA().JK() != null && com.ximalaya.ting.android.host.util.p.ZA().JK().size() > 0) {
            str2 = com.ximalaya.ting.android.host.util.p.ZA().JK().get(0);
        }
        if (f(applicationContext, new File(str2 + "/files/update", aVarFromJsonObj.getTitle() + ".apk"))) {
            aVarFromJsonObj.setStatus(4);
        } else {
            aVarFromJsonObj.setStatus(3);
        }
        aVar.b(z.bp(jSONObjectOptJSONObject));
    }

    private boolean f(Context context, File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addFlags(268435456);
                    j.a(context, intent, "application/vnd.android.package-archive", file, true);
                    context.startActivity(intent);
                    return l.j(context, intent);
                }
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }
}
