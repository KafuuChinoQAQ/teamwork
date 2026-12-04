package com.ximalaya.ting.lite.main.play.manager;

import android.graphics.drawable.Drawable;
import com.ximalaya.ting.android.xmutil.d;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static volatile a dzw;
    private int dzx = 5;
    private LinkedHashMap<String, WeakReference<Drawable>> dzy = new LinkedHashMap<>();

    private a() {
    }

    public static a azw() {
        if (dzw == null) {
            synchronized (a.class) {
                if (dzw == null) {
                    dzw = new a();
                }
            }
        }
        return dzw;
    }

    public synchronized void a(long j, long j2, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (j <= 0) {
            return;
        }
        String strP = p(j, j2);
        if (this.dzy.containsKey(strP)) {
            this.dzy.remove(strP);
            this.dzy.put(strP, new WeakReference<>(drawable));
            d.d("OneKeyListenerCacheManager", "已经存在了，移除一下，重新添加==");
            return;
        }
        d.d("OneKeyListenerCacheManager", "当前缓存个数==" + this.dzy.size());
        if (this.dzy.size() < this.dzx) {
            d.d("OneKeyListenerCacheManager", "缓存=1=" + strP);
            this.dzy.put(strP, new WeakReference<>(drawable));
            return;
        }
        String next = this.dzy.keySet().iterator().next();
        d.d("OneKeyListenerCacheManager", "移除==" + next);
        this.dzy.remove(next);
        this.dzy.put(strP, new WeakReference<>(drawable));
        d.d("OneKeyListenerCacheManager", "缓存=2=" + strP);
    }

    private String p(long j, long j2) {
        return j + "_" + j2;
    }

    public synchronized Drawable q(long j, long j2) {
        if (j <= 0) {
            return null;
        }
        String strP = p(j, j2);
        WeakReference<Drawable> weakReference = this.dzy.get(strP);
        if (weakReference == null) {
            this.dzy.remove(strP);
            return null;
        }
        Drawable drawable = weakReference.get();
        if (drawable == null) {
            this.dzy.remove(strP);
            return null;
        }
        d.d("OneKeyListenerCacheManager", "获取到了=" + strP);
        return drawable;
    }
}
