package com.ximalaya.ting.android.framework.view.snackbar.b;

import android.R;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class e implements View.OnTouchListener {
    private int aqa;
    private long bCC;
    private float bCG;
    private int bCL = 1;
    private d.a bCM;
    private View.OnClickListener kr;
    private int mPosition;

    public e(View view, int i, View.OnClickListener onClickListener, d.a aVar) {
        this.kr = onClickListener;
        this.mPosition = i;
        this.aqa = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.bCC = view.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.bCM = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.bCL < 2) {
            this.bCL = view.getHeight();
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.bCG = motionEvent.getY();
                if (this.bCM.bh(view)) {
                    this.bCM.dm(true);
                }
                return true;
            case 1:
                float y = motionEvent.getY();
                this.bCM.dm(false);
                if (Math.abs(y - this.bCG) > this.aqa) {
                    if (this.mPosition == 2 && y - this.bCG > 0.0f) {
                        this.bCM.c(view, view);
                    } else if (this.mPosition == 1 && y - this.bCG < 0.0f) {
                        this.bCM.c(view, view);
                    }
                } else {
                    View.OnClickListener onClickListener = this.kr;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                }
                return true;
            case 2:
            default:
                return true;
        }
    }
}
