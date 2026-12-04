package com.ximalaya.ting.lite.main.model.album;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    private int categoryId;
    private View.OnClickListener moreClickListener;
    private boolean showBottomDivider;
    private boolean showTopDivider = true;
    private g titleBean;

    public n(int i, g gVar, View.OnClickListener onClickListener) {
        this.categoryId = i;
        this.moreClickListener = onClickListener;
        this.titleBean = gVar;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(int i) {
        this.categoryId = i;
    }

    public g getTitleBean() {
        return this.titleBean;
    }

    public View.OnClickListener getMoreClickListener() {
        return this.moreClickListener;
    }

    public boolean isShowTopDivider() {
        return this.showTopDivider;
    }

    public void setShowTopDivider(boolean z) {
        this.showTopDivider = z;
    }

    public boolean isShowBottomDivider() {
        return this.showBottomDivider;
    }

    public void setShowBottomDivider(boolean z) {
        this.showBottomDivider = z;
    }
}
