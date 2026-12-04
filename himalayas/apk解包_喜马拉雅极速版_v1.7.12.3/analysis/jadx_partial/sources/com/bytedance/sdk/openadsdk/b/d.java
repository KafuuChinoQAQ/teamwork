package com.bytedance.sdk.openadsdk.b;

import com.bytedance.sdk.openadsdk.utils.t;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f1430a = 83886080;

    @Override // com.bytedance.sdk.openadsdk.b.b
    public File a(String str, File file) throws IOException {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    protected boolean a(long j, int i) {
        return j < this.f1430a;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    protected boolean a(File file, long j, int i) {
        return j < this.f1430a / 2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    public void a(List<File> list) {
        long jB = b(list);
        t.c("TotalSizeLruDiskUsage", "当前缓存文件的总size：" + ((jB / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) + "MB");
        int size = list.size();
        boolean zA = a(jB, size);
        if (zA) {
            t.c("TotalSizeLruDiskUsage", "不满足删除条件，不执行删除操作(true)" + zA);
        } else {
            t.c("TotalSizeLruDiskUsage", "满足删除条件，开始执行删除操作(false)" + zA);
        }
        for (File file : list) {
            if (!zA) {
                t.c("TotalSizeLruDiskUsage", "满足删除条件开始删除文件......................");
                long length = file.length();
                if (file.delete()) {
                    size--;
                    jB -= length;
                    t.c("TotalSizeLruDiskUsage", "删除 一个 Cache file 当前总大小totalSize：" + ((jB / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) + "MB");
                } else {
                    t.e("TotalSizeLruDiskUsage", "Error deleting file " + file + " for trimming cache");
                }
                boolean zA2 = a(file, jB, size);
                if (zA2) {
                    t.c("TotalSizeLruDiskUsage", "当前总大小totalSize：" + ((jB / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) + "MB，最大值存储上限maxSize=" + ((this.f1430a / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) + "MB，当前文件的总大小totalSize已小于等于maxSize一半，停止删除操作：minStopDeleteCondition=" + zA2);
                    return;
                }
            }
        }
    }
}
