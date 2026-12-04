package com.bytedance.tea.crash.g;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Debug;

/* JADX INFO: loaded from: classes.dex */
public class b {
    static final a aGV;

    private static class a {
        public int a(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        public int b(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        public int c(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.bytedance.tea.crash.g.b$b, reason: collision with other inner class name */
    @TargetApi(19)
    private static class C0079b extends a {
        private C0079b() {
            super();
        }

        @Override // com.bytedance.tea.crash.g.b.a
        public int a(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalPrivateClean();
        }

        @Override // com.bytedance.tea.crash.g.b.a
        public int b(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSharedClean();
        }

        @Override // com.bytedance.tea.crash.g.b.a
        public int c(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSwappablePss();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            aGV = new C0079b();
        } else {
            aGV = new a();
        }
    }

    public static int a(Debug.MemoryInfo memoryInfo) {
        return aGV.a(memoryInfo);
    }

    public static int b(Debug.MemoryInfo memoryInfo) {
        return aGV.b(memoryInfo);
    }

    public static int c(Debug.MemoryInfo memoryInfo) {
        return aGV.c(memoryInfo);
    }
}
