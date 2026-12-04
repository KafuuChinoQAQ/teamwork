package com.ximalaya.ting.httpclient;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.ac;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    int aZD;
    private boolean csI;
    public final h dcA;
    public final String dcB;
    public final int dcC;
    long dcD;
    public final Map<String, Object> dcs;
    public final Map<String, b> dct;
    public final Map<String, c> dcu;
    public final com.ximalaya.ting.httpclient.c dcv;
    public final i dcw;
    protected okhttp3.e dcx;
    public final String dcy;
    public final com.ximalaya.ting.httpclient.a dcz;
    public final Map<String, Object> headers;
    public final String method;
    public final Map<String, Object> params;
    public final Object tag;
    public final String url;

    protected static class c {
        public final g dcH;
        public final File dcI;
        public final String filename;
    }

    public f(a aVar) {
        String strA;
        this.method = aVar.method;
        this.headers = aVar.headers;
        this.dcs = aVar.dcs;
        this.params = aVar.params;
        this.dct = aVar.dct;
        this.dcu = aVar.dcu;
        this.tag = aVar.tag != null ? aVar.tag : this;
        this.dcw = aVar.dcw;
        this.dcv = aVar.dcv;
        this.dcz = aVar.dcz;
        this.dcA = aVar.dcA;
        this.dcB = aVar.dcB;
        this.dcC = aVar.dcC;
        this.dcy = aVar.dcy;
        String str = aVar.url;
        if (this.method.equals("GET")) {
            strA = a(str, this.params, this.dcs);
        } else {
            strA = a(str, this.dcs);
        }
        if (!strA.startsWith("http")) {
            strA = aVar.dcF + strA;
        }
        this.url = strA;
    }

    public boolean isCanceled() {
        return this.csI;
    }

    public String toString() {
        return this.url + " " + this.params + " " + this.headers;
    }

    public boolean equals(Object obj) {
        com.ximalaya.ting.httpclient.c cVar;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return TextUtils.equals(this.method, fVar.method) && l.d(this.headers, fVar.headers) && l.d(this.dcs, fVar.dcs) && l.d(this.params, fVar.params) && this.tag == fVar.tag && ((this.dcv == null && fVar.dcv == null) || !((cVar = this.dcv) == null || fVar.dcv == null || cVar.getClass() != fVar.dcv.getClass())) && TextUtils.equals(this.dcB, fVar.dcB) && TextUtils.equals(this.dcy, fVar.dcy) && TextUtils.equals(this.url, fVar.url);
    }

    public int hashCode() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.method);
        sb.append(this.headers);
        sb.append(this.dcs);
        sb.append(this.params);
        sb.append(this.tag);
        com.ximalaya.ting.httpclient.c cVar = this.dcv;
        sb.append(cVar == null ? null : cVar.getClass());
        sb.append(this.dcB);
        sb.append(this.dcy);
        sb.append(this.url);
        return sb.toString().hashCode();
    }

    public static class a<T extends d> {
        protected h dcA;
        protected String dcB;
        protected T dcE;
        protected String[] dcG;
        protected com.ximalaya.ting.httpclient.c dcv;
        protected i dcw;
        protected String dcy;
        protected com.ximalaya.ting.httpclient.a dcz;
        protected Object tag;
        protected String url;
        protected String dcF = "";
        protected String method = "GET";
        protected Map<String, Object> headers = new HashMap();
        protected Map<String, Object> params = new HashMap();
        protected Map<String, Object> dcs = new HashMap();
        protected Map<String, b> dct = new HashMap();
        protected Map<String, c> dcu = new HashMap();
        protected int dcC = Integer.MIN_VALUE;

        public a(T t) {
            this.dcE = t;
        }

        public a mU(String str) {
            String strMW = l.mW(str);
            if (TextUtils.isEmpty(this.dcy)) {
                if (!strMW.startsWith("http")) {
                    this.dcy = this.dcF + strMW;
                } else {
                    this.dcy = strMW;
                }
            }
            this.url = strMW;
            return this;
        }

        public a S(Map<String, ?> map) {
            this.headers.clear();
            this.headers.putAll(map);
            return this;
        }

        public a T(Map<String, ?> map) {
            this.params.clear();
            this.params.putAll(map);
            return this;
        }

        public a c(String str, String str2, byte[] bArr) {
            return a(str, str2, bArr, null);
        }

        public a a(String str, String str2, byte[] bArr, g gVar) {
            if (bArr != null) {
                this.dct.put(str, new b(str2, bArr, gVar));
            }
            return this;
        }

        public a a(i iVar) {
            this.dcw = iVar;
            return this;
        }

        public a mV(String str) {
            this.dcB = str;
            return this;
        }

        public f a(com.ximalaya.ting.httpclient.c cVar) {
            this.method = "GET";
            this.dcv = cVar;
            aty();
            f fVar = new f(this);
            this.dcE.c(fVar);
            return fVar;
        }

        public f b(com.ximalaya.ting.httpclient.c cVar) {
            this.method = "POST";
            this.dcv = cVar;
            aty();
            f fVar = new f(this);
            this.dcE.c(fVar);
            return fVar;
        }

        public ac atx() throws IOException {
            this.method = "POST";
            aty();
            return this.dcE.b(new f(this));
        }

        protected void aty() {
            if (this.dcG == null) {
                return;
            }
            StringBuilder sb = new StringBuilder(this.dcy);
            sb.append(" ");
            for (String str : this.dcG) {
                Object obj = this.dcs.get(str);
                if (obj != null || (obj = this.params.get(str)) != null) {
                    sb.append(str);
                    sb.append("=");
                    sb.append(String.valueOf(obj));
                }
            }
            this.dcy = sb.toString();
        }
    }

    protected static class b {
        public final byte[] content;
        public final g dcH;
        public final String filename;

        public b(String str, byte[] bArr, g gVar) {
            this.filename = str;
            this.content = bArr;
            this.dcH = gVar;
        }
    }

    private static String a(String str, Map<String, Object>... mapArr) {
        StringBuilder sb = new StringBuilder(str);
        if (str.contains("?")) {
            sb.append("&");
        } else {
            sb.append("?");
        }
        for (Map<String, Object> map : mapArr) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String string = toString(entry.getValue());
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(string);
                sb.append("&");
            }
        }
        return sb.substring(0, sb.length() - 1);
    }

    private static String toString(Object obj) {
        return obj == null ? "" : obj.toString();
    }
}
