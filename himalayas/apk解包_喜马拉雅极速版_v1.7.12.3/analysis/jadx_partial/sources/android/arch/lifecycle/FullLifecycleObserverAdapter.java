package android.arch.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class FullLifecycleObserverAdapter implements GenericLifecycleObserver {
    private final FullLifecycleObserver bA;

    FullLifecycleObserverAdapter(FullLifecycleObserver fullLifecycleObserver) {
        this.bA = fullLifecycleObserver;
    }

    @Override // android.arch.lifecycle.GenericLifecycleObserver
    public void a(e eVar, c.a aVar) {
        switch (aVar) {
            case ON_CREATE:
                this.bA.a(eVar);
                return;
            case ON_START:
                this.bA.b(eVar);
                return;
            case ON_RESUME:
                this.bA.c(eVar);
                return;
            case ON_PAUSE:
                this.bA.d(eVar);
                return;
            case ON_STOP:
                this.bA.e(eVar);
                return;
            case ON_DESTROY:
                this.bA.f(eVar);
                return;
            case ON_ANY:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                return;
        }
    }
}
