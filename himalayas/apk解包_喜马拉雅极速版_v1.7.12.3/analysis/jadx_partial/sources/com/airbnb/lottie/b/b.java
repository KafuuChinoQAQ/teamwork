package com.airbnb.lottie.b;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.airbnb.lottie.c;
import com.airbnb.lottie.h;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final Object axd = new Object();
    private String axe;
    private c axf;
    private final Map<String, h> axg;
    private final Context context;

    public b(Drawable.Callback callback, String str, c cVar, Map<String, h> map) {
        this.axe = str;
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.axe;
            if (str2.charAt(str2.length() - 1) != '/') {
                this.axe += '/';
            }
        }
        if (!(callback instanceof View)) {
            Log.w("LOTTIE", "LottieDrawable must be inside of a view for images to work.");
            this.axg = new HashMap();
            this.context = null;
        } else {
            this.context = ((View) callback).getContext();
            this.axg = map;
            a(cVar);
        }
    }

    public void a(c cVar) {
        this.axf = cVar;
    }

    public Bitmap aA(String str) {
        h hVar = this.axg.get(str);
        if (hVar == null) {
            return null;
        }
        Bitmap bitmap = hVar.getBitmap();
        if (bitmap != null) {
            return bitmap;
        }
        c cVar = this.axf;
        if (cVar != null) {
            Bitmap bitmapA = cVar.a(hVar);
            if (bitmapA != null) {
                b(str, bitmapA);
            }
            return bitmapA;
        }
        String fileName = hVar.getFileName();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = TbsListener.ErrorCode.STARTDOWNLOAD_1;
        if (fileName.startsWith("data:") && fileName.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(fileName.substring(fileName.indexOf(44) + 1), 0);
                return b(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e) {
                Log.w("LOTTIE", "data URL did not have correct base64 format.", e);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.axe)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            return b(str, BitmapFactory.decodeStream(this.context.getAssets().open(this.axe + fileName), null, options));
        } catch (IOException e2) {
            Log.w("LOTTIE", "Unable to open asset.", e2);
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void rj() {
        synchronized (axd) {
            Iterator<Map.Entry<String, h>> it = this.axg.entrySet().iterator();
            while (it.hasNext()) {
                h value = it.next().getValue();
                Bitmap bitmap = value.getBitmap();
                if (bitmap != null) {
                    bitmap.recycle();
                    value.setBitmap(null);
                }
            }
        }
    }

    public boolean ad(Context context) {
        return (context == null && this.context == null) || this.context.equals(context);
    }

    private Bitmap b(String str, Bitmap bitmap) {
        synchronized (axd) {
            this.axg.get(str).setBitmap(bitmap);
        }
        return bitmap;
    }
}
