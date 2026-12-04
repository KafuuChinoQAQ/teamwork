package com.bytedance.tea.crash.e.a;

import android.content.Context;
import android.os.Process;
import com.bytedance.tea.crash.g.n;
import com.bytedance.tea.crash.h;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    protected com.bytedance.tea.crash.d aGG = h.vv().vl();
    protected b aGH;
    protected d aGI;
    protected com.bytedance.tea.crash.c aGq;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f2378b;

    protected boolean a() {
        return true;
    }

    protected boolean b() {
        return true;
    }

    c(com.bytedance.tea.crash.c cVar, Context context, b bVar, d dVar) {
        this.aGq = cVar;
        this.f2378b = context;
        this.aGH = bVar;
        this.aGI = dVar;
    }

    public com.bytedance.tea.crash.c.a a(com.bytedance.tea.crash.c.a aVar) {
        if (aVar == null) {
            aVar = new com.bytedance.tea.crash.c.a();
        }
        b(aVar);
        d(aVar);
        return aVar;
    }

    void b(com.bytedance.tea.crash.c.a aVar) {
        b bVar;
        if (b() && (bVar = this.aGH) != null) {
            aVar.a(bVar);
        }
        aVar.A(h.f());
        aVar.a("is_background", Boolean.valueOf(!com.bytedance.tea.crash.g.a.a(this.f2378b)));
        aVar.a("pid", Integer.valueOf(Process.myPid()));
        aVar.a(com.umeng.commonsdk.proguard.e.W, Integer.valueOf(this.aGI.a()));
        aVar.h(this.aGG.e());
        aVar.i(h.vz());
        aVar.c(h.j(), h.k());
        aVar.u(this.aGG.f());
        aVar.t(n.a(this.f2378b));
        if (a()) {
            e(aVar);
        }
        aVar.aX(this.aGG.d());
        String strG = h.g();
        if (strG != null) {
            aVar.a("business", strG);
        }
        if (h.h()) {
            aVar.a("is_mp", 1);
        }
        aVar.j(h.vw().a());
        aVar.a("crash_uuid", UUID.randomUUID().toString());
    }

    void c(com.bytedance.tea.crash.c.a aVar) {
        Map<String, Object> mapA = h.vv().a();
        if (mapA == null) {
            return;
        }
        if (mapA.containsKey("app_version")) {
            aVar.a("crash_version", mapA.get("app_version"));
        }
        if (mapA.containsKey("version_name")) {
            aVar.a("app_version", mapA.get("version_name"));
        }
        if (mapA.containsKey("version_code")) {
            try {
                aVar.a("crash_version_code", Integer.valueOf(Integer.parseInt(mapA.get("version_code").toString())));
            } catch (Exception unused) {
                aVar.a("crash_version_code", mapA.get("version_code"));
            }
        }
        if (mapA.containsKey("update_version_code")) {
            try {
                aVar.a("crash_update_version_code", Integer.valueOf(Integer.parseInt(mapA.get("update_version_code").toString())));
            } catch (Exception unused2) {
                aVar.a("crash_update_version_code", mapA.get("update_version_code"));
            }
        }
    }

    private void d(com.bytedance.tea.crash.c.a aVar) {
        List<com.bytedance.tea.crash.a> listB = h.vw().b(this.aGq);
        if (listB != null) {
            JSONObject jSONObject = new JSONObject();
            Iterator<com.bytedance.tea.crash.a> it = listB.iterator();
            while (it.hasNext()) {
                Map<? extends String, ? extends String> mapA = it.next().a(this.aGq);
                if (mapA != null) {
                    try {
                        for (String str : mapA.keySet()) {
                            jSONObject.put(str, mapA.get(str));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            aVar.a("custom", jSONObject);
        }
    }

    protected void e(com.bytedance.tea.crash.c.a aVar) {
        aVar.v(com.bytedance.tea.crash.e.e.ba(h.vy().b(), h.vy().c()));
    }
}
