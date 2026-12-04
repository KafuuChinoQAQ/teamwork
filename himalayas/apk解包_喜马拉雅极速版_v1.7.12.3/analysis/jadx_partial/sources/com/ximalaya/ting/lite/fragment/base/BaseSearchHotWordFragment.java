package com.ximalaya.ting.lite.fragment.base;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.lite.b.s;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSearchHotWordFragment<T> extends BaseSearchFragment<T> {
    protected i deI;

    public void O(Bundle bundle) {
    }

    public T Q(Bundle bundle) {
        return null;
    }

    public void a(i iVar) {
        this.deI = iVar;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void a(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, BaseFragment.a aVar) {
        s.a(viewGroup, layoutParams, aVar, 90, 90, 90);
        super.a(viewGroup, view, layoutParams, aVar);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        com.ximalaya.ting.android.xmutil.d.d(IQ(), "onSaveInstanceState:" + bundle);
        O(bundle);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        Q(bundle);
    }
}
