package android.support.design.widget;

import android.content.Context;
import android.content.res.TypedArray;

/* JADX INFO: loaded from: classes.dex */
class p {
    private static final int[] tx = {android.support.v7.a.a.C0028a.colorPrimary};

    static void E(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(tx);
        boolean z = !typedArrayObtainStyledAttributes.hasValue(0);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            throw new IllegalArgumentException("You need to use a Theme.AppCompat theme (or descendant) with the design library.");
        }
    }
}
