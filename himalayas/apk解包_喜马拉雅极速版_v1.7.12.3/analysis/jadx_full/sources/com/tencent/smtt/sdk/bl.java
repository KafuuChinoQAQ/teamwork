package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* JADX INFO: loaded from: classes.dex */
class bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DexLoader f3760a;

    public bl(DexLoader dexLoader) {
        this.f3760a = null;
        this.f3760a = dexLoader;
    }

    public String a(Context context) {
        Object objNewInstance;
        Object objInvokeMethod;
        DexLoader dexLoader = this.f3760a;
        return (dexLoader == null || (objNewInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) == null || (objInvokeMethod = this.f3760a.invokeMethod(objNewInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "getCurWDPDecodeType", new Class[]{Context.class}, context)) == null) ? "" : String.valueOf(objInvokeMethod);
    }

    public void a(Context context, String str) {
        Object objNewInstance;
        DexLoader dexLoader = this.f3760a;
        if (dexLoader == null || (objNewInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) == null) {
            return;
        }
        this.f3760a.invokeMethod(objNewInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "deleteVideoCache", new Class[]{Context.class, String.class}, context, str);
    }
}
