package android.arch.lifecycle;

import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f extends c {
    private final WeakReference<e> bK;
    private android.arch.a.b.a<d, a> bI = new android.arch.a.b.a<>();
    private int bL = 0;
    private boolean bM = false;
    private boolean bN = false;
    private ArrayList<c.b> bO = new ArrayList<>();
    private c.b bJ = c.b.INITIALIZED;

    public f(e eVar) {
        this.bK = new WeakReference<>(eVar);
    }

    public void b(c.b bVar) {
        c(bVar);
    }

    public void a(c.a aVar) {
        c(b(aVar));
    }

    private void c(c.b bVar) {
        if (this.bJ == bVar) {
            return;
        }
        this.bJ = bVar;
        if (this.bM || this.bL != 0) {
            this.bN = true;
            return;
        }
        this.bM = true;
        sync();
        this.bM = false;
    }

    private boolean ak() {
        if (this.bI.size() == 0) {
            return true;
        }
        c.b bVar = this.bI.af().getValue().bJ;
        c.b bVar2 = this.bI.ag().getValue().bJ;
        return bVar == bVar2 && this.bJ == bVar2;
    }

    private c.b c(d dVar) {
        Map.Entry<d, a> entryJ = this.bI.j(dVar);
        c.b bVar = null;
        c.b bVar2 = entryJ != null ? entryJ.getValue().bJ : null;
        if (!this.bO.isEmpty()) {
            ArrayList<c.b> arrayList = this.bO;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        return a(a(this.bJ, bVar2), bVar);
    }

    @Override // android.arch.lifecycle.c
    public void a(d dVar) {
        e eVar;
        a aVar = new a(dVar, this.bJ == c.b.DESTROYED ? c.b.DESTROYED : c.b.INITIALIZED);
        if (this.bI.putIfAbsent(dVar, aVar) == null && (eVar = this.bK.get()) != null) {
            boolean z = this.bL != 0 || this.bM;
            c.b bVarC = c(dVar);
            this.bL++;
            while (aVar.bJ.compareTo(bVarC) < 0 && this.bI.contains(dVar)) {
                d(aVar.bJ);
                aVar.b(eVar, f(aVar.bJ));
                al();
                bVarC = c(dVar);
            }
            if (!z) {
                sync();
            }
            this.bL--;
        }
    }

    private void al() {
        ArrayList<c.b> arrayList = this.bO;
        arrayList.remove(arrayList.size() - 1);
    }

    private void d(c.b bVar) {
        this.bO.add(bVar);
    }

    @Override // android.arch.lifecycle.c
    public void b(d dVar) {
        this.bI.remove(dVar);
    }

    @Override // android.arch.lifecycle.c
    public c.b aj() {
        return this.bJ;
    }

    static c.b b(c.a aVar) {
        switch (aVar) {
            case ON_CREATE:
            case ON_STOP:
                return c.b.CREATED;
            case ON_START:
            case ON_PAUSE:
                return c.b.STARTED;
            case ON_RESUME:
                return c.b.RESUMED;
            case ON_DESTROY:
                return c.b.DESTROYED;
            default:
                throw new IllegalArgumentException("Unexpected event value " + aVar);
        }
    }

    private static c.a e(c.b bVar) {
        switch (bVar) {
            case INITIALIZED:
                throw new IllegalArgumentException();
            case CREATED:
                return c.a.ON_DESTROY;
            case STARTED:
                return c.a.ON_STOP;
            case RESUMED:
                return c.a.ON_PAUSE;
            case DESTROYED:
                throw new IllegalArgumentException();
            default:
                throw new IllegalArgumentException("Unexpected state value " + bVar);
        }
    }

    private static c.a f(c.b bVar) {
        switch (bVar) {
            case INITIALIZED:
            case DESTROYED:
                return c.a.ON_CREATE;
            case CREATED:
                return c.a.ON_START;
            case STARTED:
                return c.a.ON_RESUME;
            case RESUMED:
                throw new IllegalArgumentException();
            default:
                throw new IllegalArgumentException("Unexpected state value " + bVar);
        }
    }

    private void g(e eVar) {
        android.arch.a.b.b<d, a>.d dVarAe = this.bI.ae();
        while (dVarAe.hasNext() && !this.bN) {
            Map.Entry next = dVarAe.next();
            a aVar = (a) next.getValue();
            while (aVar.bJ.compareTo(this.bJ) < 0 && !this.bN && this.bI.contains((d) next.getKey())) {
                d(aVar.bJ);
                aVar.b(eVar, f(aVar.bJ));
                al();
            }
        }
    }

    private void h(e eVar) {
        Iterator<Map.Entry<d, a>> itDescendingIterator = this.bI.descendingIterator();
        while (itDescendingIterator.hasNext() && !this.bN) {
            Map.Entry<d, a> next = itDescendingIterator.next();
            a value = next.getValue();
            while (value.bJ.compareTo(this.bJ) > 0 && !this.bN && this.bI.contains(next.getKey())) {
                c.a aVarE = e(value.bJ);
                d(b(aVarE));
                value.b(eVar, aVarE);
                al();
            }
        }
    }

    private void sync() {
        e eVar = this.bK.get();
        if (eVar == null) {
            Log.w("LifecycleRegistry", "LifecycleOwner is garbage collected, you shouldn't try dispatch new events from it.");
            return;
        }
        while (!ak()) {
            this.bN = false;
            if (this.bJ.compareTo(this.bI.af().getValue().bJ) < 0) {
                h(eVar);
            }
            Map.Entry<d, a> entryAg = this.bI.ag();
            if (!this.bN && entryAg != null && this.bJ.compareTo(entryAg.getValue().bJ) > 0) {
                g(eVar);
            }
        }
        this.bN = false;
    }

    static c.b a(c.b bVar, c.b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    static class a {
        c.b bJ;
        GenericLifecycleObserver bQ;

        a(d dVar, c.b bVar) {
            this.bQ = h.k(dVar);
            this.bJ = bVar;
        }

        void b(e eVar, c.a aVar) {
            c.b bVarB = f.b(aVar);
            this.bJ = f.a(this.bJ, bVarB);
            this.bQ.a(eVar, aVar);
            this.bJ = bVarB;
        }
    }
}
