package com.ximalaya.ting.android.framework.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.o;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.bugly.crashreport.CrashReport;
import com.umeng.analytics.MobclickAgent;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.c.m;
import com.ximalaya.ting.android.framework.g.z;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseFragment extends Fragment {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static final org.a.a.a.InterfaceC0333a bsq = null;
    private static final org.a.a.a.InterfaceC0333a bsr = null;
    private static final org.a.a.a.InterfaceC0333a bss = null;
    private static final org.a.a.a.InterfaceC0333a bst = null;
    private static final org.a.a.a.InterfaceC0333a bsu = null;
    private static final org.a.a.a.InterfaceC0333a bsv = null;
    protected boolean brR;
    private boolean brS;
    private SlideView.a brT;
    private SlideView.b brU;
    private SlideView brV;
    public View brW;
    public View brX;
    public View brY;
    public View brZ;
    private Set<com.ximalaya.ting.android.framework.g.e<ImageView>> bsa;
    private ViewGroup.LayoutParams bsb;
    private boolean bsc;
    public boolean bsd;
    public int bse;
    protected int bsf;
    private int bsg;
    private boolean bsh;
    private boolean bsi;
    private boolean bsj;
    public boolean bsk;
    private boolean bsl;
    private boolean bsm;
    private boolean bsn;
    int bso;
    private Bundle bsp;
    protected Activity mActivity;
    protected Context mContext;

    /* JADX INFO: loaded from: classes2.dex */
    public enum a {
        OK,
        NETWOEKERROR,
        NOCONTENT,
        LOADING
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BaseFragment.java", BaseFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 380);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 384);
        aJs = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 396);
        bsq = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 431);
        bsr = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 435);
        bss = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 448);
        bst = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 465);
        bsu = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 469);
        bsv = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 482);
    }

    protected abstract void B(Bundle bundle);

    protected abstract String IQ();

    protected abstract View IR();

    protected abstract View IS();

    public abstract int Iy();

    protected boolean Jb() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void loadData();

    public void onRefresh() {
    }

    protected abstract View wI();

    public BaseFragment() {
        this.brR = false;
        this.brS = false;
        this.bsa = new HashSet();
        this.bsc = false;
        this.bsd = false;
        this.bse = Integer.MIN_VALUE;
        this.bsf = 0;
        this.bsg = com.ximalaya.ting.android.framework.c.d.framework_white_ffffff;
        this.bsh = true;
        this.bsi = false;
        this.bsj = true;
        this.bsk = false;
        this.bsl = false;
        this.bsm = true;
        this.bsn = false;
        this.bso = 0;
        this.mContext = BaseApplication.getMyApplicationContext();
    }

    public BaseFragment(boolean z, SlideView.a aVar) {
        this(z, 0, aVar);
    }

    public BaseFragment(boolean z, int i, SlideView.a aVar) {
        this(z, i, aVar, com.ximalaya.ting.android.framework.c.d.framework_white_ffffff);
    }

    public BaseFragment(boolean z, int i, SlideView.a aVar, int i2) {
        this.brR = false;
        this.brS = false;
        this.bsa = new HashSet();
        this.bsc = false;
        this.bsd = false;
        this.bse = Integer.MIN_VALUE;
        this.bsf = 0;
        this.bsg = com.ximalaya.ting.android.framework.c.d.framework_white_ffffff;
        this.bsh = true;
        this.bsi = false;
        this.bsj = true;
        this.bsk = false;
        this.bsl = false;
        this.bsm = true;
        this.bsn = false;
        this.bso = 0;
        this.mContext = BaseApplication.getMyApplicationContext();
        this.brS = z;
        this.brT = aVar;
        this.bsf = i;
        this.bsg = i2;
    }

    public BaseFragment(boolean z, int i, SlideView.a aVar, boolean z2) {
        this.brR = false;
        this.brS = false;
        this.bsa = new HashSet();
        this.bsc = false;
        this.bsd = false;
        this.bse = Integer.MIN_VALUE;
        this.bsf = 0;
        this.bsg = com.ximalaya.ting.android.framework.c.d.framework_white_ffffff;
        this.bsh = true;
        this.bsi = false;
        this.bsj = true;
        this.bsk = false;
        this.bsl = false;
        this.bsm = true;
        this.bsn = false;
        this.bso = 0;
        this.mContext = BaseApplication.getMyApplicationContext();
        this.brS = z;
        this.brT = aVar;
        this.bsf = i;
        this.bsh = z2;
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.ximalaya.ting.android.xmutil.d.i("CurrentFragment:", getClass().getSimpleName());
        if (bundle != null) {
            boolean z = bundle.getBoolean("STATE_SAVE_IS_HIDDEN");
            o oVarFK = eZ().fK();
            if (z) {
                oVarFK.b(this);
            } else {
                oVarFK.c(this);
            }
            oVarFK.commitAllowingStateLoss();
        }
    }

    public boolean IG() {
        return this.brS;
    }

    public void cM(boolean z) {
        this.brS = z;
    }

    @Override // android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("STATE_SAVE_IS_HIDDEN", isHidden());
    }

    @Override // android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (isAdded()) {
            if (z) {
                onPause();
            } else {
                IJ();
            }
            i(this, z);
            PluginAgent.onFragmentHiddenChanged(this, z);
            com.ximalaya.ting.android.firework.a.onFragmentHiddenChanged(this, z);
        }
    }

    private static void i(Fragment fragment, boolean z) {
        if (fragment == null || !fragment.isAdded() || fragment.fa() == null || fragment.fa().getFragments() == null) {
            return;
        }
        for (Fragment fragment2 : fragment.fa().getFragments()) {
            if (fragment2 != null && fragment2.isAdded()) {
                j(fragment2, z);
                i(fragment2, z);
            }
        }
    }

    private static void j(Fragment fragment, boolean z) {
        if (fragment == null || !fragment.isAdded()) {
            return;
        }
        if (z) {
            fragment.onPause();
        } else {
            fragment.onResume();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        CrashReport.putUserData(this.mContext, "Fragment", getClass().getName());
        MobclickAgent.onPageStart(getClass().getName());
        com.ximalaya.ting.android.framework.d.Iu().bS(this.mContext);
        if (isAdded()) {
            super.onResume();
            if (!isHidden() && getUserVisibleHint() && II()) {
                IJ();
            }
        }
        PluginAgent.onFragmentResume(this);
        com.ximalaya.ting.android.firework.a.onFragmentResume(this);
    }

    public boolean IH() {
        return !isHidden() && getUserVisibleHint() && isResumed() && II();
    }

    protected boolean II() {
        for (Fragment fragmentFc = fc(); fragmentFc != null; fragmentFc = fragmentFc.fc()) {
            if (fragmentFc.isHidden() || !fragmentFc.getUserVisibleHint()) {
                return false;
            }
        }
        return true;
    }

    public void IJ() {
        IV();
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        MobclickAgent.onPageEnd(getClass().getName());
        IW();
        PluginAgent.onFragmentPause(this);
        com.ximalaya.ting.android.firework.a.onFragmentPause(this);
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mActivity = activity;
    }

    @Override // android.support.v4.app.Fragment
    public boolean getUserVisibleHint() {
        return this.bsj;
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        this.bsj = z;
        com.ximalaya.ting.android.xmutil.d.log("BaseFragment0:" + getClass().getName() + " : setUserVisibleHint = " + z);
        if (eZ() != null) {
            super.setUserVisibleHint(z);
        } else {
            try {
                Class<?> superclass = getClass();
                while (superclass != Fragment.class && superclass != android.app.Fragment.class) {
                    superclass = superclass.getSuperclass();
                }
                Field declaredField = superclass.getDeclaredField("mUserVisibleHint");
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    declaredField.setBoolean(this, z);
                }
                Field declaredField2 = superclass.getDeclaredField("mDeferStart");
                if (declaredField2 != null) {
                    declaredField2.setAccessible(true);
                    declaredField2.setBoolean(this, !z);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        if (isAdded()) {
            if (z) {
                IV();
            }
            if (Jb()) {
                k(this, z);
            }
            if (z && !this.brR) {
                this.brR = true;
                loadData();
                com.ximalaya.ting.android.xmutil.d.log(this + "__setUserVisibleHint_loadData");
            }
            PluginAgent.setFragmentUserVisibleHint(this, z);
            com.ximalaya.ting.android.firework.a.setFragmentUserVisibleHint(this, z);
        }
    }

    private static void k(Fragment fragment, boolean z) {
        if (fragment == null || !fragment.isAdded() || fragment.fa() == null || fragment.fa().getFragments() == null) {
            return;
        }
        for (Fragment fragment2 : fragment.fa().getFragments()) {
            if (fragment2 != null && fragment2.isAdded()) {
                l(fragment2, z);
                k(fragment2, z);
            }
        }
    }

    private static void l(Fragment fragment, boolean z) {
        if (fragment == null || !fragment.isAdded()) {
            return;
        }
        fragment.setUserVisibleHint(z);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewIR;
        Object frameLayout;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        boolean z = false;
        if (this.brS) {
            this.brV = new SlideView(eY(), this.bsf, this.bsg);
            this.brV.setFullSlideAble(this.bsh);
            try {
                int iIy = Iy();
                ViewGroup contentView = this.brV.getContentView();
            } catch (Resources.NotFoundException unused) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(eY());
                int iIy2 = Iy();
                ViewGroup contentView2 = this.brV.getContentView();
            } catch (Throwable th) {
                if (this.bso == 0 && (th instanceof NullPointerException)) {
                    String message = th.getMessage();
                    if (!TextUtils.isEmpty(message) && message.contains("StringBlock")) {
                        FragmentActivity fragmentActivityEY = eY();
                        if (fragmentActivityEY != null) {
                            this.bso++;
                            a(fragmentActivityEY.getAssets());
                            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(eY());
                            int iIy3 = Iy();
                            ViewGroup contentView3 = this.brV.getContentView();
                            z = true;
                        }
                        CrashReport.postCatchedException(new Exception("StringBlockGetNullPointerException errormessage : " + th.getMessage() + " fragment name :" + getClass().getName()));
                    }
                }
                if (!z) {
                    CrashReport.postCatchedException(new Exception("BaseFragment.onCreateView errormessage : " + th.getMessage() + " fragment name :" + getClass().getName()));
                    throw th;
                }
            }
            this.brW = this.brV;
            this.bsk = true;
        } else {
            View viewWI = wI();
            View viewIS = null;
            if (viewWI == null) {
                viewIR = IR();
                if (viewIR == null) {
                    viewIS = IS();
                }
            } else {
                viewIR = null;
            }
            if (viewWI != null || viewIR != null || viewIS != null) {
                int i = this.bsf;
                if (i == 1) {
                    frameLayout = new RelativeLayout(eY());
                } else if (i == 2) {
                    frameLayout = new LinearLayout(eY());
                } else {
                    frameLayout = new FrameLayout(eY());
                }
                try {
                    int iIy4 = Iy();
                    this.brW = (View) com.ximalaya.a.c.Hm().a(new j(new Object[]{this, layoutInflater, org.a.b.a.b.pc(iIy4), frameLayout, org.a.b.a.b.gJ(true), org.a.b.b.b.a(bsq, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(iIy4), frameLayout, org.a.b.a.b.gJ(true)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
                } catch (Resources.NotFoundException unused2) {
                    LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(eY());
                    int iIy5 = Iy();
                    this.brW = (View) com.ximalaya.a.c.Hm().a(new k(new Object[]{this, layoutInflaterFrom3, org.a.b.a.b.pc(iIy5), frameLayout, org.a.b.a.b.gJ(true), org.a.b.b.b.a(bsr, (Object) this, (Object) layoutInflaterFrom3, new Object[]{org.a.b.a.b.pc(iIy5), frameLayout, org.a.b.a.b.gJ(true)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
                } catch (Throwable th2) {
                    if (this.bso == 0 && (th2 instanceof NullPointerException)) {
                        String message2 = th2.getMessage();
                        if (!TextUtils.isEmpty(message2) && message2.contains("StringBlock")) {
                            FragmentActivity fragmentActivityEY2 = eY();
                            if (fragmentActivityEY2 != null) {
                                this.bso++;
                                a(fragmentActivityEY2.getAssets());
                                LayoutInflater layoutInflaterFrom4 = LayoutInflater.from(eY());
                                int iIy6 = Iy();
                                this.brW = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflaterFrom4, org.a.b.a.b.pc(iIy6), frameLayout, org.a.b.a.b.gJ(true), org.a.b.b.b.a(bss, (Object) this, (Object) layoutInflaterFrom4, new Object[]{org.a.b.a.b.pc(iIy6), frameLayout, org.a.b.a.b.gJ(true)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
                                z = true;
                            }
                            CrashReport.postCatchedException(new Exception("StringBlockGetNullPointerException errormessage : " + th2.getMessage() + " fragment name :" + getClass().getName()));
                        }
                    }
                    if (!z) {
                        CrashReport.postCatchedException(new Exception("BaseFragment.onCreateView errormessage : " + th2.getMessage() + " fragment name :" + getClass().getName()));
                        throw th2;
                    }
                }
                this.bsk = true;
            } else {
                this.bsk = false;
                try {
                    int iIy7 = Iy();
                    this.brW = (View) com.ximalaya.a.c.Hm().a(new e(new Object[]{this, layoutInflater, org.a.b.a.b.pc(iIy7), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(bst, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(iIy7), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
                } catch (Resources.NotFoundException unused3) {
                    LayoutInflater layoutInflaterFrom5 = LayoutInflater.from(eY());
                    int iIy8 = Iy();
                    this.brW = (View) com.ximalaya.a.c.Hm().a(new f(new Object[]{this, layoutInflaterFrom5, org.a.b.a.b.pc(iIy8), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(bsu, (Object) this, (Object) layoutInflaterFrom5, new Object[]{org.a.b.a.b.pc(iIy8), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
                } catch (Throwable th3) {
                    if (this.bso == 0 && (th3 instanceof NullPointerException)) {
                        String message3 = th3.getMessage();
                        if (!TextUtils.isEmpty(message3) && message3.contains("StringBlock")) {
                            FragmentActivity fragmentActivityEY3 = eY();
                            if (fragmentActivityEY3 != null) {
                                this.bso++;
                                a(fragmentActivityEY3.getAssets());
                                LayoutInflater layoutInflaterFrom6 = LayoutInflater.from(eY());
                                int iIy9 = Iy();
                                this.brW = (View) com.ximalaya.a.c.Hm().a(new g(new Object[]{this, layoutInflaterFrom6, org.a.b.a.b.pc(iIy9), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(bsv, (Object) this, (Object) layoutInflaterFrom6, new Object[]{org.a.b.a.b.pc(iIy9), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
                                z = true;
                            }
                            CrashReport.postCatchedException(new Exception("StringBlockGetNullPointerException errormessage : " + th3.getMessage() + " fragment name :" + getClass().getName()));
                        }
                    }
                    if (!z) {
                        throw th3;
                    }
                }
                IK();
                return this.brW;
            }
        }
        this.brW.setLayoutParams(layoutParams);
        this.brW.setClickable(true);
        View view = this.brW;
        if (view instanceof FrameLayout) {
            this.bsb = new FrameLayout.LayoutParams(-2, -2);
            ((FrameLayout.LayoutParams) this.bsb).gravity = 17;
        } else if (view instanceof RelativeLayout) {
            this.bsb = new RelativeLayout.LayoutParams(-2, -2);
            ((RelativeLayout.LayoutParams) this.bsb).addRule(13);
        } else if (view instanceof LinearLayout) {
            this.bsb = new LinearLayout.LayoutParams(-2, -2);
            ((LinearLayout.LayoutParams) this.bsb).gravity = 17;
        } else {
            this.bsb = new ViewGroup.LayoutParams(-2, -2);
        }
        IK();
        return this.brW;
    }

    static final View a(BaseFragment baseFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    static final View b(BaseFragment baseFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    static final View c(BaseFragment baseFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    static final View d(BaseFragment baseFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    static final View e(BaseFragment baseFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    static final View f(BaseFragment baseFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    static final View g(BaseFragment baseFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    static final View h(BaseFragment baseFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    static final View i(BaseFragment baseFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private void IK() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (m.but) {
            View[] viewArr = m.buu ? new View[2] : new View[1];
            com.ximalaya.ting.android.framework.g.b.a((ViewGroup) this.brW, this.mContext, viewArr);
            if (viewArr[0] != null && (layoutParams2 = viewArr[0].getLayoutParams()) != null && (layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
                layoutParams2.height += com.ximalaya.ting.android.framework.g.b.cq(this.mContext);
                viewArr[0].setLayoutParams(layoutParams2);
                viewArr[0].setPadding(viewArr[0].getPaddingLeft(), viewArr[0].getPaddingTop() + com.ximalaya.ting.android.framework.g.b.cq(this.mContext), viewArr[0].getPaddingRight(), viewArr[0].getPaddingBottom());
            }
            if (!m.buu || viewArr[1] == null || viewArr[1] == viewArr[0] || (layoutParams = viewArr[1].getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            layoutParams.height += com.ximalaya.ting.android.framework.g.b.cq(this.mContext);
            viewArr[1].setLayoutParams(layoutParams);
            viewArr[1].setPadding(viewArr[1].getPaddingLeft(), viewArr[1].getPaddingTop() + com.ximalaya.ting.android.framework.g.b.cq(this.mContext), viewArr[1].getPaddingRight(), viewArr[1].getPaddingBottom());
        }
    }

    public void setOnFinishListener(SlideView.a aVar) {
        SlideView slideView = this.brV;
        if (slideView == null || aVar == null) {
            return;
        }
        this.brT = aVar;
        slideView.setOnFinishListener(this.brT);
    }

    public void IL() {
        this.brT = null;
        SlideView slideView = this.brV;
        if (slideView != null) {
            slideView.setOnFinishListener(null);
        }
    }

    public SlideView.a IM() {
        return this.brT;
    }

    public boolean IN() {
        return this.bsc;
    }

    public void setSlideListener(SlideView.b bVar) {
        SlideView slideView = this.brV;
        if (slideView != null) {
            this.brU = bVar;
            slideView.setOnSlideListener(this.brU);
        }
    }

    public void IO() {
        this.brU = null;
        SlideView slideView = this.brV;
        if (slideView != null) {
            slideView.setOnSlideListener(null);
        }
    }

    private void IP() {
        String strIQ = IQ();
        View view = getView();
        if (view != null) {
            com.ximalaya.ting.android.firework.a.d(view, strIQ);
            eR(strIQ);
        }
    }

    public void a(a aVar) {
        a(aVar, false);
    }

    public void a(a aVar, boolean z) {
        View view;
        View view2;
        View view3;
        if (IX()) {
            switch (aVar) {
                case NETWOEKERROR:
                    View view4 = this.brX;
                    if (view4 != null) {
                        ViewGroup viewGroup = (ViewGroup) view4.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(this.brX);
                        }
                        this.brX = null;
                    }
                    View view5 = this.brZ;
                    if (view5 != null) {
                        ViewGroup viewGroup2 = (ViewGroup) view5.getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(this.brZ);
                        }
                        this.brZ = null;
                    }
                    if (z && (view = this.brY) != null) {
                        ViewGroup viewGroup3 = (ViewGroup) view.getParent();
                        if (viewGroup3 != null) {
                            viewGroup3.removeView(this.brY);
                        }
                        this.brY = null;
                    }
                    View view6 = this.brY;
                    if (view6 == null) {
                        this.brY = IR();
                        View view7 = this.brY;
                        if (view7 != null && this.brW != null) {
                            view7.setVisibility(0);
                            a((ViewGroup) this.brW, this.brY, this.bsb, aVar);
                        }
                    } else {
                        view6.bringToFront();
                    }
                    View view8 = this.brY;
                    if (view8 != null) {
                        if (this.bsm) {
                            view8.setOnClickListener(new AnonymousClass1());
                            AutoTraceHelper.d(this.brY, "");
                        } else {
                            view8.setOnClickListener(null);
                        }
                    }
                    break;
                case NOCONTENT:
                    View view9 = this.brY;
                    if (view9 != null) {
                        ViewGroup viewGroup4 = (ViewGroup) view9.getParent();
                        if (viewGroup4 != null) {
                            viewGroup4.removeView(this.brY);
                        }
                        this.brY = null;
                    }
                    View view10 = this.brX;
                    if (view10 != null) {
                        ViewGroup viewGroup5 = (ViewGroup) view10.getParent();
                        if (viewGroup5 != null) {
                            viewGroup5.removeView(this.brX);
                        }
                        this.brX = null;
                    }
                    if (z && (view2 = this.brZ) != null) {
                        ViewGroup viewGroup6 = (ViewGroup) view2.getParent();
                        if (viewGroup6 != null) {
                            viewGroup6.removeView(this.brZ);
                        }
                        this.brZ = null;
                    }
                    View view11 = this.brZ;
                    if (view11 == null) {
                        this.brZ = IS();
                        View view12 = this.brZ;
                        if (view12 != null && this.brW != null) {
                            view12.setVisibility(0);
                            a((ViewGroup) this.brW, this.brZ, this.bsb, aVar);
                            break;
                        }
                    } else {
                        view11.bringToFront();
                        break;
                    }
                    break;
                case OK:
                    View view13 = this.brY;
                    if (view13 != null) {
                        ViewGroup viewGroup7 = (ViewGroup) view13.getParent();
                        if (viewGroup7 != null) {
                            viewGroup7.removeView(this.brY);
                        }
                        this.brY = null;
                    }
                    View view14 = this.brX;
                    if (view14 != null) {
                        ViewGroup viewGroup8 = (ViewGroup) view14.getParent();
                        if (viewGroup8 != null) {
                            viewGroup8.removeView(this.brX);
                        }
                        this.brX = null;
                    }
                    View view15 = this.brZ;
                    if (view15 != null) {
                        ViewGroup viewGroup9 = (ViewGroup) view15.getParent();
                        if (viewGroup9 != null) {
                            viewGroup9.removeView(this.brZ);
                        }
                        this.brZ = null;
                    }
                    break;
                case LOADING:
                    View view16 = this.brY;
                    if (view16 != null) {
                        ViewGroup viewGroup10 = (ViewGroup) view16.getParent();
                        if (viewGroup10 != null) {
                            viewGroup10.removeView(this.brY);
                        }
                        this.brY = null;
                    }
                    View view17 = this.brZ;
                    if (view17 != null) {
                        ViewGroup viewGroup11 = (ViewGroup) view17.getParent();
                        if (viewGroup11 != null) {
                            viewGroup11.removeView(this.brZ);
                        }
                        this.brZ = null;
                    }
                    if (z && (view3 = this.brX) != null) {
                        ViewGroup viewGroup12 = (ViewGroup) view3.getParent();
                        if (viewGroup12 != null) {
                            viewGroup12.removeView(this.brX);
                        }
                        this.brX = null;
                    }
                    View view18 = this.brX;
                    if (view18 == null) {
                        try {
                            this.brX = wI();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        View view19 = this.brX;
                        if (view19 != null && this.brW != null) {
                            view19.setVisibility(0);
                            a((ViewGroup) this.brW, this.brX, this.bsb, aVar);
                            break;
                        }
                    } else {
                        view18.bringToFront();
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.fragment.BaseFragment$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.framework.fragment.BaseFragment$1", "android.view.View", "v", "", "void"), 686);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            BaseFragment.this.a(a.LOADING);
            BaseFragment.this.loadData();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.android.framework.fragment.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    protected void a(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, a aVar) {
        if (viewGroup == null || view == null) {
            return;
        }
        viewGroup.addView(view, layoutParams);
    }

    public boolean IT() {
        return this.bsl;
    }

    public void cN(boolean z) {
        this.bsl = z;
    }

    public View IU() {
        if (this.bsk) {
            return z.cX(getView());
        }
        return z.cW(getView());
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View view;
        super.onActivityCreated(bundle);
        PluginAgent.setBuryPageAndLayoutTag(this, getContext(), getView(), Iy());
        this.brX = null;
        this.brY = null;
        this.brZ = null;
        B(bundle);
        if (getUserVisibleHint()) {
            this.brR = true;
            loadData();
            com.ximalaya.ting.android.xmutil.d.log(this + "__onActivityCreated_loadData");
        }
        com.ximalaya.ting.android.xmutil.d.log("BaseFragment0 onActivityCreated getUserVisibleHint11:" + getUserVisibleHint() + " classname:" + getClass().getName());
        if (this.bsm && (view = this.brY) != null) {
            view.setOnClickListener(new AnonymousClass2());
            AutoTraceHelper.d(this.brY, "");
        }
        SlideView slideView = this.brV;
        if (slideView != null) {
            slideView.setOnFinishListener(this.brT);
            this.brV.setOnSlideListener(this.brU);
        }
        IP();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.fragment.BaseFragment$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.framework.fragment.BaseFragment$2", "android.view.View", "v", "", "void"), 854);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            BaseFragment.this.a(a.LOADING);
            BaseFragment.this.loadData();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public Window getWindow() {
        Activity activity = this.mActivity;
        if (activity == null) {
            if (eY() != null) {
                return eY().getWindow();
            }
            return null;
        }
        return activity.getWindow();
    }

    public void cO(boolean z) {
        SlideView slideView = this.brV;
        if (slideView == null) {
            com.ximalaya.ting.android.xmutil.d.log("该fragment不支持滑动，设置无效，请使用另外一个构造函数初始化fragment!");
        } else {
            slideView.setSlide(z);
        }
    }

    public void setFullSlideAble(boolean z) {
        SlideView slideView = this.brV;
        if (slideView == null) {
            com.ximalaya.ting.android.xmutil.d.log("该fragment不支持滑动，设置无效，请使用另外一个构造函数初始化fragment!");
        } else {
            slideView.setFullSlideAble(z);
        }
    }

    public void IV() {
        if (Build.VERSION.SDK_INT >= 21) {
            return;
        }
        Iterator<com.ximalaya.ting.android.framework.g.e<ImageView>> it = this.bsa.iterator();
        while (it.hasNext()) {
            ImageView imageView = (ImageView) it.next().get();
            if (imageView != null) {
                Object tag = imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_tag_isrecycle);
                if (tag == null || ((Boolean) tag).booleanValue()) {
                    com.ximalaya.ting.android.framework.c.h.bZ(eY()).a(imageView, (String) imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_tag_first), ((Integer) imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_tag_second)).intValue());
                    Object tag2 = imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_tag_third);
                    if (tag2 != null) {
                        imageView.setBackgroundResource(((Integer) tag2).intValue());
                    }
                    imageView.setTag(com.ximalaya.ting.android.framework.c.g.framework_tag_isrecycle, false);
                }
            } else {
                it.remove();
            }
        }
    }

    public void IW() {
        Object tag;
        if (Build.VERSION.SDK_INT >= 21) {
            return;
        }
        Iterator<com.ximalaya.ting.android.framework.g.e<ImageView>> it = this.bsa.iterator();
        while (it.hasNext()) {
            ImageView imageView = (ImageView) it.next().get();
            if (imageView != null && ((tag = imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_tag_isrecycle)) == null || !((Boolean) tag).booleanValue())) {
                imageView.setBackgroundDrawable(null);
                imageView.setImageDrawable(null);
                imageView.setTag(com.ximalaya.ting.android.framework.c.g.framework_tag_isrecycle, true);
            }
        }
    }

    public <T extends View> T findViewById(int i) {
        View view = this.brW;
        if (view != null) {
            return (T) view.findViewById(i);
        }
        return (T) eY().findViewById(i);
    }

    public boolean IX() {
        return (!isAdded() || isRemoving() || isDetached() || eY() == null || this.mActivity == null || getContext() == null || this.mContext == null) ? false : true;
    }

    public boolean jE() {
        if (fa().getBackStackEntryCount() <= 1) {
            return false;
        }
        fa().popBackStack(fa().bc(fa().getBackStackEntryCount() - 1).getId(), 1);
        return true;
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        SlideView slideView = this.brV;
        if (slideView != null) {
            slideView.setOnFinishListener(null);
        }
        View view = this.brY;
        if (view != null) {
            view.setOnClickListener(null);
            AutoTraceHelper.d(this.brY, "");
        }
        View view2 = this.brZ;
        if (view2 != null) {
            view2.setOnClickListener(null);
            AutoTraceHelper.d(this.brZ, "");
        }
        IW();
        this.bsa.clear();
    }

    public void cP(boolean z) {
        this.bsi = z;
    }

    public SlideView IY() {
        return this.brV;
    }

    public void cQ(boolean z) {
        this.bsn = z;
    }

    public boolean IZ() {
        return this.bsn || isAdded();
    }

    public String jm(int i) {
        Activity activity = this.mActivity;
        return activity == null ? "" : activity.getString(i);
    }

    public final String b(int i, Object... objArr) {
        Activity activity = this.mActivity;
        return activity == null ? "" : activity.getString(i, objArr);
    }

    public Resources Ja() throws NullPointerException {
        return this.mActivity.getResources();
    }

    @Override // android.support.v4.app.Fragment
    public void startActivity(Intent intent) {
        Activity activity = this.mActivity;
        if (activity == null) {
            return;
        }
        activity.startActivity(intent);
    }

    @Override // android.support.v4.app.Fragment
    public void startActivity(Intent intent, Bundle bundle) throws IllegalStateException {
        if (this.mActivity == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.mActivity.startActivity(intent, bundle);
        } else {
            super.startActivity(intent, bundle);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PluginAgent.onFragmentDestroy(this);
    }

    public void eR(String str) {
        PluginAgent.setFragmentTitle(getView(), str);
    }

    public void a(AssetManager assetManager) {
        try {
            Field declaredField = AssetManager.class.getDeclaredField("mStringBlocks");
            declaredField.setAccessible(true);
            Method declaredMethod = AssetManager.class.getDeclaredMethod("ensureStringBlocks", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredField.set(assetManager, null);
            declaredMethod.invoke(assetManager, new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void C(Bundle bundle) {
        this.bsp = bundle;
    }
}
