package com.ximalaya.ting.android.hybridview.view;

import android.content.Context;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static final int[] aG(Context context, String str) {
        try {
            Field field = Class.forName(context.getPackageName() + ".R$styleable").getField(str);
            if (field != null) {
                return (int[]) field.get(null);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    public static int aH(Context context, String str) {
        try {
            Field field = Class.forName(context.getPackageName() + ".R$styleable").getField(str);
            if (field != null) {
                return ((Integer) field.get(null)).intValue();
            }
            return -1;
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }
}
