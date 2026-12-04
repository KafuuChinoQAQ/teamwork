package com.ximalaya.ting.android.host.manager;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private b bQd;

    public interface b {
        void gB(String str);

        void gC(String str);
    }

    private f() {
    }

    public static f Sq() {
        return a.bWa;
    }

    public void a(b bVar) {
        this.bQd = bVar;
    }

    public void Sr() {
        this.bQd = null;
    }

    public void i(String str, boolean z) {
        b bVar = this.bQd;
        if (bVar != null) {
            if (z) {
                bVar.gB(str);
            } else {
                bVar.gC(str);
            }
        }
    }

    private static class a {
        private static final f bWa = new f();
    }
}
