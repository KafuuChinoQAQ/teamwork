package android.support.v7.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class bm {
    final b atd;
    a ate = new a();

    interface b {
        int cv(View view);

        int cw(View view);

        View getChildAt(int i);

        int pp();

        int pq();
    }

    bm(b bVar) {
        this.atd = bVar;
    }

    static class a {
        int atf = 0;
        int atg;
        int ath;
        int ati;
        int atj;

        int compare(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        a() {
        }

        void setBounds(int i, int i2, int i3, int i4) {
            this.atg = i;
            this.ath = i2;
            this.ati = i3;
            this.atj = i4;
        }

        void addFlags(int i) {
            this.atf = i | this.atf;
        }

        void rf() {
            this.atf = 0;
        }

        boolean rg() {
            int i = this.atf;
            if ((i & 7) != 0 && (i & (compare(this.ati, this.atg) << 0)) == 0) {
                return false;
            }
            int i2 = this.atf;
            if ((i2 & 112) != 0 && (i2 & (compare(this.ati, this.ath) << 4)) == 0) {
                return false;
            }
            int i3 = this.atf;
            if ((i3 & 1792) != 0 && (i3 & (compare(this.atj, this.atg) << 8)) == 0) {
                return false;
            }
            int i4 = this.atf;
            return (i4 & 28672) == 0 || (i4 & (compare(this.atj, this.ath) << 12)) != 0;
        }
    }

    View q(int i, int i2, int i3, int i4) {
        int iPp = this.atd.pp();
        int iPq = this.atd.pq();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View childAt = this.atd.getChildAt(i);
            this.ate.setBounds(iPp, iPq, this.atd.cv(childAt), this.atd.cw(childAt));
            if (i3 != 0) {
                this.ate.rf();
                this.ate.addFlags(i3);
                if (this.ate.rg()) {
                    return childAt;
                }
            }
            if (i4 != 0) {
                this.ate.rf();
                this.ate.addFlags(i4);
                if (this.ate.rg()) {
                    view = childAt;
                }
            }
            i += i5;
        }
        return view;
    }

    boolean J(View view, int i) {
        this.ate.setBounds(this.atd.pp(), this.atd.pq(), this.atd.cv(view), this.atd.cw(view));
        if (i == 0) {
            return false;
        }
        this.ate.rf();
        this.ate.addFlags(i);
        return this.ate.rg();
    }
}
