package android.support.v4.widget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g<T> {
    private final android.support.v4.f.k.a<ArrayList<T>> Qt = new android.support.v4.f.k.b(10);
    private final android.support.v4.f.m<T, ArrayList<T>> Qu = new android.support.v4.f.m<>();
    private final ArrayList<T> Qv = new ArrayList<>();
    private final HashSet<T> Qw = new HashSet<>();

    public void ax(T t) {
        if (this.Qu.containsKey(t)) {
            return;
        }
        this.Qu.put(t, null);
    }

    public boolean contains(T t) {
        return this.Qu.containsKey(t);
    }

    public void h(T t, T t2) {
        if (!this.Qu.containsKey(t) || !this.Qu.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListIu = this.Qu.get(t);
        if (arrayListIu == null) {
            arrayListIu = iu();
            this.Qu.put(t, arrayListIu);
        }
        arrayListIu.add(t2);
    }

    public List ay(T t) {
        return this.Qu.get(t);
    }

    public List<T> az(T t) {
        int size = this.Qu.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListValueAt = this.Qu.valueAt(i);
            if (arrayListValueAt != null && arrayListValueAt.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.Qu.keyAt(i));
            }
        }
        return arrayList;
    }

    public boolean aA(T t) {
        int size = this.Qu.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListValueAt = this.Qu.valueAt(i);
            if (arrayListValueAt != null && arrayListValueAt.contains(t)) {
                return true;
            }
        }
        return false;
    }

    public void clear() {
        int size = this.Qu.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListValueAt = this.Qu.valueAt(i);
            if (arrayListValueAt != null) {
                c(arrayListValueAt);
            }
        }
        this.Qu.clear();
    }

    public ArrayList<T> it() {
        this.Qv.clear();
        this.Qw.clear();
        int size = this.Qu.size();
        for (int i = 0; i < size; i++) {
            a(this.Qu.keyAt(i), this.Qv, this.Qw);
        }
        return this.Qv;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void a(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t)) {
            return;
        }
        if (hashSet.contains(t)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t);
        ArrayList<T> arrayList2 = this.Qu.get(t);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                a(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(t);
        arrayList.add(t);
    }

    private ArrayList<T> iu() {
        ArrayList<T> arrayListAP = this.Qt.aP();
        return arrayListAP == null ? new ArrayList<>() : arrayListAP;
    }

    private void c(ArrayList<T> arrayList) {
        arrayList.clear();
        this.Qt.o(arrayList);
    }
}
