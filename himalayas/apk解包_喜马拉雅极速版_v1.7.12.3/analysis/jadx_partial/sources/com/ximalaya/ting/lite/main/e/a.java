package com.ximalaya.ting.lite.main.e;

import android.content.ComponentCallbacks;
import android.support.v4.app.Fragment;
import com.ximalaya.ting.android.host.b.l;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static void a(Fragment fragment, int i) {
        ComponentCallbacks componentCallbacksFc;
        if (fragment == null || (componentCallbacksFc = fragment.fc()) == null || !(componentCallbacksFc instanceof l)) {
            return;
        }
        ((l) componentCallbacksFc).kd(i);
    }

    public static void P(Fragment fragment) {
        ComponentCallbacks componentCallbacksFc;
        if (fragment == null || (componentCallbacksFc = fragment.fc()) == null || !(componentCallbacksFc instanceof l)) {
            return;
        }
        ((l) componentCallbacksFc).QQ();
    }
}
