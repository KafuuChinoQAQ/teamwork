package com.ximalaya.ting.android.framework.g.a;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Toast;

/* JADX INFO: loaded from: classes2.dex */
final class b extends ContextWrapper {
    private Toast bwW;
    private com.ximalaya.ting.android.framework.g.a.a bwX;

    b(Context context, Toast toast) {
        super(context);
        this.bwW = toast;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return new a(getBaseContext().getApplicationContext());
    }

    private final class a extends ContextWrapper {
        private a(Context context) {
            super(context);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            if ("window".equals(str)) {
                return new WindowManagerC0192b((WindowManager) getBaseContext().getSystemService(str));
            }
            return super.getSystemService(str);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.g.a.b$b, reason: collision with other inner class name */
    private final class WindowManagerC0192b implements WindowManager {
        private final WindowManager bwZ;

        private WindowManagerC0192b(WindowManager windowManager) {
            this.bwZ = windowManager;
        }

        @Override // android.view.WindowManager
        public Display getDefaultDisplay() {
            return this.bwZ.getDefaultDisplay();
        }

        @Override // android.view.WindowManager
        public void removeViewImmediate(View view) {
            this.bwZ.removeViewImmediate(view);
        }

        @Override // android.view.ViewManager
        public void addView(View view, ViewGroup.LayoutParams layoutParams) {
            try {
                Log.d("WindowManagerWrapper", "WindowManager's addView(view, params) has been hooked.");
                this.bwZ.addView(view, layoutParams);
            } catch (WindowManager.BadTokenException e) {
                Log.i("WindowManagerWrapper", e.getMessage());
                if (b.this.bwX != null) {
                    b.this.bwX.a(b.this.bwW);
                }
            } catch (Throwable th) {
                Log.e("WindowManagerWrapper", "[addView]", th);
            }
        }

        @Override // android.view.ViewManager
        public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
            this.bwZ.updateViewLayout(view, layoutParams);
        }

        @Override // android.view.ViewManager
        public void removeView(View view) {
            this.bwZ.removeView(view);
        }
    }
}
