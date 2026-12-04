package com.ximalaya.ting.android.framework.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.ximalaya.ting.android.framework.activity.BaseFragmentActivity;
import com.ximalaya.ting.android.framework.view.SlideView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseActivityLikeFragment extends BaseFragment {
    protected List<com.ximalaya.ting.android.framework.a.a> brM;
    protected boolean brN;
    protected boolean brO;
    protected boolean brP;

    public boolean IE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public boolean jE() {
        return false;
    }

    public void onNewIntent(Intent intent) {
    }

    public BaseActivityLikeFragment() {
        this.brM = new ArrayList();
        this.brN = true;
        this.brO = true;
        this.brP = false;
    }

    public BaseActivityLikeFragment(boolean z, SlideView.a aVar) {
        super(z, aVar);
        this.brM = new ArrayList();
        this.brN = true;
        this.brO = true;
        this.brP = false;
    }

    public BaseActivityLikeFragment(boolean z, int i, SlideView.a aVar) {
        super(z, i, aVar);
        this.brM = new ArrayList();
        this.brN = true;
        this.brO = true;
        this.brP = false;
    }

    public BaseActivityLikeFragment(boolean z, int i, SlideView.a aVar, int i2) {
        super(z, i, aVar, i2);
        this.brM = new ArrayList();
        this.brN = true;
        this.brO = true;
        this.brP = false;
    }

    public BaseActivityLikeFragment(boolean z, int i, SlideView.a aVar, boolean z2) {
        super(z, i, aVar, z2);
        this.brM = new ArrayList();
        this.brN = true;
        this.brO = true;
        this.brP = false;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setOnFinishListener(new SlideView.a() { // from class: com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment.1
            @Override // com.ximalaya.ting.android.framework.view.SlideView.a
            public boolean IF() {
                BaseActivityLikeFragment.this.finish();
                return true;
            }
        });
    }

    public void finish() {
        if (!isAdded() || eY() == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment.2
            @Override // java.lang.Runnable
            public void run() {
                if (BaseActivityLikeFragment.this.eY() == null || !BaseActivityLikeFragment.this.eY().getClass().getName().contains("MainActivity")) {
                    return;
                }
                ((BaseFragmentActivity) BaseActivityLikeFragment.this.eY()).C(BaseActivityLikeFragment.this);
            }
        };
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else if (eY() != null) {
            eY().runOnUiThread(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void ID() {
        cL(false);
    }

    protected void cL(boolean z) {
        com.ximalaya.ting.android.xmutil.d.d("backPress", getClass().getSimpleName());
        if (isAdded()) {
            try {
                if (z) {
                    eY().finish();
                } else {
                    eY().onBackPressed();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void a(com.ximalaya.ting.android.framework.a.a aVar) {
        if (aVar != null) {
            if ((!this.brO || !this.brN) && this.brP) {
                this.brM.remove(aVar);
                aVar.onReady();
            } else {
                this.brM.add(aVar);
            }
        }
    }
}
