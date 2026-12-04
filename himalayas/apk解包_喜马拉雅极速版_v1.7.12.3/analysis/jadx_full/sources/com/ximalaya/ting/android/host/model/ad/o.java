package com.ximalaya.ting.android.host.model.ad;

import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;

/* JADX INFO: loaded from: classes2.dex */
public class o {
    private String bindViewTag;
    private boolean isRequesting;
    private String itemType;
    private Advertis mAdvertis;
    private f mBannerInfoModel;
    private TTFeedAd mFeedAd;
    private TTNativeExpressAd mNativeExpressAd;

    public o(Advertis advertis) {
        this.mAdvertis = advertis;
    }

    public Advertis getAdvertis() {
        return this.mAdvertis;
    }

    public void setAdvertis(Advertis advertis) {
        this.mAdvertis = advertis;
    }

    public TTNativeExpressAd getNativeExpressAd() {
        return this.mNativeExpressAd;
    }

    public void setNativeExpressAd(TTNativeExpressAd tTNativeExpressAd) {
        this.mNativeExpressAd = tTNativeExpressAd;
    }

    public boolean isRequesting() {
        return this.isRequesting;
    }

    public void setRequesting(boolean z) {
        this.isRequesting = z;
    }

    public TTFeedAd getFeedAd() {
        return this.mFeedAd;
    }

    public void setFeedAd(TTFeedAd tTFeedAd) {
        this.mFeedAd = tTFeedAd;
    }

    public String getItemType() {
        return this.itemType;
    }

    public void setItemType(String str) {
        this.itemType = str;
    }

    public String getBindViewTag() {
        return this.bindViewTag;
    }

    public void setBindViewTag(String str) {
        this.bindViewTag = str;
    }

    public f getBannerInfoModel() {
        return this.mBannerInfoModel;
    }

    public void setBannerInfoModel(f fVar) {
        this.mBannerInfoModel = fVar;
    }
}
