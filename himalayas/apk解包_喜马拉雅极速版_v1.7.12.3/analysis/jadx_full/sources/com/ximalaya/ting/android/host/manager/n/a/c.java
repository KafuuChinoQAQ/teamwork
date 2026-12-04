package com.ximalaya.ting.android.host.manager.n.a;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.b.e;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends a {
    @Override // com.ximalaya.ting.android.host.manager.n.a.a
    public void a(final Context context, final com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar) {
        final a.C0239a c0239aJ = J(context, 1);
        if (c0239aJ.code == 0) {
            if (cVar != null) {
                cVar.onSuccess(false);
            }
        } else if (c0239aJ.code != 1) {
            final String str = c0239aJ.cel;
            CommonRequestM.getInstanse().getStringRequest(l.addTsToUrl(e.aad().aeK()), new HashMap<String, String>() { // from class: com.ximalaya.ting.android.host.manager.n.a.c.1
                {
                    put("privateIp", "" + c.this.hZ(c0239aJ.cem));
                }
            }, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.n.a.c.2
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onSuccess(String str2) {
                    try {
                        boolean zOptBoolean = new JSONObject(str2).optBoolean("isFreeFlow", false);
                        if (!TextUtils.isEmpty(str)) {
                            com.ximalaya.ting.android.host.manager.n.c.dH(context).b(1, str, zOptBoolean);
                        }
                        if (cVar != null) {
                            cVar.onSuccess(Boolean.valueOf(zOptBoolean));
                            return;
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (!TextUtils.isEmpty(str)) {
                        com.ximalaya.ting.android.host.manager.n.c.dH(context).b(1, str, false);
                    }
                    com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.onSuccess(false);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.onError(i, str2);
                    }
                }
            });
        } else if (cVar != null) {
            cVar.onSuccess(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String hZ(String str) {
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf("%")) <= 0) ? str : str.substring(0, iLastIndexOf);
    }
}
