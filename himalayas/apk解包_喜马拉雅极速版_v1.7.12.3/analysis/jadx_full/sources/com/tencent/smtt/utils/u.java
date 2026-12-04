package com.tencent.smtt.utils;

import android.text.TextUtils;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
final class u implements FileFilter {
    u() {
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        String name = file.getName();
        return !TextUtils.isEmpty(name) && name.endsWith(".dex");
    }
}
