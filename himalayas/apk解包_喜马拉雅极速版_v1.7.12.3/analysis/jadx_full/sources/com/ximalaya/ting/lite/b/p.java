package com.ximalaya.ting.lite.b;

import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class p {
    public static boolean dFw;
    public static List<SearchHotWord> dFx;

    public static void a(int i, com.ximalaya.ting.android.host.b.k<Boolean, List<SearchHotWord>> kVar) {
        HashMap map = new HashMap();
        map.put("rows", "30");
        map.put("page", "1");
        map.put("device", "android");
        final n nVar = kVar != null ? new n(kVar) : null;
        CommonRequestM.getSearchGuide(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<SearchHotWord>>() { // from class: com.ximalaya.ting.lite.b.p.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.e.b<SearchHotWord> bVar) {
                if (bVar != null && bVar.getRet() == 0) {
                    p.dFw = false;
                    Object extraData = bVar.getExtraData();
                    if (extraData instanceof Boolean) {
                        p.dFw = ((Boolean) extraData).booleanValue();
                    }
                    p.dFx = bVar.getList();
                    n nVar2 = nVar;
                    if (nVar2 != null) {
                        nVar2.l(Boolean.valueOf(p.dFw), bVar.getList());
                        return;
                    }
                    return;
                }
                n nVar3 = nVar;
                if (nVar3 != null) {
                    nVar3.t(-1, "");
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str) {
                n nVar2 = nVar;
                if (nVar2 != null) {
                    nVar2.t(i2, str);
                }
            }
        });
    }
}
