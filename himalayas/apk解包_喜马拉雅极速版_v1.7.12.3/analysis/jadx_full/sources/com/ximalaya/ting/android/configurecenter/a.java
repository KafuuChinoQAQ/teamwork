package com.ximalaya.ting.android.configurecenter;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.configurecenter.b.g;
import com.ximalaya.ting.android.configurecenter.base.ICreateSignature;
import com.ximalaya.ting.android.configurecenter.base.IRequest;
import com.ximalaya.ting.httpclient.k;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a implements IRequest {
    private ICreateSignature bpc;
    private d.c bpd;
    private long lastUpdateTime;
    private List<g> plans;

    public a(d.c cVar) {
        this.bpd = cVar;
    }

    public void a(ICreateSignature iCreateSignature) {
        this.bpc = iCreateSignature;
    }

    public void bu(final Context context) {
        ICreateSignature iCreateSignature = this.bpc;
        if (iCreateSignature == null) {
            return;
        }
        Map<String, String> requestHeader = iCreateSignature.getRequestHeader();
        HashMap map = new HashMap();
        map.put("ts", System.currentTimeMillis() + "");
        com.ximalaya.ting.httpclient.d.atu().mU(f.HA()).T(map).S(requestHeader).a(k.atA()).a(new com.ximalaya.ting.httpclient.c() { // from class: com.ximalaya.ting.android.configurecenter.a.1
            @Override // com.ximalaya.ting.httpclient.c
            protected void e(int i, Object obj) {
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void i(Exception exc) {
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void d(int i, Object obj) {
                a.this.saveAbTestCookie(context, this.headers);
            }
        });
    }

    public void bv(final Context context) {
        AsyncTask.execute(new Runnable() { // from class: com.ximalaya.ting.android.configurecenter.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.h(context, true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(Context context, boolean z) {
        List<g> list = this.plans;
        List<g> list2 = null;
        if (list == null || list.size() == 0) {
            String strX = b.X(context, "abtest_plans");
            g.MAX_ID = b.Z(context, "max_plan_id");
            if (!TextUtils.isEmpty(strX)) {
                try {
                    list2 = (List) new Gson().fromJson(strX, new com.google.gson.c.a<ArrayList<g>>() { // from class: com.ximalaya.ting.android.configurecenter.a.3
                    }.getType());
                } catch (Exception unused) {
                }
            }
        }
        synchronized (this) {
            try {
                if (list2 == null) {
                    if (this.plans != null) {
                        this.plans.clear();
                        clearCache(context);
                    }
                } else {
                    this.plans = list2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            bw(context);
        } else {
            bx(context);
        }
    }

    private void bw(final Context context) {
        Map<String, String> requestParams = this.bpc.getRequestParams();
        Map<String, String> commonSignatureElement = this.bpc.getCommonSignatureElement();
        commonSignatureElement.putAll(requestParams);
        requestParams.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, this.bpc.createSignature(commonSignatureElement));
        com.ximalaya.ting.httpclient.d.atu().mU(f.r(requestParams)).S(this.bpc.getRequestHeader()).a(k.atA()).b(new com.ximalaya.ting.httpclient.c() { // from class: com.ximalaya.ting.android.configurecenter.a.4
            @Override // com.ximalaya.ting.httpclient.c
            protected void d(int i, Object obj) {
                a.this.lastUpdateTime = System.currentTimeMillis();
                if (obj instanceof String) {
                    a.this.U(context, (String) obj);
                }
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void e(int i, Object obj) {
                a.this.lastUpdateTime = System.currentTimeMillis();
                if (a.this.bpd != null) {
                    a.this.bpd.cC(false);
                }
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void i(Exception exc) {
                a.this.lastUpdateTime = System.currentTimeMillis();
                if (a.this.bpd != null) {
                    a.this.bpd.cC(false);
                }
            }
        });
    }

    private void bx(final Context context) {
        Map<String, String> requestParams = this.bpc.getRequestParams();
        requestParams.put("ts", System.currentTimeMillis() + "");
        requestParams.put("clientId", g.MAX_ID + "");
        Map<String, String> commonSignatureElement = this.bpc.getCommonSignatureElement();
        commonSignatureElement.putAll(requestParams);
        requestParams.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, this.bpc.createSignature(commonSignatureElement));
        com.ximalaya.ting.httpclient.d.atu().mU(f.HB()).S(this.bpc.getRequestHeader()).T(requestParams).a(k.atA()).a(new com.ximalaya.ting.httpclient.c() { // from class: com.ximalaya.ting.android.configurecenter.a.5
            @Override // com.ximalaya.ting.httpclient.c
            protected void d(int i, Object obj) {
                a.this.lastUpdateTime = System.currentTimeMillis();
                if (obj instanceof String) {
                    a.this.V(context, (String) obj);
                }
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void e(int i, Object obj) {
                a.this.lastUpdateTime = System.currentTimeMillis();
                if (a.this.bpd != null) {
                    a.this.bpd.cC(false);
                }
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void i(Exception exc) {
                a.this.lastUpdateTime = System.currentTimeMillis();
                if (a.this.bpd != null) {
                    a.this.bpd.cC(false);
                }
            }
        });
    }

    void by(Context context) {
        List<g> list = this.plans;
        if (list != null && list.size() != 0) {
            bw(context);
        } else {
            bv(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(Context context, String str) {
        if (str == null) {
            Hs();
            return;
        }
        List<g> abSyncData = com.ximalaya.ting.android.configurecenter.b.a.parseAbSyncData(str, this.bpc);
        if (abSyncData == null) {
            Hs();
            return;
        }
        synchronized (this) {
            this.plans = abSyncData;
        }
        W(context, Hq());
        bz(context);
        Hs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void V(Context context, String str) {
        if (str == null) {
            Hs();
            return;
        }
        List<g> abData = com.ximalaya.ting.android.configurecenter.b.a.parseAbData(str, this.bpc);
        if (abData == null) {
            Hs();
            return;
        }
        synchronized (this) {
            if (this.plans == null || this.plans.size() == 0) {
                this.plans = new ArrayList();
                this.plans.addAll(abData);
            } else {
                ArrayList arrayList = new ArrayList();
                for (g gVar : abData) {
                    boolean z = false;
                    for (g gVar2 : this.plans) {
                        if (gVar.name.equals(gVar2.name)) {
                            if ((gVar.isOn() && !gVar2.isOn()) || (gVar.isOn() && gVar2.isOn() && gVar.bucketId != gVar2.bucketId) || (!gVar.isOn() && gVar2.isOn())) {
                                gVar2.update(gVar);
                            }
                            z = true;
                        }
                    }
                    if (!z && gVar.isOn()) {
                        arrayList.add(gVar);
                    }
                }
                if (arrayList.size() > 0) {
                    this.plans.addAll(arrayList);
                }
            }
        }
        W(context, Hq());
        bz(context);
        Hs();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized String Hq() {
        if (this.plans == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int size = this.plans.size() - 1; size >= 0; size--) {
            g gVar = this.plans.get(size);
            if (gVar.isOn()) {
                if (!sb.toString().contains(gVar.bucketId + "") && (i = i + 1) <= 50) {
                    sb.append(gVar.bucketId);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            } else {
                this.plans.remove(size);
            }
        }
        if (sb.length() > 1) {
            return sb.substring(0, sb.length() - 1);
        }
        return sb.toString();
    }

    private synchronized void W(Context context, String str) {
        String strEncode;
        if (TextUtils.isEmpty(str)) {
            b.l(context, "save_abtest_bucketids", null);
        } else {
            try {
                strEncode = URLEncoder.encode(str, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                strEncode = "";
            }
            b.l(context, "save_abtest_bucketids", "x-abtest-bucketIds=" + strEncode);
        }
    }

    private synchronized void bz(Context context) {
        if (this.plans == null) {
            return;
        }
        g.MAX_ID = Hr();
        b.l(context, "abtest_plans", new Gson().toJson(this.plans));
        b.c(context, "max_plan_id", g.MAX_ID);
    }

    private int Hr() {
        List<g> list = this.plans;
        int i = 0;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        for (g gVar : this.plans) {
            if (gVar.id > i) {
                i = gVar.id;
            }
        }
        return i;
    }

    public void saveAbTestCookie(Context context, List<String> list) {
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str.contains("x-mulehorse-bucketIds")) {
                for (String strSubstring : str.split(";")) {
                    if (strSubstring.startsWith("x-mulehorse-bucketIds")) {
                        if (strSubstring.length() >= 300) {
                            strSubstring = strSubstring.substring(0, 300);
                        }
                        b.l(context, "x_mulehorse_bucketIds", strSubstring);
                        return;
                    }
                }
                return;
            }
        }
    }

    public void saveAbTestCookie(Context context, Map<String, String> map) {
        String str;
        if (map == null || (str = map.get("Set-Cookie")) == null || !str.contains("x-mulehorse-bucketIds")) {
            return;
        }
        for (String strSubstring : str.split(";")) {
            if (strSubstring.startsWith("x-mulehorse-bucketIds")) {
                if (strSubstring.length() >= 300) {
                    strSubstring = strSubstring.substring(0, 300);
                }
                b.l(context, "x_mulehorse_bucketIds", strSubstring);
                return;
            }
        }
    }

    synchronized String H(String str, String str2) throws Exception {
        if (str == null || str2 == null) {
            return null;
        }
        if (this.plans != null && this.plans.size() > 0) {
            String str3 = str + "&" + str2;
            for (g gVar : this.plans) {
                if (gVar.action != null && gVar.action.payload != null) {
                    for (Map.Entry<String, String> entry : gVar.action.payload.entrySet()) {
                        if (str3.equals(entry.getKey())) {
                            return entry.getValue();
                        }
                    }
                }
            }
            return null;
        }
        return null;
    }

    String getXABTestBucketIds(Context context) {
        String strX = b.X(context, "save_abtest_bucketids");
        if (strX == null || strX.length() <= 300) {
            return strX;
        }
        clearCache(context);
        return null;
    }

    String getAbTestCookie(Context context) {
        String strX = b.X(context, "x_mulehorse_bucketIds");
        if (strX == null || strX.length() <= 300) {
            return strX;
        }
        clearCache(context);
        return null;
    }

    void clearCache(Context context) {
        b.Y(context, "abtest_plans");
        b.Y(context, "save_abtest_bucketids");
        b.Y(context, "max_plan_id");
        b.Y(context, "x_mulehorse_bucketIds");
    }

    private void Hs() {
        d.c cVar = this.bpd;
        if (cVar != null) {
            cVar.cC(true);
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IRequest
    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }
}
