package com.ximalaya.ting.lite.fragment.base;

import android.view.View;
import android.view.ViewGroup;
import com.ximalaya.ting.android.framework.c.m;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.lite.b.r;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSearchFragment<T> extends BaseFragment2 {
    protected static final String TAG = "BaseSearchFragment";
    protected Runnable aVv;
    protected com.ximalaya.ting.android.opensdk.b.c<T> chf;
    protected T data;
    protected int deD;
    protected int deE;
    protected boolean deF;
    protected boolean deG;
    protected boolean hasMore;

    protected boolean N(int i, String str) {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    protected abstract BaseFragment.a bA(T t);

    protected boolean bC(T t) {
        return false;
    }

    protected abstract T nf(String str);

    protected void error(int i, String str) {
        BaseFragment.a aVarM;
        if (!IX() || N(i, str) || (aVarM = M(i, str)) == null) {
            return;
        }
        a(aVarM);
    }

    protected void bB(T t) {
        BaseFragment.a aVarBD;
        if (!IX() || bC(t) || (aVarBD = bD(t)) == null) {
            return;
        }
        a(aVarBD);
    }

    public BaseSearchFragment() {
        this.deD = 1;
        this.deE = 1;
        this.hasMore = false;
        this.deF = false;
        this.deG = false;
        this.chf = new com.ximalaya.ting.android.opensdk.b.c<T>() { // from class: com.ximalaya.ting.lite.fragment.base.BaseSearchFragment.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(T t) {
                BaseSearchFragment.this.bB(t);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                BaseSearchFragment.this.error(i, str);
            }
        };
    }

    public BaseSearchFragment(boolean z, SlideView.a aVar) {
        super(z, aVar);
        this.deD = 1;
        this.deE = 1;
        this.hasMore = false;
        this.deF = false;
        this.deG = false;
        this.chf = new com.ximalaya.ting.android.opensdk.b.c<T>() { // from class: com.ximalaya.ting.lite.fragment.base.BaseSearchFragment.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(T t) {
                BaseSearchFragment.this.bB(t);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                BaseSearchFragment.this.error(i, str);
            }
        };
    }

    protected void b(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar) {
        CommonRequestM.baseGetRequest(str, map, cVar, new CommonRequestM.b<T>() { // from class: com.ximalaya.ting.lite.fragment.base.BaseSearchFragment.2
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public T success(String str2) throws Exception {
                return (T) BaseSearchFragment.this.nf(str2);
            }
        });
    }

    protected void q(String str, Map<String, String> map) {
        b(str, map, this.chf);
    }

    protected BaseFragment.a bD(T t) {
        if (!IX()) {
            return null;
        }
        this.data = t;
        BaseFragment.a aVarBA = bA(t);
        this.deG = false;
        this.deF = false;
        if (aVarBA != null && aVarBA == BaseFragment.a.OK) {
            this.deD = this.deE;
        }
        return aVarBA;
    }

    protected BaseFragment.a M(int i, String str) {
        if (!IX()) {
            return null;
        }
        this.data = null;
        this.deG = false;
        this.deF = false;
        return BaseFragment.a.NETWOEKERROR;
    }

    protected BaseFragment.a atL() {
        return BaseFragment.a.NOCONTENT;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass().getSimpleName();
    }

    protected void f(Runnable runnable, long j) {
        this.aVv = runnable;
        if (getView() != null) {
            getView().postDelayed(runnable, j);
        }
    }

    protected void n(Runnable runnable) {
        f(runnable, 0L);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (getView() != null) {
            getView().removeCallbacks(this.aVv);
        }
    }

    protected void a(View... viewArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (viewArr != null && m.but) {
            int iCq = com.ximalaya.ting.android.framework.g.b.cq(this.mContext);
            for (View view : viewArr) {
                if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) r.cast(view.getLayoutParams(), ViewGroup.MarginLayoutParams.class)) != null) {
                    marginLayoutParams.topMargin += iCq;
                }
            }
        }
    }
}
