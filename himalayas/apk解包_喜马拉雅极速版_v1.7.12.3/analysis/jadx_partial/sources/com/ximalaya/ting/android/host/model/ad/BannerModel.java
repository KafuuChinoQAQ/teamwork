package com.ximalaya.ting.android.host.model.ad;

import android.graphics.Color;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;

/* JADX INFO: loaded from: classes2.dex */
public class BannerModel extends Advertis {
    public static final int DEFUALT_COLOR = Color.parseColor("#EAEAEA");
    public static final int DEFUALT_WHITE_COLOR = Color.parseColor("#E6E6E6");
    public static final int DISPLAY_TYPE_ALBUM = 2;
    public static final int DISPLAY_TYPE_IMG = 1;
    public static final int DISPLAY_TYPE_PK_STYLE = 5;
    public static final int DISPLAY_TYPE_TRACK = 3;
    public static final int DISPLAY_TYPE_VIP_STYLE = 4;
    private boolean buttonShowed;
    private String buttonText;
    private String categoryTitle;
    private String color;
    private int displayType;
    private int evaluatorColor = DEFUALT_COLOR;
    private boolean isAd;
    private p mNewUserBannerModel;
    private n pkBannerModel;
    private j template;

    public j getTemplate() {
        return this.template;
    }

    public void setTemplate(j jVar) {
        this.template = jVar;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public boolean isAd() {
        return this.isAd;
    }

    public void setAd(boolean z) {
        this.isAd = z;
    }

    public int getDisplayType() {
        return this.displayType;
    }

    public void setDisplayType(int i) {
        this.displayType = i;
    }

    @Override // com.ximalaya.ting.android.opensdk.model.advertis.Advertis
    public String toString() {
        return "BannerModel{isAd=" + this.isAd + ", displayType=" + this.displayType + ",evaluatorColor=" + this.evaluatorColor + '}';
    }

    public boolean isButtonShowed() {
        return this.buttonShowed;
    }

    public void setButtonShowed(boolean z) {
        this.buttonShowed = z;
    }

    public String getCategoryTitle() {
        return this.categoryTitle;
    }

    public void setCategoryTitle(String str) {
        this.categoryTitle = str;
    }

    public String getColor() {
        return this.color;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public int getEvaluatorColor() {
        return this.evaluatorColor;
    }

    public void setEvaluatorColor(int i) {
        this.evaluatorColor = i;
    }

    public p getNewUserBannerModel() {
        return this.mNewUserBannerModel;
    }

    public void setNewUserBannerModel(p pVar) {
        this.mNewUserBannerModel = pVar;
    }

    public n getPkBannerModel() {
        return this.pkBannerModel;
    }

    public void setPkBannerModel(n nVar) {
        this.pkBannerModel = nVar;
    }
}
