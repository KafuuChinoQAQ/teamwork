package com.tencent.smtt.utils;

import java.io.InputStream;
import java.util.zip.ZipEntry;

/* JADX INFO: loaded from: classes.dex */
final class l implements k.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3868a;

    l(String str) {
        this.f3868a = str;
    }

    @Override // com.tencent.smtt.utils.k.b
    public boolean a(InputStream inputStream, ZipEntry zipEntry, String str) throws Exception {
        try {
            return k.b(inputStream, zipEntry, this.f3868a, str);
        } catch (Exception e) {
            throw new Exception("copyFileIfChanged Exception", e);
        }
    }
}
