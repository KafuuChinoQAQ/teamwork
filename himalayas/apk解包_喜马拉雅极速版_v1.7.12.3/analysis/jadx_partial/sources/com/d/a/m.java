package com.d.a;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class m implements d {
    final LinkedHashMap<String, Bitmap> Li;
    private final int Lj;
    private int Lk;
    private int Lm;
    private int Ln;
    private int Lo;
    private int size;

    public m(Context context) {
        this(ah.bi(context));
    }

    public m(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Max size must be positive.");
        }
        this.Lj = i;
        this.Li = new LinkedHashMap<>(0, 0.75f, true);
    }

    @Override // com.d.a.d
    public Bitmap cU(String str) {
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            Bitmap bitmap = this.Li.get(str);
            if (bitmap != null) {
                this.Ln++;
                return bitmap;
            }
            this.Lo++;
            return null;
        }
    }

    @Override // com.d.a.d
    public void d(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        int iK = ah.k(bitmap);
        if (iK > this.Lj) {
            return;
        }
        synchronized (this) {
            this.Lk++;
            this.size += iK;
            Bitmap bitmapPut = this.Li.put(str, bitmap);
            if (bitmapPut != null) {
                this.size -= ah.k(bitmapPut);
            }
        }
        trimToSize(this.Lj);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void trimToSize(int i) {
        while (true) {
            synchronized (this) {
                if (this.size < 0 || (this.Li.isEmpty() && this.size != 0)) {
                    break;
                }
                if (this.size > i && !this.Li.isEmpty()) {
                    Map.Entry<String, Bitmap> next = this.Li.entrySet().iterator().next();
                    String key = next.getKey();
                    Bitmap value = next.getValue();
                    this.Li.remove(key);
                    this.size -= ah.k(value);
                    this.Lm++;
                }
                return;
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    @Override // com.d.a.d
    public final synchronized int size() {
        return this.size;
    }

    @Override // com.d.a.d
    public final synchronized int maxSize() {
        return this.Lj;
    }

    @Override // com.d.a.d
    public final synchronized void clear() {
        evictAll();
    }
}
