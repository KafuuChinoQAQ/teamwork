package android.arch.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public class SingleGeneratedAdapterObserver implements GenericLifecycleObserver {
    private final b ci;

    SingleGeneratedAdapterObserver(b bVar) {
        this.ci = bVar;
    }

    @Override // android.arch.lifecycle.GenericLifecycleObserver
    public void a(e eVar, c.a aVar) {
        this.ci.a(eVar, aVar, false, null);
        this.ci.a(eVar, aVar, true, null);
    }
}
