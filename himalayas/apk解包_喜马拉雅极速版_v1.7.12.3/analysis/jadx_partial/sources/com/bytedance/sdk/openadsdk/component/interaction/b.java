package com.bytedance.sdk.openadsdk.component.interaction;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTInteractionAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import com.ximalaya.ting.android.host.model.ad.c;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class b implements TTInteractionAd {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static boolean i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f1500b;
    private Dialog c;
    private TTInteractionAd.AdInteractionListener d;
    private com.bytedance.sdk.openadsdk.downloadnew.core.a e;
    private j f;
    private ImageView g;
    private ImageView h;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("TTInteractionAdImpl.java", b.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", c.TYPE_TOUTIAO_SHOW, "android.app.Dialog", "", "", "", "void"), 256);
    }

    b(Context context, k kVar) {
        this.f1499a = context;
        this.f1500b = kVar;
    }

    void a(j jVar) {
        this.f = jVar;
        d.a(this.f1500b);
        if (getInteractionType() == 4) {
            this.e = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1499a, this.f1500b, "interaction");
        }
        a();
    }

    private void a() {
        if (this.c == null) {
            this.c = new l(this.f1499a);
            this.c.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bytedance.sdk.openadsdk.component.interaction.b.1
                @Override // android.content.DialogInterface.OnShowListener
                public void onShow(DialogInterface dialogInterface) {
                    if (b.this.c.isShowing()) {
                        d.a(b.this.f1499a, b.this.f1500b, "interaction", (Map<String, Object>) null);
                        if (b.this.d != null) {
                            b.this.d.onAdShow();
                        }
                        if (b.this.f1500b.R()) {
                            ah.a(b.this.f1500b, b.this.h);
                        }
                    }
                }
            });
            this.c.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.component.interaction.b.2
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (b.this.e != null) {
                        b.this.e.d();
                    }
                }
            });
            ((l) this.c).a(false, new l.a() { // from class: com.bytedance.sdk.openadsdk.component.interaction.b.3
                @Override // com.bytedance.sdk.openadsdk.core.l.a
                public void a(ImageView imageView, ImageView imageView2, FrameLayout frameLayout) {
                    b.this.h = imageView;
                    b.this.g = imageView2;
                    b.this.b();
                    b.this.c();
                }

                @Override // com.bytedance.sdk.openadsdk.core.l.a
                public void a(View view) {
                    b.this.d();
                    d.a(b.this.f1499a, b.this.f1500b, "interaction");
                    if (b.this.d != null) {
                        b.this.d.onAdDismiss();
                    }
                    t.b("TTInteractionAdImpl", "dislike事件发出");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void b() {
        com.bytedance.sdk.openadsdk.core.a.a aVar = new com.bytedance.sdk.openadsdk.core.a.a(this.f1499a, this.f1500b, "interaction", 3);
        aVar.a(this.h);
        aVar.b(this.g);
        aVar.a(this.e);
        aVar.a(new com.bytedance.sdk.openadsdk.core.a.b.a() { // from class: com.bytedance.sdk.openadsdk.component.interaction.b.4
            @Override // com.bytedance.sdk.openadsdk.core.a.b.a
            public void a(View view, int i2) {
                if (b.this.d != null) {
                    b.this.d.onAdClicked();
                }
                if (i2 == 2 || i2 == 3 || i2 == 5) {
                    b.this.d();
                    if (b.this.d != null) {
                        b.this.d.onAdDismiss();
                    }
                }
            }
        });
        this.h.setOnClickListener(aVar);
        this.h.setOnTouchListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        int iB = this.f1500b.C().get(0).b();
        e.a(this.f1499a).g().a(this.f1500b.C().get(0).a(), new com.bytedance.sdk.a.b.d.InterfaceC0051d() { // from class: com.bytedance.sdk.openadsdk.component.interaction.b.5
            @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
            public void a() {
            }

            @Override // com.bytedance.sdk.a.d.p.a
            public void a(p<Bitmap> pVar) {
            }

            @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
            public void b() {
            }

            @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
            public void a(com.bytedance.sdk.a.b.d.c cVar, boolean z) {
                if (cVar == null || cVar.a() == null) {
                    if (b.this.f != null) {
                        b.this.f.b();
                    }
                } else {
                    b.this.h.setImageBitmap(cVar.a());
                    if (b.this.f != null) {
                        b.this.f.a();
                    }
                }
            }

            @Override // com.bytedance.sdk.a.d.p.a
            public void b(p<Bitmap> pVar) {
                if (b.this.f != null) {
                    b.this.f.b();
                }
            }
        }, iB, iB);
    }

    @Override // com.bytedance.sdk.openadsdk.TTInteractionAd
    public void setAdInteractionListener(TTInteractionAd.AdInteractionListener adInteractionListener) {
        this.d = adInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.TTInteractionAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.e;
        if (aVar != null) {
            aVar.a(tTAppDownloadListener);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTInteractionAd
    public int getInteractionType() {
        k kVar = this.f1500b;
        if (kVar == null) {
            return -1;
        }
        return kVar.y();
    }

    @Override // com.bytedance.sdk.openadsdk.TTInteractionAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.f1500b;
        if (kVar != null) {
            return kVar.U();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTInteractionAd
    public void showInteractionAd(Activity activity) {
        if (activity.isFinishing()) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("不能在子线程调用 TTInteractionAd.showInteractionAd");
        }
        if (i) {
            return;
        }
        i = true;
        Dialog dialog = this.c;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, dialog);
        try {
            dialog.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        i = false;
        this.c.dismiss();
    }
}
