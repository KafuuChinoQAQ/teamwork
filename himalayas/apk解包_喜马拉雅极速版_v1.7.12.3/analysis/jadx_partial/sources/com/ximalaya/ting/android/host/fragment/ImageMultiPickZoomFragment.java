package com.ximalaya.ting.android.host.fragment;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.view.photoview.PhotoView;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes2.dex */
public class ImageMultiPickZoomFragment extends BaseFragment2 {
    private static int bHG = -1;
    private int ajT;
    private ImageView bHA;
    private RelativeLayout bHB;
    private TextView bHC;
    private String bHD;
    private int bHb;
    private int bHz;
    private List<com.ximalaya.ting.android.host.model.m.b> bEY = new ArrayList();
    private final float bHE = 0.75f;
    private boolean bHp = false;
    private boolean bHF = false;

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "图片缩放页面";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dc(View view) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    static /* synthetic */ int h(ImageMultiPickZoomFragment imageMultiPickZoomFragment) {
        int i = imageMultiPickZoomFragment.bHz;
        imageMultiPickZoomFragment.bHz = i - 1;
        return i;
    }

    static /* synthetic */ int k(ImageMultiPickZoomFragment imageMultiPickZoomFragment) {
        int i = imageMultiPickZoomFragment.bHz;
        imageMultiPickZoomFragment.bHz = i + 1;
        return i;
    }

