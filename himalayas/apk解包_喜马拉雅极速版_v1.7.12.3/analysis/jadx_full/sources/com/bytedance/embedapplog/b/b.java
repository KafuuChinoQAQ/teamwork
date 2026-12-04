package com.bytedance.embedapplog.b;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final LinkedList<com.bytedance.embedapplog.d.a> f1212a = new LinkedList<>();
    private static final LinkedList<com.bytedance.embedapplog.d.a> aEc = new LinkedList<>();

    public static void a(com.bytedance.embedapplog.d.a aVar) {
        synchronized (f1212a) {
            if (f1212a.size() > 200) {
                com.bytedance.embedapplog.d.a aVarPoll = f1212a.poll();
                com.bytedance.embedapplog.util.h.b("drop event in cache", null);
                aEc.add(aVarPoll);
            }
            f1212a.add(aVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        synchronized (f1212a) {
            linkedList.addAll(f1212a);
            linkedList2.addAll(aEc);
            f1212a.clear();
            aEc.clear();
        }
        while (!linkedList.isEmpty()) {
            com.bytedance.embedapplog.a.e.a((com.bytedance.embedapplog.d.a) linkedList.poll());
        }
        while (!linkedList2.isEmpty()) {
            com.bytedance.embedapplog.d.a aVar = (com.bytedance.embedapplog.d.a) linkedList2.poll();
            com.bytedance.embedapplog.d.i iVar = null;
            if (aVar instanceof com.bytedance.embedapplog.d.i) {
                iVar = (com.bytedance.embedapplog.d.i) aVar;
            } else if (aVar instanceof com.bytedance.embedapplog.d.c) {
                com.bytedance.embedapplog.d.c cVar = (com.bytedance.embedapplog.d.c) aVar;
                iVar = new com.bytedance.embedapplog.d.i("" + cVar.i() + cVar.j(), "16", 1);
            } else if (aVar instanceof com.bytedance.embedapplog.d.e) {
                iVar = new com.bytedance.embedapplog.d.i(((com.bytedance.embedapplog.d.e) aVar).j(), "16", 1);
            }
            com.bytedance.embedapplog.a.e.a(iVar);
        }
    }
}
