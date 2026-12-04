package com.ss.android.a.a.c;

import android.text.TextUtils;
import com.bytedance.embedapplog.AppLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3127b;
    private final Object bcb;
    private JSONObject bcc;
    private final String c;
    private final boolean d;
    private final long e;
    private final String f;
    private final long g;
    private final JSONObject h;
    private final List<String> i;
    private final int j;
    private boolean l;
    private String m;

    d(a aVar) {
        this.f3126a = aVar.f3128a;
        this.f3127b = aVar.f3129b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.j;
        this.j = aVar.k;
        this.bcb = aVar.bbV;
        this.l = aVar.m;
        this.m = aVar.n;
        this.bcc = aVar.bcd;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3129b;
        private Object bbV;
        private JSONObject bcd;
        private String c;
        private long e;
        private String f;
        private long g;
        private JSONObject h;
        private Map<String, Object> i;
        private List<String> j;
        private int k;
        private String n;
        private boolean d = false;
        private boolean m = false;

        public a bx(boolean z) {
            this.m = z;
            return this;
        }

        public a dj(String str) {
            this.f3128a = str;
            return this;
        }

        public a dk(String str) {
            this.f3129b = str;
            return this;
        }

        public a dl(String str) {
            this.c = str;
            return this;
        }

        public a O(long j) {
            this.e = j;
            return this;
        }

        public a P(long j) {
            this.g = j;
            return this;
        }

        public a dm(String str) {
            this.f = str;
            return this;
        }

        public a by(boolean z) {
            this.d = z;
            return this;
        }

        public a w(JSONObject jSONObject) {
            this.h = jSONObject;
            return this;
        }

        public a y(List<String> list) {
            this.j = list;
            return this;
        }

        public a gt(int i) {
            this.k = i;
            return this;
        }

        public a aV(Object obj) {
            this.bbV = obj;
            return this;
        }

        public d Cn() {
            if (TextUtils.isEmpty(this.f3128a)) {
                this.f3128a = AppLog.UMENG_CATEGORY;
            }
            JSONObject jSONObject = new JSONObject();
            if (this.h == null) {
                this.h = new JSONObject();
            }
            try {
                if (this.i != null && !this.i.isEmpty()) {
                    for (Map.Entry<String, Object> entry : this.i.entrySet()) {
                        if (!this.h.has(entry.getKey())) {
                            this.h.putOpt(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (this.m) {
                    this.n = this.c;
                    this.bcd = new JSONObject();
                    Iterator<String> itKeys = this.h.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.bcd.put(next, this.h.get(next));
                    }
                    this.bcd.put(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY, this.f3128a);
                    this.bcd.put("tag", this.f3129b);
                    this.bcd.put("value", this.e);
                    this.bcd.put("ext_value", this.g);
                }
                if (this.d) {
                    jSONObject.put("ad_extra_data", this.h.toString());
                    if (!jSONObject.has("log_extra") && !TextUtils.isEmpty(this.f)) {
                        jSONObject.put("log_extra", this.f);
                    }
                    jSONObject.put("is_ad_event", "1");
                } else {
                    jSONObject.put("extra", this.h);
                }
                this.h = jSONObject;
            } catch (Exception unused) {
            }
            return new d(this);
        }
    }

    public String a() {
        return this.f3127b;
    }

    public String b() {
        return this.c;
    }

    public boolean c() {
        return this.d;
    }

    public JSONObject d() {
        return this.h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("category: ");
        sb.append(this.f3126a);
        sb.append("\ntag: ");
        sb.append(this.f3127b);
        sb.append("\nlabel: ");
        sb.append(this.c);
        sb.append("  <------------------\nisAd: ");
        sb.append(this.d);
        sb.append("\nadId: ");
        sb.append(this.e);
        sb.append("\nlogExtra: ");
        sb.append(this.f);
        sb.append("\nextValue: ");
        sb.append(this.g);
        sb.append("\nextJson: ");
        sb.append(this.h);
        sb.append("\nclickTrackUrl: ");
        List<String> list = this.i;
        sb.append(list != null ? list.toString() : "");
        sb.append("\neventSource: ");
        sb.append(this.j);
        sb.append("\nextraObject:");
        Object obj = this.bcb;
        sb.append(obj != null ? obj.toString() : "");
        sb.append("\nisV3");
        sb.append(this.l);
        sb.append("\nV3EventName");
        sb.append(this.m);
        sb.append("\nV3EventParams");
        JSONObject jSONObject = this.bcc;
        sb.append(jSONObject != null ? jSONObject.toString() : "");
        return sb.toString();
    }
}
