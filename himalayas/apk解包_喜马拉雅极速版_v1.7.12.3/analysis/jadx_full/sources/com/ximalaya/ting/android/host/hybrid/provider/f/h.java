package com.ximalaya.ting.android.host.hybrid.provider.f;

import android.content.Context;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.service.DownloadService;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.opensdk.util.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h extends a {
    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    private DownloadService.a f(String str, Context context) {
        List<DownloadService.a> list;
        try {
            list = (List) new Gson().fromJson(m.fr(context).getString("download_task_his"), new com.google.gson.c.a<List<DownloadService.a>>() { // from class: com.ximalaya.ting.android.host.hybrid.provider.f.h.1
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
            list = null;
        }
        if (list == null || list.size() == 0) {
            return null;
        }
        for (DownloadService.a aVar : list) {
            if (str.equals(aVar.url)) {
                return aVar;
            }
        }
        return null;
    }

    private int g(String str, Context context) {
        long j = m.fr(context).getLong(str + "fileSize");
        long j2 = m.fr(context).getLong(str);
        if (j == -1 || j == 0 || j2 == -1) {
            return 0;
        }
        return (int) ((j2 * 100) / j);
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.f.a, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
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
        com.ximalaya.ting.android.host.model.v.a aVarFromJsonObj = com.ximalaya.ting.android.host.model.v.a.fromJsonObj(jSONObjectOptJSONObject.toString());
        Context applicationContext = pVar.getActivityContext().getApplicationContext();
        if (com.ximalaya.ting.android.host.manager.k.a.VM().fu(aVarFromJsonObj.getDownloadUrl()) == 2) {
            aVarFromJsonObj.setStatus(5);
            return;
        }
        if (com.ximalaya.ting.android.host.manager.k.a.VM().VQ() == null) {
            DownloadService.a aVarF = f(aVarFromJsonObj.getDownloadUrl(), applicationContext);
            if (aVarF != null) {
                aVarFromJsonObj.setDownloadPrecent(g(aVarFromJsonObj.getDownloadUrl(), applicationContext));
                ArrayList arrayList = new ArrayList();
                arrayList.add(aVarF);
                com.ximalaya.ting.android.host.manager.k.a.VM().g(applicationContext, arrayList);
            }
        } else if (com.ximalaya.ting.android.host.manager.k.a.VM().VQ().fv(aVarFromJsonObj.getDownloadUrl()) == null) {
            DownloadService.a aVarF2 = f(aVarFromJsonObj.getDownloadUrl(), applicationContext);
            aVarFromJsonObj.setDownloadPrecent(g(aVarFromJsonObj.getDownloadUrl(), applicationContext));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(aVarF2);
            com.ximalaya.ting.android.host.manager.k.a.VM().g(applicationContext, arrayList2);
        } else {
            m.fr(applicationContext).jW(aVarFromJsonObj.getTitle() + aVarFromJsonObj.getId());
            com.ximalaya.ting.android.host.manager.k.a.VM().ft(aVarFromJsonObj.getDownloadUrl());
        }
        Map<String, Integer> map = new HashMap<>();
        try {
            map = com.ximalaya.ting.android.host.manager.k.a.VM().getMap();
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e(e);
        }
        for (com.ximalaya.ting.android.host.model.v.a aVar2 : bNC) {
            if (aVar2.getDownloadUrl().trim().equals(aVarFromJsonObj.getDownloadUrl().trim())) {
                aVar2.setStatus(2);
                aVarFromJsonObj.setStatus(2);
            }
        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (aVarFromJsonObj.getDownloadUrl().trim().equals(entry.getKey().trim())) {
                aVarFromJsonObj.setStatus(2);
                if (entry.getValue() != null) {
                    aVarFromJsonObj.setDownloadPrecent(entry.getValue().intValue());
                }
            }
        }
        aVar.b(z.bp(new Gson().toJson(aVarFromJsonObj)));
    }
}
