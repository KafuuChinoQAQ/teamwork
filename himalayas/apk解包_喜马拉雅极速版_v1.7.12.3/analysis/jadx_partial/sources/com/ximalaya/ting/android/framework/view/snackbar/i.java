package com.ximalaya.ting.android.framework.view.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private static final String TAG = "i";
    private static final Handler bCs = new Handler(Looper.getMainLooper());
    private static WeakReference<Snackbar> bCt;

    private i() {
    }

    public static void a(final Snackbar snackbar, final ViewGroup viewGroup, final boolean z) {
        bCs.post(new Runnable() { // from class: com.ximalaya.ting.android.framework.view.snackbar.i.1
            @Override // java.lang.Runnable
            public void run() {
                Snackbar snackbarLA = i.LA();
                if (snackbarLA != null) {
                    if (snackbarLA.isShowing() && !snackbarLA.Ly()) {
                        snackbarLA.dj(false);
                        snackbarLA.Lw();
                        WeakReference unused = i.bCt = new WeakReference(snackbar);
                        snackbar.di(false);
                        snackbar.e(viewGroup, z);
                        return;
                    }
                    snackbarLA.dismiss();
                }
                WeakReference unused2 = i.bCt = new WeakReference(snackbar);
                snackbar.f(viewGroup, z);
            }
        });
    }

    public static void dismiss() {
        final Snackbar snackbarLA = LA();
        if (snackbarLA != null) {
            bCs.post(new Runnable() { // from class: com.ximalaya.ting.android.framework.view.snackbar.i.2
                @Override // java.lang.Runnable
                public void run() {
                    snackbarLA.dismiss();
                }
            });
        }
    }

    public static Snackbar LA() {
        WeakReference<Snackbar> weakReference = bCt;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
