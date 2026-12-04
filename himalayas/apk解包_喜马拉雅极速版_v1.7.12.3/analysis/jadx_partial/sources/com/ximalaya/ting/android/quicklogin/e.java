package com.ximalaya.ting.android.quicklogin;

import android.content.Context;
import com.chuanglan.shanyan_sdk.d.f;
import com.google.gson.Gson;
import com.ximalaya.ting.android.quicklogin.model.OneKeyResponse;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static void a(Context context, Map<String, String> map, final c cVar) {
        if (map != null) {
            com.chuanglan.shanyan_sdk.a.vB().a(context, map.get(com.ximalaya.ting.android.hybridview.e.a.a.cIc), new com.chuanglan.shanyan_sdk.d.c() { // from class: com.ximalaya.ting.android.quicklogin.e.1
                @Override // com.chuanglan.shanyan_sdk.d.c
                public void h(int i, String str) {
                    if (i == 1022) {
                        com.chuanglan.shanyan_sdk.a.vB().a(new com.chuanglan.shanyan_sdk.d.b() { // from class: com.ximalaya.ting.android.quicklogin.e.1.1
                            @Override // com.chuanglan.shanyan_sdk.d.b
                            public void g(int i2, String str2) {
                                if (i2 == 1022) {
                                    if (cVar != null) {
                                        cVar.XC();
                                    }
                                } else if (cVar != null) {
                                    cVar.B(i2, str2);
                                }
                            }
                        });
                        return;
                    }
                    c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.B(i, str);
                    }
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public static void a(b bVar, final d dVar) {
        com.chuanglan.shanyan_sdk.e.a aVar;
        if (bVar != null) {
            Object objSP = bVar.SP();
            if (objSP instanceof com.chuanglan.shanyan_sdk.e.a) {
                aVar = (com.chuanglan.shanyan_sdk.e.a) objSP;
            } else {
                aVar = null;
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            com.chuanglan.shanyan_sdk.a.vB().a(aVar);
        }
        com.chuanglan.shanyan_sdk.a.vB().a(false, new f() { // from class: com.ximalaya.ting.android.quicklogin.e.2
            @Override // com.chuanglan.shanyan_sdk.d.f
            public void j(int i, String str) {
                d dVar2 = dVar;
                if (dVar2 != null) {
                    if (i == 1000) {
                        dVar2.SR();
                    } else {
                        dVar2.x(i, str);
                    }
                }
            }
        }, new com.chuanglan.shanyan_sdk.d.e() { // from class: com.ximalaya.ting.android.quicklogin.e.3
            @Override // com.chuanglan.shanyan_sdk.d.e
            public void i(int i, String str) {
                d dVar2 = dVar;
                if (dVar2 != null) {
                    if (i == 1000) {
                        dVar2.a((a) new Gson().fromJson(str, OneKeyResponse.class));
                    } else {
                        dVar2.y(i, str);
                    }
                }
            }
        });
    }

    public static void vD() {
        com.chuanglan.shanyan_sdk.a.vB().vD();
    }
}
