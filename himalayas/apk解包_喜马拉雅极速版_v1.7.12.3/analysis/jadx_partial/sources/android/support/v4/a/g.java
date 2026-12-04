package android.support.v4.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
class g implements c.a {

    private interface a<T> {
        boolean y(T t);

        int z(T t);
    }

    g() {
    }

    private static <T> T a(T[] tArr, int i, a<T> aVar) {
        int i2 = (i & 1) == 0 ? TbsListener.ErrorCode.INFO_CODE_BASE : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int iAbs = (Math.abs(aVar.z(t2) - i2) * 2) + (aVar.y(t2) == z ? 0 : 1);
            if (t == null || i3 > iAbs) {
                t = t2;
                i3 = iAbs;
            }
        }
        return t;
    }

    protected android.support.v4.d.b.C0016b a(android.support.v4.d.b.C0016b[] c0016bArr, int i) {
        return (android.support.v4.d.b.C0016b) a(c0016bArr, i, new a<android.support.v4.d.b.C0016b>() { // from class: android.support.v4.a.g.1
            @Override // android.support.v4.a.g.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int z(android.support.v4.d.b.C0016b c0016b) {
                return c0016b.getWeight();
            }

            @Override // android.support.v4.a.g.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean y(android.support.v4.d.b.C0016b c0016b) {
                return c0016b.isItalic();
            }
        });
    }

    protected Typeface b(Context context, InputStream inputStream) {
        File fileO = h.O(context);
        if (fileO == null) {
            return null;
        }
        try {
            if (h.a(fileO, inputStream)) {
                return Typeface.createFromFile(fileO.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileO.delete();
        }
    }

    @Override // android.support.v4.a.c.a
    public Typeface a(Context context, CancellationSignal cancellationSignal, android.support.v4.d.b.C0016b[] c0016bArr, int i) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (c0016bArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(a(c0016bArr, i).getUri());
            try {
                Typeface typefaceB = b(context, inputStreamOpenInputStream);
                h.b(inputStreamOpenInputStream);
                return typefaceB;
            } catch (IOException unused) {
                h.b(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                h.b(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private android.support.v4.content.a.a.c a(android.support.v4.content.a.a.b bVar, int i) {
        return (android.support.v4.content.a.a.c) a(bVar.gt(), i, new a<android.support.v4.content.a.a.c>() { // from class: android.support.v4.a.g.2
            @Override // android.support.v4.a.g.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int z(android.support.v4.content.a.a.c cVar) {
                return cVar.getWeight();
            }

            @Override // android.support.v4.a.g.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean y(android.support.v4.content.a.a.c cVar) {
                return cVar.isItalic();
            }
        });
    }

    @Override // android.support.v4.a.c.a
    public Typeface a(Context context, android.support.v4.content.a.a.b bVar, Resources resources, int i) {
        android.support.v4.content.a.a.c cVarA = a(bVar, i);
        if (cVarA == null) {
            return null;
        }
        return c.a(context, resources, cVarA.gu(), cVarA.getFileName(), i);
    }

    @Override // android.support.v4.a.c.a
    public Typeface a(Context context, Resources resources, int i, String str, int i2) {
        File fileO = h.O(context);
        if (fileO == null) {
            return null;
        }
        try {
            if (h.a(fileO, resources, i)) {
                return Typeface.createFromFile(fileO.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileO.delete();
        }
    }
}
