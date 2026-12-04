package com.ximalaya.ting.android.host.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.smtt.sdk.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ShadowView extends View {
    private List<b> csw;
    private Paint csx;
    private int csy;
    private int rO;

    public interface a {
        void agu();

        void agv();
    }

    public class b {
        public int crp;
        public int crq;
        public a csz;
        public int height;
        public int radius;
        public int type;
        public int width;
        public float x;
        public float y;

        public b(int i, float f, float f2, int i2, int i3) {
            this.x = f;
            this.y = f2;
            this.width = i2;
            this.height = i3;
            this.type = i;
        }
    }

    public ShadowView(Context context) {
        super(context);
        this.csw = new ArrayList();
        this.csy = Color.parseColor("#80000000");
        init();
    }

    public ShadowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.csw = new ArrayList();
        this.csy = Color.parseColor("#80000000");
        init();
    }

    public ShadowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.csw = new ArrayList();
        this.csy = Color.parseColor("#80000000");
        init();
    }

    public void init() {
        this.csx = new Paint(1);
        this.csx.setStyle(Paint.Style.FILL);
        this.csx.setColor(WebView.NIGHT_MODE_COLOR);
        this.csx.setFilterBitmap(false);
        setLayerType(1, null);
    }

    public void a(b bVar) {
        this.csw.add(bVar);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.saveLayer(0.0f, 0.0f, com.ximalaya.ting.android.framework.g.b.cm(getContext()), getHeight(), null, 31);
        Iterator<b> it = this.csw.iterator();
        while (it.hasNext()) {
            canvas.drawBitmap(b(it.next()), 0.0f, 0.0f, this.csx);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.DST_ATOP;
        int i = this.rO;
        if (i == 0) {
            mode = PorterDuff.Mode.DST_ATOP;
        } else if (i == 1) {
            mode = PorterDuff.Mode.SRC_OUT;
        }
        this.csx.setXfermode(new PorterDuffXfermode(mode));
        canvas.drawBitmap(agD(), 0.0f, 0.0f, this.csx);
        this.csx.setXfermode(null);
        canvas.restore();
    }

    private Bitmap b(b bVar) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(com.ximalaya.ting.android.framework.g.b.cm(getContext()), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        int i = this.rO;
        if (i == 0) {
            paint.setColor(-65536);
            float fMax = Math.max(bVar.width / 2, bVar.height / 2);
            paint.setShader(new RadialGradient(bVar.x, bVar.y, fMax, new int[]{-1, this.csy}, new float[]{0.6f, 1.0f}, Shader.TileMode.MIRROR));
            canvas.drawCircle(bVar.x, bVar.y, fMax, paint);
        } else if (i == 1) {
            if (bVar.type == 1) {
                canvas.drawCircle(bVar.x, bVar.y, Math.max(bVar.width / 2, bVar.height / 2) + bVar.crp, paint);
            } else if (bVar.type == 0) {
                canvas.drawRect(new RectF((bVar.x - (bVar.width / 2)) - bVar.crp, (bVar.y - (bVar.height / 2)) - bVar.crq, bVar.x + (bVar.width / 2) + bVar.crp, bVar.y + (bVar.height / 2) + bVar.crq), paint);
            } else if (bVar.type == 2) {
                canvas.drawOval(new RectF((bVar.x - (bVar.width / 2)) - bVar.crp, (bVar.y - (bVar.height / 2)) - bVar.crq, bVar.x + (bVar.width / 2) + bVar.crp, bVar.y + (bVar.height / 2) + bVar.crq), paint);
            } else if (bVar.type == 3) {
                canvas.drawRoundRect(new RectF((bVar.x - (bVar.width / 2)) - bVar.crp, (bVar.y - (bVar.height / 2)) - bVar.crq, bVar.x + (bVar.width / 2) + bVar.crp, bVar.y + (bVar.height / 2) + bVar.crq), bVar.radius, bVar.radius, paint);
            }
        }
        return bitmapCreateBitmap;
    }

    private Bitmap agD() {
        int iCm = com.ximalaya.ting.android.framework.g.b.cm(getContext());
        int height = getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(com.ximalaya.ting.android.framework.g.b.cm(getContext()), height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(this.csy);
        canvas.drawRect(new Rect(0, 0, iCm, height), paint);
        return bitmapCreateBitmap;
    }

    public void setMode(int i) {
        this.rO = i;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.csy = i;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            Iterator<b> it = this.csw.iterator();
            if (it.hasNext()) {
                b next = it.next();
                if (x > next.x - (next.width / 2) && x < next.x + (next.width / 2) && y > next.y - (next.height / 2) && y < next.y + (next.height / 2)) {
                    if (next.csz == null) {
                        return false;
                    }
                    next.csz.agu();
                    return false;
                }
                if (next.csz != null) {
                    next.csz.agv();
                }
                return true;
            }
        }
        return true;
    }
}
