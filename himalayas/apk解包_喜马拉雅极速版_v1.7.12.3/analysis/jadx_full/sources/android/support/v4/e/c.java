package android.support.v4.e;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final android.support.v4.e.b KC = new e(null, false);
    public static final android.support.v4.e.b KD = new e(null, true);
    public static final android.support.v4.e.b KE = new e(b.KL, false);
    public static final android.support.v4.e.b KF = new e(b.KL, true);
    public static final android.support.v4.e.b KG = new e(a.KJ, false);
    public static final android.support.v4.e.b KH = f.KO;

    /* JADX INFO: renamed from: android.support.v4.e.c$c, reason: collision with other inner class name */
    private interface InterfaceC0017c {
        int a(CharSequence charSequence, int i, int i2);
    }

    static int bH(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
            case 2:
                return 0;
            default:
                return 2;
        }
    }

    static int bI(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
            case 2:
                return 0;
            default:
                switch (i) {
                    case 14:
                    case 15:
                        return 1;
                    case 16:
                    case 17:
                        return 0;
                    default:
                        return 2;
                }
        }
    }

    private static abstract class d implements android.support.v4.e.b {
        private final InterfaceC0017c KM;

        protected abstract boolean hq();

        d(InterfaceC0017c interfaceC0017c) {
            this.KM = interfaceC0017c;
        }

        @Override // android.support.v4.e.b
        public boolean isRtl(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            if (this.KM == null) {
                return hq();
            }
            return b(charSequence, i, i2);
        }

        private boolean b(CharSequence charSequence, int i, int i2) {
            switch (this.KM.a(charSequence, i, i2)) {
                case 0:
                    return true;
                case 1:
                    return false;
                default:
                    return hq();
            }
        }
    }

    private static class e extends d {
        private final boolean KN;

        e(InterfaceC0017c interfaceC0017c, boolean z) {
            super(interfaceC0017c);
            this.KN = z;
        }

        @Override // android.support.v4.e.c.d
        protected boolean hq() {
            return this.KN;
        }
    }

    private static class b implements InterfaceC0017c {
        static final b KL = new b();

        @Override // android.support.v4.e.c.InterfaceC0017c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int iBI = 2;
            while (i < i3 && iBI == 2) {
                iBI = c.bI(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return iBI;
        }

        private b() {
        }
    }

    private static class a implements InterfaceC0017c {
        static final a KJ = new a(true);
        static final a KK = new a(false);
        private final boolean KI;

        @Override // android.support.v4.e.c.InterfaceC0017c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                switch (c.bH(Character.getDirectionality(charSequence.charAt(i)))) {
                    case 0:
                        if (this.KI) {
                            return 0;
                        }
                        z = true;
                        break;
                    case 1:
                        if (!this.KI) {
                            return 1;
                        }
                        z = true;
                        break;
                        break;
                }
                i++;
            }
            if (z) {
                return this.KI ? 1 : 0;
            }
            return 2;
        }

        private a(boolean z) {
            this.KI = z;
        }
    }

    private static class f extends d {
        static final f KO = new f();

        f() {
            super(null);
        }

        @Override // android.support.v4.e.c.d
        protected boolean hq() {
            return android.support.v4.e.d.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        }
    }
}
