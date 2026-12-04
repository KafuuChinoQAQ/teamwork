package com.bytedance.sdk.openadsdk.b;

import com.bytedance.sdk.openadsdk.utils.t;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1429b;

    public c(int i, int i2) {
        this.f1428a = 15;
        this.f1429b = 3;
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.f1428a = i;
        this.f1429b = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    protected boolean a(long j, int i) {
        return i <= this.f1428a;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    protected boolean a(File file, long j, int i) {
        return i <= this.f1429b;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    protected void a(List<File> list) {
        long jB = b(list);
        int size = list.size();
        if (a(jB, size)) {
            return;
        }
        for (File file : list) {
            long length = file.length();
            if (file.delete()) {
                size--;
                jB -= length;
                t.c("TotalCountLruDiskFile", "Cache file " + file + " is deleted because it exceeds cache limit");
            } else {
                t.c("TotalCountLruDiskFile", "Error deleting file " + file + " for trimming cache");
            }
            if (a(file, jB, size)) {
                return;
            }
        }
    }
}
