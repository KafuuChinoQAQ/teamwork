package com.bytedance.tea.crash;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<c, List<a>> f2363a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f2364b = new HashMap();
    private final List<e> c = new CopyOnWriteArrayList();
    private final List<e> d = new CopyOnWriteArrayList();
    private final List<e> e = new CopyOnWriteArrayList();
    private final List<e> f = new CopyOnWriteArrayList();
    private f aGn = null;

    public List<a> b(c cVar) {
        return this.f2363a.get(cVar);
    }

    public Map<String, String> a() {
        return this.f2364b;
    }

    public List<e> b() {
        return this.d;
    }

    public List<e> c() {
        return this.f;
    }

    void a(f fVar) {
        this.aGn = fVar;
    }

    public f vh() {
        return this.aGn;
    }
}
