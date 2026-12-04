package com.bytedance.tea.crash.g;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class g {
    static final a aGW;

    private static class a {
        public long a(ActivityManager.MemoryInfo memoryInfo) {
            return 0L;
        }

        private a() {
        }
    }

    @TargetApi(16)
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.bytedance.tea.crash.g.g.a
        public long a(ActivityManager.MemoryInfo memoryInfo) {
            return memoryInfo.totalMem;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 16) {
            aGW = new b();
        } else {
            aGW = new a();
        }
    }

    public static long a(ActivityManager.MemoryInfo memoryInfo) {
        return aGW.a(memoryInfo);
    }
}
