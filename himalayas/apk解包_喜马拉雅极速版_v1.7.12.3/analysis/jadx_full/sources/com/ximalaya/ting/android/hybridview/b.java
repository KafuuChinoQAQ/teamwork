package com.ximalaya.ting.android.hybridview;

import android.app.Application;
import com.ximalaya.ting.android.hybridview.component.Component;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static b cEa;
    private ad cEb;
    private i cEc;
    private Class<? extends r> cEd;
    private volatile boolean cEe = false;

    private b(Application application) {
        f.f(application);
        com.ximalaya.ting.android.hybridview.e.g.a(new com.ximalaya.ting.android.hybridview.e.h() { // from class: com.ximalaya.ting.android.hybridview.b.1
            @Override // com.ximalaya.ting.android.hybridview.e.h
            public com.ximalaya.ting.android.hybridview.e.b a(String str, com.ximalaya.ting.android.hybridview.e.a aVar) {
                return null;
            }
        });
        com.ximalaya.ting.android.hybridview.a.b.ajv().ajA();
    }

    public static void a(Application application, Class<? extends r> cls) {
        if (cEa == null) {
            cEa = new b(application);
        }
        cEa.cEd = cls;
    }

    public static b aiP() {
        return cEa;
    }

    public void aiQ() {
        Class<? extends r> cls;
        if (this.cEe || (cls = this.cEd) == null) {
            return;
        }
        try {
            cls.getConstructor(Application.class).newInstance(f.aiX());
            this.cEe = true;
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InstantiationException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    public static void as(List<Component> list) {
        com.ximalaya.ting.android.hybridview.a.b.ajv().au(list);
    }

    public static void a(ad adVar) {
        b bVar = cEa;
        if (bVar == null) {
            throw new NullPointerException("HybridAPI must be inited first!");
        }
        bVar.cEb = adVar;
    }

    public static void a(ac acVar) {
        ad adVar;
        b bVar = cEa;
        if (bVar == null || (adVar = bVar.cEb) == null) {
            return;
        }
        adVar.a(acVar);
    }

    public static void a(i iVar) {
        b bVar = cEa;
        if (bVar != null) {
            bVar.cEc = iVar;
        }
    }

    public static boolean QM() {
        i iVar;
        b bVar = cEa;
        if (bVar == null || (iVar = bVar.cEc) == null) {
            return false;
        }
        return iVar.QM();
    }

    public static String aiR() {
        return f.aiR();
    }

    public static void aiS() {
        com.ximalaya.ting.android.hybridview.a.b.ajv().reset();
    }

    public static void aB(String str, String str2) {
        com.ximalaya.ting.android.hybridview.a.b.ajv().aF(str, str2);
    }

    public static void a(com.ximalaya.ting.android.hybridview.g.b.InterfaceC0271b interfaceC0271b) {
        com.ximalaya.ting.android.hybridview.g.b.akv().a(interfaceC0271b);
    }
}
