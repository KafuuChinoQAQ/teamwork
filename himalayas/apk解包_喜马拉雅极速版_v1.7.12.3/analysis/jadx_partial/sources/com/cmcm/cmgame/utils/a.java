package com.cmcm.cmgame.utils;

import android.view.View;
import com.cmcm.cmgame.activity.H5GameActivity;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    void androidCallJs(String str);

    void destroyWebView();

    View getWebView();

    void initView(H5GameActivity h5GameActivity);

    boolean isX5();

    void loadUrl(String str);

    void lowOnPause();

    void lowOnResume();

    void pauseWebView();

    void reload();

    void resumeWebview();

    void setVisibility(int i);
}
