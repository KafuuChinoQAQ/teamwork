package android.support.v7.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
class bk {
    private final View Xn;
    private final WindowManager.LayoutParams asZ = new WindowManager.LayoutParams();
    private final Rect ata = new Rect();
    private final int[] atb = new int[2];
    private final int[] atc = new int[2];
    private final TextView lr;
    private final Context mContext;

    bk(Context context) {
        this.mContext = context;
        this.Xn = LayoutInflater.from(this.mContext).inflate(android.support.v7.a.a.g.abc_tooltip, (ViewGroup) null);
        this.lr = (TextView) this.Xn.findViewById(android.support.v7.a.a.f.message);
        this.asZ.setTitle(getClass().getSimpleName());
        this.asZ.packageName = this.mContext.getPackageName();
        WindowManager.LayoutParams layoutParams = this.asZ;
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = android.support.v7.a.a.i.Animation_AppCompat_Tooltip;
        this.asZ.flags = 24;
    }

    void a(View view, int i, int i2, boolean z, CharSequence charSequence) {
        if (isShowing()) {
            hide();
        }
        this.lr.setText(charSequence);
        a(view, i, i2, z, this.asZ);
        ((WindowManager) this.mContext.getSystemService("window")).addView(this.Xn, this.asZ);
    }

    void hide() {
        if (isShowing()) {
            ((WindowManager) this.mContext.getSystemService("window")).removeView(this.Xn);
        }
    }

    boolean isShowing() {
        return this.Xn.getParent() != null;
    }

    private void a(View view, int i, int i2, boolean z, WindowManager.LayoutParams layoutParams) {
        int height;
        int i3;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.mContext.getResources().getDimensionPixelOffset(android.support.v7.a.a.d.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.mContext.getResources().getDimensionPixelOffset(android.support.v7.a.a.d.tooltip_precise_anchor_extra_offset);
            height = i2 + dimensionPixelOffset2;
            i3 = i2 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i3 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.mContext.getResources().getDimensionPixelOffset(z ? android.support.v7.a.a.d.tooltip_y_offset_touch : android.support.v7.a.a.d.tooltip_y_offset_non_touch);
        View viewCM = cM(view);
        if (viewCM == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        viewCM.getWindowVisibleDisplayFrame(this.ata);
        if (this.ata.left < 0 && this.ata.top < 0) {
            Resources resources = this.mContext.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.ata.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewCM.getLocationOnScreen(this.atc);
        view.getLocationOnScreen(this.atb);
        int[] iArr = this.atb;
        int i4 = iArr[0];
        int[] iArr2 = this.atc;
        iArr[0] = i4 - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (iArr[0] + i) - (viewCM.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.Xn.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.Xn.getMeasuredHeight();
        int[] iArr3 = this.atb;
        int i5 = ((iArr3[1] + i3) - dimensionPixelOffset3) - measuredHeight;
        int i6 = iArr3[1] + height + dimensionPixelOffset3;
        if (z) {
            if (i5 >= 0) {
                layoutParams.y = i5;
                return;
            } else {
                layoutParams.y = i6;
                return;
            }
        }
        if (measuredHeight + i6 <= this.ata.height()) {
            layoutParams.y = i6;
        } else {
            layoutParams.y = i5;
        }
    }

    private static View cM(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }
}
