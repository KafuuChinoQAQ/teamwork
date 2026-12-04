package android.arch.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements GenericLifecycleObserver {
    private final Object cf;
    private final a.C0001a cg;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.cf = obj;
        this.cg = a.bs.d(this.cf.getClass());
    }

    @Override // android.arch.lifecycle.GenericLifecycleObserver
    public void a(e eVar, c.a aVar) {
        this.cg.a(eVar, aVar, this.cf);
    }
}
