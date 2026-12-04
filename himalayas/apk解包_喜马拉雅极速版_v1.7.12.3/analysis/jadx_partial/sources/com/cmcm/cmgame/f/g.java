package com.cmcm.cmgame.f;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final g aOT = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<Object, ArrayList<com.cmcm.cmgame.f.a.a>> f2575b = new HashMap<>();

    public static final class a {
    }

    private g() {
    }

    public final void a(Object obj, com.cmcm.cmgame.f.a.a aVar) {
        a.b.b.c.i(obj, "host");
        a.b.b.c.i(aVar, "httpCallback");
        synchronized (f2575b) {
            if (f2575b.containsKey(obj)) {
                ArrayList<com.cmcm.cmgame.f.a.a> arrayList = f2575b.get(obj);
                if (arrayList != null) {
                    Boolean.valueOf(arrayList.add(aVar));
                }
            } else {
                ArrayList<com.cmcm.cmgame.f.a.a> arrayList2 = new ArrayList<>();
                arrayList2.add(aVar);
                f2575b.put(obj, arrayList2);
                a.e eVar = a.e.dGz;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(Object obj, com.cmcm.cmgame.f.a.a aVar) {
        a.b.b.c.i(obj, "host");
        a.b.b.c.i(aVar, "targetCallback");
        synchronized (f2575b) {
            if (f2575b.containsKey(obj)) {
                ArrayList<com.cmcm.cmgame.f.a.a> arrayList = f2575b.get(obj);
                if ((arrayList != null ? arrayList.size() : 0) > 0) {
                    ArrayList<com.cmcm.cmgame.f.a.a> arrayList2 = f2575b.get(obj);
                    if (arrayList2 == null) {
                        a.b.b.c.aBz();
                    }
                    for (com.cmcm.cmgame.f.a.a aVar2 : arrayList2) {
                        if (a.b.b.c.m(aVar2, aVar)) {
                            aVar2.c();
                            ArrayList<com.cmcm.cmgame.f.a.a> arrayList3 = f2575b.get(obj);
                            if (arrayList3 == null) {
                                break;
                            }
                            arrayList3.remove(aVar2);
                            break;
                        }
                    }
                }
                ArrayList<com.cmcm.cmgame.f.a.a> arrayList4 = f2575b.get(obj);
                if (arrayList4 != null && arrayList4.size() == 0) {
                    f2575b.remove(obj);
                }
            }
            a.e eVar = a.e.dGz;
        }
    }
}
