package com.ximalaya.ting.lite.main.play.fragment;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.MainApplication;

/* JADX INFO: loaded from: classes2.dex */
public class PlayFragmentV2 extends PlayFragment {
    private Bitmap HC;
    private int dzp;
    private int dzq;
    private int dzs;
    protected ImageView dzt;
    private ValueAnimator rg;
    private int HM = -13816531;
    private int BL = 1;
    private float[] dzr = new float[3];

    public PlayFragmentV2() {
        com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.getMyApplicationContext()).fb(true);
    }

    @Override // com.ximalaya.ting.lite.main.play.fragment.PlayFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        super.B(bundle);
        azv();
        this.dzt = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_bg_single);
        ((ViewGroup.MarginLayoutParams) this.dzt.getLayoutParams()).topMargin = -this.dzc;
    }

    @Override // com.ximalaya.ting.lite.main.play.fragment.PlayFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_play_v2;
    }

    @Override // com.ximalaya.ting.lite.main.play.fragment.PlayFragment
    public void ny(String str) {
        if (TextUtils.isEmpty(str)) {
            com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).a(this.dyO, "", com.ximalaya.ting.android.a.a.e.main_sound_cover_base, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragmentV2.1
                @Override // com.ximalaya.ting.android.framework.c.h.a
                public void e(String str2, Bitmap bitmap) {
                    PlayFragmentV2.this.s(bitmap);
                }
            });
        } else {
            com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).a(this, this.dyO, str, -1, com.ximalaya.ting.android.a.a.e.main_sound_cover_base, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragmentV2.2
                @Override // com.ximalaya.ting.android.framework.c.h.a
                public void e(String str2, Bitmap bitmap) {
                    PlayFragmentV2.this.s(bitmap);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(final Bitmap bitmap) {
        if (bitmap != null) {
            com.ximalaya.ting.android.host.util.e.b.a(bitmap, new com.ximalaya.ting.android.host.util.e.b.a() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragmentV2.3
                @Override // com.ximalaya.ting.android.host.util.e.b.a
                public void jN(int i) {
                    PlayFragmentV2.this.e(bitmap, i);
                }
            });
        } else {
            this.dyO.setImageResource(com.ximalaya.ting.android.a.a.e.main_sound_cover_base);
            e(null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    public void e(Bitmap bitmap, int i) {
        final int iHSVToColor;
        if (i == -11908534 && bitmap != null) {
            i = bitmap.getPixel(2, 2);
        }
        Color.colorToHSV(i, this.dzr);
        float[] fArr = this.dzr;
        if (fArr[1] >= 0.1d || fArr[2] <= 0.9d) {
            float[] fArr2 = this.dzr;
            if (fArr2[1] >= 0.1d || fArr2[2] >= 0.1d) {
                float[] fArr3 = this.dzr;
                if (fArr3[1] <= 0.9d || fArr3[2] >= 0.1d) {
                    float[] fArr4 = this.dzr;
                    fArr4[1] = 0.3f;
                    fArr4[2] = 0.5f;
                    iHSVToColor = Color.HSVToColor(255, fArr4);
                } else {
                    iHSVToColor = -13816531;
                }
            } else {
                iHSVToColor = -13816531;
            }
        } else {
            iHSVToColor = -13816531;
        }
        int iHSVToColor2 = Color.HSVToColor(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT, this.dzr);
        if (this.HC == null) {
            int iCm = com.ximalaya.ting.android.framework.g.b.cm(getContext());
            int height = this.dzt.getHeight();
            if (iCm > 0 && height > 0) {
                this.HC = Bitmap.createBitmap(iCm, height, Bitmap.Config.ARGB_8888);
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.dzt.getHeight(), iHSVToColor, iHSVToColor2, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                paint.setShader(linearGradient);
                new Canvas(this.HC).drawPaint(paint);
            }
        }
        if (IX()) {
            if (Build.VERSION.SDK_INT >= 21) {
                ValueAnimator valueAnimator = this.rg;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.rg = ValueAnimator.ofArgb(this.HM, iHSVToColor);
                this.rg.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragmentV2.4
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        if (PlayFragmentV2.this.IX()) {
                            PlayFragmentV2.this.HM = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                            PlayFragmentV2.this.dzt.setBackgroundColor(PlayFragmentV2.this.HM);
                            PlayFragmentV2.this.dyu.setBackgroundColor(PlayFragmentV2.this.HM);
                        }
                    }
                });
                this.rg.addListener(new Animator.AnimatorListener() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragmentV2.5
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (PlayFragmentV2.this.IX()) {
                            PlayFragmentV2.this.dyC.getSeekBarTime().setTextColor(iHSVToColor);
                            PlayFragmentV2.this.dzt.setBackgroundColor(iHSVToColor);
                            PlayFragmentV2.this.dyu.setBackgroundColor(iHSVToColor);
                            PlayFragmentV2.this.dyE.setTextColor(iHSVToColor);
                        }
                    }
                });
                this.rg.setDuration(500L);
                this.rg.start();
                return;
            }
            this.dzt.setBackgroundColor(i);
            this.dyu.setBackgroundColor(i);
        }
    }

    @Override // com.ximalaya.ting.lite.main.play.fragment.PlayFragment
    protected void nV(int i) {
        if (this.bGx.agc() != null && i >= 0) {
            if (i > this.dzq && i <= this.dzp) {
                this.bGx.agc().setBackgroundColor(this.HM);
                return;
            }
            if (i > this.dzp && i < this.dza) {
                if ((i - this.dzp) / this.dzs >= 0.5d) {
                    setTheme(1);
                } else {
                    setTheme(0);
                }
                this.bGx.agc().setBackgroundColor(this.HM);
                return;
            }
            int i2 = this.dzq;
            if (i <= i2 && i >= 0) {
                this.bGx.agc().setBackgroundColor(this.HM);
                this.bGx.agc().getBackground().mutate().setAlpha((int) ((i * 255) / i2));
                setTheme(0);
                return;
            }
            if (i >= this.dza) {
                setTheme(1);
                this.bGx.agc().setBackgroundColor(-1);
            }
        }
    }

    @Override // com.ximalaya.ting.lite.main.play.fragment.PlayFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(com.ximalaya.ting.android.host.util.e.f fVar) throws Exception {
        super.a(fVar);
        setTheme(0);
    }

    private void setTheme(int i) {
        this.bGx.setTheme(i);
        if (this.BL == i) {
            return;
        }
        ((ImageView) this.bGx.agd()).setImageResource(i == 0 ? ayY() : ayW());
        com.ximalaya.ting.android.framework.c.m.c(getWindow(), i != 0);
        this.BL = i;
    }

    protected void azv() {
        j(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragmentV2.6
            @Override // java.lang.Runnable
            public void run() {
                int height = PlayFragmentV2.this.dzt.getHeight();
                PlayFragmentV2 playFragmentV2 = PlayFragmentV2.this;
                playFragmentV2.dza = height - com.ximalaya.ting.android.framework.g.b.d(playFragmentV2.mContext, 70.0f);
                PlayFragmentV2 playFragmentV3 = PlayFragmentV2.this;
                playFragmentV3.dzs = com.ximalaya.ting.android.framework.g.b.d(playFragmentV3.mContext, 152.0f);
                PlayFragmentV2 playFragmentV4 = PlayFragmentV2.this;
                playFragmentV4.dzp = playFragmentV4.dza - com.ximalaya.ting.android.framework.g.b.d(PlayFragmentV2.this.mContext, 54.0f);
                PlayFragmentV2 playFragmentV5 = PlayFragmentV2.this;
                playFragmentV5.dzq = com.ximalaya.ting.android.framework.g.b.d(playFragmentV5.mContext, 70.0f);
            }
        });
    }

    @Override // com.ximalaya.ting.lite.main.play.fragment.PlayFragment
    protected void azi() {
        if (getView() != null) {
            if (this.cqU == null) {
                this.cqU = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ximalaya.ting.lite.main.play.fragment.PlayFragmentV2.7
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        if (PlayFragmentV2.this.getView() == null || PlayFragmentV2.this.getView().getViewTreeObserver() == null) {
                            return;
                        }
                        com.ximalaya.ting.android.host.util.a.l.a(PlayFragmentV2.this.getView().getViewTreeObserver(), this);
                        PlayFragmentV2.this.dyJ.measure(0, 0);
                        PlayFragmentV2 playFragmentV2 = PlayFragmentV2.this;
                        playFragmentV2.dzb = playFragmentV2.dyJ.getMeasuredHeight();
                        ViewGroup.LayoutParams layoutParams = PlayFragmentV2.this.dyJ.getLayoutParams();
                        layoutParams.height = PlayFragmentV2.this.dzb;
                        PlayFragmentV2.this.dyJ.setLayoutParams(layoutParams);
                        PlayFragmentV2.this.azv();
                    }
                };
            }
            getView().getViewTreeObserver().addOnGlobalLayoutListener(this.cqU);
        }
    }

    @Override // com.ximalaya.ting.lite.main.play.fragment.PlayFragment, com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        super.Kh();
        nV(this.bLR);
    }
}
