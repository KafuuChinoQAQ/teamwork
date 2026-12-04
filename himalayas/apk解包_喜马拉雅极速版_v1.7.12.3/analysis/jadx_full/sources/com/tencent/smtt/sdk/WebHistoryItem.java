package com.tencent.smtt.sdk;

import android.graphics.Bitmap;
import com.tencent.smtt.export.external.interfaces.IX5WebHistoryItem;

/* JADX INFO: loaded from: classes.dex */
public class WebHistoryItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IX5WebHistoryItem f3657a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private android.webkit.WebHistoryItem f3658b = null;

    private WebHistoryItem() {
    }

    static WebHistoryItem a(android.webkit.WebHistoryItem webHistoryItem) {
        if (webHistoryItem == null) {
            return null;
        }
        WebHistoryItem webHistoryItem2 = new WebHistoryItem();
        webHistoryItem2.f3658b = webHistoryItem;
        return webHistoryItem2;
    }

    static WebHistoryItem a(IX5WebHistoryItem iX5WebHistoryItem) {
        if (iX5WebHistoryItem == null) {
            return null;
        }
        WebHistoryItem webHistoryItem = new WebHistoryItem();
        webHistoryItem.f3657a = iX5WebHistoryItem;
        return webHistoryItem;
    }

    public Bitmap getFavicon() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f3657a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getFavicon() : this.f3658b.getFavicon();
    }

    public String getOriginalUrl() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f3657a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getOriginalUrl() : this.f3658b.getOriginalUrl();
    }

    public String getTitle() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f3657a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getTitle() : this.f3658b.getTitle();
    }

    public String getUrl() {
        IX5WebHistoryItem iX5WebHistoryItem = this.f3657a;
        return iX5WebHistoryItem != null ? iX5WebHistoryItem.getUrl() : this.f3658b.getUrl();
    }
}
