package com.ximalaya.ting.android.host.manager.firework;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.framework.view.image.RoundImageView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class ImageFireworkFragment extends BaseFragment2 implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ImageView ccZ;
    private ViewGroup cda;
    private RoundImageView cdb;
    private com.ximalaya.ting.android.firework.a.d cdd;
    private String cdi;
    private String cdj;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ImageFireworkFragment.java", ImageFireworkFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.firework.ImageFireworkFragment", "android.view.View", "v", "", "void"), 183);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "ImageFirework";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.cdi = arguments.getString("BUNDLE_EXTRA_VIDEO_JUMP_URL");
            this.cdj = arguments.getString("BUNDLE_EXTRA_BACKGROUND_IMG_URL");
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.ccZ = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_close_firework);
        this.cda = (ViewGroup) findViewById(com.ximalaya.ting.android.host.a.e.host_firework_container);
        this.cdb = (RoundImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_video_background);
        ImageView imageView = this.ccZ;
        if (imageView != null) {
            imageView.setOnClickListener(this);
            AutoTraceHelper.d(this.ccZ, "");
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.brW.setBackgroundColor(Color.parseColor("#00000000"));
        if (this.brW instanceof SlideView) {
            ((SlideView) this.brW).getContentView().setBackgroundColor(Color.parseColor("#00000000"));
        }
        ViewGroup viewGroup = this.cda;
        if (viewGroup != null && (viewGroup.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.cda.getLayoutParams();
            int iMin = Math.min(com.ximalaya.ting.android.framework.g.b.cm(getContext()), com.ximalaya.ting.android.framework.g.b.cn(getContext()));
            int iD = com.ximalaya.ting.android.framework.g.b.d(getContext(), 20.0f);
            int i = (iMin - iD) - iD;
            marginLayoutParams.leftMargin = iD;
            marginLayoutParams.rightMargin = iD;
            marginLayoutParams.width = i;
            marginLayoutParams.height = (int) (((i * 1.0f) * 408.0f) / 300.0f);
            this.cda.setLayoutParams(marginLayoutParams);
        }
        this.cda.setOnClickListener(this);
        AutoTraceHelper.d(this.ccZ, "");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (TextUtils.isEmpty(this.cdj)) {
            return;
        }
        h.bZ(eY()).a(this.cdj, new h.a() { // from class: com.ximalaya.ting.android.host.manager.firework.ImageFireworkFragment.1
            @Override // com.ximalaya.ting.android.framework.c.h.a
            public void e(final String str, Bitmap bitmap) {
                if (h.fh(ImageFireworkFragment.this.cdj)) {
                    if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                        if (ImageFireworkFragment.this.cdd != null) {
                            ImageFireworkFragment.this.cdd.Ih();
                            return;
                        }
                        return;
                    }
                    android.support.rastermill.b.a(str, new android.support.rastermill.b.a() { // from class: com.ximalaya.ting.android.host.manager.firework.ImageFireworkFragment.1.1
                        @Override // android.support.rastermill.b.a
                        public void l(android.support.rastermill.a aVar) {
                            if (aVar != null) {
                                if (ImageFireworkFragment.this.cdb != null) {
                                    ImageFireworkFragment.this.cdb.setVisibility(0);
                                    ImageFireworkFragment.this.cdb.setImageDrawable(aVar);
                                }
                                if (ImageFireworkFragment.this.cdd != null) {
                                    ImageFireworkFragment.this.cdd.Ig();
                                    return;
                                }
                                return;
                            }
                            k.fB(str);
                            if (ImageFireworkFragment.this.cdd != null) {
                                ImageFireworkFragment.this.cdd.Ih();
                            }
                        }
                    });
                    return;
                }
                if (bitmap == null) {
                    if (ImageFireworkFragment.this.cdd != null) {
                        ImageFireworkFragment.this.cdd.Ih();
                    }
                } else {
                    if (ImageFireworkFragment.this.cdb != null) {
                        ImageFireworkFragment.this.cdb.setVisibility(0);
                        ImageFireworkFragment.this.cdb.setImageBitmap(bitmap);
                    }
                    if (ImageFireworkFragment.this.cdd != null) {
                        ImageFireworkFragment.this.cdd.Ig();
                    }
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.host.a.f.host_fra_image_firework_dialog;
    }

    static final void a(ImageFireworkFragment imageFireworkFragment, View view, org.a.a.a aVar) {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.host.a.e.host_close_firework) {
            if (imageFireworkFragment.IZ()) {
                imageFireworkFragment.findViewById(com.ximalaya.ting.android.host.a.e.host_firework_total_layout).setBackgroundResource(com.ximalaya.ting.android.host.a.b.host_transparent);
            }
            com.ximalaya.ting.android.firework.a.d dVar = imageFireworkFragment.cdd;
            if (dVar != null) {
                dVar.z(imageFireworkFragment);
                return;
            }
            return;
        }
        if (id == com.ximalaya.ting.android.host.a.e.host_firework_container) {
            if (!TextUtils.isEmpty(imageFireworkFragment.cdi)) {
                try {
                    i.UU().UF().a(imageFireworkFragment.eY(), Uri.parse(imageFireworkFragment.cdi));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (imageFireworkFragment.cdd != null) {
                imageFireworkFragment.findViewById(com.ximalaya.ting.android.host.a.e.host_firework_total_layout).setBackgroundResource(com.ximalaya.ting.android.host.a.b.host_transparent);
                imageFireworkFragment.cdd.A(imageFireworkFragment);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
