package com.tencent.smtt.utils;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
final class m implements k.a {
    m() {
    }

    @Override // com.tencent.smtt.utils.k.a
    public boolean a(File file, File file2) {
        return file.length() == file2.length() && file.lastModified() == file2.lastModified();
    }
}
