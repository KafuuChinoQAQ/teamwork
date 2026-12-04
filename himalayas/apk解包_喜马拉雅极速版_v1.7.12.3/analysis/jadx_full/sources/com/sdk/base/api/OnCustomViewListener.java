package com.sdk.base.api;

import android.view.View;
import com.sdk.mobile.handler.UiHandler;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public interface OnCustomViewListener extends Serializable {
    void onClick(View view, UiHandler uiHandler);
}
