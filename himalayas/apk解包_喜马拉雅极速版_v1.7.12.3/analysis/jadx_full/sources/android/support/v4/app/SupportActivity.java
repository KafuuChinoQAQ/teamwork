package android.support.v4.app;

import android.app.Activity;
import android.arch.lifecycle.ReportFragment;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class SupportActivity extends Activity implements android.arch.lifecycle.e {
    private android.support.v4.f.m<Class<? extends a>, a> mExtraDataMap = new android.support.v4.f.m<>();
    private android.arch.lifecycle.f mLifecycleRegistry = new android.arch.lifecycle.f(this);

    public static class a {
    }

    public void putExtraData(a aVar) {
        this.mExtraDataMap.put((Class<? extends a>) aVar.getClass(), aVar);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ReportFragment.d(this);
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        this.mLifecycleRegistry.b(android.arch.lifecycle.c.b.CREATED);
        super.onSaveInstanceState(bundle);
    }

    public <T extends a> T getExtraData(Class<T> cls) {
        return (T) this.mExtraDataMap.get(cls);
    }

    public android.arch.lifecycle.c getLifecycle() {
        return this.mLifecycleRegistry;
    }
}
