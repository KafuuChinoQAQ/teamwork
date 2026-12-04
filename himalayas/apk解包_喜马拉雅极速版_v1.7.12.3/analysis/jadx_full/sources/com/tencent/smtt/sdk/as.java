package com.tencent.smtt.sdk;

import android.os.Build;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
final class as implements FileFilter {
    as() {
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        String name = file.getName();
        if (name == null || name.endsWith(".jar_is_first_load_dex_flag_file")) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 21 && name.endsWith(".dex")) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26 || !name.endsWith(".prof")) {
            return Build.VERSION.SDK_INT < 26 || !name.equals("oat");
        }
        return false;
    }
}
