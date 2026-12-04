package com.bytedance.sdk.openadsdk.core.e;

import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1683b;
    private String c;
    private List<a> d;

    public String a() {
        return this.f1682a;
    }

    public void a(String str) {
        this.f1682a = str;
    }

    public String b() {
        return this.f1683b;
    }

    public void b(String str) {
        this.f1683b = str;
    }

    public String c() {
        return this.c;
    }

    public void c(String str) {
        this.c = str;
    }

    public List<a> d() {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        return this.d;
    }

    public void a(List<a> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.d = list;
    }

    public boolean e() {
        return (c() == null || b() == null || a() == null) ? false : true;
    }

    public String f() {
        if (!e()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", a());
            jSONObject.putOpt(com.ximalaya.ting.android.hybridview.e.a.cHK, b());
            jSONObject.putOpt("main", c());
            JSONArray jSONArray = new JSONArray();
            if (d() != null) {
                for (a aVar : d()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, aVar.a());
                    jSONObject2.putOpt("md5", aVar.b());
                    jSONObject2.putOpt("level", Integer.valueOf(aVar.c()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1685b;
        private int c;

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                String str = this.f1684a;
                return str != null && str.equals(((a) obj).a());
            }
            return super.equals(obj);
        }

        public String a() {
            return this.f1684a;
        }

        public void a(String str) {
            this.f1684a = str;
        }

        public String b() {
            return this.f1685b;
        }

        public void b(String str) {
            this.f1685b = str;
        }

        public int c() {
            return this.c;
        }

        public void a(int i) {
            this.c = i;
        }
    }

    public static o d(String str) {
        if (str == null) {
            return null;
        }
        try {
            return a(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static o a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            o oVar = new o();
            try {
                oVar.a(jSONObject.getString("name"));
                oVar.b(jSONObject.getString(com.ximalaya.ting.android.hybridview.e.a.cHK));
                oVar.c(jSONObject.getString("main"));
                JSONArray jSONArray = jSONObject.getJSONArray("resources");
                ArrayList arrayList = new ArrayList();
                if (jSONArray != null && jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        a aVar = new a();
                        aVar.a(jSONObject2.getString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
                        aVar.b(jSONObject2.getString("md5"));
                        aVar.a(jSONObject2.getInt("level"));
                        arrayList.add(aVar);
                    }
                }
                oVar.a(arrayList);
                if (oVar.e()) {
                    return oVar;
                }
                return null;
            } catch (Throwable unused) {
                return oVar;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }
}
