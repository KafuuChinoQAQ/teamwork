package com.tencent.smtt.sdk;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
class ax implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f3729a;

    ax(aq aqVar) {
        this.f3729a = aqVar;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return (file.getName().endsWith(".dex") || file.getName().endsWith(".jar_is_first_load_dex_flag_file")) ? false : true;
    }
}
