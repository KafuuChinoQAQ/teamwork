package android.support.v7.widget;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class am {
    protected final RecyclerView.i alu;
    private int alv;
    final Rect ou;

    public abstract int bQ(View view);

    public abstract int bR(View view);

    public abstract int bS(View view);

    public abstract int bT(View view);

    public abstract int bU(View view);

    public abstract int bV(View view);

    public abstract void dW(int i);

    public abstract int getEnd();

    public abstract int getEndPadding();

    public abstract int getMode();

    public abstract int oi();

    public abstract int oj();

    public abstract int ok();

    public abstract int ol();

    private am(RecyclerView.i iVar) {
        this.alv = Integer.MIN_VALUE;
        this.ou = new Rect();
        this.alu = iVar;
    }

    public void og() {
        this.alv = ok();
    }

    public int oh() {
        if (Integer.MIN_VALUE == this.alv) {
            return 0;
        }
        return ok() - this.alv;
    }

    public static am a(RecyclerView.i iVar, int i) {
        switch (i) {
            case 0:
                return a(iVar);
            case 1:
                return b(iVar);
            default:
                throw new IllegalArgumentException("invalid orientation");
        }
    }

    public static am a(RecyclerView.i iVar) {
        return new am(iVar) { // from class: android.support.v7.widget.am.1
            @Override // android.support.v7.widget.am
            public int oj() {
                return this.alu.getWidth() - this.alu.getPaddingRight();
            }

            @Override // android.support.v7.widget.am
            public int getEnd() {
                return this.alu.getWidth();
            }

            @Override // android.support.v7.widget.am
            public void dW(int i) {
                this.alu.ea(i);
            }

            @Override // android.support.v7.widget.am
            public int oi() {
                return this.alu.getPaddingLeft();
            }

            @Override // android.support.v7.widget.am
            public int bU(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.alu.cl(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // android.support.v7.widget.am
            public int bV(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.alu.cm(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // android.support.v7.widget.am
            public int bR(View view) {
                return this.alu.cp(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).rightMargin;
            }

            @Override // android.support.v7.widget.am
            public int bQ(View view) {
                return this.alu.cn(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).leftMargin;
            }

            @Override // android.support.v7.widget.am
            public int bS(View view) {
                this.alu.b(view, true, this.ou);
                return this.ou.right;
            }

            @Override // android.support.v7.widget.am
            public int bT(View view) {
                this.alu.b(view, true, this.ou);
                return this.ou.left;
            }

            @Override // android.support.v7.widget.am
            public int ok() {
                return (this.alu.getWidth() - this.alu.getPaddingLeft()) - this.alu.getPaddingRight();
            }

            @Override // android.support.v7.widget.am
            public int getEndPadding() {
                return this.alu.getPaddingRight();
            }

            @Override // android.support.v7.widget.am
            public int getMode() {
                return this.alu.pk();
            }

            @Override // android.support.v7.widget.am
            public int ol() {
                return this.alu.pl();
            }
        };
    }

    public static am b(RecyclerView.i iVar) {
        return new am(iVar) { // from class: android.support.v7.widget.am.2
            @Override // android.support.v7.widget.am
            public int oj() {
                return this.alu.getHeight() - this.alu.getPaddingBottom();
            }

            @Override // android.support.v7.widget.am
            public int getEnd() {
                return this.alu.getHeight();
            }

            @Override // android.support.v7.widget.am
            public void dW(int i) {
                this.alu.dZ(i);
            }

            @Override // android.support.v7.widget.am
            public int oi() {
                return this.alu.getPaddingTop();
            }

            @Override // android.support.v7.widget.am
            public int bU(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.alu.cm(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // android.support.v7.widget.am
            public int bV(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.alu.cl(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // android.support.v7.widget.am
            public int bR(View view) {
                return this.alu.cq(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).bottomMargin;
            }

            @Override // android.support.v7.widget.am
            public int bQ(View view) {
                return this.alu.co(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).topMargin;
            }

            @Override // android.support.v7.widget.am
            public int bS(View view) {
                this.alu.b(view, true, this.ou);
                return this.ou.bottom;
            }

            @Override // android.support.v7.widget.am
            public int bT(View view) {
                this.alu.b(view, true, this.ou);
                return this.ou.top;
            }

            @Override // android.support.v7.widget.am
            public int ok() {
                return (this.alu.getHeight() - this.alu.getPaddingTop()) - this.alu.getPaddingBottom();
            }

            @Override // android.support.v7.widget.am
            public int getEndPadding() {
                return this.alu.getPaddingBottom();
            }

            @Override // android.support.v7.widget.am
            public int getMode() {
                return this.alu.pl();
            }

            @Override // android.support.v7.widget.am
            public int ol() {
                return this.alu.pk();
            }
        };
    }
}
