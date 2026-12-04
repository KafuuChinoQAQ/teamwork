package com.ximalaya.ting.httpclient;

import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.httpclient.f;
import com.ximalaya.ting.httpclient.internal.Provider;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import okhttp3.aa;
import okhttp3.ab;
import okhttp3.ac;
import okhttp3.q;
import okhttp3.s;
import okhttp3.v;
import okhttp3.w;
import okhttp3.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d<T extends f> {
    private static final String TAG = "d";
    private static final v dca = v.ot("application/json");
    private static final v dcb = v.ot("multipart/form-data");
    private e dce;
    private com.ximalaya.ting.httpclient.internal.a dcf;
    private final Map<Object, com.ximalaya.ting.httpclient.b<T>> dcc = new WeakHashMap();
    private final ConcurrentHashMap<f, f> dcd = new ConcurrentHashMap<>();
    private ExecutorService dcg = Executors.newCachedThreadPool();

    private static final class a {
        static final d dcl = new d();
    }

    public static d atu() {
        return a.dcl;
    }

    public synchronized void a(e eVar) {
        if (this.dce == eVar) {
            return;
        }
        this.dce = eVar;
        Provider.init(eVar.context);
        this.dcf = new com.ximalaya.ting.httpclient.internal.a(eVar.context, eVar.dcq, eVar.dcr);
    }

    public f.a mU(String str) {
        return new f.a(this).mU(str);
    }

    public ac b(T t) throws IOException {
        if (t.dcv != null) {
            t.dcv.a(t);
            t.dcv.atr();
        }
        return e(t).aCb();
    }

    public void c(final T t) {
        if (t.dcv != null) {
            t.aZD = 0;
            t.dcv.a(t);
            t.dcv.atq();
            t.dcv.atr();
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.dcg.execute(new Runnable() { // from class: com.ximalaya.ting.httpclient.d.1
                @Override // java.lang.Runnable
                public void run() {
                    d.this.d(t);
                }
            });
        } else {
            d(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(T t) {
        e(t).a(new b(t));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private okhttp3.e e(T t) {
        com.ximalaya.ting.httpclient.a aVar = t.dcz;
        if (aVar != null && !aVar.dbL && aVar.dbP == com.ximalaya.ting.httpclient.a.EnumC0298a.IMMEDIATELY) {
            a(t, aVar);
        }
        aa.a aVar2 = new aa.a();
        x xVarADl = t.dcC > 0 ? this.dce.cJN.aDk().b(t.dcC, TimeUnit.SECONDS).c(t.dcC, TimeUnit.SECONDS).aDl() : null;
        if (okhttp3.internal.c.f.oQ(t.method)) {
            if (t.dcu.size() > 0 || t.dct.size() > 0) {
                w.a aVarA = new w.a().a(w.dLp);
                for (Map.Entry<String, f.c> entry : t.dcu.entrySet()) {
                    f.c value = entry.getValue();
                    ab abVarA = ab.a(dcb, value.dcI);
                    if (value.dcH != null) {
                        abVarA = new com.ximalaya.ting.httpclient.internal.c(abVarA, t, value.dcH);
                    }
                    aVarA.a(entry.getKey(), value.filename, abVarA);
                }
                for (Map.Entry<String, f.b> entry2 : t.dct.entrySet()) {
                    f.b value2 = entry2.getValue();
                    ab abVarA2 = ab.a(dcb, value2.content);
                    if (value2.dcH != null) {
                        abVarA2 = new com.ximalaya.ting.httpclient.internal.c(abVarA2, t, value2.dcH);
                    }
                    aVarA.a(entry2.getKey(), value2.filename, abVarA2);
                }
                for (Map.Entry<String, Object> entry3 : t.params.entrySet()) {
                    aVarA.bx(entry3.getKey(), toString(entry3.getValue()));
                }
                aVar2.b(aVarA.aCV());
                if (xVarADl == null) {
                    xVarADl = this.dce.dcp;
                }
            } else if (t.dcB != null) {
                aVar2.b(ab.a(dca, t.dcB));
            } else {
                q.a aVar3 = new q.a();
                for (Map.Entry<String, Object> entry4 : t.params.entrySet()) {
                    aVar3.bs(entry4.getKey(), toString(entry4.getValue()));
                }
                aVar2.b(aVar3.aCq());
            }
        } else {
            aVar2.aDz();
        }
        if (t.headers != null) {
            for (Map.Entry<String, Object> entry5 : t.headers.entrySet()) {
                aVar2.bA(entry5.getKey(), toString(entry5.getValue()));
            }
        }
        aVar2.ox(t.url);
        if (xVarADl == null) {
            xVarADl = this.dce.cJN;
        }
        okhttp3.e eVarG = xVarADl.g(aVar2.aDB());
        t.dcx = eVarG;
        com.ximalaya.ting.httpclient.b<T> bVar = this.dcc.get(t.tag);
        if (bVar == null) {
            bVar = new com.ximalaya.ting.httpclient.b<>();
            synchronized (this.dcc) {
                this.dcc.put(t.tag, bVar);
            }
        }
        synchronized (bVar) {
            bVar.add(t);
        }
        t.dcD = System.currentTimeMillis();
        return eVarG;
    }

    private class b implements okhttp3.f {
        T dbW;

        b(T t) {
            this.dbW = t;
        }

        @Override // okhttp3.f
        public void a(okhttp3.e eVar, final IOException iOException) {
            if (eVar.isCanceled()) {
                return;
            }
            iOException.printStackTrace(new PrintWriter(new StringWriter()));
            final c cVar = this.dbW.dcv;
            if (cVar == null) {
                return;
            }
            cVar.m(iOException);
            try {
                h hVar = this.dbW.dcA;
                if (hVar != null) {
                    synchronized (this.dbW.tag) {
                        f fVar = (f) d.this.dcd.get(this.dbW);
                        if (fVar != null) {
                            fVar.dcA.cancel();
                            d.this.dcd.remove(fVar);
                        }
                        d.this.dcd.put(this.dbW, this.dbW);
                        hVar.a(d.this, this.dbW, iOException);
                    }
                }
                com.ximalaya.ting.httpclient.a aVar = this.dbW.dcz;
                if (aVar == null || aVar.dbL || aVar.dbP != com.ximalaya.ting.httpclient.a.EnumC0298a.ON_ERROR || !d.this.a(this.dbW, aVar)) {
                    if (this.dbW.dcw != null) {
                        this.dbW.dcw.a(new j(this.dbW, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.b.1
                            @Override // java.lang.Runnable
                            public void run() {
                                cVar.n(iOException);
                            }
                        }));
                    } else {
                        synchronized (this.dbW.tag) {
                            cVar.n(iOException);
                        }
                    }
                    if (this.dbW.dcw != null) {
                        this.dbW.dcw.a(new j(this.dbW, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.b.2
                            @Override // java.lang.Runnable
                            public void run() {
                                cVar.ats();
                            }
                        }));
                        return;
                    }
                    synchronized (this.dbW.tag) {
                        cVar.ats();
                    }
                    return;
                }
                if (this.dbW.dcw != null) {
                    this.dbW.dcw.a(new j(this.dbW, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.b.2
                        @Override // java.lang.Runnable
                        public void run() {
                            cVar.ats();
                        }
                    }));
                    return;
                }
                synchronized (this.dbW.tag) {
                    cVar.ats();
                }
            } catch (Throwable th) {
                if (this.dbW.dcw != null) {
                    this.dbW.dcw.a(new j(this.dbW, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.b.2
                        @Override // java.lang.Runnable
                        public void run() {
                            cVar.ats();
                        }
                    }));
                } else {
                    synchronized (this.dbW.tag) {
                        cVar.ats();
                    }
                }
                throw th;
            }
        }

        @Override // okhttp3.f
        public void a(okhttp3.e eVar, ac acVar) throws IOException {
            String strString;
            try {
                strString = acVar.aDE().string();
            } catch (IOException e) {
                e.printStackTrace();
                strString = null;
            }
            int iADD = acVar.aDD();
            HashMap map = new HashMap();
            s sVarADu = acVar.aDu();
            for (int i = 0; i < sVarADu.size(); i++) {
                map.put(sVarADu.os(i), sVarADu.ot(i));
            }
            if (eVar.isCanceled() || this.dbW.dcv == null) {
                return;
            }
            d.this.a(this.dbW, iADD, strString, map, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(T t, com.ximalaya.ting.httpclient.a aVar) {
        HashMap map = new HashMap();
        map.putAll(t.dcs);
        map.putAll(t.params);
        com.ximalaya.ting.httpclient.internal.a.a aVarA = this.dcf.a(t.dcy, map, t.headers, t.dcz);
        if (aVarA == null || System.currentTimeMillis() - aVarA.atC() > aVar.dbO * 1000) {
            return false;
        }
        a(t, aVarA.getResponseCode(), aVarA.atB(), aVarA.getResponseHeaders(), true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(T t, int i, String str, Map<String, String> map, boolean z) {
        j jVar;
        Type typeA;
        Type type;
        com.ximalaya.ting.httpclient.internal.a.a aVarMX;
        final c cVar = t.dcv;
        if (cVar == null) {
            return;
        }
        cVar.mT(str);
        cVar.setResponseCode(i);
        final int responseCode = cVar.getResponseCode();
        cVar.setHeaders(map);
        i iVar = t.dcw;
        try {
            try {
                Type genericSuperclass = cVar.getClass().getGenericSuperclass();
                while (genericSuperclass instanceof Class) {
                    genericSuperclass = ((Class) genericSuperclass).getGenericSuperclass();
                }
                if (genericSuperclass == null) {
                    type = String.class;
                    typeA = String.class;
                } else {
                    ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
                    Type type2 = parameterizedType.getActualTypeArguments()[0];
                    if (type2 instanceof TypeVariable) {
                        type2 = ((TypeVariable) type2).getBounds()[0];
                    }
                    Type type3 = type2;
                    typeA = a(parameterizedType);
                    type = type3;
                }
                if (!cVar.isSuccessful()) {
                    if (z) {
                        if (z) {
                            return;
                        }
                        if (iVar != null) {
                            iVar.a(new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.6
                                @Override // java.lang.Runnable
                                public void run() {
                                    cVar.ats();
                                }
                            }));
                            return;
                        } else {
                            synchronized (t.tag) {
                                cVar.ats();
                            }
                            return;
                        }
                    }
                    final Object objB = b(str, typeA);
                    cVar.by(objB);
                    if (iVar != null) {
                        iVar.a(new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.4
                            @Override // java.lang.Runnable
                            public void run() {
                                cVar.n(responseCode, objB);
                            }
                        }));
                    } else {
                        synchronized (t.tag) {
                            cVar.n(responseCode, objB);
                        }
                    }
                    if (z) {
                        return;
                    }
                    if (iVar != null) {
                        jVar = new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.6
                            @Override // java.lang.Runnable
                            public void run() {
                                cVar.ats();
                            }
                        });
                        iVar.a(jVar);
                        return;
                    } else {
                        synchronized (t.tag) {
                            cVar.ats();
                        }
                        return;
                    }
                }
                final Object objB2 = b(str, type);
                cVar.bx(objB2);
                if (z) {
                    cVar.bae = true;
                    if (iVar != null) {
                        iVar.a(new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.2
                            @Override // java.lang.Runnable
                            public void run() {
                                cVar.k(responseCode, objB2);
                            }
                        }));
                    } else {
                        synchronized (t.tag) {
                            cVar.k(responseCode, objB2);
                        }
                    }
                    if (z) {
                        return;
                    }
                    if (iVar != null) {
                        iVar.a(new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.6
                            @Override // java.lang.Runnable
                            public void run() {
                                cVar.ats();
                            }
                        }));
                        return;
                    } else {
                        synchronized (t.tag) {
                            cVar.ats();
                        }
                        return;
                    }
                }
                com.ximalaya.ting.httpclient.a aVar = t.dcz;
                if (aVar != null && cVar.bae && (aVarMX = this.dcf.mX(t.dcy)) != null && i == aVarMX.getResponseCode() && TextUtils.equals(str, aVarMX.atB()) && (aVar.dbR == null || aVar.dbR.c(map, aVarMX.getResponseHeaders()))) {
                    if (z) {
                        return;
                    }
                    if (iVar != null) {
                        iVar.a(new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.6
                            @Override // java.lang.Runnable
                            public void run() {
                                cVar.ats();
                            }
                        }));
                        return;
                    } else {
                        synchronized (t.tag) {
                            cVar.ats();
                        }
                        return;
                    }
                }
                if (aVar != null && !aVar.dbN) {
                    HashMap map2 = new HashMap();
                    map2.putAll(t.dcs);
                    map2.putAll(t.params);
                    this.dcf.a(t.dcy, map2, t.headers, i, str, map, aVar);
                }
                if (iVar != null) {
                    iVar.a(new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.3
                        @Override // java.lang.Runnable
                        public void run() {
                            cVar.m(responseCode, objB2);
                        }
                    }));
                } else {
                    synchronized (t.tag) {
                        cVar.m(responseCode, objB2);
                    }
                }
                if (z) {
                    return;
                }
                if (iVar != null) {
                    iVar.a(new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.6
                        @Override // java.lang.Runnable
                        public void run() {
                            cVar.ats();
                        }
                    }));
                } else {
                    synchronized (t.tag) {
                        cVar.ats();
                    }
                }
            } catch (Exception e) {
                cVar.m(e);
                if (z) {
                    if (z) {
                        return;
                    }
                    if (iVar != null) {
                        iVar.a(new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.6
                            @Override // java.lang.Runnable
                            public void run() {
                                cVar.ats();
                            }
                        }));
                        return;
                    } else {
                        synchronized (t.tag) {
                            cVar.ats();
                            return;
                        }
                    }
                }
                if (iVar != null) {
                    iVar.a(new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.5
                        @Override // java.lang.Runnable
                        public void run() {
                            cVar.n(e);
                        }
                    }));
                } else {
                    synchronized (t.tag) {
                        cVar.n(e);
                    }
                }
                if (z) {
                    return;
                }
                if (iVar == null) {
                    synchronized (t.tag) {
                        cVar.ats();
                        return;
                    }
                }
                jVar = new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.6
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.ats();
                    }
                });
            }
        } catch (Throwable th) {
            if (z) {
                return;
            }
            if (iVar != null) {
                iVar.a(new j(t, new Runnable() { // from class: com.ximalaya.ting.httpclient.d.6
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.ats();
                    }
                }));
            } else {
                synchronized (t.tag) {
                    cVar.ats();
                }
            }
            throw th;
        }
    }

    private static Type a(ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (actualTypeArguments.length == 2) {
            return actualTypeArguments[1];
        }
        return a((ParameterizedType) ((Class) parameterizedType.getRawType()).getGenericSuperclass());
    }

    static Object b(String str, Type type) {
        if (type == String.class) {
            return str;
        }
        if (type == JSONObject.class) {
            try {
                return new JSONObject(str);
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }
        return new Gson().fromJson(str, type);
    }

    private static String toString(Object obj) {
        return obj == null ? "" : obj.toString();
    }
}
