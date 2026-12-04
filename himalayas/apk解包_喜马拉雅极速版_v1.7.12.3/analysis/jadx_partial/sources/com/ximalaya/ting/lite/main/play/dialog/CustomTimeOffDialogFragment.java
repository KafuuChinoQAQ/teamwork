package com.ximalaya.ting.lite.main.play.dialog;

import android.R;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.NumberPicker;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class CustomTimeOffDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private View brW;
    private View dwZ;
    private View dxa;
    private NumberPicker dxb;
    private NumberPicker dxc;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("CustomTimeOffDialogFragment.java", CustomTimeOffDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 57);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        getDialog().setCanceledOnTouchOutside(true);
        Window window = getDialog().getWindow();
        if (window == null) {
            return null;
        }
        int i = com.ximalaya.ting.android.a.a.h.main_fra_custom_time_off_dialog;
        ViewGroup viewGroup2 = (ViewGroup) window.findViewById(R.id.content);
        this.brW = (View) com.ximalaya.a.c.Hm().a(new c(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup2, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup2, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        window.setBackgroundDrawable(new ColorDrawable(0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        window.setAttributes(attributes);
        window.setGravity(80);
        window.setWindowAnimations(com.ximalaya.ting.android.a.a.j.host_dialog_push_in_out);
        this.dwZ = this.brW.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_cancel);
        this.dwZ.setOnClickListener(new AnonymousClass1());
        this.dxa = this.brW.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_ok);
        this.dxa.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.d(this.dwZ, "");
        AutoTraceHelper.d(this.dxa, "");
        this.dxb = (NumberPicker) this.brW.findViewById(com.ximalaya.ting.android.a.a.f.main_picker_hour);
        this.dxb.setMaxValue(23);
        this.dxb.setMinValue(0);
        String[] strArr = new String[24];
        for (int i2 = 0; i2 < 24; i2++) {
            strArr[i2] = i2 + "小时";
        }
        this.dxb.setDisplayedValues(strArr);
        a(this.dxb, Ja().getColor(com.ximalaya.ting.android.a.a.c.main_color_e8e8e8));
        b(this.dxb, 1);
        c(this.dxb, 14);
        this.dxb.setDescendantFocusability(393216);
        this.dxc = (NumberPicker) this.brW.findViewById(com.ximalaya.ting.android.a.a.f.main_picker_minute);
        this.dxc.setMaxValue(11);
        this.dxc.setMinValue(0);
        String[] strArr2 = new String[12];
        for (int i3 = 0; i3 < 12; i3++) {
            strArr2[i3] = (i3 * 5) + "分钟";
        }
        this.dxc.setDisplayedValues(strArr2);
        this.dxc.setValue(1);
        a(this.dxc, Ja().getColor(com.ximalaya.ting.android.a.a.c.main_color_e8e8e8));
        b(this.dxc, 1);
        c(this.dxc, 14);
        this.dxc.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { // from class: com.ximalaya.ting.lite.main.play.dialog.CustomTimeOffDialogFragment.3
            @Override // android.widget.NumberPicker.OnValueChangeListener
            public void onValueChange(NumberPicker numberPicker, int i4, int i5) {
                if (CustomTimeOffDialogFragment.this.dxb.getValue() == 0 && i5 == 0) {
                    CustomTimeOffDialogFragment.this.dxc.setValue(1);
                }
            }
        });
        this.dxc.setDescendantFocusability(393216);
        return this.brW;
    }

    static final View a(CustomTimeOffDialogFragment customTimeOffDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.dialog.CustomTimeOffDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("CustomTimeOffDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.CustomTimeOffDialogFragment$1", "android.view.View", "v", "", "void"), 70);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            CustomTimeOffDialogFragment.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.dialog.CustomTimeOffDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("CustomTimeOffDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.CustomTimeOffDialogFragment$2", "android.view.View", "v", "", "void"), 77);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.host.manager.g.St().m("custom_time_off", (CustomTimeOffDialogFragment.this.dxb.getValue() * 60) + (CustomTimeOffDialogFragment.this.dxc.getValue() * 5));
            CustomTimeOffDialogFragment.this.bIg.onReady();
            CustomTimeOffDialogFragment.this.dismiss();
            CustomTimeOffDialogFragment.this.ayq();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void a(NumberPicker numberPicker, int i) {
        try {
            Field declaredField = NumberPicker.class.getDeclaredField("mSelectionDivider");
            declaredField.setAccessible(true);
            declaredField.set(numberPicker, new ColorDrawable(i));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }

    private void b(NumberPicker numberPicker, int i) {
        try {
            Field declaredField = NumberPicker.class.getDeclaredField("mSelectionDividerHeight");
            declaredField.setAccessible(true);
            declaredField.set(numberPicker, Integer.valueOf(i));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }

    private void c(NumberPicker numberPicker, int i) {
        try {
            Field declaredField = NumberPicker.class.getDeclaredField("mSelectorWheelPaint");
            declaredField.setAccessible(true);
            float f = i;
            ((Paint) declaredField.get(numberPicker)).setTextSize(com.ximalaya.ting.android.framework.g.b.d(eY(), f));
            Field declaredField2 = NumberPicker.class.getDeclaredField("mInputText");
            declaredField2.setAccessible(true);
            ((EditText) declaredField2.get(numberPicker)).setTextSize(f);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ayq() {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).alh();
        if (playableModelAlh == null) {
            return;
        }
        com.ximalaya.ting.android.host.xdcs.a.b id = new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("track").setSrcPageId(playableModelAlh.getDataId()).setSrcModule("自定义倒计时弹窗").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("完成").setId("5366");
        HashMap<String, String> params = id.getParams();
        if (params != null) {
            String str = "";
            if (this.dxb.getValue() != 0) {
                str = "" + this.dxb.getValue() + "小时";
            }
            if (this.dxc.getValue() != 0) {
                str = (str + (this.dxc.getValue() * 5)) + "分钟";
            }
            params.put("timeHorizon", str);
        }
        id.statIting("lite-event", com.ximalaya.ting.android.host.xdcs.a.b.SERVICE_ID_TRACK_PAGE);
    }
}
