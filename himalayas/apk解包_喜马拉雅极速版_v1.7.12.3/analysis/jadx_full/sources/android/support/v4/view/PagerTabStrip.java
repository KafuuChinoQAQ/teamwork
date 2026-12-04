package android.support.v4.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    private int LX;
    private int LY;
    private int LZ;
    private int Ma;
    private int Mb;
    private int Mc;
    private final Paint Md;
    private int Me;
    private boolean Mf;
    private boolean Mg;
    private int Mh;
    private boolean Mi;
    private final Rect lp;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private int mTouchSlop;

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Md = new Paint();
        this.lp = new Rect();
        this.Me = 255;
        this.Mf = false;
        this.Mg = false;
        this.LX = this.Mx;
        this.Md.setColor(this.LX);
        float f = context.getResources().getDisplayMetrics().density;
        this.LY = (int) ((3.0f * f) + 0.5f);
        this.LZ = (int) ((6.0f * f) + 0.5f);
        this.Ma = (int) (64.0f * f);
        this.Mc = (int) ((16.0f * f) + 0.5f);
        this.Mh = (int) ((1.0f * f) + 0.5f);
        this.Mb = (int) ((f * 32.0f) + 0.5f);
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.Ml.setFocusable(true);
        this.Ml.setOnClickListener(new AnonymousClass1());
        this.Mn.setFocusable(true);
        this.Mn.setOnClickListener(new AnonymousClass2());
        if (getBackground() == null) {
            this.Mf = true;
        }
    }

    /* JADX INFO: renamed from: android.support.v4.view.PagerTabStrip$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PagerTabStrip.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v4.view.PagerTabStrip$1", "android.view.View", "v", "", "void"), 112);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            PagerTabStrip.this.Mk.setCurrentItem(PagerTabStrip.this.Mk.getCurrentItem() - 1);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new p(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: android.support.v4.view.PagerTabStrip$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PagerTabStrip.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v4.view.PagerTabStrip$2", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            PagerTabStrip.this.Mk.setCurrentItem(PagerTabStrip.this.Mk.getCurrentItem() + 1);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new q(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void setTabIndicatorColor(int i) {
        this.LX = i;
        this.Md.setColor(this.LX);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i) {
        setTabIndicatorColor(android.support.v4.content.a.m(getContext(), i));
    }

    public int getTabIndicatorColor() {
        return this.LX;
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.LZ;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    @Override // android.support.v4.view.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.Ma;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.Mg) {
            return;
        }
        this.Mf = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        if (this.Mg) {
            return;
        }
        this.Mf = (i & WebView.NIGHT_MODE_COLOR) == 0;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        if (this.Mg) {
            return;
        }
        this.Mf = i == 0;
    }

    public void setDrawFullUnderline(boolean z) {
        this.Mf = z;
        this.Mg = true;
        invalidate();
    }

    public boolean getDrawFullUnderline() {
        return this.Mf;
    }

    @Override // android.support.v4.view.PagerTitleStrip
    int getMinHeight() {
        return Math.max(super.getMinHeight(), this.Mb);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.Mi) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        switch (action) {
            case 0:
                this.mInitialMotionX = x;
                this.mInitialMotionY = y;
                this.Mi = false;
                return true;
            case 1:
                if (x < this.Mm.getLeft() - this.Mc) {
                    this.Mk.setCurrentItem(this.Mk.getCurrentItem() - 1);
                } else if (x > this.Mm.getRight() + this.Mc) {
                    this.Mk.setCurrentItem(this.Mk.getCurrentItem() + 1);
                }
                return true;
            case 2:
                if (Math.abs(x - this.mInitialMotionX) > this.mTouchSlop || Math.abs(y - this.mInitialMotionY) > this.mTouchSlop) {
                    this.Mi = true;
                }
                return true;
            default:
                return true;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.Mm.getLeft() - this.Mc;
        int right = this.Mm.getRight() + this.Mc;
        int i = height - this.LY;
        this.Md.setColor((this.Me << 24) | (this.LX & 16777215));
        float f = height;
        canvas.drawRect(left, i, right, f, this.Md);
        if (this.Mf) {
            this.Md.setColor((-16777216) | (this.LX & 16777215));
            canvas.drawRect(getPaddingLeft(), height - this.Mh, getWidth() - getPaddingRight(), f, this.Md);
        }
    }

    @Override // android.support.v4.view.PagerTitleStrip
    void a(int i, float f, boolean z) {
        Rect rect = this.lp;
        int height = getHeight();
        int left = this.Mm.getLeft() - this.Mc;
        int right = this.Mm.getRight() + this.Mc;
        int i2 = height - this.LY;
        rect.set(left, i2, right, height);
        super.a(i, f, z);
        this.Me = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.Mm.getLeft() - this.Mc, i2, this.Mm.getRight() + this.Mc, height);
        invalidate(rect);
    }
}