    public static ImageMultiPickZoomFragment a(boolean z, int i, int i2, int i3, List<com.ximalaya.ting.android.host.model.m.b> list, String str) {
        Bundle bundle = new Bundle();
        if (z) {
            bundle.putInt("out_anim", -1);
            bundle.putInt("in_anim", -1);
        }
        bundle.putBoolean("should_finish_in_zoom_fragment", z);
        bundle.putInt("current_img_position", i);
        bundle.putInt("selected_size", i2);
        bundle.putInt("can_add_size", i3);
        bundle.putSerializable("image_list", (Serializable) list);
        bundle.putString("confirm_action_label", str);
        ImageMultiPickZoomFragment imageMultiPickZoomFragment = new ImageMultiPickZoomFragment();
        imageMultiPickZoomFragment.setArguments(bundle);
        return imageMultiPickZoomFragment;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.host.a.e.host_rl_top_bar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(com.ximalaya.ting.android.host.util.e.f fVar) throws Exception {
        super.a(fVar);
        fVar.jY("back");
        fVar.a(com.ximalaya.ting.android.host.util.e.f.a.agj(), new AnonymousClass1());
        AutoTraceHelper.d(fVar.jX("back"), "");
        com.ximalaya.ting.android.host.util.e.f.a aVar = new com.ximalaya.ting.android.host.util.e.f.a("tagFinish", 1, com.ximalaya.ting.android.host.a.h.host_imge_picker_finish, 0, com.ximalaya.ting.android.host.a.d.host_titlebar_send_btn_text_color, TextView.class);
        aVar.lb(16);
        fVar.a(aVar, new AnonymousClass2());
        fVar.update();
        this.bHC = (TextView) fVar.jX("tagFinish");
        this.bHC.setTextSize(16.0f);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.ImageMultiPickZoomFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ImageMultiPickZoomFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.ImageMultiPickZoomFragment$1", "android.view.View", "v", "", "void"), 102);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (!com.ximalaya.ting.android.framework.g.q.KC().cV(view) || ImageMultiPickZoomFragment.this.bGu == null) {
                return;
            }
            ImageMultiPickZoomFragment.this.finish();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.ImageMultiPickZoomFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ImageMultiPickZoomFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.ImageMultiPickZoomFragment$2", "android.view.View", "v", "", "void"), 119);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (!com.ximalaya.ting.android.framework.g.q.KC().cV(view) || ImageMultiPickZoomFragment.this.bGu == null) {
                return;
            }
            ImageMultiPickZoomFragment.this.bHF = true;
            ImageMultiPickZoomFragment.this.finish();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new l(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        if (getArguments() != null) {
            this.bHp = getArguments().getBoolean("should_finish_in_zoom_fragment", false);
            this.ajT = getArguments().getInt("current_img_position");
            this.bEY = (List) getArguments().getSerializable("image_list");
            this.bHz = getArguments().getInt("selected_size");
            this.bHb = getArguments().getInt("can_add_size");
        }
        this.bHA = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_selected_tag);
        this.bHB = (RelativeLayout) findViewById(com.ximalaya.ting.android.host.a.e.host_rl_selected_tag);
        NF();
        ViewPager viewPager = (ViewPager) findViewById(com.ximalaya.ting.android.host.a.e.host_viewpager);
        viewPager.a(new ViewPager.e() { // from class: com.ximalaya.ting.android.host.fragment.ImageMultiPickZoomFragment.3
            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageSelected(int i) {
                ImageMultiPickZoomFragment.this.ajT = i;
                ImageMultiPickZoomFragment.this.NF();
            }
        });
        a aVar = new a();
        viewPager.setAdapter(aVar);
        aVar.notifyDataSetChanged();
        viewPager.setCurrentItem(this.ajT);
        viewPager.measure(0, 0);
        initListener();
    }

    private void initListener() {
        this.bHB.setOnClickListener(new b());
        AutoTraceHelper.d(this.bHB, "");
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.host.a.f.host_fra_image_zoom_picker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NF() {
        if (this.ajT + 1 <= this.bEY.size()) {
            if (this.bEY.get(this.ajT).isSelected()) {
                this.bHA.setImageResource(com.ximalaya.ting.android.host.a.d.host_img_selected);
            } else {
                this.bHA.setImageResource(com.ximalaya.ting.android.host.a.d.host_img_unselected);
            }
        }
        if (TextUtils.isEmpty(this.bHD)) {
            this.bHC.setText("完成  (" + this.bHz + "/" + this.bHb + ")");
        } else {
            this.bHC.setText(this.bHD);
        }
        if (this.bHz == 0) {
            this.bHC.setEnabled(false);
            this.bHC.setTextColor(Color.parseColor("#bdc6d6"));
        } else {
            this.bHC.setEnabled(true);
            this.bHC.setTextColor(Color.parseColor("#000000"));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (this.bHp && this.bHF) {
            h(this.bEY, true);
        } else {
            h(this.bEY);
        }
        super.onDestroy();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38389;
        super.IJ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bitmap bitmap, View view) {
        if (bitmap == null || view == null) {
            return;
        }
        if (bHG < 0) {
            try {
                bHG = NG();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (bitmap.getWidth() > bHG || bitmap.getHeight() > bHG) {
            view.setLayerType(1, null);
        }
    }

    private int NG() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr = new int[1];
        egl10.eglGetConfigs(eGLDisplayEglGetDisplay, null, 0, iArr);
        EGLConfig[] eGLConfigArr = new EGLConfig[iArr[0]];
        egl10.eglGetConfigs(eGLDisplayEglGetDisplay, eGLConfigArr, iArr[0], iArr);
        int[] iArr2 = new int[1];
        int i = 0;
        for (int i2 = 0; i2 < iArr[0]; i2++) {
            egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i2], 12332, iArr2);
            if (i < iArr2[0]) {
                i = iArr2[0];
            }
        }
        egl10.eglTerminate(eGLDisplayEglGetDisplay);
        return i;
    }

    class a extends android.support.v4.view.o {
        @Override // android.support.v4.view.o
        public boolean a(View view, Object obj) {
            return view == obj;
        }

        @Override // android.support.v4.view.o
        public int at(Object obj) {
            return -2;
        }

        a() {
        }

        @Override // android.support.v4.view.o
        public Object b(ViewGroup viewGroup, int i) {
            final PhotoView photoView = new PhotoView(ImageMultiPickZoomFragment.this.mContext);
            photoView.setMinimumScale(0.75f);
            if (Build.VERSION.SDK_INT >= 11) {
                photoView.setLayerType(1, null);
            }
            com.ximalaya.ting.android.framework.c.h.bZ(ImageMultiPickZoomFragment.this.mContext).a(photoView, ((com.ximalaya.ting.android.host.model.m.b) ImageMultiPickZoomFragment.this.bEY.get(i)).getPath(), -1, -1, -1, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.fragment.ImageMultiPickZoomFragment.a.1
                @Override // com.ximalaya.ting.android.framework.c.h.a
                public void e(String str, Bitmap bitmap) {
                    ImageMultiPickZoomFragment.this.a(bitmap, photoView);
                    if (bitmap != null) {
                        float f = ImageMultiPickZoomFragment.this.mContext.getResources().getDisplayMetrics().widthPixels;
                        float f2 = ImageMultiPickZoomFragment.this.mContext.getResources().getDisplayMetrics().heightPixels;
                        float width = bitmap.getWidth();
                        float height = bitmap.getHeight();
                        if (height / width > f2 / f) {
                            float f3 = f / (width * (f2 / height));
                            float f4 = 1.5f * f3;
                            if (f4 > photoView.getMediumScale()) {
                                photoView.setMaximumScale(f4);
                                photoView.setMediumScale(f3);
                            } else {
                                photoView.setMediumScale(f3);
                                photoView.setMaximumScale(f4);
                            }
                            photoView.setNeedToFitScreen(true);
                        }
                    }
                }
            });
            viewGroup.addView(photoView);
            return photoView;
        }

        @Override // android.support.v4.view.o
        public void a(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // android.support.v4.view.o
        public int getCount() {
            return ImageMultiPickZoomFragment.this.bEY.size();
        }
    }

    class b implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ImageMultiPickZoomFragment.java", b.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.ImageMultiPickZoomFragment$TitleSelectClickListener", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS);
        }

        b() {
        }

        static final void a(b bVar, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view) && ImageMultiPickZoomFragment.this.ajT + 1 <= ImageMultiPickZoomFragment.this.bEY.size()) {
                com.ximalaya.ting.android.host.model.m.b bVar2 = (com.ximalaya.ting.android.host.model.m.b) ImageMultiPickZoomFragment.this.bEY.get(ImageMultiPickZoomFragment.this.ajT);
                if (!bVar2.isSelected()) {
                    if (ImageMultiPickZoomFragment.this.bHz >= ImageMultiPickZoomFragment.this.bHb) {
                        com.ximalaya.ting.android.framework.g.g.fz("最多选择" + ImageMultiPickZoomFragment.this.bHb + "张图片");
                        return;
                    }
                    bVar2.setSelected(true);
                    ImageMultiPickZoomFragment.k(ImageMultiPickZoomFragment.this);
                    ImageMultiPickZoomFragment.this.NF();
                    return;
                }
                bVar2.setSelected(false);
                ImageMultiPickZoomFragment.h(ImageMultiPickZoomFragment.this);
                ImageMultiPickZoomFragment.this.NF();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new m(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }
}
