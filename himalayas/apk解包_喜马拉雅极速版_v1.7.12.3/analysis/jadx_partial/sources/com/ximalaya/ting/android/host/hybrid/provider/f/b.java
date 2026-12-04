package com.ximalaya.ting.android.host.hybrid.provider.f;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.service.DownloadService;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends a {
    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void al(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.android.host.model.v.a aVar, String str, Context context, com.ximalaya.ting.android.hybridview.e.d.a aVar2) {
        Intent intent = new Intent(context, (Class<?>) DownloadService.class);
        intent.putExtra("game_id", aVar.getId() + "");
        intent.putExtra("download_url", aVar.getDownloadUrl());
        intent.putExtra("isAutoNotifyInstall", true);
        intent.putExtra("file_name", aVar.getTitle());
        intent.putExtra(DownloadService.bvv, true);
        intent.putExtra(DownloadService.bvx, aVar.getId() + aVar.getTitle() + "");
        context.startService(intent);
        try {
            aVar2.b(z.bp(new JSONObject(str)));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            aVar.b(z.ajr());
            return;
        }
        if (bNC == null || bNC.size() == 0) {
            aVar.b(z.g(-1L, "请先调用getApkStatus"));
            return;
        }
        final com.ximalaya.ting.android.host.model.v.a aVarFromJsonObj = com.ximalaya.ting.android.host.model.v.a.fromJsonObj(jSONObjectOptJSONObject.toString());
        final Context applicationContext = pVar.getActivityContext().getApplicationContext();
        com.ximalaya.ting.android.host.manager.k.a.VM().init(applicationContext);
        try {
            aVarFromJsonObj.setStatus(2);
            for (com.ximalaya.ting.android.host.model.v.a aVar2 : bNC) {
                if (aVar2.getDownloadUrl() != null && aVar2.getDownloadUrl().trim().equals(aVarFromJsonObj.getDownloadUrl().trim())) {
                    aVar2.setStatus(2);
                }
            }
            final String json = new Gson().toJson(aVarFromJsonObj);
            if (!com.ximalaya.ting.android.xmutil.f.fP(applicationContext)) {
                if ("1".equals(aVarFromJsonObj.getDownloadType())) {
                    al(applicationContext, aVarFromJsonObj.getDownloadUrl());
                    return;
                } else {
                    a(aVarFromJsonObj, json, applicationContext, aVar);
                    return;
                }
            }
            com.ximalaya.ting.android.host.util.c.a.a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.f.b.1
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    if ("1".equals(aVarFromJsonObj.getDownloadType())) {
                        b.al(applicationContext, aVarFromJsonObj.getDownloadUrl());
                    } else {
                        b.this.a(aVarFromJsonObj, json, applicationContext, aVar);
                    }
                }
            }, (com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a) null);
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e(e);
        }
    }
}
