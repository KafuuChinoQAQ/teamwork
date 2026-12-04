package android.support.v7.widget;

/* JADX INFO: loaded from: classes.dex */
class bn {
    final android.support.v4.f.a<RecyclerView.v, a> atk = new android.support.v4.f.a<>();
    final android.support.v4.f.f<RecyclerView.v> atl = new android.support.v4.f.f<>();

    interface b {
        void c(RecyclerView.v vVar, RecyclerView.f.c cVar, RecyclerView.f.c cVar2);

        void d(RecyclerView.v vVar, RecyclerView.f.c cVar, RecyclerView.f.c cVar2);

        void e(RecyclerView.v vVar, RecyclerView.f.c cVar, RecyclerView.f.c cVar2);

        void l(RecyclerView.v vVar);
    }

    bn() {
    }

    void clear() {
        this.atk.clear();
        this.atl.clear();
    }

    void b(RecyclerView.v vVar, RecyclerView.f.c cVar) {
        a aVarRh = this.atk.get(vVar);
        if (aVarRh == null) {
            aVarRh = a.rh();
            this.atk.put(vVar, aVarRh);
        }
        aVarRh.atm = cVar;
        aVarRh.flags |= 4;
    }

    boolean J(RecyclerView.v vVar) {
        a aVar = this.atk.get(vVar);
        return (aVar == null || (aVar.flags & 1) == 0) ? false : true;
    }

    RecyclerView.f.c K(RecyclerView.v vVar) {
        return c(vVar, 4);
    }

    RecyclerView.f.c L(RecyclerView.v vVar) {
        return c(vVar, 8);
    }

    private RecyclerView.f.c c(RecyclerView.v vVar, int i) {
        a aVarValueAt;
        RecyclerView.f.c cVar;
        int iIndexOfKey = this.atk.indexOfKey(vVar);
        if (iIndexOfKey < 0 || (aVarValueAt = this.atk.valueAt(iIndexOfKey)) == null || (aVarValueAt.flags & i) == 0) {
            return null;
        }
        aVarValueAt.flags &= i ^ (-1);
        if (i == 4) {
            cVar = aVarValueAt.atm;
        } else if (i == 8) {
            cVar = aVarValueAt.atn;
        } else {
            throw new IllegalArgumentException("Must provide flag PRE or POST");
        }
        if ((aVarValueAt.flags & 12) == 0) {
            this.atk.removeAt(iIndexOfKey);
            a.a(aVarValueAt);
        }
        return cVar;
    }

    void a(long j, RecyclerView.v vVar) {
        this.atl.put(j, vVar);
    }

    void c(RecyclerView.v vVar, RecyclerView.f.c cVar) {
        a aVarRh = this.atk.get(vVar);
        if (aVarRh == null) {
            aVarRh = a.rh();
            this.atk.put(vVar, aVarRh);
        }
        aVarRh.flags |= 2;
        aVarRh.atm = cVar;
    }

    boolean M(RecyclerView.v vVar) {
        a aVar = this.atk.get(vVar);
        return (aVar == null || (aVar.flags & 4) == 0) ? false : true;
    }

    RecyclerView.v s(long j) {
        return this.atl.get(j);
    }

    void d(RecyclerView.v vVar, RecyclerView.f.c cVar) {
        a aVarRh = this.atk.get(vVar);
        if (aVarRh == null) {
            aVarRh = a.rh();
            this.atk.put(vVar, aVarRh);
        }
        aVarRh.atn = cVar;
        aVarRh.flags |= 8;
    }

    void N(RecyclerView.v vVar) {
        a aVarRh = this.atk.get(vVar);
        if (aVarRh == null) {
            aVarRh = a.rh();
            this.atk.put(vVar, aVarRh);
        }
        aVarRh.flags |= 1;
    }

    void O(RecyclerView.v vVar) {
        a aVar = this.atk.get(vVar);
        if (aVar == null) {
            return;
        }
        aVar.flags &= -2;
    }

    void a(b bVar) {
        for (int size = this.atk.size() - 1; size >= 0; size--) {
            RecyclerView.v vVarKeyAt = this.atk.keyAt(size);
            a aVarRemoveAt = this.atk.removeAt(size);
            if ((aVarRemoveAt.flags & 3) == 3) {
                bVar.l(vVarKeyAt);
            } else if ((aVarRemoveAt.flags & 1) != 0) {
                if (aVarRemoveAt.atm == null) {
                    bVar.l(vVarKeyAt);
                } else {
                    bVar.c(vVarKeyAt, aVarRemoveAt.atm, aVarRemoveAt.atn);
                }
            } else if ((aVarRemoveAt.flags & 14) == 14) {
                bVar.d(vVarKeyAt, aVarRemoveAt.atm, aVarRemoveAt.atn);
            } else if ((aVarRemoveAt.flags & 12) == 12) {
                bVar.e(vVarKeyAt, aVarRemoveAt.atm, aVarRemoveAt.atn);
            } else if ((aVarRemoveAt.flags & 4) != 0) {
                bVar.c(vVarKeyAt, aVarRemoveAt.atm, null);
            } else if ((aVarRemoveAt.flags & 8) != 0) {
                bVar.d(vVarKeyAt, aVarRemoveAt.atm, aVarRemoveAt.atn);
            } else {
                int i = aVarRemoveAt.flags;
            }
            a.a(aVarRemoveAt);
        }
    }

    void P(RecyclerView.v vVar) {
        for (int size = this.atl.size() - 1; size >= 0; size--) {
            if (vVar == this.atl.valueAt(size)) {
                this.atl.removeAt(size);
                break;
            }
        }
        a aVarRemove = this.atk.remove(vVar);
        if (aVarRemove != null) {
            a.a(aVarRemove);
        }
    }

    void onDetach() {
        a.ri();
    }

    public void Q(RecyclerView.v vVar) {
        O(vVar);
    }

    static class a {
        static android.support.v4.f.k.a<a> ato = new android.support.v4.f.k.b(20);
        RecyclerView.f.c atm;
        RecyclerView.f.c atn;
        int flags;

        private a() {
        }

        static a rh() {
            a aVarAP = ato.aP();
            return aVarAP == null ? new a() : aVarAP;
        }

        static void a(a aVar) {
            aVar.flags = 0;
            aVar.atm = null;
            aVar.atn = null;
            ato.o(aVar);
        }

        static void ri() {
            while (ato.aP() != null) {
            }
        }
    }
}
