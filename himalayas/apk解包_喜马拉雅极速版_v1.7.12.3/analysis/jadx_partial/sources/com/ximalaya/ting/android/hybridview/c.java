package com.ximalaya.ting.android.hybridview;

import android.content.Intent;
import android.os.Build;
import android.support.v4.app.Fragment;
import android.view.View;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    public interface a {
        void b(z zVar);
    }

    public interface b {
        void a(Intent intent, p.a aVar);

        void a(q qVar);

        void a(String str, JSONObject jSONObject, a aVar);

        void b(q qVar);

        boolean c(boolean z, String str);

        void close();

        boolean dF(boolean z);

        void dH(boolean z);

        void eA(String str);

        View getContentView();

        Set<q> getLifeCycleListeners();

        com.ximalaya.ting.android.hybridview.view.h getTitleView();

        z k(String str, JSONObject jSONObject);

        z n(Intent intent);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.hybridview.c$c, reason: collision with other inner class name */
    public interface InterfaceC0267c {
        void a(Class<?> cls, int i, JSONObject jSONObject, Object... objArr);
    }

    public static boolean L(Fragment fragment) {
        if (fragment == null || fragment.isRemoving() || fragment.eY() == null || fragment.eY().isFinishing() || fragment.eY().isRestricted()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 17) {
            return true;
        }
        try {
            return !fragment.eY().isDestroyed();
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }
}
