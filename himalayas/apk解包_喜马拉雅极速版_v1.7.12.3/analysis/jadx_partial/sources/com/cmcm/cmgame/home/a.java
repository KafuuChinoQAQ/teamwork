package com.cmcm.cmgame.home;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<b> f2596a;

    public interface b {
        void a();
    }

    private a() {
        this.f2596a = new ArrayList();
    }

    /* JADX INFO: renamed from: com.cmcm.cmgame.home.a$a, reason: collision with other inner class name */
    private static final class C0096a {
        private static final a aOt = new a();
    }

    public static a ym() {
        return C0096a.aOt;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void b() {
        for (b bVar : this.f2596a) {
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public synchronized void a(b bVar) {
        if (bVar != null) {
            if (!this.f2596a.contains(bVar)) {
                this.f2596a.add(bVar);
            }
        }
    }

    public synchronized void c() {
        this.f2596a.clear();
    }
}
