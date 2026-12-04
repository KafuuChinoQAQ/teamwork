package com.ximalaya.ting.android.host.manager.firework;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.framework.view.image.RoundImageView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class VideoFireworkFragment extends BaseFragment2 implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ProgressBar bzi;
    private ImageView ccZ;
    private long cdA;
    private ViewGroup cda;
    private RoundImageView cdb;
    private com.ximalaya.ting.android.firework.a.d cdd;
    private String cdi;
    private String cdj;
    private ViewGroup cdm;
    private ImageView cdn;
    private ViewGroup cdo;
    private ImageView cdp;
    private TextView cdq;
    private String cdr;
    private com.ximalaya.ting.android.host.manager.bundleframework.route.action.l.c cds;
    private String mCoverUrl;
    private final int cdt = 0;
    private final int cdu = 1;
    private final int cdv = 2;
    private final int cdw = 3;
    private final int cdx = 4;
    private final int cdy = 5;
    private int cdz = 0;
    com.ximalaya.ting.android.host.manager.bundleframework.route.action.l.b cdB = new com.ximalaya.ting.android.host.manager.bundleframework.route.action.l.b() { // from class: com.ximalaya.ting.android.host.manager.firework.VideoFireworkFragment.5
    };

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("VideoFireworkFragment.java", VideoFireworkFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.firework.VideoFireworkFragment", "android.view.View", "v", "", "void"), 291);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return null;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.cdr = arguments.getString("BUNDLE_EXTRA_VIDEO_URL");
            this.cdi = arguments.getString("BUNDLE_EXTRA_VIDEO_JUMP_URL");
            this.mCoverUrl = arguments.getString("BUNDLE_EXTRA_VIDEO_COVER_URL");
            this.cdj = arguments.getString("BUNDLE_EXTRA_BACKGROUND_IMG_URL");
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.ccZ = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_close_firework);
        this.cda = (ViewGroup) findViewById(com.ximalaya.ting.android.host.a.e.host_firework_container);
        this.cdm = (ViewGroup) findViewById(com.ximalaya.ting.android.host.a.e.host_video_container);
        this.cdn = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_video_cover);
        this.cdb = (RoundImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_video_background);
        this.cdo = (ViewGroup) findViewById(com.ximalaya.ting.android.host.a.e.host_video_parent);
        this.cdp = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_video_play);
        this.bzi = (ProgressBar) findViewById(com.ximalaya.ting.android.host.a.e.host_firework_progress_bar);
        this.cdq = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_firework_tv_detail);
        ImageView imageView = this.ccZ;
        if (imageView != null) {
            imageView.setOnClickListener(this);
            AutoTraceHelper.d(this.ccZ, "");
        }
        ImageView imageView2 = this.cdn;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
            AutoTraceHelper.d(this.cdn, "");
            this.cdp.setOnClickListener(this);
            AutoTraceHelper.d(this.cdp, "");
        }
        if (TextUtils.isEmpty(this.cdi)) {
            return;
        }
        this.cdq.setVisibility(0);
        this.cdq.setOnClickListener(this);
        AutoTraceHelper.d(this.cdq, "");
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.brW.setBackgroundColor(Color.parseColor("#00000000"));
        if (this.brW instanceof SlideView) {
            ((SlideView) this.brW).getContentView().setBackgroundColor(Color.parseColor("#00000000"));
        }
        int i = 0;
        ViewGroup viewGroup = this.cda;
        if (viewGroup != null && (viewGroup.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.cda.getLayoutParams();
            int iMin = Math.min(com.ximalaya.ting.android.framework.g.b.cm(getContext()), com.ximalaya.ting.android.framework.g.b.cn(getContext()));
            int iD = com.ximalaya.ting.android.framework.g.b.d(getContext(), 20.0f);
            int i2 = (iMin - iD) - iD;
            marginLayoutParams.leftMargin = iD;
            marginLayoutParams.rightMargin = iD;
            marginLayoutParams.width = i2;
            marginLayoutParams.height = (int) (((i2 * 1.0f) * 408.0f) / 300.0f);
            this.cda.setLayoutParams(marginLayoutParams);
            i = i2;
        }
        this.cda.setOnClickListener(this);
        AutoTraceHelper.d(this.ccZ, "");
        ViewGroup viewGroup2 = this.cdm;
        if (viewGroup2 == null || !(viewGroup2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.cdm.getLayoutParams();
        marginLayoutParams2.width = i;
        marginLayoutParams2.height = (int) (((i * 1.0f) * 9.0f) / 16.0f);
        this.cdm.setLayoutParams(marginLayoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (TextUtils.isEmpty(this.cdj)) {
            return;
        }
        h.bZ(eY()).a(this.cdj, new h.a() { // from class: com.ximalaya.ting.android.host.manager.firework.VideoFireworkFragment.1
            @Override // com.ximalaya.ting.android.framework.c.h.a
            public void e(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    if (VideoFireworkFragment.this.cdd != null) {
                        VideoFireworkFragment.this.cdd.Ih();
                    }
                } else {
                    if (VideoFireworkFragment.this.cdb != null) {
                        VideoFireworkFragment.this.cdb.setVisibility(0);
                        VideoFireworkFragment.this.cdb.setImageBitmap(bitmap);
                    }
                    VideoFireworkFragment.this.WB();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void WB() {
        i.e(new i.a() { // from class: com.ximalaya.ting.android.host.manager.firework.VideoFireworkFragment.2
            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
            public void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar) {
                if (aVar.bundleName.equals(com.ximalaya.ting.android.host.manager.bundleframework.a.bZz.bundleName)) {
                    VideoFireworkFragment.this.WC();
                    i.a(this);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void WC() {
        if (TextUtils.isEmpty(this.mCoverUrl)) {
            return;
        }
        h.bZ(eY()).a(this.mCoverUrl, new h.a() { // from class: com.ximalaya.ting.android.host.manager.firework.VideoFireworkFragment.3
            @Override // com.ximalaya.ting.android.framework.c.h.a
            public void e(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                if (VideoFireworkFragment.this.cdn != null) {
                    VideoFireworkFragment.this.cdn.setImageBitmap(bitmap);
                    VideoFireworkFragment.this.cdn.setVisibility(0);
                }
                VideoFireworkFragment.this.WD();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void WD() {
        if (TextUtils.isEmpty(this.cdr)) {
            return;
        }
        try {
            this.cds = i.UT().Vd().dw(eY());
            if (this.cds != null && (this.cds instanceof View)) {
                this.cdo.addView((View) this.cds, new ViewGroup.LayoutParams(-1, -1));
                this.cds.a(this.cdB);
                this.cdo.setOnClickListener(new AnonymousClass4());
                AutoTraceHelper.d(this.cdo, "");
            }
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.firework.a.d dVar = this.cdd;
            if (dVar != null) {
                dVar.Ih();
            }
        }
        com.ximalaya.ting.android.firework.a.d dVar2 = this.cdd;
        if (dVar2 != null) {
            dVar2.Ig();
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.firework.VideoFireworkFragment$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("VideoFireworkFragment.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.firework.VideoFireworkFragment$4", "android.view.View", "v", "", "void"), 258);
        }

        AnonymousClass4() {
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            if (VideoFireworkFragment.this.cdz == 1) {
                if (VideoFireworkFragment.this.cds == null || !VideoFireworkFragment.this.cds.isPlaying()) {
                    return;
                }
                VideoFireworkFragment.this.cds.pause();
                return;
            }
            if (VideoFireworkFragment.this.cdz != 2 || VideoFireworkFragment.this.cds == null) {
                return;
            }
            VideoFireworkFragment.this.cds.seekTo(VideoFireworkFragment.this.cdA);
            VideoFireworkFragment.this.cds.start();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.host.a.f.host_fra_video_firework_dialog;
    }

    static final void a(VideoFireworkFragment videoFireworkFragment, View view, org.a.a.a aVar) throws Exception {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.host.a.e.host_close_firework) {
            if (videoFireworkFragment.IZ()) {
                videoFireworkFragment.findViewById(com.ximalaya.ting.android.host.a.e.host_firework_total_layout).setBackgroundResource(com.ximalaya.ting.android.host.a.b.host_transparent);
                com.ximalaya.ting.android.firework.a.d dVar = videoFireworkFragment.cdd;
                if (dVar != null) {
                    dVar.z(videoFireworkFragment);
                    return;
                }
                return;
            }
            return;
        }
        if (id == com.ximalaya.ting.android.host.a.e.host_video_play || id == com.ximalaya.ting.android.host.a.e.host_video_cover) {
            if (videoFireworkFragment.cds == null || TextUtils.isEmpty(videoFireworkFragment.cdr)) {
                return;
            }
            if (videoFireworkFragment.cdz == 2) {
                com.ximalaya.ting.android.host.manager.bundleframework.route.action.l.c cVar = videoFireworkFragment.cds;
                if (cVar == null || cVar.isPlaying()) {
                    return;
                }
                videoFireworkFragment.cds.seekTo(videoFireworkFragment.cdA);
                videoFireworkFragment.cds.start();
                return;
            }
            videoFireworkFragment.cds.setVideoPath(videoFireworkFragment.cdr);
            videoFireworkFragment.cds.start();
            ImageView imageView = videoFireworkFragment.cdp;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ProgressBar progressBar = videoFireworkFragment.bzi;
            if (progressBar != null) {
                progressBar.setVisibility(0);
                return;
            }
            return;
        }
        if (id == com.ximalaya.ting.android.host.a.e.host_firework_tv_detail || id == com.ximalaya.ting.android.host.a.e.host_firework_container) {
            videoFireworkFragment.WE();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void WE() throws Exception {
        if (TextUtils.isEmpty(this.cdi)) {
            return;
        }
        try {
            i.UU().UF().a(eY(), Uri.parse(this.cdi));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.cdd != null) {
            findViewById(com.ximalaya.ting.android.host.a.e.host_firework_total_layout).setBackgroundResource(com.ximalaya.ting.android.host.a.b.host_transparent);
            this.cdd.A(this);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        com.ximalaya.ting.android.host.manager.bundleframework.route.action.l.c cVar = this.cds;
        if (cVar != null) {
            cVar.b(this.cdB);
            this.cds.ee(true);
            this.cds = null;
        }
        super.onDestroyView();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        com.ximalaya.ting.android.host.manager.bundleframework.route.action.l.c cVar = this.cds;
        if (cVar != null && cVar.isPlaying()) {
            this.cds.pause();
        }
        super.onPause();
    }
}
