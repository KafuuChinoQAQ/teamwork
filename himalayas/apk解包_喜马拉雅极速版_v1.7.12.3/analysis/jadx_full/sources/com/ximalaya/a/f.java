package com.ximalaya.a;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static Throwable ajc$initFailureCause;
    public static final f bpa = null;

    static {
        try {
            ajc$postClinit();
        } catch (Throwable th) {
            ajc$initFailureCause = th;
        }
    }

    public static f Hn() {
        f fVar = bpa;
        if (fVar != null) {
            return fVar;
        }
        throw new org.a.a.b("com.ximalaya.commonaspectj.ViewClickAspectJ", ajc$initFailureCause);
    }

    public static List Ho() {
        return a.boX;
    }

    private static void ajc$postClinit() {
        bpa = new f();
    }

    public void b(org.a.a.c cVar) throws Throwable {
        View view = (View) cVar.aGz()[0];
        if (Ho().size() == 0) {
            cVar.aGA();
            return;
        }
        boolean zCT = true;
        for (int i = 0; i < Ho().size() && (zCT = ((b) Ho().get(i)).cT(view)); i++) {
        }
        if (zCT) {
            cVar.r(cVar.aGz());
        }
    }

    public void c(org.a.a.c cVar) throws Throwable {
        if (cVar.aGz().length != 4) {
            cVar.aGA();
            return;
        }
        boolean zCT = true;
        View view = (View) cVar.aGz()[1];
        if (Ho().size() == 0) {
            cVar.aGA();
            return;
        }
        for (int i = 0; i < Ho().size() && (zCT = ((b) Ho().get(i)).cT(view)); i++) {
        }
        if (zCT) {
            cVar.r(cVar.aGz());
        }
    }
}
