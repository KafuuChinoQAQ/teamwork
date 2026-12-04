package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.ss.android.a.a.a.i;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class f implements i {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<Context> f2007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2008b = "已开始下载，可在\"我的\"里查看管理";

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("LibUIFactory.java", f.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.AlertDialog", "", "", "", "void"), 71);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.AlertDialog", "", "", "", "void"), 108);
    }

    public f(Context context) {
        this.f2007a = new WeakReference<>(context);
    }

    @Override // com.ss.android.a.a.a.i
    public void a(Context context, String str, Drawable drawable, int i) {
        if (!TextUtils.isEmpty(this.f2008b) && this.f2008b.equals(str)) {
            str = "已开始下载";
        }
        Toast.makeText(context, str, 0).show();
    }

    @Override // com.ss.android.a.a.a.i
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AlertDialog b(com.ss.android.a.a.c.c cVar) {
        if (cVar == null) {
            return null;
        }
        if (cVar.f3122a != null && (cVar.f3122a instanceof Activity)) {
            return a((Activity) cVar.f3122a, cVar);
        }
        c(cVar);
        return null;
    }

    private AlertDialog a(Activity activity, final com.ss.android.a.a.c.c cVar) {
        if (cVar.j == 1) {
            AlertDialog alertDialogB = b(activity, cVar);
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, alertDialogB);
            try {
                alertDialogB.show();
                return alertDialogB;
            } finally {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            }
        }
        AlertDialog.Builder onCancelListener = new AlertDialog.Builder(activity, ab.g(activity, Build.VERSION.SDK_INT >= 21 ? "Theme.Dialog.TTDownload" : "Theme.Dialog.TTDownloadOld")).setTitle(cVar.f3123b).setMessage(cVar.c).setPositiveButton(cVar.d, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (cVar.bbZ != null) {
                    cVar.bbZ.a(dialogInterface);
                }
            }
        }).setNegativeButton(cVar.e, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (cVar.bbZ != null) {
                    cVar.bbZ.b(dialogInterface);
                }
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (cVar.bbZ != null) {
                    cVar.bbZ.c(dialogInterface);
                }
            }
        });
        if (cVar.g != null) {
            onCancelListener.setIcon(cVar.g);
        }
        AlertDialog alertDialogCreate = onCancelListener.create();
        org.a.a.a aVarA2 = org.a.b.b.b.a(ajc$tjp_1, this, alertDialogCreate);
        try {
            alertDialogCreate.show();
            return alertDialogCreate;
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA2);
        }
    }

    private AlertDialog b(Activity activity, final com.ss.android.a.a.c.c cVar) {
        return new com.bytedance.sdk.openadsdk.core.widget.b(activity).a(cVar.f3123b).b(cVar.c).c(cVar.d).d(cVar.e).a(cVar.g).a(new com.bytedance.sdk.openadsdk.core.widget.b.a() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.b.a
            public void a(Dialog dialog) {
                if (cVar.bbZ != null) {
                    cVar.bbZ.a(dialog);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.b.a
            public void b(Dialog dialog) {
                if (cVar.bbZ != null) {
                    cVar.bbZ.b(dialog);
                }
            }
        }).a(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (cVar.bbZ != null) {
                    cVar.bbZ.c(dialogInterface);
                }
            }
        });
    }

    private void c(final com.ss.android.a.a.c.c cVar) {
        com.bytedance.sdk.openadsdk.utils.g.a aVar = new com.bytedance.sdk.openadsdk.utils.g.a() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.f.6
            @Override // com.bytedance.sdk.openadsdk.utils.g.a
            public void a() {
                if (cVar.bbZ != null) {
                    cVar.bbZ.a(f.this.new a());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.utils.g.a
            public void b() {
                if (cVar.bbZ != null) {
                    cVar.bbZ.b(f.this.new a());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.utils.g.a
            public void c() {
                if (cVar.bbZ != null) {
                    cVar.bbZ.c(f.this.new a());
                }
            }
        };
        if (cVar.j == 1) {
            com.bytedance.sdk.openadsdk.utils.g.a(String.valueOf(cVar.hashCode()), cVar.f3123b, cVar.c, cVar.d, cVar.e, aVar);
        } else {
            com.bytedance.sdk.openadsdk.utils.g.a(String.valueOf(cVar.hashCode()), cVar.f3123b, cVar.c, aVar);
        }
    }

    class a implements DialogInterface {
        @Override // android.content.DialogInterface
        public void cancel() {
        }

        @Override // android.content.DialogInterface
        public void dismiss() {
        }

        a() {
        }
    }
}
