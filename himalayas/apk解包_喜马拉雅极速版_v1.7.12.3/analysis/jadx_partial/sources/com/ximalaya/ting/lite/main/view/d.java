package com.ximalaya.ting.lite.main.view;

import android.text.TextPaint;
import android.text.style.ClickableSpan;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends ClickableSpan {
    private int FU;
    private boolean dFi;

    public d(int i) {
        this.dFi = false;
        this.FU = i;
    }

    public d(int i, boolean z) {
        this.dFi = false;
        this.FU = i;
        this.dFi = z;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.FU);
        textPaint.setUnderlineText(this.dFi);
    }
}
