package com.ximalaya.ting.android.framework.g;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class w {
    public static long cE(Context context) {
        File file = new File(k.cv(context));
        if (file.exists()) {
            return 0 + k.y(file);
        }
        return 0L;
    }
}
