package com.alipay.b.a.a.d;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
class c implements FileFilter {
    final /* synthetic */ b aCS;

    c(b bVar) {
        this.aCS = bVar;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return Pattern.matches("cpu[0-9]+", file.getName());
    }
}
