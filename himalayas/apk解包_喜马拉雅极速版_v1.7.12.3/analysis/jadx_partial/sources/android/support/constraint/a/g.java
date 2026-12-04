package android.support.constraint.a;

/* JADX INFO: loaded from: classes.dex */
final class g {

    interface a<T> {
        T aP();

        void b(T[] tArr, int i);

        boolean o(T t);
    }

    static class b<T> implements a<T> {
        private final Object[] ga;
        private int gb;

        b(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.ga = new Object[i];
        }

        @Override // android.support.constraint.a.g.a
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

        @Override // android.support.constraint.a.g.a
        public boolean o(T t) {
            int i = this.gb;
            Object[] objArr = this.ga;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.gb = i + 1;
            return true;
        }

        @Override // android.support.constraint.a.g.a
        public void b(T[] tArr, int i) {
            if (i > tArr.length) {
                i = tArr.length;
            }
            for (int i2 = 0; i2 < i; i2++) {
                T t = tArr[i2];
                int i3 = this.gb;
                Object[] objArr = this.ga;
                if (i3 < objArr.length) {
                    objArr[i3] = t;
                    this.gb = i3 + 1;
                }
            }
        }
    }
}
