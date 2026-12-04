package com.ximalaya.ting.android.patch;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static void a(InputStream inputStream, File file, File file2) throws Throwable {
        System.out.println("patch 合成：newDexFile " + file.getAbsolutePath());
        System.out.println("patch 合成：diffPatchFile " + file2.getAbsolutePath());
        FileInputStream fileInputStream = new FileInputStream(file2);
        System.out.println("patch 合成 s1");
        com.tencent.a.b.a.a aVar = new com.tencent.a.b.a.a(inputStream, fileInputStream);
        System.out.println("patch 合成 s2");
        aVar.w(file);
        System.out.println("patch 合成 end");
    }
}
