package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ai;

/* JADX INFO: loaded from: classes.dex */
public class RewardDislikeToast extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f1568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f1569b;

    public RewardDislikeToast(Context context) {
        this(context, null);
    }

    public RewardDislikeToast(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RewardDislikeToast(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1568a = new Handler(Looper.getMainLooper());
        setVisibility(8);
        setClickable(false);
        setFocusable(false);
        a(context);
    }

    private void a(Context context) {
        this.f1569b = new TextView(context);
        this.f1569b.setClickable(false);
        this.f1569b.setFocusable(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int iA = (int) ai.a(n.a(), 20.0f);
        int iA2 = (int) ai.a(n.a(), 12.0f);
        this.f1569b.setPadding(iA, iA2, iA, iA2);
        this.f1569b.setLayoutParams(layoutParams);
        this.f1569b.setTextColor(-1);
        this.f1569b.setTextSize(16.0f);
        this.f1569b.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#CC000000"));
        gradientDrawable.setCornerRadius(ai.a(n.a(), 6.0f));
        this.f1569b.setBackgroundDrawable(gradientDrawable);
        addView(this.f1569b);
    }

    public void a(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f1568a.removeCallbacksAndMessages(null);
        this.f1568a.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeToast.1
            @Override // java.lang.Runnable
            public void run() {
                if (RewardDislikeToast.this.f1569b != null) {
                    RewardDislikeToast.this.f1569b.setText(String.valueOf(str));
                }
                RewardDislikeToast.this.setVisibility(0);
            }
        });
        this.f1568a.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeToast.2
            @Override // java.lang.Runnable
            public void run() {
                RewardDislikeToast.this.setVisibility(8);
            }
        }, 2000L);
    }

    public void a() {
        setVisibility(8);
        this.f1568a.removeCallbacksAndMessages(null);
    }

    public void b() {
        setVisibility(8);
        this.f1568a.removeCallbacksAndMessages(null);
    }
}
