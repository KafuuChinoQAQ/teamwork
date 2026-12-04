package com.chuanglan.shanyan_sdk.e;

import android.content.Context;
import android.os.Build;
import com.vivo.push.util.VivoPushException;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o {
    private static volatile o aJx;
    private Long aJA;
    private com.chuanglan.shanyan_sdk.a.c aJy;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2463b;
    private String c;
    private List<m> e;
    private List<n> f;
    private boolean h = false;
    private int i = VivoPushException.REASON_CODE_ACCESS;
    private int j = 1;
    private ExecutorService aJz = Executors.newSingleThreadExecutor();

    private void a(final m mVar, final boolean z) {
        if (com.chuanglan.shanyan_sdk.b.v) {
            this.aJz.execute(new Runnable() { // from class: com.chuanglan.shanyan_sdk.e.o.1
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    try {
                        if (o.this.aJy == null) {
                            o.this.aJy = new com.chuanglan.shanyan_sdk.a.c(o.this.f2463b);
                        }
                        if (("4".equals(mVar.l) && "4".equals(mVar.m)) || (("4".equals(mVar.l) && com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(mVar.q)) || (Event.VALUE_TYPE_SOURCE_MODULE.equals(mVar.l) && com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(mVar.q) && !"1031".equals(mVar.r)))) {
                            com.chuanglan.shanyan_sdk.c.q.a(o.this.f2463b, "uuid", new String());
                        }
                        n nVar = new n();
                        nVar.f2462b = s.wO().e();
                        nVar.c = com.chuanglan.shanyan_sdk.c.g.a(o.this.f2463b);
                        nVar.d = com.chuanglan.shanyan_sdk.c.g.c(o.this.f2463b);
                        nVar.e = com.chuanglan.shanyan_sdk.c.m.a(o.this.f2463b);
                        nVar.f = "2";
                        nVar.g = Build.MODEL;
                        nVar.h = Build.BRAND;
                        nVar.f2461a = com.chuanglan.shanyan_sdk.c.b.a(nVar.f2462b + nVar.c + nVar.d + nVar.e);
                        mVar.f2459a = nVar.f2461a;
                        com.chuanglan.shanyan_sdk.c.q.a(o.this.f2463b, "DID", nVar.f2461a);
                        mVar.w = com.chuanglan.shanyan_sdk.c.b.a(mVar.f2459a + mVar.f2460b + mVar.c + mVar.d + mVar.f + mVar.l + mVar.m + mVar.r + mVar.s + mVar.t + mVar.u);
                        if (((Long) com.chuanglan.shanyan_sdk.c.q.b(o.this.f2463b, "reportTimestart", 1L)).longValue() == 1) {
                            com.chuanglan.shanyan_sdk.c.q.a(o.this.f2463b, "reportTimestart", Long.valueOf(System.currentTimeMillis()));
                        }
                        Long l = (Long) com.chuanglan.shanyan_sdk.c.q.b(o.this.f2463b, "reportFlag", 600L);
                        if (l.longValue() == -1) {
                            return;
                        }
                        if (l.longValue() == 0) {
                            o.this.a(nVar, mVar);
                            return;
                        }
                        o.this.aJy.a(nVar);
                        o.this.aJy.a(mVar, z);
                        if (("4".equals(mVar.l) && "4".equals(mVar.m)) || (("4".equals(mVar.l) && com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(mVar.q)) || "11".equals(mVar.m) || System.currentTimeMillis() > ((Long) com.chuanglan.shanyan_sdk.c.q.b(o.this.f2463b, "reportTimestart", -1L)).longValue() + (l.longValue() * 1000))) {
                            o.this.aJA = (Long) com.chuanglan.shanyan_sdk.c.q.b(o.this.f2463b, "reportCount", 100L);
                            if (o.this.aJy.b() > 0) {
                                o.this.j = (int) Math.ceil(o.this.aJy.b() / o.this.aJA.longValue());
                                o.this.b();
                                o.this.h = false;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(n nVar, m mVar) {
        try {
            this.e = new ArrayList();
            this.e.add(mVar);
            this.f = new ArrayList();
            this.f.add(nVar);
            JSONArray jSONArrayS = com.chuanglan.shanyan_sdk.c.b.s(this.e);
            JSONArray jSONArrayB = com.chuanglan.shanyan_sdk.c.b.b(this.f);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray("[\"DID\", \"telcom\", \"sdkMode\", \"osVersion\", \"romVersion\", \"sdkVersion\", \"uuid\", \"ip\", \"network\", \"dbm\",\"wifidbm\", \"processName\", \"method\", \"beginTime\", \"costTime\", \"stepTime\", \"status\", \"resCode\", \"resDesc\", \"innerCode\", \"innerDesc\", \"count\", \"sid\"]");
            JSONArray jSONArray2 = new JSONArray("[\"DID\", \"IMEI\", \"IMSI\", \"ICCID\", \"MAC\", \"appPlatform\", \"device\", \"deviceName\"]");
            jSONObject.put("body", jSONArrayS);
            jSONObject.put("bodyTitle", jSONArray);
            jSONObject.put("header", jSONArrayB);
            jSONObject.put("headerTitle", jSONArray2);
            if (jSONArrayS == null || jSONArrayB == null || jSONArrayS.length() == 0 || jSONArrayB.length() == 0) {
                return;
            }
            a(jSONObject.toString(), false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final boolean z) {
        if (com.chuanglan.shanyan_sdk.c.q.b(this.f2463b, "reportMax", Integer.valueOf(VivoPushException.REASON_CODE_ACCESS)) != null) {
            this.i = ((Integer) com.chuanglan.shanyan_sdk.c.q.b(this.f2463b, "reportMax", Integer.valueOf(VivoPushException.REASON_CODE_ACCESS))).intValue();
        } else {
            this.i = VivoPushException.REASON_CODE_ACCESS;
        }
        String str2 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.f2463b, com.ximalaya.ting.android.hybridview.e.a.a.cIc, "");
        if (!com.chuanglan.shanyan_sdk.c.f.b(str2)) {
            str2 = this.c;
        }
        String str3 = str2;
        String str4 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.f2463b, "pks", "0MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAJaqWkyQhbQ6EbYBFaxhfblDc3wmzSV27D/CncV6b1dG9DW/9rPqKLP9TvpcxA8OTgQR/WZ1YKwtcHJurR83spkCAwEAAQ==");
        String strA = com.chuanglan.shanyan_sdk.c.d.a();
        String strA2 = p.a(this.f2463b);
        String strB = p.b(this.f2463b);
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIc, str3);
        map.put("randoms", strA);
        map.put("packageName", strA2);
        map.put("packageSign", strB);
        String strD = com.chuanglan.shanyan_sdk.c.b.d(map, com.chuanglan.shanyan_sdk.c.b.a(str3));
        if (com.chuanglan.shanyan_sdk.c.f.b(str3)) {
            new com.chuanglan.shanyan_sdk.b.a("https://ulflash.253.com/flash/fdr/v3", this.f2463b).a(com.chuanglan.shanyan_sdk.b.g.vF().a(str3, strA, str, strD, strA2, strB), new com.chuanglan.shanyan_sdk.b.e() { // from class: com.chuanglan.shanyan_sdk.e.o.2
                @Override // com.chuanglan.shanyan_sdk.b.e
                public void a(String str5) throws Throwable {
                    o oVar;
                    try {
                        if (com.chuanglan.shanyan_sdk.c.f.b(str5)) {
                            if (new JSONObject(str5).optInt("retCode") == 0) {
                                if (z) {
                                    o.this.aJy.a(o.this.aJy.c());
                                    o.e(o.this);
                                    if (o.this.j > 0) {
                                        o.this.b();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (!z) {
                                return;
                            } else {
                                oVar = o.this;
                            }
                        } else if (!z) {
                            return;
                        } else {
                            oVar = o.this;
                        }
                        oVar.c();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        if (z) {
                            o.this.c();
                        }
                    }
                }

                @Override // com.chuanglan.shanyan_sdk.b.b
                public void a(String str5, String str6) throws Throwable {
                    try {
                        if (!o.this.h) {
                            o.this.h = true;
                            o.this.a(str, z);
                        } else if (z) {
                            o.this.c();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }, true, str4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            com.chuanglan.shanyan_sdk.c.q.a(this.f2463b, "reportTimestart", Long.valueOf(System.currentTimeMillis()));
            this.e = new ArrayList();
            this.e.addAll(this.aJy.a(String.valueOf((Long) com.chuanglan.shanyan_sdk.c.q.b(this.f2463b, "reportCount", 100L))));
            this.f = new ArrayList();
            this.f.addAll(this.aJy.a());
            JSONArray jSONArrayS = com.chuanglan.shanyan_sdk.c.b.s(this.e);
            JSONArray jSONArrayB = com.chuanglan.shanyan_sdk.c.b.b(this.f);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray("[\"DID\", \"telcom\", \"sdkMode\", \"osVersion\", \"romVersion\", \"sdkVersion\", \"uuid\", \"ip\", \"network\", \"dbm\",\"wifidbm\", \"processName\", \"method\", \"beginTime\", \"costTime\",\"stepTime\", \"status\", \"resCode\", \"resDesc\", \"innerCode\", \"innerDesc\", \"count\", \"sid\"]");
            JSONArray jSONArray2 = new JSONArray("[\"DID\", \"IMEI\", \"IMSI\", \"ICCID\", \"MAC\", \"appPlatform\", \"device\", \"deviceName\"]");
            jSONObject.put("body", jSONArrayS);
            jSONObject.put("bodyTitle", jSONArray);
            jSONObject.put("header", jSONArrayB);
            jSONObject.put("headerTitle", jSONArray2);
            if (jSONArrayS == null || jSONArrayB == null || jSONArrayS.length() == 0 || jSONArrayB.length() == 0) {
                return;
            }
            a(jSONObject.toString(), true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() throws Throwable {
        try {
            if (this.aJy.a(this.i)) {
                double d = this.i;
                Double.isNaN(d);
                this.aJy.a(String.valueOf((int) (d * 0.1d)));
                this.aJy.a(this.aJy.c());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static /* synthetic */ int e(o oVar) {
        int i = oVar.j;
        oVar.j = i - 1;
        return i;
    }

    public static o wL() {
        if (aJx == null) {
            synchronized (o.class) {
                if (aJx == null) {
                    aJx = new o();
                }
            }
        }
        return aJx;
    }

    public void a(int i, int i2, String str, String str2, String str3, String str4, long j, long j2, String str5, String str6, boolean z, boolean z2) {
        try {
            m mVar = new m();
            mVar.f2460b = com.chuanglan.shanyan_sdk.c.g.d(this.f2463b);
            mVar.c = "JC";
            mVar.d = Build.VERSION.RELEASE;
            String strI = com.chuanglan.shanyan_sdk.c.p.i();
            if (!com.chuanglan.shanyan_sdk.c.f.b(strI)) {
                strI = com.chuanglan.shanyan_sdk.c.g.c();
            }
            mVar.e = strI;
            mVar.f = "2.3.0.0";
            mVar.g = z ? "" : (String) com.chuanglan.shanyan_sdk.c.q.b(this.f2463b, "uuid", "");
            mVar.h = com.chuanglan.shanyan_sdk.c.g.b(this.f2463b);
            mVar.i = s.wO().b();
            mVar.j = String.valueOf(s.wO().d());
            mVar.k = String.valueOf(s.wO().c());
            mVar.l = String.valueOf(i2);
            mVar.m = String.valueOf(str);
            mVar.n = str4;
            mVar.o = j;
            mVar.p = j2;
            mVar.q = String.valueOf(str2);
            mVar.r = String.valueOf(i);
            mVar.s = str3;
            mVar.t = str5;
            mVar.u = str6;
            mVar.v = 1;
            if (!"check_error".equals(str6) && !"cache".equals(str6) && i != 1011) {
                mVar.u = str3;
                mVar.s = str6;
            }
            if (i != 1032) {
                if ("1".equals(str) && com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(str2) && i2 != 3) {
                    wL().a(mVar, true);
                } else {
                    wL().a(mVar, z2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(Context context, String str) {
        this.f2463b = context;
        this.c = str;
    }
}
