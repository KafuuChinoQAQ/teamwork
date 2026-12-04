package com.ximalaya.ting.android.hybridview.f;

import android.annotation.TargetApi;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.ximalaya.ting.android.hybridview.component.Component;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    @TargetApi(21)
    public static WebResourceResponse a(Component component, WebResourceRequest webResourceRequest) {
        if (webResourceRequest != null) {
            return c(component, webResourceRequest.getUrl().toString());
        }
        return null;
    }

    public static WebResourceResponse c(Component component, String str) {
        if (component == null) {
            return null;
        }
        TextUtils.isEmpty(str);
        return null;
    }
}
