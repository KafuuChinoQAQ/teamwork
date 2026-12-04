package com.ximalaya.ting.android.hybridview;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.webkit.WebView;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public interface l {
    void a(q qVar);

    boolean aiU();

    FragmentActivity getActivityContext();

    Fragment getAttachFragment();

    Set<q> getLifeCycleListeners();

    WebView getWebView();
}
