package okhttp3;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class aa {
    final s chg;
    final t dGG;

    @Nullable
    final ab dLy;

    @Nullable
    private volatile d dMe;
    final String method;
    final Map<Class<?>, Object> tags;

    aa(a aVar) {
        this.dGG = aVar.dGG;
        this.method = aVar.method;
        this.chg = aVar.dMf.aCy();
        this.dLy = aVar.dLy;
        this.tags = okhttp3.internal.e.W(aVar.tags);
    }

    public t aBA() {
        return this.dGG;
    }

    public String aDt() {
        return this.method;
    }

    public s aDu() {
        return this.chg;
    }

    @Nullable
    public String ov(String str) {
        return this.chg.get(str);
    }

    public List<String> ow(String str) {
        return this.chg.oc(str);
    }

    @Nullable
    public ab aDv() {
        return this.dLy;
    }

    @Nullable
    public Object aDw() {
        return y(Object.class);
    }

    @Nullable
    public <T> T y(Class<? extends T> cls) {
        return cls.cast(this.tags.get(cls));
    }

    public a aDx() {
        return new a(this);
    }

    public d aDy() {
        d dVar = this.dMe;
        if (dVar != null) {
            return dVar;
        }
        d dVarA = d.a(this.chg);
        this.dMe = dVarA;
        return dVarA;
    }

    public boolean aBN() {
        return this.dGG.aBN();
    }

    public String toString() {
        return "Request{method=" + this.method + ", url=" + this.dGG + ", tags=" + this.tags + '}';
    }

    public static class a {

        @Nullable
        t dGG;

        @Nullable
        ab dLy;
        s.a dMf;
        String method;
        Map<Class<?>, Object> tags;

        public a() {
            this.tags = Collections.emptyMap();
            this.method = "GET";
            this.dMf = new s.a();
        }

        a(aa aaVar) {
            Map<Class<?>, Object> linkedHashMap;
            this.tags = Collections.emptyMap();
            this.dGG = aaVar.dGG;
            this.method = aaVar.method;
            this.dLy = aaVar.dLy;
            if (aaVar.tags.isEmpty()) {
                linkedHashMap = Collections.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap<>(aaVar.tags);
            }
            this.tags = linkedHashMap;
            this.dMf = aaVar.chg.aCw();
        }

        public a c(t tVar) {
            if (tVar == null) {
                throw new NullPointerException("url == null");
            }
            this.dGG = tVar;
            return this;
        }

        public a ox(String str) {
            if (str == null) {
                throw new NullPointerException("url == null");
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str = "https:" + str.substring(4);
            }
            return c(t.ok(str));
        }

        public a bz(String str, String str2) {
            this.dMf.bw(str, str2);
            return this;
        }

        public a bA(String str, String str2) {
            this.dMf.bu(str, str2);
            return this;
        }

        public a oy(String str) {
            this.dMf.of(str);
            return this;
        }

        public a b(s sVar) {
            this.dMf = sVar.aCw();
            return this;
        }

        public a a(d dVar) {
            String string = dVar.toString();
            return string.isEmpty() ? oy("Cache-Control") : bz("Cache-Control", string);
        }

        public a aDz() {
            return a("GET", (ab) null);
        }

        public a aDA() {
            return a("HEAD", (ab) null);
        }

        public a b(ab abVar) {
            return a("POST", abVar);
        }

        public a c(ab abVar) {
            return a("PUT", abVar);
        }

        public a a(String str, @Nullable ab abVar) {
            if (str == null) {
                throw new NullPointerException("method == null");
            }
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (abVar != null && !okhttp3.internal.c.f.oQ(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (abVar == null && okhttp3.internal.c.f.oP(str)) {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
            this.method = str;
            this.dLy = abVar;
            return this;
        }

        public a bH(@Nullable Object obj) {
            return a((Class<? super Object>) Object.class, obj);
        }

        public <T> a a(Class<? super T> cls, @Nullable T t) {
            if (cls == null) {
                throw new NullPointerException("type == null");
            }
            if (t == null) {
                this.tags.remove(cls);
            } else {
                if (this.tags.isEmpty()) {
                    this.tags = new LinkedHashMap();
                }
                this.tags.put(cls, cls.cast(t));
            }
            return this;
        }

        public aa aDB() {
            if (this.dGG == null) {
                throw new IllegalStateException("url == null");
            }
            return new aa(this);
        }
    }
}
