package com.ximalaya.ting.android.host.manager.request;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.t;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.httputil.g;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.opensdk.util.m;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import okhttp3.aa;
import okhttp3.ac;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static volatile b chh;
    int count = 0;
    public HashMap<String, String> chi = new HashMap<>();

    private b() {
    }

    public static b XW() {
        if (chh == null) {
            synchronized (b.class) {
                if (chh == null) {
                    chh = new b();
                }
            }
        }
        return chh;
    }

    @SuppressLint({"StaticFieldLeak"})
    public void dL(final Context context) {
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.host.manager.request.b.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                HashMap<String, String> mapLC = m.fr(context).lC("dnsconfig");
                com.ximalaya.ting.android.opensdk.httputil.d.aXk.clear();
                com.ximalaya.ting.android.opensdk.httputil.d.aXk.putAll(mapLC);
                com.sina.util.dnscache.net.b.aXk.clear();
                com.sina.util.dnscache.net.b.aXk.putAll(mapLC);
                b.this.count = 0;
                if (!mapLC.containsKey("dns.ximalaya.com")) {
                    mapLC.put("dns.ximalaya.com", "180.153.255.6");
                }
                b.this.chi = mapLC;
                b.XW().dM(context);
                return null;
            }
        }.o(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"StaticFieldLeak"})
    public void dM(final Context context) {
        this.count++;
        if (this.count > 2) {
            return;
        }
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.host.manager.request.b.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                String str;
                try {
                    if (b.this.count == 1) {
                        str = "http://dns.ximalaya.com/xdns/iplist";
                    } else {
                        str = b.this.count == 2 ? "http://180.153.255.6/xdns/iplist" : null;
                    }
                    aa.a aVarKY = com.ximalaya.ting.android.opensdk.httputil.a.kY(str);
                    aVarKY.bz("Host", "dns.ximalaya.com");
                    com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(aVarKY.aDB(), new g() { // from class: com.ximalaya.ting.android.host.manager.request.b.2.1
                        @Override // com.ximalaya.ting.android.opensdk.httputil.g
                        public void a(ac acVar) {
                            com.ximalaya.ting.android.framework.d.a aVar;
                            try {
                                try {
                                    aVar = (com.ximalaya.ting.android.framework.d.a) new Gson().fromJson(acVar.aDE().string(), com.ximalaya.ting.android.framework.d.a.class);
                                } catch (t e) {
                                    e.printStackTrace();
                                    aVar = null;
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                    aVar = null;
                                }
                                if (aVar == null) {
                                    return;
                                }
                                StringBuilder sb = new StringBuilder();
                                TreeMap treeMap = new TreeMap();
                                for (Map.Entry<String, String> entry : aVar.bvg.entrySet()) {
                                    treeMap.put(entry.getKey(), entry.getValue());
                                }
                                for (Map.Entry<String, String> entry2 : aVar.bvh.entrySet()) {
                                    treeMap.put(entry2.getKey(), entry2.getValue());
                                }
                                for (Map.Entry entry3 : treeMap.entrySet()) {
                                    sb.append((String) entry3.getKey());
                                    sb.append("=");
                                    sb.append((String) entry3.getValue());
                                    sb.append("&");
                                }
                                sb.append("e1996c7d6e0ff0664b28af93a2eeff8f8cae84b2402d158f7bb115b735a1663d");
                                if (!aVar.signature.equals(com.ximalaya.ting.android.opensdk.util.d.lG(sb.toString().toLowerCase()))) {
                                    b.this.dM(context);
                                    return;
                                }
                                b.this.chi.clear();
                                b.this.chi.putAll(aVar.bvg);
                                b.this.chi.putAll(aVar.bvh);
                                try {
                                    for (Map.Entry<String, String> entry4 : b.this.chi.entrySet()) {
                                        if (!TextUtils.isEmpty(entry4.getValue())) {
                                            String[] strArrSplit = entry4.getValue().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                            if (strArrSplit.length > 1) {
                                                List listAsList = Arrays.asList(strArrSplit);
                                                Collections.shuffle(listAsList);
                                                StringBuilder sb2 = new StringBuilder();
                                                Iterator it = listAsList.iterator();
                                                while (it.hasNext()) {
                                                    sb2.append((String) it.next());
                                                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                }
                                                sb2.deleteCharAt(sb2.length() - 1);
                                                b.this.chi.put(entry4.getKey(), sb2.toString());
                                            }
                                        }
                                    }
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                                com.ximalaya.ting.android.opensdk.httputil.d.aXk.clear();
                                com.ximalaya.ting.android.opensdk.httputil.d.aXk.putAll(b.this.chi);
                                com.sina.util.dnscache.net.b.aXk.clear();
                                com.sina.util.dnscache.net.b.aXk.putAll(b.this.chi);
                                m.fr(context).o("dnsconfig", b.this.chi);
                            } catch (Exception e4) {
                                e4.printStackTrace();
                                b.this.dM(context);
                            }
                        }

                        @Override // com.ximalaya.ting.android.opensdk.httputil.g
                        public void s(int i, String str2) {
                            b.this.dM(context);
                        }
                    });
                } catch (Exception unused) {
                    b.this.dM(context);
                }
                return null;
            }
        }.o(new Void[0]);
    }
}
