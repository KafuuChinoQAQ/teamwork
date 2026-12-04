package android.support.v4.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final a Hn;
    private static final android.support.v4.f.g<String, Typeface> Ho;

    interface a {
        Typeface a(Context context, Resources resources, int i, String str, int i2);

        Typeface a(Context context, CancellationSignal cancellationSignal, android.support.v4.d.b.C0016b[] c0016bArr, int i);

        Typeface a(Context context, android.support.v4.content.a.a.b bVar, Resources resources, int i);
    }

    static {
        if (Build.VERSION.SDK_INT >= 26) {
            Hn = new f();
        } else if (Build.VERSION.SDK_INT >= 24 && e.gy()) {
            Hn = new e();
        } else if (Build.VERSION.SDK_INT >= 21) {
            Hn = new d();
        } else {
            Hn = new g();
        }
        Ho = new android.support.v4.f.g<>(16);
    }

    public static Typeface a(Resources resources, int i, int i2) {
        return Ho.get(b(resources, i, i2));
    }

    private static String b(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i2;
    }

    public static Typeface a(Context context, android.support.v4.content.a.a.InterfaceC0015a interfaceC0015a, Resources resources, int i, int i2, android.support.v4.content.a.b.a aVar, Handler handler, boolean z) {
        Typeface typefaceA;
        if (interfaceC0015a instanceof android.support.v4.content.a.a.d) {
            android.support.v4.content.a.a.d dVar = (android.support.v4.content.a.a.d) interfaceC0015a;
            boolean z2 = false;
            if (!z ? aVar == null : dVar.gw() == 0) {
                z2 = true;
            }
            typefaceA = android.support.v4.d.b.a(context, dVar.gv(), aVar, handler, z2, z ? dVar.getTimeout() : -1, i2);
        } else {
            typefaceA = Hn.a(context, (android.support.v4.content.a.a.b) interfaceC0015a, resources, i2);
            if (aVar != null) {
                if (typefaceA != null) {
                    aVar.a(typefaceA, handler);
                } else {
                    aVar.a(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            Ho.put(b(resources, i, i2), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface a(Context context, Resources resources, int i, String str, int i2) {
        Typeface typefaceA = Hn.a(context, resources, i, str, i2);
        if (typefaceA != null) {
            Ho.put(b(resources, i, i2), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, android.support.v4.d.b.C0016b[] c0016bArr, int i) {
        return Hn.a(context, cancellationSignal, c0016bArr, i);
    }
}
