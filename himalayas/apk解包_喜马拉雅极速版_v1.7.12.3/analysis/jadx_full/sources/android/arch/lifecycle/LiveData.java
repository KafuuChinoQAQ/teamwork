package android.arch.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {
    private static final Object bT = new Object();
    private android.arch.a.b.b<k<T>, LiveData<T>.a> bU;
    private int bV;
    private int bW;
    private boolean bX;
    private boolean bY;
    private volatile Object mData;

    protected void an() {
    }

    protected void onActive() {
    }

    private void a(LiveData<T>.a aVar) {
        if (aVar.cc) {
            if (!aVar.ap()) {
                aVar.k(false);
                return;
            }
            int i = aVar.cd;
            int i2 = this.bW;
            if (i >= i2) {
                return;
            }
            aVar.cd = i2;
            aVar.cb.l((T) this.mData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(LiveData<T>.a aVar) {
        if (this.bX) {
            this.bY = true;
            return;
        }
        this.bX = true;
        do {
            this.bY = false;
            if (aVar != null) {
                a(aVar);
                aVar = null;
            } else {
                android.arch.a.b.b<k<T>, LiveData<T>.a>.d dVarAe = this.bU.ae();
                while (dVarAe.hasNext()) {
                    a((a) dVarAe.next().getValue());
                    if (this.bY) {
                        break;
                    }
                }
            }
        } while (this.bY);
        this.bX = false;
    }

    public void a(e eVar, k<T> kVar) {
        if (eVar.getLifecycle().aj() == c.b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(eVar, kVar);
        LiveData<T>.a aVarPutIfAbsent = this.bU.putIfAbsent(kVar, lifecycleBoundObserver);
        if (aVarPutIfAbsent != null && !aVarPutIfAbsent.i(eVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (aVarPutIfAbsent != null) {
            return;
        }
        eVar.getLifecycle().a(lifecycleBoundObserver);
    }

    public void a(k<T> kVar) {
        O("removeObserver");
        LiveData<T>.a aVarRemove = this.bU.remove(kVar);
        if (aVarRemove == null) {
            return;
        }
        aVarRemove.aq();
        aVarRemove.k(false);
    }

    public T getValue() {
        T t = (T) this.mData;
        if (t != bT) {
            return t;
        }
        return null;
    }

    public boolean ao() {
        return this.bV > 0;
    }

    class LifecycleBoundObserver extends LiveData<T>.a implements GenericLifecycleObserver {
        final e bZ;

        LifecycleBoundObserver(e eVar, k<T> kVar) {
            super(kVar);
            this.bZ = eVar;
        }

        @Override // android.arch.lifecycle.LiveData.a
        boolean ap() {
            return this.bZ.getLifecycle().aj().a(c.b.STARTED);
        }

        @Override // android.arch.lifecycle.GenericLifecycleObserver
        public void a(e eVar, c.a aVar) {
            if (this.bZ.getLifecycle().aj() == c.b.DESTROYED) {
                LiveData.this.a(this.cb);
            } else {
                k(ap());
            }
        }

        @Override // android.arch.lifecycle.LiveData.a
        boolean i(e eVar) {
            return this.bZ == eVar;
        }

        @Override // android.arch.lifecycle.LiveData.a
        void aq() {
            this.bZ.getLifecycle().b(this);
        }
    }

    private abstract class a {
        final k<T> cb;
        boolean cc;
        int cd = -1;

        abstract boolean ap();

        void aq() {
        }

        boolean i(e eVar) {
            return false;
        }

        a(k<T> kVar) {
            this.cb = kVar;
        }

        void k(boolean z) {
            if (z == this.cc) {
                return;
            }
            this.cc = z;
            boolean z2 = LiveData.this.bV == 0;
            LiveData.this.bV += this.cc ? 1 : -1;
            if (z2 && this.cc) {
                LiveData.this.onActive();
            }
            if (LiveData.this.bV == 0 && !this.cc) {
                LiveData.this.an();
            }
            if (this.cc) {
                LiveData.this.b(this);
            }
        }
    }

    private static void O(String str) {
        if (android.arch.a.a.a.ac().ad()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }
}
