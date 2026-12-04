package com.airbnb.lottie.b;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.airbnb.lottie.c.h;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private final AssetManager axa;
    private com.airbnb.lottie.b axb;
    private final h<String> awX = new h<>();
    private final Map<h<String>, Typeface> awY = new HashMap();
    private final Map<String, Typeface> awZ = new HashMap();
    private String axc = ".ttf";

    public a(Drawable.Callback callback, com.airbnb.lottie.b bVar) {
        this.axb = bVar;
        if (!(callback instanceof View)) {
            Log.w("LOTTIE", "LottieDrawable must be inside of a view for images to work.");
            this.axa = null;
        } else {
            this.axa = ((View) callback).getContext().getAssets();
        }
    }

    public void a(com.airbnb.lottie.b bVar) {
        this.axb = bVar;
    }

    public Typeface g(String str, String str2) {
        this.awX.set(str, str2);
        Typeface typeface = this.awY.get(this.awX);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceA = a(az(str), str2);
        this.awY.put(this.awX, typefaceA);
        return typefaceA;
    }

    private Typeface az(String str) {
        String strAp;
        Typeface typeface = this.awZ.get(str);
        if (typeface != null) {
            return typeface;
        }
        com.airbnb.lottie.b bVar = this.axb;
        Typeface typefaceAo = bVar != null ? bVar.ao(str) : null;
        com.airbnb.lottie.b bVar2 = this.axb;
        if (bVar2 != null && typefaceAo == null && (strAp = bVar2.ap(str)) != null) {
            typefaceAo = Typeface.createFromAsset(this.axa, strAp);
        }
        if (typefaceAo == null) {
            typefaceAo = Typeface.createFromAsset(this.axa, "fonts/" + str + this.axc);
        }
        this.awZ.put(str, typefaceAo);
        return typefaceAo;
    }

    private Typeface a(Typeface typeface, String str) {
        int i;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i = 3;
        } else if (zContains) {
            i = 2;
        } else {
            i = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
