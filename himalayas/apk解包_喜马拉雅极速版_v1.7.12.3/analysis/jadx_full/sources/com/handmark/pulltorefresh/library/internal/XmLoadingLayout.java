package com.handmark.pulltorefresh.library.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.e;
import com.airbnb.lottie.j;
import com.airbnb.lottie.k;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.R;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.a.c;
import org.a.a.a;
import org.a.b.a.b;

/* JADX INFO: loaded from: classes.dex */
public class XmLoadingLayout extends LoadingLayout {
    private static final a.InterfaceC0333a ajc$tjp_0 = null;
    private static int verticalLayoutId;
    private boolean isSetAnimationSource;
    private Drawable mDrawable;
    private IRefreshPullProportion mIRefreshPullProportion;
    private int mViewColor;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            return XmLoadingLayout.inflate_aroundBody0((LayoutInflater) objArr2[0], b.bM(objArr2[1]), (ViewGroup) objArr2[2], (a) objArr2[3]);
        }
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("XmLoadingLayout.java", XmLoadingLayout.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 49);
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected int getDefaultDrawableResId() {
        return 0;
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected int getHorizontalLayoutId() {
        return 0;
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected void releaseToRefreshImpl() {
    }

    static {
        ajc$preClinit();
        verticalLayoutId = 0;
    }

    public XmLoadingLayout(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.Orientation orientation, TypedArray typedArray) {
        super(context, mode, orientation, typedArray);
        this.isSetAnimationSource = false;
        setAllViewColor(WebView.NIGHT_MODE_COLOR);
    }

    public static void setVerticalLayoutId(Context context, int i, boolean z) {
        verticalLayoutId = i;
        if (i == 0 || !z) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View view = (View) c.Hm().a(new AjcClosure1(new Object[]{layoutInflaterFrom, b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, null, layoutInflaterFrom, b.pc(i), null)}).linkClosureAndJoinPoint(16));
        View viewFindViewById = view.findViewById(R.id.fl_inner);
        ImageView imageView = (ImageView) view.findViewById(R.id.pull_to_refresh_image);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.pull_to_refresh_progress);
        TextView textView = (TextView) view.findViewById(R.id.pull_to_refresh_text);
        if (viewFindViewById == null || imageView == null || lottieAnimationView == null || textView == null) {
            throw new RuntimeException("XmLoadingLayout.java 布局文件中的控件不正确");
        }
    }

    static final View inflate_aroundBody0(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected void onLoadingDrawableSet(Drawable drawable) {
        this.mDrawable = drawable;
        if (this.mHeaderImage != null) {
            this.mHeaderImage.setImageDrawable(drawable);
        }
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected void onPullImpl(float f) {
        LottieAnimationView animationView = getAnimationView();
        if (animationView != null) {
            setAnimationSource(animationView);
            animationView.rn();
            animationView.setProgress(f - ((int) f));
        }
        IRefreshPullProportion iRefreshPullProportion = this.mIRefreshPullProportion;
        if (iRefreshPullProportion != null) {
            iRefreshPullProportion.onPullProportionChange(f);
        }
    }

    private void setAnimationSource(final LottieAnimationView lottieAnimationView) {
        if (this.isSetAnimationSource || lottieAnimationView == null) {
            return;
        }
        this.isSetAnimationSource = true;
        lottieAnimationView.setImageAssetsFolder("refreshing/");
        lottieAnimationView.setAnimation("refreshing/loading.json");
        lottieAnimationView.a(new j() { // from class: com.handmark.pulltorefresh.library.internal.XmLoadingLayout.1
            @Override // com.airbnb.lottie.j
            public void onCompositionLoaded(e eVar) {
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(XmLoadingLayout.this.mViewColor, PorterDuff.Mode.SRC_IN);
                lottieAnimationView.a(new com.airbnb.lottie.c.e("**"), k.avh, null);
                lottieAnimationView.a(new com.airbnb.lottie.c.e("**"), k.avh, new com.airbnb.lottie.g.c(porterDuffColorFilter));
                lottieAnimationView.invalidate();
            }
        });
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.mViewColor, PorterDuff.Mode.SRC_IN);
        lottieAnimationView.a(new com.airbnb.lottie.c.e("**"), k.avh, null);
        lottieAnimationView.a(new com.airbnb.lottie.c.e("**"), k.avh, new com.airbnb.lottie.g.c(porterDuffColorFilter));
        lottieAnimationView.invalidate();
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected void pullToRefreshImpl() {
        if (getAnimationView() != null) {
            if (this.mDrawable != null) {
                if (this.mHeaderImage != null) {
                    this.mHeaderImage.setVisibility(0);
                }
                getAnimationView().setVisibility(8);
            } else {
                if (this.mHeaderImage != null) {
                    this.mHeaderImage.setVisibility(8);
                }
                getAnimationView().setVisibility(0);
            }
        }
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected void refreshingImpl() {
        if (this.mForceUseRefreshImg && this.mDrawable != null) {
            if (getAnimationView() != null) {
                getAnimationView().setVisibility(8);
            }
            if (this.mHeaderImage != null) {
                this.mHeaderImage.setVisibility(0);
                return;
            }
            return;
        }
        if (getAnimationView() != null) {
            getAnimationView().setVisibility(0);
            setAnimationSource(getAnimationView());
            if (this.mHeaderImage != null) {
                this.mHeaderImage.setVisibility(8);
            }
            getAnimationView().aQ(true);
            getAnimationView().rl();
        }
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected void resetImpl() {
        if (this.mHeaderImage != null) {
            this.mHeaderImage.setVisibility(8);
        }
        if (getAnimationView() != null) {
            getAnimationView().aQ(false);
            getAnimationView().rn();
        }
        IRefreshPullProportion iRefreshPullProportion = this.mIRefreshPullProportion;
        if (iRefreshPullProportion != null) {
            iRefreshPullProportion.onPullProportionChange(Float.MIN_VALUE);
        }
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected int getVerticalLayoutId() {
        int i = verticalLayoutId;
        return i != 0 ? i : R.layout.ptr_refresh_header_lay;
    }

    @Override // com.handmark.pulltorefresh.library.ILoadingLayout
    public void setAllViewColor(int i) {
        this.mViewColor = i;
        if ((this.mHeaderProgress instanceof LottieAnimationView) && this.isSetAnimationSource) {
            ((LottieAnimationView) this.mHeaderProgress).a(new j() { // from class: com.handmark.pulltorefresh.library.internal.XmLoadingLayout.2
                @Override // com.airbnb.lottie.j
                public void onCompositionLoaded(e eVar) {
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(XmLoadingLayout.this.mViewColor, PorterDuff.Mode.SRC_IN);
                    ((LottieAnimationView) XmLoadingLayout.this.mHeaderProgress).a(new com.airbnb.lottie.c.e("**"), k.avh, null);
                    ((LottieAnimationView) XmLoadingLayout.this.mHeaderProgress).a(new com.airbnb.lottie.c.e("**"), k.avh, new com.airbnb.lottie.g.c(porterDuffColorFilter));
                    XmLoadingLayout.this.mHeaderProgress.invalidate();
                }
            });
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.mViewColor, PorterDuff.Mode.SRC_IN);
            ((LottieAnimationView) this.mHeaderProgress).a(new com.airbnb.lottie.c.e("**"), k.avh, null);
            ((LottieAnimationView) this.mHeaderProgress).a(new com.airbnb.lottie.c.e("**"), k.avh, new com.airbnb.lottie.g.c(porterDuffColorFilter));
            this.mHeaderProgress.invalidate();
        }
        setTextColor(i);
    }

    private LottieAnimationView getAnimationView() {
        if (this.mHeaderProgress instanceof LottieAnimationView) {
            return (LottieAnimationView) this.mHeaderProgress;
        }
        return null;
    }

    public void setIRefreshPullProportion(IRefreshPullProportion iRefreshPullProportion) {
        this.mIRefreshPullProportion = iRefreshPullProportion;
    }
}
