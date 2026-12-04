package com.ximalaya.ting.android.host.view.looperpage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.view.ViewPager;
import android.support.v4.view.o;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.g.z;
import com.ximalaya.ting.android.framework.view.ViewPagerInScroll;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class AutoScrollViewPager extends ViewPagerInScroll implements com.ximalaya.ting.android.host.view.looperpage.b.a<a> {
    b cAH;
    private boolean cAI;
    private int cAJ;
    private int cAK;
    private boolean cAL;
    private com.ximalaya.ting.android.framework.view.a cAM;
    private boolean cAN;
    private final Runnable cAO;
    c cAP;
    private com.ximalaya.ting.android.host.view.looperpage.b cAQ;
    private Handler mHandler;

    public interface a<D> {
        D getData();
    }

    public interface c<T extends a> {
        void a(int i, T t, View view);
    }

    static /* synthetic */ int d(AutoScrollViewPager autoScrollViewPager) {
        int i = autoScrollViewPager.cAJ;
        autoScrollViewPager.cAJ = i + 1;
        return i;
    }

    public void setEnableAutoScroll(boolean z) {
        this.cAL = z;
    }

    public void setSwapDuration(int i) {
        this.cAK = i;
    }

    public AutoScrollViewPager(Context context) {
        super(context);
        this.cAK = 3000;
        this.cAL = false;
        this.cAN = false;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.cAO = new Runnable() { // from class: com.ximalaya.ting.android.host.view.looperpage.AutoScrollViewPager.2
            @Override // java.lang.Runnable
            public void run() {
                AutoScrollViewPager.this.aih();
                if (t.aH(AutoScrollViewPager.this) && AutoScrollViewPager.this.cAH != null && AutoScrollViewPager.this.getDataSize() > 1 && !AutoScrollViewPager.this.cAI) {
                    AutoScrollViewPager.d(AutoScrollViewPager.this);
                    if (AutoScrollViewPager.this.cAJ >= AutoScrollViewPager.this.cAH.getCount()) {
                        AutoScrollViewPager.this.setCurrentItem(0, false);
                    } else {
                        AutoScrollViewPager autoScrollViewPager = AutoScrollViewPager.this;
                        autoScrollViewPager.setCurrentItem(autoScrollViewPager.cAJ);
                    }
                    AutoScrollViewPager.this.aig();
                }
            }
        };
        init();
    }

    public AutoScrollViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cAK = 3000;
        this.cAL = false;
        this.cAN = false;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.cAO = new Runnable() { // from class: com.ximalaya.ting.android.host.view.looperpage.AutoScrollViewPager.2
            @Override // java.lang.Runnable
            public void run() {
                AutoScrollViewPager.this.aih();
                if (t.aH(AutoScrollViewPager.this) && AutoScrollViewPager.this.cAH != null && AutoScrollViewPager.this.getDataSize() > 1 && !AutoScrollViewPager.this.cAI) {
                    AutoScrollViewPager.d(AutoScrollViewPager.this);
                    if (AutoScrollViewPager.this.cAJ >= AutoScrollViewPager.this.cAH.getCount()) {
                        AutoScrollViewPager.this.setCurrentItem(0, false);
                    } else {
                        AutoScrollViewPager autoScrollViewPager = AutoScrollViewPager.this;
                        autoScrollViewPager.setCurrentItem(autoScrollViewPager.cAJ);
                    }
                    AutoScrollViewPager.this.aig();
                }
            }
        };
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRealSize() {
        if (this.cAQ == null || getDataSize() == 0) {
            return 0;
        }
        return getDataSize() == 1 ? 1 : 300;
    }

    public void aig() {
        if (this.cAL) {
            this.mHandler.removeCallbacks(this.cAO);
            if (getDataSize() <= 1) {
                return;
            }
            this.mHandler.postDelayed(this.cAO, this.cAK);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
            case 2:
                this.cAI = true;
                aih();
                break;
            case 1:
            case 3:
            case 4:
                this.cAI = false;
                aig();
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getDataSize() {
        com.ximalaya.ting.android.host.view.looperpage.b bVar = this.cAQ;
        if (bVar != null) {
            return bVar.getCount();
        }
        return 0;
    }

    private void init() {
        setOffscreenPageLimit(2);
        this.cAH = new b();
        setAdapter(this.cAH);
        a(new ViewPager.e() { // from class: com.ximalaya.ting.android.host.view.looperpage.AutoScrollViewPager.1
            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageSelected(int i) {
                AutoScrollViewPager.this.cAJ = i;
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrollStateChanged(int i) {
                int dataSize;
                if (i == 0) {
                    if (AutoScrollViewPager.this.cAJ == 0) {
                        int realSize = AutoScrollViewPager.this.getRealSize() / 2;
                        AutoScrollViewPager.this.setCurrentItem(realSize - (realSize % AutoScrollViewPager.this.getDataSize()), false);
                    } else {
                        if (AutoScrollViewPager.this.cAJ < AutoScrollViewPager.this.getRealSize() - 1 || (dataSize = AutoScrollViewPager.this.getDataSize()) == 0) {
                            return;
                        }
                        AutoScrollViewPager.this.setCurrentItem(((((AutoScrollViewPager.this.getRealSize() / dataSize) / 2) * dataSize) + (AutoScrollViewPager.this.getRealSize() % dataSize)) - 1, false);
                    }
                }
            }
        });
        this.cAM = new com.ximalaya.ting.android.framework.view.a(getContext(), new DecelerateInterpolator());
        z.a(this, this.cAM);
    }

    public void aih() {
        if (this.cAL) {
            this.mHandler.removeCallbacks(this.cAO);
        }
    }

    @Override // android.support.v4.view.ViewPager
    public void setCurrentItem(int i) {
        b bVar = this.cAH;
        if (bVar == null || bVar.getCount() <= 0) {
            return;
        }
        try {
            super.setCurrentItem(i);
        } catch (Exception e) {
            e.printStackTrace();
            g.fy(e.getMessage());
        }
    }

    @Override // android.support.v4.view.ViewPager
    public void setCurrentItem(int i, boolean z) {
        b bVar = this.cAH;
        if (bVar == null || bVar.getCount() <= 0) {
            return;
        }
        try {
            super.setCurrentItem(i, z);
        } catch (Exception e) {
            e.printStackTrace();
            g.fy(e.getMessage());
        }
    }

    public void setFiexSpeedTime(int i) {
        com.ximalaya.ting.android.framework.view.a aVar = this.cAM;
        if (aVar != null) {
            aVar.jx(i);
        }
    }

    @Override // android.support.v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.cAN) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ximalaya.ting.android.framework.view.ViewPagerInScroll, android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.cAN) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setNoScroll(boolean z) {
        this.cAN = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b extends o {
        @Override // android.support.v4.view.o
        public boolean a(View view, Object obj) {
            return view == obj;
        }

        @Override // android.support.v4.view.o
        public int at(Object obj) {
            return -2;
        }

        private b() {
        }

        @Override // android.support.v4.view.o
        public void a(ViewGroup viewGroup, int i, Object obj) {
            if (AutoScrollViewPager.this.getDataSize() == 0) {
                return;
            }
            int dataSize = i % AutoScrollViewPager.this.getDataSize();
            if (AutoScrollViewPager.this.cAQ != null) {
                AutoScrollViewPager.this.cAQ.i(dataSize, obj);
            }
        }

        @Override // android.support.v4.view.o
        public int getCount() {
            return AutoScrollViewPager.this.getRealSize();
        }

        @Override // android.support.v4.view.o
        public Object b(ViewGroup viewGroup, int i) {
            if (i < 0 || i >= AutoScrollViewPager.this.getRealSize()) {
                i = 0;
            }
            if (AutoScrollViewPager.this.getDataSize() <= 0 || AutoScrollViewPager.this.cAQ == null) {
                return null;
            }
            final int dataSize = i % AutoScrollViewPager.this.getDataSize();
            View viewB = AutoScrollViewPager.this.cAQ.b(dataSize, viewGroup);
            if (viewB != null) {
                viewB.setOnClickListener(new AnonymousClass1(dataSize));
                AutoTraceHelper.a(viewB, new AutoTraceHelper.IDataProvider() { // from class: com.ximalaya.ting.android.host.view.looperpage.AutoScrollViewPager.b.2
                    @Override // com.ximalaya.ting.android.xmtrace.AutoTraceHelper.IDataProvider
                    public Object getModule() {
                        return null;
                    }

                    @Override // com.ximalaya.ting.android.xmtrace.AutoTraceHelper.IDataProvider
                    public String getModuleType() {
                        return null;
                    }

                    @Override // com.ximalaya.ting.android.xmtrace.AutoTraceHelper.IDataProvider
                    public Object getData() {
                        a aVar;
                        if (AutoScrollViewPager.this.cAQ == null || (aVar = (a) AutoScrollViewPager.this.cAQ.getItem(dataSize)) == null) {
                            return null;
                        }
                        return aVar.getData();
                    }
                });
            }
            AutoScrollViewPager.this.cAQ.O(viewB, dataSize);
            viewGroup.addView(viewB);
            return viewB;
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.looperpage.AutoScrollViewPager$b$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            final /* synthetic */ int cAS;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("AutoScrollViewPager.java", AnonymousClass1.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.looperpage.AutoScrollViewPager$LiveImageAdapter$1", "android.view.View", "view", "", "void"), 282);
            }

            AnonymousClass1(int i) {
                this.cAS = i;
            }

            static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
                if (q.KC().cV(view) && AutoScrollViewPager.this.cAP != null) {
                    AutoScrollViewPager.this.cAP.a(anonymousClass1.cAS, (a) AutoScrollViewPager.this.cAQ.getItem(anonymousClass1.cAS), view);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                f.Hn().b(new com.ximalaya.ting.android.host.view.looperpage.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        @Override // android.support.v4.view.o
        public void notifyDataSetChanged() {
            super.notifyDataSetChanged();
        }
    }

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        aig();
        setDisallowInterceptTouchEventView((ViewGroup) getParent(), true);
    }

    @Override // com.ximalaya.ting.android.framework.view.ViewPagerInScroll, android.support.v4.view.ViewPager, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        aih();
        super.onDetachedFromWindow();
        aih();
        com.ximalaya.ting.android.host.view.looperpage.b bVar = this.cAQ;
        if (bVar != null) {
            bVar.release();
        }
    }

    public void setPagerItemCLickListener(c cVar) {
        this.cAP = cVar;
    }

    public void setILoopPagerAdapter(com.ximalaya.ting.android.host.view.looperpage.b<Object> bVar) {
        com.ximalaya.ting.android.host.view.looperpage.b bVar2 = this.cAQ;
        if (bVar2 != null) {
            bVar2.a(null);
        }
        this.cAQ = bVar;
        com.ximalaya.ting.android.host.view.looperpage.b bVar3 = this.cAQ;
        if (bVar3 != null) {
            bVar3.a(this);
        }
        b bVar4 = this.cAH;
        if (bVar4 != null) {
            bVar4.notifyDataSetChanged();
        }
    }
}
