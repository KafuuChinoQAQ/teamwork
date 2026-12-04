package com.alipay.sdk.h;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.i.d;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static b aBT;
    private static Context i;
    private String j;
    private String k;
    private long l;
    private String m;
    private String n;
    private boolean p = false;

    private void o() {
    }

    public static synchronized b ag(Context context) {
        if (aBT == null) {
            d.b("TidStorage", "getInstance");
            aBT = new b();
        }
        if (i == null) {
            aBT.b(context);
        }
        return aBT;
    }

    private void b(Context context) throws Throwable {
        if (context != null) {
            d.b("TidStorage", "TidStorage.initialize context != null");
            i = context.getApplicationContext();
        }
        if (this.p) {
            return;
        }
        this.p = true;
        k();
        l();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.alipay.sdk.h.a] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void k() throws Throwable {
        com.alipay.sdk.h.a aVar;
        Throwable th;
        com.alipay.sdk.h.a aVar2;
        com.alipay.sdk.h.a aVar3;
        Context context = i;
        if (context == null) {
            return;
        }
        com.alipay.sdk.h.a aVar4 = "upgraded_from_db";
        if (a.j("alipay_tid_storage", "upgraded_from_db")) {
            d.b("TidStorage", "transferTidFromOldDb: already migrated. returning");
            return;
        }
        try {
            try {
                d.b("TidStorage", "transferTidFromOldDb: tid from db: ");
                aVar = new com.alipay.sdk.h.a(context);
                try {
                    String strB = com.alipay.sdk.i.b.ah(context).b();
                    String strA = com.alipay.sdk.i.b.ah(context).a();
                    String strA2 = aVar.a(strB, strA);
                    String strB2 = aVar.b(strB, strA);
                    aVar4 = aVar;
                    if (!TextUtils.isEmpty(strA2)) {
                        aVar4 = aVar;
                        if (!TextUtils.isEmpty(strB2)) {
                            d.b("TidStorage", "transferTidFromOldDb: tid from db is " + strA2 + ", " + strB2);
                            a(strA2, strB2);
                            aVar4 = aVar;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    d.a(th);
                    aVar4 = aVar;
                    aVar2 = aVar;
                    if (aVar != null) {
                    }
                    try {
                        d.b("TidStorage", "transferTidFromOldDb: removing database table");
                        aVar3 = new com.alipay.sdk.h.a(context);
                        aVar3.a();
                        aVar3.close();
                        a.b("alipay_tid_storage", "upgraded_from_db", "updated", false);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                if (aVar4 != 0) {
                    aVar4.close();
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            aVar4 = 0;
            if (aVar4 != 0) {
                aVar4.close();
            }
            throw th;
        }
        aVar4.close();
        aVar2 = aVar4;
        try {
            d.b("TidStorage", "transferTidFromOldDb: removing database table");
            aVar3 = new com.alipay.sdk.h.a(context);
            try {
                aVar3.a();
                aVar3.close();
            } catch (Throwable th6) {
                th = th6;
                aVar2 = aVar3;
                if (aVar2 != 0) {
                    aVar2.close();
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        a.b("alipay_tid_storage", "upgraded_from_db", "updated", false);
    }

    public String a() {
        d.b("TidStorage", "TidStorage.getTid " + this.j);
        return this.j;
    }

    public String b() {
        d.b("TidStorage", "TidStorage.getClientKey " + this.k);
        return this.k;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
    private void l() {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        String str = null;
        try {
            String strB = a.b("alipay_tid_storage", "tidinfo", true);
            if (TextUtils.isEmpty(strB)) {
                strOptString4 = null;
                strOptString2 = null;
                strOptString3 = null;
            } else {
                JSONObject jSONObject = new JSONObject(strB);
                strOptString = jSONObject.optString("tid", "");
                try {
                    strOptString2 = jSONObject.optString("client_key", "");
                    try {
                        lValueOf = Long.valueOf(jSONObject.optLong(com.ximalaya.ting.android.hybridview.e.a.a.cIf, System.currentTimeMillis()));
                        strOptString3 = jSONObject.optString("vimei", "");
                        try {
                            strOptString4 = jSONObject.optString("vimsi", "");
                            str = strOptString;
                        } catch (Exception e) {
                            e = e;
                            d.a(e);
                            String str2 = strOptString;
                            strOptString4 = null;
                            str = str2;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        strOptString3 = null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    strOptString2 = null;
                    strOptString3 = strOptString2;
                    d.a(e);
                    String str3 = strOptString;
                    strOptString4 = null;
                    str = str3;
                    d.b("TidStorage", "TidStorage.load " + str + " " + strOptString2 + " " + lValueOf + " " + strOptString3 + " " + strOptString4);
                    if (d(str, strOptString2, strOptString3, strOptString4)) {
                        m();
                        return;
                    }
                    this.j = str;
                    this.k = strOptString2;
                    this.l = lValueOf.longValue();
                    this.m = strOptString3;
                    this.n = strOptString4;
                }
            }
        } catch (Exception e4) {
            e = e4;
            strOptString = null;
            strOptString2 = null;
        }
        d.b("TidStorage", "TidStorage.load " + str + " " + strOptString2 + " " + lValueOf + " " + strOptString3 + " " + strOptString4);
        if (d(str, strOptString2, strOptString3, strOptString4)) {
            m();
            return;
        }
        this.j = str;
        this.k = strOptString2;
        this.l = lValueOf.longValue();
        this.m = strOptString3;
        this.n = strOptString4;
    }

    private boolean d(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    private void m() {
        this.j = "";
        this.k = f();
        this.l = System.currentTimeMillis();
        this.m = n();
        this.n = n();
        a.b("alipay_tid_storage", "tidinfo");
    }

    private String n() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(9000) + 1000);
    }

    public String f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    public void a(String str, String str2) {
        d.b("TidStorage", "TidStorage.save " + ("tid=" + str + ",clientKey=" + str2));
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.j = str;
        this.k = str2;
        this.l = System.currentTimeMillis();
        p();
        o();
    }

    private void p() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.j);
            jSONObject.put("client_key", this.k);
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, this.l);
            jSONObject.put("vimei", this.m);
            jSONObject.put("vimsi", this.n);
            a.b("alipay_tid_storage", "tidinfo", jSONObject.toString(), true);
        } catch (Exception e) {
            d.a(e);
        }
    }

    public static class a {
        private static String a() {
            return "!@#23457";
        }

        public static void b(String str, String str2) {
            if (b.i == null) {
                return;
            }
            b.i.getSharedPreferences(str, 0).edit().remove(str2).apply();
        }

        public static boolean j(String str, String str2) {
            if (b.i == null) {
                return false;
            }
            return b.i.getSharedPreferences(str, 0).contains(str2);
        }

        public static String b(String str, String str2, boolean z) {
            String strB;
            if (b.i == null) {
                return null;
            }
            String string = b.i.getSharedPreferences(str, 0).getString(str2, null);
            if (TextUtils.isEmpty(string) || !z) {
                strB = string;
            } else {
                String strB2 = b();
                strB = com.alipay.sdk.c.b.b(string, strB2);
                if (TextUtils.isEmpty(strB)) {
                    strB = com.alipay.sdk.c.b.b(string, a());
                    if (!TextUtils.isEmpty(strB)) {
                        b(str, str2, strB, true);
                    }
                }
                if (TextUtils.isEmpty(strB)) {
                    String.format("LocalPreference::getLocalPreferences failed %s，%s", string, strB2);
                    d.b("TidStorage", "TidStorage.save LocalPreference::getLocalPreferences failed");
                }
            }
            d.b("TidStorage", "TidStorage.save LocalPreference::getLocalPreferences value " + string);
            return strB;
        }

        public static void b(String str, String str2, String str3, boolean z) {
            if (b.i == null) {
                return;
            }
            SharedPreferences sharedPreferences = b.i.getSharedPreferences(str, 0);
            if (z) {
                String strB = b();
                String strA = com.alipay.sdk.c.b.a(str3, strB);
                if (TextUtils.isEmpty(strA)) {
                    String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, strB);
                }
                str3 = strA;
            }
            sharedPreferences.edit().putString(str2, str3).apply();
        }

        private static String b() {
            String packageName = "";
            try {
                packageName = b.i.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                d.a(th);
            }
            if (TextUtils.isEmpty(packageName)) {
                packageName = "unknow";
            }
            return (packageName + "00000000").substring(0, 8);
        }
    }
}
