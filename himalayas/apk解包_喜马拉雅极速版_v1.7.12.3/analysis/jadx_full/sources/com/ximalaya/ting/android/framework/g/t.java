package com.ximalaya.ting.android.framework.g;

import android.graphics.Bitmap;
import com.vivo.push.util.VivoPushException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class t {
    private static volatile t bwN;
    private Map<Long, WeakReference<com.ximalaya.ting.android.framework.view.a.b>> bwO = new HashMap();

    private t() {
    }

    public static t KE() {
        if (bwN == null) {
            synchronized (t.class) {
                if (bwN == null) {
                    bwN = new t();
                }
            }
        }
        return bwN;
    }

    public com.ximalaya.ting.android.framework.view.a.b a(Bitmap bitmap, float f, int i, int i2, boolean z) {
        long jB = b(bitmap, f, i, i2, z);
        com.ximalaya.ting.android.framework.view.a.b bVar = this.bwO.get(Long.valueOf(jB)) != null ? this.bwO.get(Long.valueOf(jB)).get() : null;
        if (bVar != null) {
            return bVar;
        }
        com.ximalaya.ting.android.framework.view.a.b bVar2 = new com.ximalaya.ting.android.framework.view.a.b(bitmap, f, i, i2, z);
        this.bwO.put(Long.valueOf(jB), new WeakReference<>(bVar2));
        KF();
        return bVar2;
    }

    private void KF() {
        if (this.bwO.size() > 50) {
            Iterator<WeakReference<com.ximalaya.ting.android.framework.view.a.b>> it = this.bwO.values().iterator();
            while (it.hasNext()) {
                WeakReference<com.ximalaya.ting.android.framework.view.a.b> next = it.next();
                if (next == null || next.get() == null) {
                    it.remove();
                }
            }
        }
    }

    private long b(Bitmap bitmap, float f, int i, int i2, boolean z) {
        return ((long) ((z ? 1 : 0) + (i2 * 10) + (i * VivoPushException.REASON_CODE_ACCESS))) + (((long) f) * 1000000) + ((long) (bitmap.hashCode() * 100000000));
    }
}
