package com.ximalaya.ting.android.configurecenter;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.h;
import com.google.gson.n;
import com.ximalaya.ting.android.configurecenter.base.ICreateSignature;
import com.ximalaya.ting.android.configurecenter.base.IRequest;
import com.ximalaya.ting.httpclient.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c implements IRequest {
    private ICreateSignature bpc;
    private d.c bpd;
    private android.support.v4.f.a<String, com.ximalaya.ting.android.configurecenter.b.e> groups;
    private long lastUpdateTime;

    public c(d.c cVar) {
        this.bpd = cVar;
    }

    public void a(ICreateSignature iCreateSignature) {
        this.bpc = iCreateSignature;
    }

    public void update(final Context context, final String... strArr) {
        AsyncTask.execute(new Runnable() { // from class: com.ximalaya.ting.android.configurecenter.c.1
            @Override // java.lang.Runnable
            public void run() {
                c.this.c(context, strArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Context context, String... strArr) {
        android.support.v4.f.a<String, com.ximalaya.ting.android.configurecenter.b.e> aVarBB = bB(context);
        if (aVarBB != null) {
            synchronized (this) {
                this.groups = aVarBB;
            }
        }
        d(context, strArr);
    }

    private android.support.v4.f.a<String, com.ximalaya.ting.android.configurecenter.b.e> bB(Context context) {
        String strX = b.X(context, "TINGMAIN_KEY_GROUP_SETTINGS_NEW");
        if (!TextUtils.isEmpty(strX)) {
            try {
                return (android.support.v4.f.a) new Gson().fromJson(strX, new com.google.gson.c.a<android.support.v4.f.a<String, com.ximalaya.ting.android.configurecenter.b.e>>() { // from class: com.ximalaya.ting.android.configurecenter.c.2
                }.getType());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private void d(Context context, String... strArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList(Arrays.asList(strArr));
        h hVar = new h();
        android.support.v4.f.a<String, com.ximalaya.ting.android.configurecenter.b.e> aVar = this.groups;
        if (aVar != null) {
            for (Map.Entry<String, com.ximalaya.ting.android.configurecenter.b.e> entry : aVar.entrySet()) {
                arrayList.add(entry.getKey());
                arrayList2.remove(entry.getKey());
                com.ximalaya.ting.android.configurecenter.b.e value = entry.getValue();
                if (value != null) {
                    n nVar = new n();
                    nVar.r(com.ximalaya.ting.android.host.xdcs.a.b.CHAT_GROUP_NAME, entry.getKey());
                    nVar.a(com.ximalaya.ting.android.hybridview.e.a.cHK, Integer.valueOf(value.version));
                    hVar.a(nVar);
                }
            }
        }
        for (String str : arrayList2) {
            n nVar2 = new n();
            nVar2.r(com.ximalaya.ting.android.host.xdcs.a.b.CHAT_GROUP_NAME, str);
            nVar2.a(com.ximalaya.ting.android.hybridview.e.a.cHK, (Number) 0);
            hVar.a(nVar2);
            arrayList.add(str);
        }
        b(context, hVar.toString(), arrayList);
    }

    private void b(final Context context, String str, List<String> list) {
        if (this.bpc == null) {
            return;
        }
        String strF = e.F(list);
        if (TextUtils.isEmpty(strF)) {
            return;
        }
        Map<String, String> requestParams = this.bpc.getRequestParams();
        requestParams.put("groupNames", strF);
        requestParams.put("ts", "" + System.currentTimeMillis());
        requestParams.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, this.bpc.createSignature(this.bpc.getCommonSignatureElement()));
        com.ximalaya.ting.httpclient.d.atu().mU(f.q(requestParams)).a(k.atA()).S(this.bpc.getRequestHeader()).T(requestParams).mV(str).b(new com.ximalaya.ting.httpclient.c() { // from class: com.ximalaya.ting.android.configurecenter.c.3
            @Override // com.ximalaya.ting.httpclient.c
            protected void d(int i, Object obj) {
                c.this.lastUpdateTime = System.currentTimeMillis();
                if (obj instanceof String) {
                    c.this.aa(context, (String) obj);
                }
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void e(int i, Object obj) {
                c.this.lastUpdateTime = System.currentTimeMillis();
                if (c.this.bpd != null) {
                    c.this.bpd.cC(false);
                }
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void i(Exception exc) {
                c.this.lastUpdateTime = System.currentTimeMillis();
                if (c.this.bpd != null) {
                    c.this.bpd.cC(false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aa(Context context, String str) {
        android.support.v4.f.a<String, com.ximalaya.ting.android.configurecenter.b.e> aVarBB = bB(context);
        if (aVarBB == null) {
            aVarBB = new android.support.v4.f.a<>();
        }
        com.ximalaya.ting.android.configurecenter.b.d batchDiffData = com.ximalaya.ting.android.configurecenter.b.c.parseBatchDiffData(str, this.bpc);
        if (batchDiffData == null) {
            return;
        }
        boolean zMergeCacheAndLocal = false;
        try {
            zMergeCacheAndLocal = com.ximalaya.ting.android.configurecenter.b.c.mergeCacheAndLocal(batchDiffData, aVarBB);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (zMergeCacheAndLocal) {
            try {
                synchronized (this) {
                    this.groups = aVarBB;
                }
                b.l(context, "TINGMAIN_KEY_GROUP_SETTINGS_NEW", new Gson().toJson(this.groups));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        Hs();
    }

    void clearCache(Context context) {
        b.Y(context, "TINGMAIN_KEY_GROUP_SETTINGS_NEW");
    }

    private void Hs() {
        d.c cVar = this.bpd;
        if (cVar != null) {
            cVar.cC(true);
        }
    }

    public synchronized com.ximalaya.ting.android.configurecenter.b.f I(String str, String str2) {
        if (str2 == null || str == null) {
            return null;
        }
        if (this.groups == null) {
            return null;
        }
        com.ximalaya.ting.android.configurecenter.b.e eVar = this.groups.get(str);
        if (eVar != null && eVar.items != null) {
            for (com.ximalaya.ting.android.configurecenter.b.f fVar : eVar.items) {
                if (str2.equals(fVar.name)) {
                    return fVar;
                }
            }
            return null;
        }
        return null;
    }

    void e(Context context, String[] strArr) {
        android.support.v4.f.a<String, com.ximalaya.ting.android.configurecenter.b.e> aVar = this.groups;
        if (aVar != null && aVar.size() > 0) {
            d(context, strArr);
        } else {
            update(context, strArr);
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IRequest
    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    boolean Ht() {
        return this.groups != null;
    }
}
