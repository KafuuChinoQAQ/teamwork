package com.ximalaya.ting.android.host.view.datepicker;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private Context context;
    private b cuk;
    private GestureDetector cul;
    private Scroller cum;
    private int cun;
    private float cuo;
    private boolean cup;
    private GestureDetector.SimpleOnGestureListener cuq = new GestureDetector.SimpleOnGestureListener() { // from class: com.ximalaya.ting.android.host.view.datepicker.f.1
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            f.this.cun = 0;
            f.this.cum.fling(0, f.this.cun, 0, (int) (-f2), 0, 0, -2147483647, Integer.MAX_VALUE);
            f.this.setNextMessage(0);
            return true;
        }
    };
    private final int cur = 0;
    private final int cus = 1;
    private Handler cut = new a(this);

    public interface b {
        void agW();

        void agX();

        void li(int i);

        void onStarted();
    }

    public f(Context context, b bVar) {
        this.cul = new GestureDetector(context, this.cuq);
        this.cul.setIsLongpressEnabled(false);
        this.cum = new Scroller(context);
        this.cuk = bVar;
        this.context = context;
    }

    public void setInterpolator(Interpolator interpolator) {
        this.cum.forceFinished(true);
        this.cum = new Scroller(this.context, interpolator);
    }

    public void bV(int i, int i2) {
        this.cum.forceFinished(true);
        this.cun = 0;
        this.cum.startScroll(0, 0, 0, i, i2 != 0 ? i2 : TbsListener.ErrorCode.INFO_CODE_BASE);
        setNextMessage(0);
        agU();
    }

    public void agR() {
        this.cum.forceFinished(true);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int y;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.cuo = motionEvent.getY();
            this.cum.forceFinished(true);
            agS();
        } else if (action == 2 && (y = (int) (motionEvent.getY() - this.cuo)) != 0) {
            agU();
            this.cuk.li(y);
            this.cuo = motionEvent.getY();
        }
        if (!this.cul.onTouchEvent(motionEvent) && motionEvent.getAction() == 1) {
            agT();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextMessage(int i) {
        agS();
        this.cut.sendEmptyMessage(i);
    }

    private void agS() {
        this.cut.removeMessages(0);
        this.cut.removeMessages(1);
    }

    static class a extends Handler {
        private final WeakReference<f> cuv;

        a(f fVar) {
            this.cuv = new WeakReference<>(fVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            f fVar = this.cuv.get();
            if (fVar != null) {
                fVar.cum.computeScrollOffset();
                int currY = fVar.cum.getCurrY();
                int i = fVar.cun - currY;
                fVar.cun = currY;
                if (i != 0) {
                    fVar.cuk.li(i);
                }
                if (Math.abs(currY - fVar.cum.getFinalY()) < 1) {
                    fVar.cum.getFinalY();
                    fVar.cum.forceFinished(true);
                }
                if (!fVar.cum.isFinished()) {
                    fVar.cut.sendEmptyMessage(message.what);
                } else if (message.what == 0) {
                    fVar.agT();
                } else {
                    fVar.agV();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void agT() {
        this.cuk.agX();
        setNextMessage(1);
    }

    private void agU() {
        if (this.cup) {
            return;
        }
        this.cup = true;
        this.cuk.onStarted();
    }

    void agV() {
        if (this.cup) {
            this.cuk.agW();
            this.cup = false;
        }
    }
}
