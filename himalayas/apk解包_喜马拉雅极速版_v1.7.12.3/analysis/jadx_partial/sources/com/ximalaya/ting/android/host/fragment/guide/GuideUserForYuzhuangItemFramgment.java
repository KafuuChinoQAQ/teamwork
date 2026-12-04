package com.ximalaya.ting.android.host.fragment.guide;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.g;

/* JADX INFO: loaded from: classes2.dex */
public class GuideUserForYuzhuangItemFramgment extends BaseFragment2 {
    private static boolean bHZ = true;
    private View bHT;
    private ImageView bHU;
    private TextView bHV;
    private TextView bHW;
    private a bHX;
    private int[] bHY = {com.ximalaya.ting.android.host.a.d.host_guide_page_1, com.ximalaya.ting.android.host.a.d.host_guide_page_2, com.ximalaya.ting.android.host.a.d.host_guide_page_3};
    int mPosition;

    public interface a {
        void onClick(int i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    public static GuideUserForYuzhuangItemFramgment jR(int i) {
        GuideUserForYuzhuangItemFramgment guideUserForYuzhuangItemFramgment = new GuideUserForYuzhuangItemFramgment();
        Bundle bundle = new Bundle();
        bundle.putInt("position", i);
        guideUserForYuzhuangItemFramgment.setArguments(bundle);
        return guideUserForYuzhuangItemFramgment;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mPosition = arguments.getInt("position");
        }
        this.bHT = findViewById(com.ximalaya.ting.android.host.a.e.host_guide_root_view);
        this.bHU = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_guide_user_img);
        this.bHV = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_guide_user_next_btn);
        this.bHW = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_guider_user_begin);
        ViewGroup.LayoutParams layoutParams = this.bHU.getLayoutParams();
        if (layoutParams != null) {
            int iCm = com.ximalaya.ting.android.framework.g.b.cm(getContext());
            layoutParams.height = (int) (((iCm * 1.0f) / 750.0f) * 1038.0f);
            layoutParams.width = iCm;
            this.bHU.setLayoutParams(layoutParams);
        }
        int i = this.mPosition;
        if (i == 0 || i == 1) {
            this.bHT.setBackground(android.support.v4.content.a.k(getContext(), com.ximalaya.ting.android.host.a.d.host_guide_repeat_bg));
            this.bHT.setVisibility(0);
            this.bHV.setVisibility(0);
            this.bHW.setVisibility(8);
        } else {
            this.bHT.setVisibility(8);
            this.bHV.setVisibility(8);
            this.bHW.setVisibility(0);
        }
        this.bHV.setOnClickListener(new AnonymousClass1());
        this.bHW.setOnClickListener(new AnonymousClass2());
        int[] iArr = this.bHY;
        int length = iArr.length;
        int i2 = this.mPosition;
        if (length > i2) {
            this.bHU.setImageResource(iArr[i2]);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.guide.GuideUserForYuzhuangItemFramgment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("GuideUserForYuzhuangItemFramgment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.guide.GuideUserForYuzhuangItemFramgment$1", "android.view.View", "v", "", "void"), 106);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (GuideUserForYuzhuangItemFramgment.this.bHX != null) {
                GuideUserForYuzhuangItemFramgment.this.bHX.onClick(GuideUserForYuzhuangItemFramgment.this.mPosition);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.guide.GuideUserForYuzhuangItemFramgment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("GuideUserForYuzhuangItemFramgment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.guide.GuideUserForYuzhuangItemFramgment$2", "android.view.View", "v", "", "void"), 115);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (GuideUserForYuzhuangItemFramgment.this.bHX != null) {
                GuideUserForYuzhuangItemFramgment.this.bHX.onClick(GuideUserForYuzhuangItemFramgment.this.mPosition);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        com.ximalaya.ting.android.xmutil.d.log("GuideUserForYuzhuangItemFramgment : setUserVisibleHint " + z + "   " + this.mPosition);
        if (isResumed() || (bHZ && getUserVisibleHint())) {
            if (getUserVisibleHint()) {
                bHZ = false;
                int i = 12422;
                String str = "firstWlcm";
                int i2 = this.mPosition;
                if (i2 == 1) {
                    i = 12426;
                    str = "secondWlcm";
                } else if (i2 == 2) {
                    i = 12430;
                    str = "thirdWlcm";
                }
                new g.j().J(i, str).bj("currPage", str).ath();
                return;
            }
            int i3 = 12423;
            int i4 = this.mPosition;
            if (i4 == 1) {
                i3 = 12427;
            } else if (i4 == 2) {
                i3 = 12431;
            }
            new g.j().nn(i3).ath();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.host.a.f.host_guide_user_for_yz_item_lay;
    }

    public void a(a aVar) {
        this.bHX = aVar;
    }
}
