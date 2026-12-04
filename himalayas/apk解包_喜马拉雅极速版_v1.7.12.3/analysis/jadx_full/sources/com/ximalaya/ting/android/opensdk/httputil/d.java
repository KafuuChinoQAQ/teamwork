package com.ximalaya.ting.android.opensdk.httputil;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.t;
import okhttp3.u;

/* JADX INFO: loaded from: classes2.dex */
public class d implements u {
    public static ConcurrentHashMap<String, String> aXk = new ConcurrentHashMap<>();
    private a cKn;
    private Context mContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public interface a {
        ac a(u.a aVar, aa aaVar, List<com.sina.util.dnscache.d> list) throws IOException;
    }

    public d(Context context) {
        this.mContext = context;
    }

    public void a(a aVar) {
        this.cKn = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0085  */
    /* JADX WARN: Code duplicated, block: B:19:0x0089  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x019f A[Catch: Throwable -> 0x01c9, TryCatch #2 {Throwable -> 0x01c9, blocks: (B:52:0x0188, B:54:0x019f, B:55:0x01ad), top: B:79:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0200 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0202  */
    /* JADX WARN: Code duplicated, block: B:72:0x0220  */
    /* JADX WARN: Code duplicated, block: B:74:0x0237 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:14:0x005d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0089, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x00a9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0202, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0220, please report this as an issue */
    @Override // okhttp3.u
    public ac a(u.a aVar) throws IOException {
        aa aaVarADB;
        ac acVarA;
        long jCurrentTimeMillis;
        Throwable th;
        ac acVarH;
        boolean z;
        String str;
        String[] strArrSplit;
        String str2;
        String strReplaceFirst;
        Throwable[] thArr = {null, null};
        aa aaVarACa = aVar.aCa();
        t tVarABA = aaVarACa.aBA();
        String string = tVarABA.toString();
        String strACE = tVarABA.aCE();
        String strOv = aaVarACa.ov("user-agent");
        try {
            if (TextUtils.isEmpty(strOv) || strOv.contains("okhttp")) {
                String strCD = com.ximalaya.ting.android.opensdk.httputil.util.c.cD(this.mContext);
                if (!TextUtils.isEmpty(strCD)) {
                    aaVarADB = aaVarACa.aDx().bz("user-agent", strCD).aDB();
                }
                if (com.sina.util.dnscache.a.Ag().Ah()) {
                    com.ximalaya.ting.android.xmutil.d.i("HttpDNSInterceptor", "useHttpDns " + string);
                    acVarA = a(string, aVar, aaVarADB, strACE, thArr);
                    if (thArr[1] == null) {
                        if (acVarA == null) {
                            return acVarA;
                        }
                        if (thArr[0] != null) {
                            throw new IOException(thArr[0].toString() + "  URL:" + string);
                        }
                        throw new IOException("application interceptor returned null  URL:" + string);
                    }
                } else {
                    acVarA = null;
                }
                com.ximalaya.ting.android.xmutil.d.i("HttpDNSInterceptor", "useOldPolicy " + string);
                jCurrentTimeMillis = System.currentTimeMillis();
                aa.a aVarADx = aaVarADB.aDx();
                aVarADx.c(tVarABA);
                acVarH = aVar.h(aVarADx.aDB());
                th = null;
                z = false;
                if (acVarH == null && acVarH.isSuccessful()) {
                    return acVarH;
                }
                if (acVarH != null && !acVarH.isSuccessful() && !string.contains(com.sina.util.dnscache.a.Ag().An())) {
                    j.i(string, aaVarADB.ov("user-agent"), jCurrentTimeMillis + "", "response code is " + acVarH.aDD());
                }
                if (z && ((acVarH == null || !acVarH.isSuccessful()) && aXk.containsKey(strACE))) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    try {
                        aa.a aVarADx2 = aaVarADB.aDx();
                        strArrSplit = aXk.get(strACE).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        str2 = strArrSplit[0];
                        if (strArrSplit.length > 1) {
                            List listAsList = Arrays.asList(strArrSplit);
                            Collections.shuffle(listAsList);
                            str2 = (String) listAsList.get(0);
                        }
                        strReplaceFirst = string.replaceFirst(strACE, str2);
                        try {
                            aVarADx2.ox(strReplaceFirst);
                            aVarADx2.bz("Host", strACE);
                            return aVar.h(aVarADx2.aDB());
                        } catch (Throwable th2) {
                            th = th2;
                            str = strReplaceFirst;
                            if (acVarH != null) {
                                acVarH.close();
                            }
                            if (!string.contains(com.sina.util.dnscache.a.Ag().An())) {
                                j.i(str, aaVarADB.ov("user-agent"), jCurrentTimeMillis2 + "", th.toString());
                            }
                            acVarH = null;
                            if (acVarH != null) {
                                return acVarH;
                            }
                            if (th != null) {
                                throw new IOException(th.toString() + "  URL:" + string);
                            }
                            throw new IOException("application interceptor returned null  URL:" + string);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        str = string;
                    }
                }
                if (acVarH != null) {
                    return acVarH;
                }
                if (th != null) {
                    throw new IOException(th.toString() + "  URL:" + string);
                }
                throw new IOException("application interceptor returned null  URL:" + string);
            }
            aa.a aVarADx3 = aaVarADB.aDx();
            aVarADx3.c(tVarABA);
            acVarH = aVar.h(aVarADx3.aDB());
            th = null;
            z = false;
        } catch (Throwable th4) {
            if (acVarA != null) {
                acVarA.close();
            }
            if (!string.contains(com.sina.util.dnscache.a.Ag().An())) {
                j.i(string, aaVarADB.ov("user-agent"), jCurrentTimeMillis + "", th4.toString());
            }
            th = th4;
            acVarH = null;
            z = true;
        }
        aaVarADB = aaVarACa;
        if (com.sina.util.dnscache.a.Ag().Ah()) {
            com.ximalaya.ting.android.xmutil.d.i("HttpDNSInterceptor", "useHttpDns " + string);
            acVarA = a(string, aVar, aaVarADB, strACE, thArr);
            if (thArr[1] == null) {
                if (acVarA == null) {
                    return acVarA;
                }
                if (thArr[0] != null) {
                    throw new IOException(thArr[0].toString() + "  URL:" + string);
                }
                throw new IOException("application interceptor returned null  URL:" + string);
            }
        } else {
            acVarA = null;
        }
        com.ximalaya.ting.android.xmutil.d.i("HttpDNSInterceptor", "useOldPolicy " + string);
        jCurrentTimeMillis = System.currentTimeMillis();
        if (acVarH == null) {
        }
        if (acVarH != null) {
            j.i(string, aaVarADB.ov("user-agent"), jCurrentTimeMillis + "", "response code is " + acVarH.aDD());
        }
        if (z) {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            aa.a aVarADx4 = aaVarADB.aDx();
            strArrSplit = aXk.get(strACE).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            str2 = strArrSplit[0];
            if (strArrSplit.length > 1) {
                List listAsList2 = Arrays.asList(strArrSplit);
                Collections.shuffle(listAsList2);
                str2 = (String) listAsList2.get(0);
            }
            strReplaceFirst = string.replaceFirst(strACE, str2);
            aVarADx4.ox(strReplaceFirst);
            aVarADx4.bz("Host", strACE);
            return aVar.h(aVarADx4.aDB());
        }
        if (acVarH != null) {
            return acVarH;
        }
        if (th != null) {
            throw new IOException(th.toString() + "  URL:" + string);
        }
        throw new IOException("application interceptor returned null  URL:" + string);
    }

    private ac a(String str, u.a aVar, aa aaVar, String str2, Throwable[] thArr) throws IOException {
        String str3;
        long j;
        int i;
        boolean z;
        int i2;
        String strCo;
        boolean z2;
        String str4;
        ac acVarH;
        String str5 = str;
        com.sina.util.dnscache.c.c cVarCg = com.sina.util.dnscache.a.Ag().cg(str5);
        ArrayList arrayList = new ArrayList();
        String strCo2 = "";
        ac acVarH2 = null;
        boolean z3 = false;
        int i3 = 1;
        long j2 = 0;
        if (cVarCg != null) {
            List<com.sina.util.dnscache.d> list = cVarCg.aWK;
            if (list == null || list.size() <= 0) {
                i = 0;
                z = true;
            } else {
                if (this.cKn != null) {
                    try {
                        Iterator<com.sina.util.dnscache.d> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            if (it.next().aVE.equals(str2)) {
                                z2 = true;
                                break;
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(list);
                        if (!z2) {
                            arrayList2.add(new com.sina.util.dnscache.d(str2, str5, str2));
                        }
                        ac acVarA = this.cKn.a(aVar, aaVar, arrayList2);
                        if (acVarA != null) {
                            return acVarA;
                        }
                    } catch (IOException e) {
                        thArr[0] = e;
                        return null;
                    }
                }
                i = 0;
                for (com.sina.util.dnscache.d dVar : list) {
                    int i4 = i + 1;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        aa.a aVarADx = aaVar.aDx();
                        aVarADx.ox(dVar.url);
                        aVarADx.bz("Host", dVar.aVE);
                        if (i4 > i3) {
                            aVarADx.bz("xi-re", "true");
                        }
                        acVarH = aVar.h(aVarADx.aDB());
                        if (!com.sina.util.dnscache.g.cn(com.sina.util.dnscache.g.cl(dVar.url))) {
                            strCo2 = com.sina.util.dnscache.g.co(dVar.url);
                        }
                        str4 = strCo2;
                    } catch (Throwable th) {
                        com.sina.util.dnscache.a.Ag().f(dVar.aVF, System.currentTimeMillis());
                        str4 = strCo2;
                        arrayList.add(j.a(dVar.url, "fail", i4 + "", dVar.aVE, aaVar.ov("user-agent"), jCurrentTimeMillis + "", th.toString(), str4));
                        acVarH = null;
                    }
                    if (acVarH != null) {
                        if (acVarH.isSuccessful()) {
                            arrayList.add(j.a(dVar.url, "success", i4 + "", dVar.aVE, aaVar.ov("user-agent"), jCurrentTimeMillis + "", "", str4));
                            if (i4 > 1) {
                                j.ay(arrayList);
                            }
                            return acVarH;
                        }
                        com.sina.util.dnscache.a.Ag().f(dVar.aVF, System.currentTimeMillis());
                        if (!str.contains(com.sina.util.dnscache.a.Ag().An())) {
                            if (!(acVarH != null && acVarH.aDD() < 600 && acVarH.aDD() >= 500)) {
                                j.ay(arrayList);
                            }
                        }
                        return acVarH;
                    }
                    i = i4;
                    j2 = jCurrentTimeMillis;
                    strCo2 = str4;
                    i3 = 1;
                    str5 = str;
                }
                z = false;
            }
            str3 = strCo2;
            j = j2;
        } else {
            str3 = "";
            j = 0;
            i = 0;
            z = true;
        }
        if (z) {
            thArr[1] = new Exception("idc_is_null");
            return null;
        }
        int i5 = i + 1;
        try {
            aa.a aVarADx2 = aaVar.aDx();
            aVarADx2.ox(str5);
            aVarADx2.bz("Host", str2);
            acVarH2 = aVar.h(aVarADx2.aDB());
            strCo = com.sina.util.dnscache.g.co(str);
            i2 = 1;
        } catch (Throwable th2) {
            i2 = 1;
            strCo = str3;
            arrayList.add(j.a(str, "fail", i5 + "", str2, aaVar.ov("user-agent"), j + "", th2.toString(), strCo));
        }
        if (acVarH2 != null) {
            if (!acVarH2.isSuccessful()) {
                if (!str5.contains(com.sina.util.dnscache.a.Ag().An())) {
                    if (acVarH2 != null && acVarH2.aDD() < 600 && acVarH2.aDD() >= 500) {
                        z3 = true;
                    }
                    if (!z3) {
                        j.ay(arrayList);
                    }
                }
                return acVarH2;
            }
            if (i5 > i2) {
                arrayList.add(j.a(str, "success", i5 + "", str2, aaVar.ov("user-agent"), j + "", "", strCo));
                j.ay(arrayList);
            }
            return acVarH2;
        }
        if (!str5.contains(com.sina.util.dnscache.a.Ag().An())) {
            j.ay(arrayList);
        }
        return acVarH2;
    }
}
