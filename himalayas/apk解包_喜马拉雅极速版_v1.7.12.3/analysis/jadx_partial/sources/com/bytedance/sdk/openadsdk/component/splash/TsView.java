package com.bytedance.sdk.openadsdk.component.splash;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.widget.TTCountdownView;
import com.bytedance.sdk.openadsdk.core.widget.gif.GifView;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.y;

/* JADX INFO: loaded from: classes.dex */
public class TsView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GifView f1574b;
    private TTCountdownView c;
    private ImageView d;
    private FrameLayout e;
    private FrameLayout f;
    private TextView g;
    private NativeExpressView h;

    public TsView(Context context) {
        super(context);
        this.f1573a = context;
        a();
    }

    private void a() {
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Context context = this.f1573a;
        View viewInflate = inflate(context, ab.f(context, "tt_splash_view"), this);
        this.f1574b = (GifView) viewInflate.findViewById(ab.e(this.f1573a, "tt_splash_ad_gif"));
        this.c = (TTCountdownView) viewInflate.findViewById(ab.e(this.f1573a, "tt_splash_skip_btn"));
        this.d = (ImageView) viewInflate.findViewById(ab.e(this.f1573a, "tt_splash_video_ad_mute"));
        this.e = (FrameLayout) viewInflate.findViewById(ab.e(this.f1573a, "tt_splash_video_container"));
        this.f = (FrameLayout) viewInflate.findViewById(ab.e(this.f1573a, "tt_splash_express_container"));
        this.g = (TextView) viewInflate.findViewById(ab.e(this.f1573a, "tt_ad_logo"));
    }

    void setExpressView(NativeExpressView nativeExpressView) {
        if (nativeExpressView == null) {
            return;
        }
        this.h = nativeExpressView;
        this.f.addView(this.h);
        setExpressViewVisibility(0);
        setVideoViewVisibility(8);
        setImageViewVisibility(8);
    }

    void setCountDownTime(int i) {
        TTCountdownView tTCountdownView = this.c;
        if (tTCountdownView != null) {
            tTCountdownView.setCountDownTime(i);
        }
    }

    void setSkipIconVisibility(int i) {
        ai.a(this.c, i);
    }

    FrameLayout getVideoContainer() {
        return this.e;
    }

    void setVideoViewVisibility(int i) {
        ai.a(this.e, i);
        ai.a(this.d, i);
    }

    void setAdlogoViewVisibility(int i) {
        ai.a(this.g, i);
    }

    void setImageViewVisibility(int i) {
        ai.a(this.f1574b, i);
    }

    void setExpressViewVisibility(int i) {
        ai.a(this.f, i);
    }

    void setDrawable(Drawable drawable) {
        this.f1574b.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f1574b.setImageDrawable(drawable);
    }

    void setGifView(byte[] bArr) {
        this.f1574b.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f1574b.a(bArr, false);
    }

    TTCountdownView getCountDownView() {
        return this.c;
    }

    View getDislikeView() {
        return this.c;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        y.a("不允许在Splash广告中注册OnClickListener");
    }

    @Override // android.view.View
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        y.a("不允许在Splash广告中注册OnTouchListener");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    final void setOnTouchListenerInternal(View.OnTouchListener onTouchListener) {
        super.setOnTouchListener(onTouchListener);
    }

    final void setOnClickListenerInternal(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    final void setSkipListener(View.OnClickListener onClickListener) {
        TTCountdownView tTCountdownView = this.c;
        if (tTCountdownView != null) {
            tTCountdownView.setOnClickListener(onClickListener);
        }
    }

    final void setVoiceViewListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    final void setVoiceViewImageResource(int i) {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }
}
