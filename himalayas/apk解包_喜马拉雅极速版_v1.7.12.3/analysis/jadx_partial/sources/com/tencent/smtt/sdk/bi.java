package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* JADX INFO: loaded from: classes.dex */
class bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DexLoader f3755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f3756b = null;

    public bi(DexLoader dexLoader) {
        this.f3755a = null;
        this.f3755a = dexLoader;
    }

    public Object a(Context context, Object obj, Bundle bundle) {
        DexLoader dexLoader = this.f3755a;
        if (dexLoader != null) {
            this.f3756b = dexLoader.newInstance("com.tencent.tbs.cache.TbsVideoCacheTaskProxy", new Class[]{Context.class, Object.class, Bundle.class}, context, obj, bundle);
        }
        return this.f3756b;
    }

    public void a() {
        DexLoader dexLoader = this.f3755a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3756b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "pauseTask", new Class[0], new Object[0]);
        }
    }

    public void a(boolean z) {
        DexLoader dexLoader = this.f3755a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3756b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "removeTask", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public void b() {
        DexLoader dexLoader = this.f3755a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3756b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "resumeTask", new Class[0], new Object[0]);
        }
    }

    public void c() {
        DexLoader dexLoader = this.f3755a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3756b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "stopTask", new Class[0], new Object[0]);
        }
    }

    public long d() {
        DexLoader dexLoader = this.f3755a;
        if (dexLoader == null) {
            return 0L;
        }
        Object objInvokeMethod = dexLoader.invokeMethod(this.f3756b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getContentLength", new Class[0], new Object[0]);
        if (objInvokeMethod instanceof Long) {
            return ((Long) objInvokeMethod).longValue();
        }
        return 0L;
    }

    public int e() {
        DexLoader dexLoader = this.f3755a;
        if (dexLoader != null) {
            Object objInvokeMethod = dexLoader.invokeMethod(this.f3756b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getDownloadedSize", new Class[0], new Object[0]);
            if (objInvokeMethod instanceof Integer) {
                return ((Integer) objInvokeMethod).intValue();
            }
        }
        return 0;
    }

    public int f() {
        DexLoader dexLoader = this.f3755a;
        if (dexLoader != null) {
            Object objInvokeMethod = dexLoader.invokeMethod(this.f3756b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getProgress", new Class[0], new Object[0]);
            if (objInvokeMethod instanceof Integer) {
                return ((Integer) objInvokeMethod).intValue();
            }
        }
        return 0;
    }
}
