package com.bytedance.sdk.openadsdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AdSlot {
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_DRAW_FEED = 9;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_REWARD_VIDEO = 7;
    public static final int TYPE_SPLASH = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1312b;
    private int c;
    private float d;
    private float e;
    private int f;
    private boolean g;
    private String h;
    private int i;
    private String j;
    private String k;
    private int l;
    private int m;
    private boolean n;

    public static int getPosition(int i) {
        switch (i) {
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
            case 4:
            case 7:
            case 8:
                return 5;
            case 5:
            case 9:
                return 3;
            case 6:
            default:
                return 3;
        }
    }

    private AdSlot() {
        this.l = 2;
        this.n = true;
    }

    public String getCodeId() {
        return this.f1311a;
    }

    public boolean isAutoPlay() {
        return this.n;
    }

    public int getImgAcceptedWidth() {
        return this.f1312b;
    }

    public int getImgAcceptedHeight() {
        return this.c;
    }

    public float getExpressViewAcceptedWidth() {
        return this.d;
    }

    public float getExpressViewAcceptedHeight() {
        return this.e;
    }

    public boolean isSupportDeepLink() {
        return this.g;
    }

    public int getAdCount() {
        return this.f;
    }

    public void setAdCount(int i) {
        this.f = i;
    }

    public String getRewardName() {
        return this.h;
    }

    public int getRewardAmount() {
        return this.i;
    }

    public String getMediaExtra() {
        return this.j;
    }

    public String getUserID() {
        return this.k;
    }

    public int getOrientation() {
        return this.l;
    }

    public int getNativeAdType() {
        return this.m;
    }

    public void setNativeAdType(int i) {
        this.m = i;
    }

    public String toString() {
        return "AdSlot{mCodeId='" + this.f1311a + "', mImgAcceptedWidth=" + this.f1312b + ", mImgAcceptedHeight=" + this.c + ", mExpressViewAcceptedWidth=" + this.d + ", mExpressViewAcceptedHeight=" + this.e + ", mAdCount=" + this.f + ", mSupportDeepLink=" + this.g + ", mRewardName='" + this.h + "', mRewardAmount=" + this.i + ", mMediaExtra='" + this.j + "', mUserID='" + this.k + "', mOrientation=" + this.l + ", mNativeAdType=" + this.m + ", mIsAutoPlay=" + this.n + '}';
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.f1311a);
            jSONObject.put("mIsAutoPlay", this.n);
            jSONObject.put("mImgAcceptedWidth", this.f1312b);
            jSONObject.put("mImgAcceptedHeight", this.c);
            jSONObject.put("mExpressViewAcceptedWidth", this.d);
            jSONObject.put("mExpressViewAcceptedHeight", this.e);
            jSONObject.put("mAdCount", this.f);
            jSONObject.put("mSupportDeepLink", this.g);
            jSONObject.put("mRewardName", this.h);
            jSONObject.put("mRewardAmount", this.i);
            jSONObject.put("mMediaExtra", this.j);
            jSONObject.put("mUserID", this.k);
            jSONObject.put("mOrientation", this.l);
            jSONObject.put("mNativeAdType", this.m);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1313a;
        private boolean d;
        private String f;
        private int g;
        private String h;
        private String i;
        private int j;
        private int k;
        private float l;
        private float m;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1314b = 640;
        private int c = 320;
        private int e = 1;
        private boolean n = true;

        public Builder setIsAutoPlay(boolean z) {
            this.n = z;
            return this;
        }

        public Builder setCodeId(String str) {
            this.f1313a = str;
            return this;
        }

        public Builder setImageAcceptedSize(int i, int i2) {
            this.f1314b = i;
            this.c = i2;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f, float f2) {
            this.l = f;
            this.m = f2;
            return this;
        }

        public Builder setSupportDeepLink(boolean z) {
            this.d = z;
            return this;
        }

        public Builder setAdCount(int i) {
            this.e = i;
            return this;
        }

        public Builder setRewardName(String str) {
            this.f = str;
            return this;
        }

        public Builder setRewardAmount(int i) {
            this.g = i;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.h = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.i = str;
            return this;
        }

        public Builder setOrientation(int i) {
            this.j = i;
            return this;
        }

        public Builder setNativeAdType(int i) {
            this.k = i;
            return this;
        }

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.f1311a = this.f1313a;
            adSlot.f = this.e;
            adSlot.g = this.d;
            adSlot.f1312b = this.f1314b;
            adSlot.c = this.c;
            adSlot.d = this.l;
            adSlot.e = this.m;
            adSlot.h = this.f;
            adSlot.i = this.g;
            adSlot.j = this.h;
            adSlot.k = this.i;
            adSlot.l = this.j;
            adSlot.m = this.k;
            adSlot.n = this.n;
            return adSlot;
        }
    }
}
