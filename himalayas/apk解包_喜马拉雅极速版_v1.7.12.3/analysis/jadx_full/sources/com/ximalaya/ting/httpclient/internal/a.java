package com.ximalaya.ting.httpclient.internal;

import android.content.Context;
import android.util.LruCache;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private b dcL;
    private LruCache<String, com.ximalaya.ting.httpclient.internal.a.a> dcM;

    public a(Context context, int i, int i2) {
        this.dcL = new b(context, i2);
        this.dcM = new LruCache<String, com.ximalaya.ting.httpclient.internal.a.a>(i) { // from class: com.ximalaya.ting.httpclient.internal.a.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int sizeOf(String str, com.ximalaya.ting.httpclient.internal.a.a aVar) {
                return aVar.atD();
            }
        };
    }

    public com.ximalaya.ting.httpclient.internal.a.a a(String str, Map<String, ?> map, Map<String, ?> map2, com.ximalaya.ting.httpclient.a aVar) {
        if (aVar.dbL) {
            return null;
        }
        com.ximalaya.ting.httpclient.internal.a.a aVarMY = this.dcM.get(str);
        if (aVarMY == null) {
            aVarMY = this.dcL.mY(str);
            if (aVarMY == null) {
                return null;
            }
            this.dcM.put(str, aVarMY);
        }
        if (System.currentTimeMillis() - aVarMY.atC() > aVar.dbO * 1000) {
            return null;
        }
        if (!aVar.dbQ.a(map == null ? null : new HashMap(map), aVarMY.getRequestParams() == null ? null : new HashMap(aVarMY.getRequestParams()), map2 == null ? null : new HashMap(map2), aVarMY.getRequestHeaders() == null ? null : new HashMap(aVarMY.getRequestHeaders()))) {
            return null;
        }
        this.dcL.nt(aVarMY.getId());
        return aVarMY;
    }

    public void a(String str, Map<String, ?> map, Map<String, ?> map2, int i, String str2, Map<String, String> map3, com.ximalaya.ting.httpclient.a aVar) {
        if (aVar.dbN) {
            return;
        }
        com.ximalaya.ting.httpclient.internal.a.a aVar2 = this.dcM.get(str);
        if (aVar2 == null) {
            aVar2 = new com.ximalaya.ting.httpclient.internal.a.a();
            this.dcM.put(str, aVar2);
        }
        aVar2.setUrl(str);
        aVar2.U(map);
        aVar2.V(map2);
        aVar2.setResponseCode(i);
        aVar2.mT(str2);
        aVar2.setResponseHeaders(map3);
        aVar2.bu(System.currentTimeMillis());
        if (aVar.dbM) {
            return;
        }
        this.dcL.a(aVar2);
    }

    public com.ximalaya.ting.httpclient.internal.a.a mX(String str) {
        com.ximalaya.ting.httpclient.internal.a.a aVarMY = this.dcM.get(str);
        if (aVarMY == null && (aVarMY = this.dcL.mY(str)) != null) {
            this.dcM.put(str, aVarMY);
        }
        return aVarMY;
    }
}
