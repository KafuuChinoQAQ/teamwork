package android.support.v4.f;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    public interface a<T> {
        T aP();

        boolean o(T t);
    }

    public static class b<T> implements a<T> {
        private final Object[] ga;
        private int gb;

        public b(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.ga = new Object[i];
        }

        @Override // android.support.v4.f.k.a
        public T aP() {
            int i = this.gb;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.ga;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.gb = i - 1;
            return t;
        }

        @Override // android.support.v4.f.k.a
        public boolean o(T t) {
            if (ar(t)) {
                throw new IllegalStateException("Already in the pool!");
            }
            int i = this.gb;
            Object[] objArr = this.ga;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.gb = i + 1;
            return true;
        }

        private boolean ar(T t) {
            for (int i = 0; i < this.gb; i++) {
                if (this.ga[i] == t) {
                    return true;
                }
            }
            return false;
        }
    }

    public static class c<T> extends b<T> {
        private final Object bc;

        public c(int i) {
            super(i);
            this.bc = new Object();
        }

        @Override // android.support.v4.f.k.b, android.support.v4.f.k.a
        public T aP() {
            T t;
            synchronized (this.bc) {
                t = (T) super.aP();
            }
            return t;
        }

        @Override // android.support.v4.f.k.b, android.support.v4.f.k.a
        public boolean o(T t) {
            boolean zO;
            synchronized (this.bc) {
                zO = super.o(t);
            }
            return zO;
        }
    }
}
