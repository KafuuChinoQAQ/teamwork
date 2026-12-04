package com.ximalaya.ting.android.host.fragment.other;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.ximalaya.ting.android.framework.BaseApplication;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseCustomDialogFragment extends BaseLoadDialogFragment implements DialogInterface.OnShowListener {
    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        a aVar = new a(eY(), NJ());
        aVar.setOnShowListener(this);
        return aVar;
    }

    public b NJ() {
        return NK();
    }

    public static b NK() {
        b bVar = new b();
        bVar.bIc = com.ximalaya.ting.android.host.a.i.host_bottom_slide_and_fade_animation;
        bVar.bId = com.ximalaya.ting.android.host.a.i.host_popup_window_from_bottom_animation;
        bVar.gravity = 80;
        bVar.width = -1;
        bVar.height = com.ximalaya.ting.android.framework.g.b.d(BaseApplication.getTopActivity(), 350.0f);
        return bVar;
    }

    public static class b {
        public int bIc;
        public int gravity;
        public int width = 0;
        public int height = 0;
        public int bId = 0;
        public boolean bIe = true;

        public String toString() {
            return "LiveFragmentDialogParams{width=" + this.width + ", height=" + this.height + ", gravity=" + this.gravity + ", style=" + this.bIc + '}';
        }
    }

    public static class a extends com.ximalaya.ting.android.framework.view.dialog.l {
        private b bIb;

        public a(Context context, b bVar) {
            super(context, (bVar == null || bVar.bIc <= 0) ? com.ximalaya.ting.android.host.a.i.host_bottom_action_dialog : bVar.bIc);
            this.bIb = bVar;
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            super.onBackPressed();
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            super.onCreate(bundle);
        }

        @Override // com.ximalaya.ting.android.firework.dialog.a, android.app.Dialog
        public void setContentView(int i) {
            super.setContentView(i);
            NL();
        }

        @Override // com.ximalaya.ting.android.firework.dialog.a, android.app.Dialog
        public void setContentView(View view) {
            super.setContentView(view);
            NL();
        }

        @Override // com.ximalaya.ting.android.firework.dialog.a, android.app.Dialog
        public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
            super.setContentView(view, layoutParams);
            NL();
        }

        protected void NL() {
            if (this.bIb != null) {
                Window window = getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (this.bIb.width > 0) {
                    attributes.width = this.bIb.width;
                } else if (this.bIb.width == -1) {
                    attributes.width = -1;
                } else if (this.bIb.width == -2) {
                    attributes.width = -2;
                }
                if (this.bIb.height > 0) {
                    attributes.height = this.bIb.height;
                } else if (this.bIb.height == -1) {
                    attributes.height = -1;
                } else if (this.bIb.height == -2) {
                    attributes.height = -2;
                }
                if (this.bIb.gravity > 0) {
                    attributes.gravity = this.bIb.gravity;
                }
                if (this.bIb.bId > 0) {
                    window.setWindowAnimations(this.bIb.bId);
                }
                setCanceledOnTouchOutside(this.bIb.bIe);
                window.setAttributes(attributes);
            }
        }
    }
}
