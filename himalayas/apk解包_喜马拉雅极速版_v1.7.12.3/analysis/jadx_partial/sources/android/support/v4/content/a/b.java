package android.support.v4.content.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static Drawable b(Resources resources, int i, Resources.Theme theme) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 21) {
            return resources.getDrawable(i, theme);
        }
        return resources.getDrawable(i);
    }

    public static abstract class a {
        public abstract void bo(int i);

        public abstract void d(Typeface typeface);

        public final void a(final Typeface typeface, Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new Runnable() { // from class: android.support.v4.content.a.b.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.d(typeface);
                }
            });
        }

        public final void a(final int i, Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new Runnable() { // from class: android.support.v4.content.a.b.a.2
                @Override // java.lang.Runnable
                public void run() {
                    a.this.bo(i);
                }
            });
        }
    }

    public static Typeface a(Context context, int i, TypedValue typedValue, int i2, a aVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return a(context, i, typedValue, i2, aVar, null, true);
    }

    private static Typeface a(Context context, int i, TypedValue typedValue, int i2, a aVar, Handler handler, boolean z) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceA = a(context, resources, typedValue, i, i2, aVar, handler, z);
        if (typefaceA != null || aVar != null) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    private static Typeface a(Context context, Resources resources, TypedValue typedValue, int i, int i2, a aVar, Handler handler, boolean z) {
        if (typedValue.string == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = typedValue.string.toString();
        if (!string.startsWith("res/")) {
            if (aVar != null) {
                aVar.a(-3, handler);
            }
            return null;
        }
        Typeface typefaceA = android.support.v4.a.c.a(resources, i, i2);
        if (typefaceA != null) {
            if (aVar != null) {
                aVar.a(typefaceA, handler);
            }
            return typefaceA;
        }
        try {
            if (string.toLowerCase().endsWith(".xml")) {
                android.support.v4.content.a.a.InterfaceC0015a interfaceC0015aA = android.support.v4.content.a.a.a(resources.getXml(i), resources);
                if (interfaceC0015aA == null) {
                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                    if (aVar != null) {
                        aVar.a(-3, handler);
                    }
                    return null;
                }
                return android.support.v4.a.c.a(context, interfaceC0015aA, resources, i, i2, aVar, handler, z);
            }
            Typeface typefaceA2 = android.support.v4.a.c.a(context, resources, i, string, i2);
            if (aVar != null) {
                if (typefaceA2 != null) {
                    aVar.a(typefaceA2, handler);
                } else {
                    aVar.a(-3, handler);
                }
            }
            return typefaceA2;
        } catch (IOException e) {
            Log.e("ResourcesCompat", "Failed to read xml resource " + string, e);
            if (aVar != null) {
                aVar.a(-3, handler);
            }
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("ResourcesCompat", "Failed to parse xml resource " + string, e2);
            if (aVar != null) {
                aVar.a(-3, handler);
            }
            return null;
        }
    }
}
