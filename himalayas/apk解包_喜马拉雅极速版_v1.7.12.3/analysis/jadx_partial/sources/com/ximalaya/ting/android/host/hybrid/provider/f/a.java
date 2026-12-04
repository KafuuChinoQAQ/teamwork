package com.ximalaya.ting.android.host.hybrid.provider.f;

import android.content.Context;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.service.DownloadService;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.opensdk.util.m;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.c {
    static List<com.ximalaya.ting.android.host.model.v.a> bNC;
    static q.a bND;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    static void P(List<com.ximalaya.ting.android.host.model.v.a> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int size = list.size() - 1; size > i; size--) {
                if (list.get(size).getId() == list.get(i).getId()) {
                    list.remove(size);
                }
            }
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        if (bND == null) {
            bND = new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.f.a.1
                @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
                public void a(l lVar) {
                    super.a(lVar);
                    if (a.bNC != null) {
                        a.bNC.clear();
                        a.bNC = null;
                    }
                }
            };
            pVar.a(bND);
        }
    }

    static List<com.ximalaya.ting.android.host.model.v.a> b(List<com.ximalaya.ting.android.host.model.v.a> list, Context context) {
        List<DownloadService.a> list2;
        if (list == null || list.size() == 0) {
            return list;
        }
        try {
            list2 = (List) new Gson().fromJson(m.fr(context).getString("download_task_his"), new com.google.gson.c.a<List<DownloadService.a>>() { // from class: com.ximalaya.ting.android.host.hybrid.provider.f.a.2
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
            list2 = null;
        }
        if (list2 == null || list2.size() == 0) {
            return list;
        }
        for (com.ximalaya.ting.android.host.model.v.a aVar : list) {
            for (DownloadService.a aVar2 : list2) {
                if (String.valueOf(aVar.getId()).equals(aVar2.gameId)) {
                    aVar.setStatus(5);
                    aVar.setDownloadPrecent((int) aVar2.bvN);
                }
            }
        }
        return list;
    }
}
