package com.ximalaya.ting.android.hybridview.a;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.HybridView;
import com.ximalaya.ting.android.hybridview.a.a.e;
import com.ximalaya.ting.android.hybridview.a.a.g;
import com.ximalaya.ting.android.hybridview.a.a.h;
import com.ximalaya.ting.android.hybridview.a.b.j;
import com.ximalaya.ting.android.hybridview.a.b.l;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.component.DebugComponent;
import com.ximalaya.ting.android.hybridview.f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private c cFT;
    private c cFU;
    private c cFV;
    private c cFW;
    private com.ximalaya.ting.android.hybridview.a.a cFX;
    private volatile boolean cFY;
    private Context context;
    private String externalInstallDir;
    private String internalInstallDir;

    private static class a {
        private static final b cGa = new b();
    }

    public static b ajv() {
        return a.cGa;
    }

    private b() {
        this.context = f.aiX();
        this.externalInstallDir = new File(this.context.getExternalFilesDir(null), "comps").getAbsolutePath();
        this.internalInstallDir = this.context.getFileStreamPath("comps").getAbsolutePath();
        this.cFT = new com.ximalaya.ting.android.hybridview.a.a.f(this.context);
        this.cFV = new h();
        this.cFU = new g(this.context);
        this.cFX = new com.ximalaya.ting.android.hybridview.a.a();
    }

    public String ajw() {
        return this.externalInstallDir;
    }

    public String ajx() {
        return this.internalInstallDir;
    }

    public String ajy() {
        if (!f.isDebug()) {
            return null;
        }
        return this.context.getExternalCacheDir().getAbsolutePath() + File.separator + "debug" + File.separator + "comps";
    }

    public boolean kz(String str) {
        return this.cFX.kw(str);
    }

    public Component kA(String str) {
        return this.cFX.kx(str);
    }

    public Component kB(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return b(this.cFT.kJ(str));
    }

    protected Component b(Component component) {
        if (component == null) {
            return null;
        }
        this.cFX.a(component);
        return component;
    }

    public Component kC(String str) {
        return this.cFX.ky(str);
    }

    public Component kD(String str) {
        return this.cFT.kJ(str);
    }

    public List<Component> ajz() {
        return this.cFT.ajD();
    }

    public boolean kE(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        kC(str);
        return this.cFT.kE(str);
    }

    public Component kF(String str) {
        return this.cFV.kJ(str);
    }

    public void ajA() {
        if (this.cFY) {
            return;
        }
        this.cFY = true;
        new j(this.context, this.cFU, this.cFT, this).a(new d.a() { // from class: com.ximalaya.ting.android.hybridview.a.b.1
            @Override // com.ximalaya.ting.android.hybridview.a.d.a
            public void a(String str, boolean z, l lVar) {
            }

            @Override // com.ximalaya.ting.android.hybridview.a.d.a
            public void b(String str, int i, long j, long j2) {
            }
        });
    }

    public void a(String str, d.a aVar) {
        new j(this.context, this.cFU, this.cFT, this).b(str, aVar);
    }

    public Component kG(String str) {
        return this.cFU.kJ(str);
    }

    public synchronized void au(List<Component> list) {
        if (list == null) {
            return;
        }
        List<Component> listAjD = this.cFV.ajD();
        if (listAjD == null) {
            this.cFV.av(list);
        } else {
            HashSet hashSet = new HashSet(listAjD);
            hashSet.addAll(list);
            this.cFV.av(new ArrayList(hashSet));
        }
        if (list != null && list.size() > 0) {
            com.ximalaya.ting.android.hybridview.a.b.g.ajJ().ax(list);
        }
    }

    public void aF(String str, String str2) {
        if (f.isDebug()) {
            com.ximalaya.ting.android.hybridview.a.b.g.ajJ().a(new DebugComponent(str, str2));
        }
    }

    public Component kH(String str) {
        if (!f.isDebug()) {
            return null;
        }
        if (this.cFW == null) {
            this.cFW = new e();
        }
        return this.cFW.kJ(str);
    }

    public void c(Component component) {
        c cVar;
        if (component == null || (cVar = this.cFT) == null) {
            return;
        }
        ((com.ximalaya.ting.android.hybridview.a.a.f) cVar).c(component);
    }

    public void ajB() {
        this.cFX.removeAll();
    }

    public void reset() {
        ajB();
    }

    public boolean a(File file, Component component) throws Exception {
        com.ximalaya.ting.android.hybridview.a.b.a aVar = new com.ximalaya.ting.android.hybridview.a.b.a(f.aiX(), this);
        if (!aVar.b(file, component) || !this.cFT.e(component)) {
            return false;
        }
        aVar.i(component);
        return true;
    }

    public boolean d(Component component) {
        c cVar = this.cFT;
        if (cVar != null) {
            return cVar.f(component);
        }
        return false;
    }

    public void o(HybridView hybridView) {
        this.cFX.o(hybridView);
    }

    public void p(HybridView hybridView) {
        this.cFX.p(hybridView);
    }

    public String kI(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Component componentKJ = this.cFV.kJ(str);
        String degradeUrl = componentKJ == null ? null : componentKJ.getDegradeUrl();
        if (!TextUtils.isEmpty(degradeUrl)) {
            return degradeUrl;
        }
        Component componentKJ2 = this.cFU.kJ(str);
        if (componentKJ2 == null) {
            return null;
        }
        return componentKJ2.getDegradeUrl();
    }
}
