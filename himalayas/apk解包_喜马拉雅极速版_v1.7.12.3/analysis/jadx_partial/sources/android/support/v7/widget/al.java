package android.support.v7.widget;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class al {
    final a alt;

    interface a {
        h.b a(int i, int i2, int i3, Object obj);

        void g(h.b bVar);
    }

    al(a aVar) {
        this.alt = aVar;
    }

    void o(List<h.b> list) {
        while (true) {
            int iP = p(list);
            if (iP == -1) {
                return;
            } else {
                b(list, iP, iP + 1);
            }
        }
    }

    private void b(List<h.b> list, int i, int i2) {
        h.b bVar = list.get(i);
        h.b bVar2 = list.get(i2);
        int i3 = bVar2.Bz;
        if (i3 != 4) {
            switch (i3) {
                case 1:
                    b(list, i, bVar, i2, bVar2);
                    break;
                case 2:
                    a(list, i, bVar, i2, bVar2);
                    break;
            }
        }
        c(list, i, bVar, i2, bVar2);
    }

    void a(List<h.b> list, int i, h.b bVar, int i2, h.b bVar2) {
        boolean z;
        boolean z2 = false;
        if (bVar.afC < bVar.itemCount) {
            if (bVar2.afC == bVar.afC && bVar2.itemCount == bVar.itemCount - bVar.afC) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (bVar2.afC == bVar.itemCount + 1 && bVar2.itemCount == bVar.afC - bVar.itemCount) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        if (bVar.itemCount < bVar2.afC) {
            bVar2.afC--;
        } else if (bVar.itemCount < bVar2.afC + bVar2.itemCount) {
            bVar2.itemCount--;
            bVar.Bz = 2;
            bVar.itemCount = 1;
            if (bVar2.itemCount == 0) {
                list.remove(i2);
                this.alt.g(bVar2);
                return;
            }
            return;
        }
        h.b bVarA = null;
        if (bVar.afC <= bVar2.afC) {
            bVar2.afC++;
        } else if (bVar.afC < bVar2.afC + bVar2.itemCount) {
            bVarA = this.alt.a(2, bVar.afC + 1, (bVar2.afC + bVar2.itemCount) - bVar.afC, null);
            bVar2.itemCount = bVar.afC - bVar2.afC;
        }
        if (z2) {
            list.set(i, bVar2);
            list.remove(i2);
            this.alt.g(bVar);
            return;
        }
        if (z) {
            if (bVarA != null) {
                if (bVar.afC > bVarA.afC) {
                    bVar.afC -= bVarA.itemCount;
                }
                if (bVar.itemCount > bVarA.afC) {
                    bVar.itemCount -= bVarA.itemCount;
                }
            }
            if (bVar.afC > bVar2.afC) {
                bVar.afC -= bVar2.itemCount;
            }
            if (bVar.itemCount > bVar2.afC) {
                bVar.itemCount -= bVar2.itemCount;
            }
        } else {
            if (bVarA != null) {
                if (bVar.afC >= bVarA.afC) {
                    bVar.afC -= bVarA.itemCount;
                }
                if (bVar.itemCount >= bVarA.afC) {
                    bVar.itemCount -= bVarA.itemCount;
                }
            }
            if (bVar.afC >= bVar2.afC) {
                bVar.afC -= bVar2.itemCount;
            }
            if (bVar.itemCount >= bVar2.afC) {
                bVar.itemCount -= bVar2.itemCount;
            }
        }
        list.set(i, bVar2);
        if (bVar.afC != bVar.itemCount) {
            list.set(i2, bVar);
        } else {
            list.remove(i2);
        }
        if (bVarA != null) {
            list.add(i, bVarA);
        }
    }

    private void b(List<h.b> list, int i, h.b bVar, int i2, h.b bVar2) {
        int i3 = bVar.itemCount < bVar2.afC ? -1 : 0;
        if (bVar.afC < bVar2.afC) {
            i3++;
        }
        if (bVar2.afC <= bVar.afC) {
            bVar.afC += bVar2.itemCount;
        }
        if (bVar2.afC <= bVar.itemCount) {
            bVar.itemCount += bVar2.itemCount;
        }
        bVar2.afC += i3;
        list.set(i, bVar2);
        list.set(i2, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    /* JADX WARN: Code duplicated, block: B:20:0x006b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    void c(List<h.b> list, int i, h.b bVar, int i2, h.b bVar2) {
        h.b bVarA;
        h.b bVarA2 = null;
        if (bVar.itemCount < bVar2.afC) {
            bVar2.afC--;
        } else {
            if (bVar.itemCount < bVar2.afC + bVar2.itemCount) {
                bVar2.itemCount--;
                bVarA = this.alt.a(4, bVar.afC, 1, bVar2.afD);
            }
            if (bVar.afC <= bVar2.afC) {
                bVar2.afC++;
            } else if (bVar.afC < bVar2.afC + bVar2.itemCount) {
                int i3 = (bVar2.afC + bVar2.itemCount) - bVar.afC;
                bVarA2 = this.alt.a(4, bVar.afC + 1, i3, bVar2.afD);
                bVar2.itemCount -= i3;
            }
            list.set(i2, bVar);
            if (bVar2.itemCount > 0) {
                list.set(i, bVar2);
            } else {
                list.remove(i);
                this.alt.g(bVar2);
            }
            if (bVarA != null) {
                list.add(i, bVarA);
            }
            if (bVarA2 != null) {
                list.add(i, bVarA2);
            }
        }
        bVarA = null;
        if (bVar.afC <= bVar2.afC) {
            bVar2.afC++;
        } else if (bVar.afC < bVar2.afC + bVar2.itemCount) {
            int i4 = (bVar2.afC + bVar2.itemCount) - bVar.afC;
            bVarA2 = this.alt.a(4, bVar.afC + 1, i4, bVar2.afD);
            bVar2.itemCount -= i4;
        }
        list.set(i2, bVar);
        if (bVar2.itemCount > 0) {
            list.set(i, bVar2);
        } else {
            list.remove(i);
            this.alt.g(bVar2);
        }
        if (bVarA != null) {
            list.add(i, bVarA);
        }
        if (bVarA2 != null) {
            list.add(i, bVarA2);
        }
    }

    private int p(List<h.b> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).Bz != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }
}
