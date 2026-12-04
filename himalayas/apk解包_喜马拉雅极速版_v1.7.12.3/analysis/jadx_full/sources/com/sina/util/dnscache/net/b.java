package com.sina.util.dnscache.net;

import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.xmutil.d;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.t;
import okhttp3.u;

/* JADX INFO: loaded from: classes.dex */
public class b implements u {
    public static ConcurrentHashMap<String, String> aXk = new ConcurrentHashMap<>();

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00b4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00d2, please report this as an issue */
    @Override // okhttp3.u
    public ac a(u.a aVar) throws IOException {
        ac acVar;
        Throwable th;
        ac acVarH;
        ac acVarH2;
        aa aaVarACa = aVar.aCa();
        t tVarABA = aaVarACa.aBA();
        String string = tVarABA.toString();
        boolean zContains = string.contains(com.sina.util.dnscache.a.Ag().Al());
        String strACE = tVarABA.aCE();
        if (zContains) {
            try {
                d.i("DNSCacheInterceptor", string);
            } catch (Throwable th2) {
                th = th2;
                acVar = null;
                if (acVar != null) {
                    acVar.close();
                }
                th = th;
                acVarH = null;
                if (acVarH != null) {
                    try {
                        aa.a aVarADx = aaVarACa.aDx();
                        aVarADx.ox(string.replaceFirst(strACE, aXk.get(strACE).split(Constants.ACCEPT_TIME_SEPARATOR_SP)[0]));
                        aVarADx.bz("Host", strACE);
                        System.currentTimeMillis();
                        acVarH2 = aVar.h(aVarADx.aDB());
                        if (acVarH2 != null) {
                            return acVarH2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (acVarH != null) {
                            acVarH.close();
                        }
                        acVarH = null;
                    }
                } else {
                    aa.a aVarADx2 = aaVarACa.aDx();
                    aVarADx2.ox(string.replaceFirst(strACE, aXk.get(strACE).split(Constants.ACCEPT_TIME_SEPARATOR_SP)[0]));
                    aVarADx2.bz("Host", strACE);
                    System.currentTimeMillis();
                    acVarH2 = aVar.h(aVarADx2.aDB());
                    if (acVarH2 != null) {
                        return acVarH2;
                    }
                }
                if (acVarH == null) {
                    return acVarH;
                }
                if (th != null) {
                    throw new IOException(th.toString() + "  URL:" + string);
                }
                throw new IOException("DNSCacheInterceptor returned null  URL:" + string);
            }
        }
        aa.a aVarADx3 = aaVarACa.aDx();
        aVarADx3.c(tVarABA);
        System.currentTimeMillis();
        if (zContains) {
            d.i("DNSCacheInterceptor4444", string);
        }
        acVarH = aVar.h(aVarADx3.aDB());
        if (zContains) {
            try {
                d.i("DNSCacheInterceptor3333", string + "   " + acVarH);
            } catch (Throwable th4) {
                acVar = acVarH;
                th = th4;
                if (acVar != null) {
                    acVar.close();
                }
                th = th;
                acVarH = null;
            }
        }
        th = null;
        if ((acVarH != null || !acVarH.isSuccessful()) && aXk.containsKey(strACE)) {
            aa.a aVarADx4 = aaVarACa.aDx();
            aVarADx4.ox(string.replaceFirst(strACE, aXk.get(strACE).split(Constants.ACCEPT_TIME_SEPARATOR_SP)[0]));
            aVarADx4.bz("Host", strACE);
            System.currentTimeMillis();
            acVarH2 = aVar.h(aVarADx4.aDB());
            if (acVarH2 != null) {
                return acVarH2;
            }
        }
        if (acVarH == null) {
            return acVarH;
        }
        if (th != null) {
            throw new IOException(th.toString() + "  URL:" + string);
        }
        throw new IOException("DNSCacheInterceptor returned null  URL:" + string);
    }
}
