package com.ss.android.downloadlib;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.downloadlib.a.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f implements e {
    private static volatile f bdA;
    private long e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<h> f3205b = new ArrayList();
    private final Map<String, h> c = new HashMap();
    private final CopyOnWriteArrayList<com.ss.android.a.a.b.a.a> bdB = new CopyOnWriteArrayList<>();

    private f() {
    }

    public static f CT() {
        if (bdA == null) {
            synchronized (f.class) {
                if (bdA == null) {
                    bdA = new f();
                }
            }
        }
        return bdA;
    }

    @Override // com.ss.android.downloadlib.e
    public void a(Context context, int i, com.ss.android.a.a.b.d dVar, com.ss.android.a.a.b.c cVar) {
        if (cVar == null || TextUtils.isEmpty(cVar.a())) {
            return;
        }
        h hVar = this.c.get(cVar.a());
        if (hVar != null) {
            hVar.bn(context).b(i, dVar).c(cVar).a();
        } else if (!this.f3205b.isEmpty()) {
            b(context, i, dVar, cVar);
        } else {
            c(context, i, dVar, cVar);
        }
    }

    public com.ss.android.downloadlib.a.f dR(String str) {
        h hVar;
        Map<String, h> map = this.c;
        if (map == null || map.size() == 0 || (hVar = this.c.get(str)) == null || !(hVar instanceof com.ss.android.downloadlib.a.f)) {
            return null;
        }
        return (com.ss.android.downloadlib.a.f) hVar;
    }

    private void b(Context context, int i, com.ss.android.a.a.b.d dVar, com.ss.android.a.a.b.c cVar) {
        if (this.f3205b.isEmpty()) {
            c(context, i, dVar, cVar);
            return;
        }
        h hVar = this.f3205b.get(0);
        this.f3205b.remove(0);
        hVar.bn(context).b(i, dVar).c(cVar).a();
        this.c.put(cVar.a(), hVar);
    }

    private void c(Context context, int i, com.ss.android.a.a.b.d dVar, com.ss.android.a.a.b.c cVar) {
        if (cVar == null) {
            return;
        }
        com.ss.android.downloadlib.a.f fVar = new com.ss.android.downloadlib.a.f();
        fVar.bn(context).b(i, dVar).c(cVar).a();
        this.c.put(cVar.a(), fVar);
    }

    @Override // com.ss.android.downloadlib.e
    public void a(String str, int i) {
        h hVar = this.c.get(str);
        if (hVar != null) {
            if (hVar.a(i)) {
                this.f3205b.add(hVar);
                this.c.remove(str);
            }
            b();
        }
    }

    @Override // com.ss.android.downloadlib.e
    public void a(String str, boolean z) {
        h hVar = this.c.get(str);
        if (hVar != null) {
            hVar.a(z);
        }
    }

    @Override // com.ss.android.downloadlib.e
    public void a(String str, long j, int i) {
        a(str, j, i, (com.ss.android.a.a.b.b) null);
    }

    public void a(String str, long j, int i, com.ss.android.a.a.b.b bVar) {
        a(str, j, i, bVar, null);
    }

    @Override // com.ss.android.downloadlib.e
    public void a(String str, long j, int i, com.ss.android.a.a.b.b bVar, com.ss.android.a.a.b.a aVar) {
        h hVar = this.c.get(str);
        if (hVar != null) {
            hVar.b(bVar).b(aVar).a(j, i);
        }
    }

    @Override // com.ss.android.downloadlib.e
    public void a(com.ss.android.a.a.b.a.a aVar) {
        this.bdB.add(aVar);
    }

    public void b(String str) {
        h hVar = this.c.get(str);
        if (hVar != null) {
            hVar.a();
        }
    }

    private void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.e < 120000) {
            return;
        }
        this.e = jCurrentTimeMillis;
        if (this.f3205b.isEmpty()) {
            return;
        }
        c();
    }

    private void c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (h hVar : this.f3205b) {
            if (!hVar.b() && jCurrentTimeMillis - hVar.d() > 600000) {
                arrayList.add(hVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f3205b.removeAll(arrayList);
    }

    public void a(com.ss.android.a.a.b.c cVar, com.ss.android.a.a.b.a aVar, com.ss.android.a.a.b.b bVar) {
        Iterator<com.ss.android.a.a.b.a.a> it = this.bdB.iterator();
        while (it.hasNext()) {
            it.next().a(cVar, aVar, bVar);
        }
    }

    public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, String str) {
        Iterator<com.ss.android.a.a.b.a.a> it = this.bdB.iterator();
        while (it.hasNext()) {
            it.next().a(cVar, aVar, str);
        }
    }

    public void a(com.ss.android.socialbase.downloader.f.c cVar, String str) {
        Iterator<com.ss.android.a.a.b.a.a> it = this.bdB.iterator();
        while (it.hasNext()) {
            it.next().a(cVar, str);
        }
    }

    public void b(com.ss.android.socialbase.downloader.f.c cVar, String str) {
        Iterator<com.ss.android.a.a.b.a.a> it = this.bdB.iterator();
        while (it.hasNext()) {
            it.next().b(cVar, str);
        }
    }

    public void a(com.ss.android.socialbase.downloader.f.c cVar) {
        Iterator<com.ss.android.a.a.b.a.a> it = this.bdB.iterator();
        while (it.hasNext()) {
            it.next().a(cVar);
        }
    }
}
