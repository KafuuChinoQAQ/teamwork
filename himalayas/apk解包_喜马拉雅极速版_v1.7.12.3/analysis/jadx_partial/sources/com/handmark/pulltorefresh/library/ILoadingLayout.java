package com.handmark.pulltorefresh.library;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public interface ILoadingLayout {
    void setAllViewColor(int i);

    void setForceUseRefreshImg(boolean z);

    void setLastUpdatedLabel(CharSequence charSequence);

    void setLoadingDrawable(Drawable drawable);

    void setPullLabel(CharSequence charSequence);

    void setRefreshingLabel(CharSequence charSequence);

    void setReleaseLabel(CharSequence charSequence);

    void setReleaseLabel(CharSequence charSequence, boolean z);

    void setTextColor(int i);

    void setTextTypeface(Typeface typeface);
}
