package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Stack<WebViewWindow> f1177a = new Stack<>();

    public WebViewWindow ul() {
        return this.f1177a.pop();
    }

    public void g(WebViewWindow webViewWindow) {
        this.f1177a.push(webViewWindow);
    }

    public boolean b() {
        return this.f1177a.isEmpty();
    }

    public void c() {
        if (b()) {
            return;
        }
        Iterator<WebViewWindow> it = this.f1177a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f1177a.clear();
    }
}
