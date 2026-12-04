package com.ximalaya.ting.android.host.manager.s;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static volatile a cfd;
    private List<Object> cfe = new CopyOnWriteArrayList();
    private List<InterfaceC0247a> cff = new CopyOnWriteArrayList();
    private List<Object> cfg = new CopyOnWriteArrayList();
    private List<Object> cfh = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.s.a$a, reason: collision with other inner class name */
    public interface InterfaceC0247a {
    }

    private a() {
    }

    public static a XF() {
        if (cfd == null) {
            synchronized (a.class) {
                if (cfd == null) {
                    cfd = new a();
                }
            }
        }
        return cfd;
    }

    public void a(InterfaceC0247a interfaceC0247a) {
        if (interfaceC0247a == null || this.cff.contains(interfaceC0247a)) {
            return;
        }
        this.cff.add(interfaceC0247a);
    }

    public void b(InterfaceC0247a interfaceC0247a) {
        if (interfaceC0247a == null || !this.cff.contains(interfaceC0247a)) {
            return;
        }
        this.cff.remove(interfaceC0247a);
    }
}
