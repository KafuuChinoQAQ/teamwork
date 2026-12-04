package android.arch.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public class CompositeGeneratedAdaptersObserver implements GenericLifecycleObserver {
    private final b[] bz;

    CompositeGeneratedAdaptersObserver(b[] bVarArr) {
        this.bz = bVarArr;
    }

    @Override // android.arch.lifecycle.GenericLifecycleObserver
    public void a(e eVar, c.a aVar) {
        i iVar = new i();
        for (b bVar : this.bz) {
            bVar.a(eVar, aVar, false, iVar);
        }
        for (b bVar2 : this.bz) {
            bVar2.a(eVar, aVar, true, iVar);
        }
    }
}
