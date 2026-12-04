package com.handmark.pulltorefresh.library.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.ILoadingLayout;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.R;
import java.util.Random;
import org.a.a.a;
import org.a.b.a.b;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public abstract class LoadingLayout extends FrameLayout implements ILoadingLayout {
    static final Interpolator ANIMATION_INTERPOLATOR;
    static final String LOG_TAG = "PullToRefresh-LoadingLayout";
    private static final a.InterfaceC0333a ajc$tjp_0 = null;
    private static final a.InterfaceC0333a ajc$tjp_1 = null;
    private static CharSequence mRandomLabel;
    private static String[] randomLabels;
    private String defaultRandomLabel;
    protected boolean mForceUseRefreshImg;
    protected final ImageView mHeaderImage;
    protected final View mHeaderProgress;
    private final TextView mHeaderText;
    private LinearLayout mInnerLayout;
    private boolean mIsRandomRefresh;
    private boolean mIsShowRefreshText;
    protected final PullToRefreshBase.Mode mMode;
    private CharSequence mPullLabel;
    private CharSequence mRefreshingLabel;
    private CharSequence mReleaseLabel;
    private int mResetTimes;
    protected final PullToRefreshBase.Orientation mScrollDirection;
    private final TextView mSubHeaderText;
    private boolean mUseIntrinsicAnimation;
    private Random random;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            return LoadingLayout.inflate_aroundBody0((LoadingLayout) objArr2[0], (LayoutInflater) objArr2[1], b.bM(objArr2[2]), (ViewGroup) objArr2[3], (a) objArr2[4]);
        }
    }

    public class AjcClosure3 extends org.a.b.a.a {
        public AjcClosure3(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            return LoadingLayout.inflate_aroundBody2((LoadingLayout) objArr2[0], (LayoutInflater) objArr2[1], b.bM(objArr2[2]), (ViewGroup) objArr2[3], (a) objArr2[4]);
        }
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("LoadingLayout.java", LoadingLayout.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 87);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 92);
    }

    protected abstract int getDefaultDrawableResId();

    protected abstract int getHorizontalLayoutId();

    protected abstract int getVerticalLayoutId();

    protected abstract void onLoadingDrawableSet(Drawable drawable);

    protected abstract void onPullImpl(float f);

    protected abstract void pullToRefreshImpl();

    protected abstract void refreshingImpl();

    protected abstract void releaseToRefreshImpl();

    protected abstract void resetImpl();

    static {
        ajc$preClinit();
        ANIMATION_INTERPOLATOR = new LinearInterpolator();
    }

    public LoadingLayout(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.Orientation orientation, TypedArray typedArray) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable;
        super(context);
        this.mIsShowRefreshText = false;
        this.mIsRandomRefresh = false;
        this.mForceUseRefreshImg = false;
        this.random = new Random();
        this.mResetTimes = 0;
        this.defaultRandomLabel = "常听喜马拉雅的人，运气通常不会太差哦";
        this.mMode = mode;
        this.mScrollDirection = orientation;
        if (AnonymousClass1.$SwitchMap$com$handmark$pulltorefresh$library$PullToRefreshBase$Orientation[orientation.ordinal()] == 1) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            int horizontalLayoutId = getHorizontalLayoutId() == 0 ? R.layout.pull_to_refresh_header_horizontal : getHorizontalLayoutId();
        } else {
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
            int verticalLayoutId = getVerticalLayoutId() == 0 ? R.layout.pull_to_refresh_header_vertical : getVerticalLayoutId();
        }
        this.mInnerLayout = (LinearLayout) findViewById(R.id.fl_inner);
        this.mHeaderText = (TextView) this.mInnerLayout.findViewById(R.id.pull_to_refresh_text);
        this.mHeaderProgress = this.mInnerLayout.findViewById(R.id.pull_to_refresh_progress);
        this.mSubHeaderText = (TextView) this.mInnerLayout.findViewById(R.id.pull_to_refresh_sub_text);
        this.mHeaderImage = (ImageView) this.mInnerLayout.findViewById(R.id.pull_to_refresh_image);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mInnerLayout.getLayoutParams();
        if (AnonymousClass1.$SwitchMap$com$handmark$pulltorefresh$library$PullToRefreshBase$Mode[mode.ordinal()] == 1) {
            layoutParams.gravity = orientation == PullToRefreshBase.Orientation.VERTICAL ? 48 : 3;
            this.mPullLabel = context.getString(R.string.pull_to_refresh_from_bottom_pull_label);
            this.mRefreshingLabel = context.getString(R.string.pull_to_refresh_from_bottom_refreshing_label);
            this.mReleaseLabel = context.getString(R.string.pull_to_refresh_from_bottom_release_label);
        } else {
            layoutParams.gravity = orientation == PullToRefreshBase.Orientation.VERTICAL ? 80 : 5;
            this.mPullLabel = context.getString(R.string.pull_to_refresh_pull_label);
            this.mRefreshingLabel = context.getString(R.string.pull_to_refresh_refreshing_label);
            this.mReleaseLabel = context.getString(R.string.pull_to_refresh_release_label);
        }
        if (typedArray.hasValue(R.styleable.PullToRefresh_ptrHeaderBackground) && (drawable = typedArray.getDrawable(R.styleable.PullToRefresh_ptrHeaderBackground)) != null) {
            ViewCompat.setBackground(this, drawable);
        }
        if (typedArray.hasValue(R.styleable.PullToRefresh_ptrHeaderTextAppearance)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(R.styleable.PullToRefresh_ptrHeaderTextAppearance, typedValue);
            setTextAppearance(typedValue.data);
        }
        if (typedArray.hasValue(R.styleable.PullToRefresh_ptrSubHeaderTextAppearance)) {
            TypedValue typedValue2 = new TypedValue();
            typedArray.getValue(R.styleable.PullToRefresh_ptrSubHeaderTextAppearance, typedValue2);
            setSubTextAppearance(typedValue2.data);
        }
        if (typedArray.hasValue(R.styleable.PullToRefresh_ptrHeaderTextColor) && (colorStateList2 = typedArray.getColorStateList(R.styleable.PullToRefresh_ptrHeaderTextColor)) != null) {
            setTextColor(colorStateList2);
        }
        if (typedArray.hasValue(R.styleable.PullToRefresh_ptrHeaderSubTextColor) && (colorStateList = typedArray.getColorStateList(R.styleable.PullToRefresh_ptrHeaderSubTextColor)) != null) {
            setSubTextColor(colorStateList);
        }
        Drawable drawable2 = null;
        if (typedArray.hasValue(R.styleable.PullToRefresh_ptrDrawable)) {
            try {
                drawable2 = typedArray.getDrawable(R.styleable.PullToRefresh_ptrDrawable);
            } catch (Resources.NotFoundException e) {
                e.printStackTrace();
            }
        }
        if (AnonymousClass1.$SwitchMap$com$handmark$pulltorefresh$library$PullToRefreshBase$Mode[mode.ordinal()] != 1) {
            if (typedArray.hasValue(R.styleable.PullToRefresh_ptrDrawableStart)) {
                drawable2 = typedArray.getDrawable(R.styleable.PullToRefresh_ptrDrawableStart);
            } else if (typedArray.hasValue(R.styleable.PullToRefresh_ptrDrawableTop)) {
                Utils.warnDeprecation("ptrDrawableTop", "ptrDrawableStart");
                drawable2 = typedArray.getDrawable(R.styleable.PullToRefresh_ptrDrawableTop);
            }
        } else if (typedArray.hasValue(R.styleable.PullToRefresh_ptrDrawableEnd)) {
            drawable2 = typedArray.getDrawable(R.styleable.PullToRefresh_ptrDrawableEnd);
        } else if (typedArray.hasValue(R.styleable.PullToRefresh_ptrDrawableBottom)) {
            Utils.warnDeprecation("ptrDrawableBottom", "ptrDrawableEnd");
            drawable2 = typedArray.getDrawable(R.styleable.PullToRefresh_ptrDrawableBottom);
        }
        if (drawable2 == null && getDefaultDrawableResId() != 0) {
            drawable2 = context.getResources().getDrawable(getDefaultDrawableResId());
        }
        setLoadingDrawable(drawable2);
        reset();
    }

    static final View inflate_aroundBody0(LoadingLayout loadingLayout, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    static final View inflate_aroundBody2(LoadingLayout loadingLayout, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    /* JADX INFO: renamed from: com.handmark.pulltorefresh.library.internal.LoadingLayout$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$handmark$pulltorefresh$library$PullToRefreshBase$Mode = new int[PullToRefreshBase.Mode.values().length];
        static final /* synthetic */ int[] $SwitchMap$com$handmark$pulltorefresh$library$PullToRefreshBase$Orientation;

        static {
            try {
                $SwitchMap$com$handmark$pulltorefresh$library$PullToRefreshBase$Mode[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$handmark$pulltorefresh$library$PullToRefreshBase$Mode[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $SwitchMap$com$handmark$pulltorefresh$library$PullToRefreshBase$Orientation = new int[PullToRefreshBase.Orientation.values().length];
            try {
                $SwitchMap$com$handmark$pulltorefresh$library$PullToRefreshBase$Orientation[PullToRefreshBase.Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$handmark$pulltorefresh$library$PullToRefreshBase$Orientation[PullToRefreshBase.Orientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final void setHeight(int i) {
        getLayoutParams().height = i;
        requestLayout();
    }

    public final void setWidth(int i) {
        getLayoutParams().width = i;
        requestLayout();
    }

    public final int getContentSize() {
        LinearLayout linearLayout;
        if (AnonymousClass1.$SwitchMap$com$handmark$pulltorefresh$library$PullToRefreshBase$Orientation[this.mScrollDirection.ordinal()] == 1 && (linearLayout = this.mInnerLayout) != null) {
            return linearLayout.getWidth();
        }
        LinearLayout linearLayout2 = this.mInnerLayout;
        if (linearLayout2 != null) {
            return linearLayout2.getHeight();
        }
        return 0;
    }

    public final void hideAllViews() {
        TextView textView = this.mHeaderText;
        if (textView != null && textView.getVisibility() == 0) {
            this.mHeaderText.setVisibility(4);
        }
        if (this.mHeaderProgress.getVisibility() == 0) {
            this.mHeaderProgress.setVisibility(4);
        }
        ImageView imageView = this.mHeaderImage;
        if (imageView != null && imageView.getVisibility() == 0) {
            this.mHeaderImage.setVisibility(4);
        }
        TextView textView2 = this.mSubHeaderText;
        if (textView2 == null || textView2.getVisibility() != 0) {
            return;
        }
        this.mSubHeaderText.setVisibility(4);
    }

    public final void onPull(float f) {
        if (this.mUseIntrinsicAnimation) {
            return;
        }
        onPullImpl(f);
    }

    public final void pullToRefresh() {
        TextView textView = this.mHeaderText;
        if (textView != null && this.mIsShowRefreshText) {
            if (this.mIsRandomRefresh) {
                this.mHeaderText.setText(getRandomLabel());
            } else {
                textView.setText(this.mPullLabel);
            }
        }
        pullToRefreshImpl();
    }

    public final void refreshing() {
        ImageView imageView;
        TextView textView = this.mHeaderText;
        if (textView != null && this.mIsShowRefreshText) {
            if (this.mIsRandomRefresh) {
                this.mResetTimes = 0;
                this.mHeaderText.setText(getRandomLabel());
            } else {
                textView.setText(this.mRefreshingLabel);
            }
        }
        if (this.mUseIntrinsicAnimation && (imageView = this.mHeaderImage) != null) {
            ((AnimationDrawable) imageView.getDrawable()).start();
        } else {
            refreshingImpl();
        }
        TextView textView2 = this.mSubHeaderText;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public final void releaseToRefresh() {
        TextView textView = this.mHeaderText;
        if (textView != null && this.mIsShowRefreshText) {
            if (this.mIsRandomRefresh) {
                this.mHeaderText.setText(getRandomLabel());
            } else {
                textView.setText(this.mReleaseLabel);
            }
        }
        releaseToRefreshImpl();
    }

    public final void reset() {
        if (this.mHeaderText != null && this.mIsShowRefreshText) {
            if (this.mIsRandomRefresh && !TextUtils.isEmpty(mRandomLabel)) {
                this.mResetTimes++;
                this.mHeaderText.setText(mRandomLabel);
                if (this.mResetTimes == 2) {
                    this.mResetTimes = 0;
                    mRandomLabel = null;
                }
            } else {
                this.mHeaderText.setText(this.mPullLabel);
            }
        }
        ImageView imageView = this.mHeaderImage;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.mHeaderImage;
        if (imageView2 != null && this.mUseIntrinsicAnimation) {
            ((AnimationDrawable) imageView2.getDrawable()).stop();
        } else {
            resetImpl();
        }
        TextView textView = this.mSubHeaderText;
        if (textView != null) {
            if (TextUtils.isEmpty(textView.getText())) {
                this.mSubHeaderText.setVisibility(8);
            } else {
                this.mSubHeaderText.setVisibility(0);
            }
        }
    }

    @Override // com.handmark.pulltorefresh.library.ILoadingLayout
    public void setLastUpdatedLabel(CharSequence charSequence) {
        setSubHeaderText(charSequence);
    }

    @Override // com.handmark.pulltorefresh.library.ILoadingLayout
    public final void setLoadingDrawable(Drawable drawable) {
        ImageView imageView = this.mHeaderImage;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
        this.mUseIntrinsicAnimation = drawable instanceof AnimationDrawable;
        onLoadingDrawableSet(drawable);
    }

    @Override // com.handmark.pulltorefresh.library.ILoadingLayout
    public void setPullLabel(CharSequence charSequence) {
        this.mPullLabel = charSequence;
    }

    @Override // com.handmark.pulltorefresh.library.ILoadingLayout
    public void setRefreshingLabel(CharSequence charSequence) {
        this.mRefreshingLabel = charSequence;
    }

    @Override // com.handmark.pulltorefresh.library.ILoadingLayout
    public void setReleaseLabel(CharSequence charSequence) {
        this.mReleaseLabel = charSequence;
    }

    @Override // com.handmark.pulltorefresh.library.ILoadingLayout
    public void setReleaseLabel(CharSequence charSequence, boolean z) {
        this.mReleaseLabel = charSequence;
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // com.handmark.pulltorefresh.library.ILoadingLayout
    public void setTextTypeface(Typeface typeface) {
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    public final void showInvisibleViews() {
        TextView textView = this.mHeaderText;
        if (textView != null && 4 == textView.getVisibility()) {
            this.mHeaderText.setVisibility(0);
        }
        if (4 == this.mHeaderProgress.getVisibility()) {
            this.mHeaderProgress.setVisibility(0);
        }
        ImageView imageView = this.mHeaderImage;
        if (imageView != null && 4 == imageView.getVisibility()) {
            this.mHeaderImage.setVisibility(0);
        }
        TextView textView2 = this.mSubHeaderText;
        if (textView2 == null || 4 != textView2.getVisibility()) {
            return;
        }
        this.mSubHeaderText.setVisibility(0);
    }

    private void setSubHeaderText(CharSequence charSequence) {
        if (this.mSubHeaderText != null) {
            if (TextUtils.isEmpty(charSequence)) {
                this.mSubHeaderText.setVisibility(8);
                return;
            }
            this.mSubHeaderText.setText(charSequence);
            if (8 == this.mSubHeaderText.getVisibility()) {
                this.mSubHeaderText.setVisibility(0);
            }
        }
    }

    private void setSubTextAppearance(int i) {
        TextView textView = this.mSubHeaderText;
        if (textView != null) {
            textView.setTextAppearance(getContext(), i);
        }
    }

    private void setSubTextColor(ColorStateList colorStateList) {
        TextView textView = this.mSubHeaderText;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    private void setTextAppearance(int i) {
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setTextAppearance(getContext(), i);
        }
        TextView textView2 = this.mSubHeaderText;
        if (textView2 != null) {
            textView2.setTextAppearance(getContext(), i);
        }
    }

    private void setTextColor(ColorStateList colorStateList) {
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.mSubHeaderText;
        if (textView2 != null) {
            textView2.setTextColor(colorStateList);
        }
    }

    @Override // com.handmark.pulltorefresh.library.ILoadingLayout
    public void setTextColor(int i) {
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    private CharSequence getRandomLabel() {
        if (TextUtils.isEmpty(mRandomLabel)) {
            String[] strArr = randomLabels;
            if (strArr != null && strArr.length != 0) {
                mRandomLabel = randomLabels[this.random.nextInt(strArr.length)];
            } else {
                mRandomLabel = this.defaultRandomLabel;
            }
        }
        return mRandomLabel;
    }

    public static void setRandomLabels(String[] strArr) {
        randomLabels = strArr;
    }

    public void setIsShowRefreshText(boolean z) {
        this.mIsShowRefreshText = z;
        TextView textView = this.mHeaderText;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    public void setIsRandomRefresh(boolean z) {
        this.mIsRandomRefresh = z;
    }

    @Override // com.handmark.pulltorefresh.library.ILoadingLayout
    public void setForceUseRefreshImg(boolean z) {
        this.mForceUseRefreshImg = z;
    }
}
