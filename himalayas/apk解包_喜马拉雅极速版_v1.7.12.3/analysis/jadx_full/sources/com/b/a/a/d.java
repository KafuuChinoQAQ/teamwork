package com.b.a.a;

/* JADX INFO: loaded from: classes.dex */
final class d<A, B> {
    private final A aUx;
    private final B aUy;

    private d(A a2, B b2) {
        this.aUx = a2;
        this.aUy = b2;
    }

    public static <A, B> d<A, B> k(A a2, B b2) {
        return new d<>(a2, b2);
    }

    public A getFirst() {
        return this.aUx;
    }

    public int hashCode() {
        A a2 = this.aUx;
        int iHashCode = ((a2 == null ? 0 : a2.hashCode()) + 31) * 31;
        B b2 = this.aUy;
        return iHashCode + (b2 != null ? b2.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        A a2 = this.aUx;
        if (a2 == null) {
            if (dVar.aUx != null) {
                return false;
            }
        } else if (!a2.equals(dVar.aUx)) {
            return false;
        }
        B b2 = this.aUy;
        if (b2 == null) {
            if (dVar.aUy != null) {
                return false;
            }
        } else if (!b2.equals(dVar.aUy)) {
            return false;
        }
        return true;
    }
}
