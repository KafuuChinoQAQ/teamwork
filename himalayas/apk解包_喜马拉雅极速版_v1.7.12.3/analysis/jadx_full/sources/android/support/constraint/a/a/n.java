package android.support.constraint.a.a;

/* JADX INFO: loaded from: classes.dex */
public class n extends o {
    float value = 0.0f;

    @Override // android.support.constraint.a.a.o
    public void reset() {
        super.reset();
        this.value = 0.0f;
    }

    public void T(int i) {
        if (this.state == 0 || this.value != i) {
            this.value = i;
            if (this.state == 1) {
                invalidate();
            }
            bR();
        }
    }

    public void remove() {
        this.state = 2;
    }
}
