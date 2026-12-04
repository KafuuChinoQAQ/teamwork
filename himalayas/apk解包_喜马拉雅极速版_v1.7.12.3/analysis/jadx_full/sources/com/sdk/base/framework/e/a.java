package com.sdk.base.framework.e;

import android.content.Context;
import com.coloros.mcssdk.mode.CommandMessage;
import com.sdk.base.framework.b.h;
import com.sdk.base.framework.b.k;
import com.sdk.base.framework.b.l;
import com.sdk.base.framework.bean.AInfo;
import com.sdk.base.framework.bean.DataInfo;
import com.sdk.base.framework.bean.KInfo;
import com.sdk.base.framework.bean.MobileKInfo;
import com.sdk.base.framework.bean.PInfo;
import com.sdk.base.framework.bean.SInfo;
import com.sdk.base.framework.d.e;
import com.sdk.base.framework.d.f;
import com.sdk.base.framework.g.h.g;
import com.sdk.base.module.config.BaseConfig;
import com.sdk.base.module.manager.SDKManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {
    private static final String d = "com.sdk.base.framework.e.a";
    private static final boolean e = f.f3030b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3034b;
    public String c;
    private PInfo f;
    private AInfo g;
    private SInfo h;
    private ArrayList<KInfo> i;
    private com.sdk.base.framework.c.a<T> j;
    private e k;

    public a() {
    }

    public a(Context context, com.sdk.base.framework.c.a<T> aVar, e eVar) {
        this.f3033a = context;
        this.j = aVar;
        this.k = eVar;
    }

    private com.sdk.base.framework.b.f<T> a(String str, String str2, DataInfo dataInfo, ArrayList<File> arrayList, com.sdk.base.framework.c.b<T> bVar, int i, k kVar) {
        DataInfo dataInfo2;
        com.sdk.base.framework.b.f<T> fVar;
        g gVar;
        if (dataInfo == null) {
            try {
                dataInfo2 = new DataInfo();
            } catch (Exception e2) {
                e = e2;
                fVar = null;
                com.sdk.base.framework.g.g.b.b(e.toString());
                a(1, 302002, "网络访问异常");
                com.sdk.base.framework.b.a.c.b(d, e.toString(), Boolean.valueOf(e));
                return fVar;
            }
        } else {
            dataInfo2 = dataInfo;
        }
        TreeMap<String, Object> treeMap = new TreeMap<>();
        String strA = com.sdk.base.framework.g.j.a.a(this.f3033a);
        String strA2 = com.sdk.base.framework.g.j.a.a(16);
        String strA3 = com.sdk.base.framework.g.a.a.a(this.f3033a, BaseConfig.apk);
        String strA4 = com.sdk.base.framework.g.b.a.a(this.f3033a, "public_key");
        if ("/st/api/v1.0/ses".equals(str2)) {
            strA4 = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCgdQaZgBcrXGxxD6F1TVVXAzvbB3xpoyk2AFMNj4vOcDWZoH1b3Mx5aVcEd0BZPZR6Icb8yi8ecMUVChGCRe20O8EQWLh1aCwR8JazNL+koD3Tn6TIwVwjVEQWy9w6DeXxMtQuFBL/jAChJcU7aDwMsSD1jYpdET37aB4p8Lvn2QIDAQAB";
        }
        String str3 = strA4;
        if (com.sdk.base.framework.b.a.c.a(strA3, str3)) {
            a(1, 101004, "ApiKey或PublicKey不能为空");
            return null;
        }
        try {
            if (com.sdk.base.framework.g.a.a.b() >= 23 && !SDKManager.isClosePermission()) {
                com.sdk.base.module.permission.c cVar = new com.sdk.base.module.permission.c(this.f3033a);
                cVar.a("android.permission.READ_PHONE_STATE");
                cVar.a(new b(this));
                cVar.a();
            }
        } catch (Exception e3) {
            com.sdk.base.framework.b.a.c.c(d, "检测到权限申请页面未注册 " + e3.getMessage(), Boolean.valueOf(e));
        }
        String strA5 = a(dataInfo2, strA2);
        try {
            String strB = com.sdk.base.framework.g.i.b.b(str3, strA + strA2);
            treeMap.put("apiKey", strA3);
            treeMap.put(CommandMessage.PARAMS, strA5);
            treeMap.put("paramsKey", strB);
            String strA6 = com.sdk.base.framework.g.k.a.a(strA3, str2, treeMap);
            HashMap<String, Object> map = new HashMap<>(16);
            if (com.sdk.base.framework.b.a.c.b(strA6).booleanValue()) {
                treeMap.put("sign", strA6);
                map.put("sign", strA6);
                map.put("api-protocol", "1.1");
            }
            l lVar = new l();
            lVar.a(kVar.toString());
            lVar.b(str + str2);
            lVar.a(bVar);
            lVar.a(i);
            lVar.a(treeMap);
            lVar.a((ArrayList<File>) null);
            lVar.a(map);
            e eVar = this.k;
            if ("/dro/netm/v1.0/qc".equals(str2)) {
                gVar = g.f3060b;
            } else {
                gVar = "/dro/netm/v1.0/gctcbs".equals(str2) ? g.c : null;
            }
            lVar.a(gVar);
            h hVar = new h(this.f3033a, lVar);
            fVar = new com.sdk.base.framework.b.f<>(hVar);
            try {
                fVar.c(hVar);
            } catch (Exception e4) {
                e = e4;
                com.sdk.base.framework.g.g.b.b(e.toString());
                a(1, 302002, "网络访问异常");
                com.sdk.base.framework.b.a.c.b(d, e.toString(), Boolean.valueOf(e));
            }
            return fVar;
        } catch (Exception e5) {
            a(1, 101006, "公钥出错");
            com.sdk.base.framework.b.a.c.b(d, "公钥出错：" + e5, Boolean.valueOf(e));
            return null;
        }
    }

    private String a(DataInfo dataInfo, String str) {
        String str2;
        try {
            if (this.g == null) {
                this.g = com.sdk.base.framework.d.a.a(this.f3033a);
            }
            if (this.h == null) {
                this.h = com.sdk.base.framework.d.a.a();
            }
            if (this.i == null) {
                this.i = com.sdk.base.framework.d.a.b(this.f3033a);
            }
            ArrayList arrayList = new ArrayList();
            for (KInfo kInfo : this.i) {
                MobileKInfo mobileKInfo = new MobileKInfo();
                mobileKInfo.setCn(kInfo.getCn());
                mobileKInfo.setIc(kInfo.getIc());
                mobileKInfo.setIe(kInfo.getIe());
                mobileKInfo.setIs(kInfo.getIs());
                mobileKInfo.setM(kInfo.getM());
                mobileKInfo.setIdfd(kInfo.isIdfd());
                arrayList.add(mobileKInfo);
            }
            if (this.f == null) {
                this.f = com.sdk.base.framework.d.a.c(this.f3033a);
            }
            str2 = "{app:" + this.g + ",sdk:" + this.h + ",device:" + this.f + ",sim:" + arrayList + ",data:" + dataInfo + "}";
        } catch (Exception e2) {
            com.sdk.base.framework.b.a.c.b(d, e2.toString(), Boolean.valueOf(e));
            str2 = null;
        }
        return com.sdk.base.framework.g.j.a.a(str2, com.sdk.base.framework.g.b.a.b(this.f3033a, f.f3029a), str);
    }

    public final com.sdk.base.framework.b.f<T> a(String str, String str2, DataInfo dataInfo, com.sdk.base.framework.c.b<T> bVar, int i, k kVar) {
        return a(str, str2, dataInfo, null, bVar, 0, kVar);
    }

    public final com.sdk.base.framework.c.b<T> a() {
        return new c(this);
    }

    public final void a(int i, int i2, String str) {
        com.sdk.base.framework.c.a<T> aVar = this.j;
        if (aVar != null) {
            aVar.a(i, i2, str);
            this.j = null;
        }
    }

    public final void a(int i, String str, int i2, T t, String str2) {
        com.sdk.base.framework.c.a<T> aVar = this.j;
        if (aVar != null) {
            aVar.a(i, str, i2, t, str2);
            this.j = null;
        }
    }
}
