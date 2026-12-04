package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.core.g.d;
import com.bytedance.sdk.openadsdk.core.g.e;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.g;
import com.bytedance.sdk.openadsdk.utils.t;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.ximalaya.ting.android.host.model.ad.c;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.a.b.b.b;

/* JADX INFO: loaded from: classes.dex */
public class TTDelegateActivity extends Activity {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ExecutorService f1357a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Intent f1358b;
    private AlertDialog c;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("TTDelegateActivity.java", TTDelegateActivity.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", c.TYPE_TOUTIAO_SHOW, "com.bytedance.sdk.openadsdk.core.widget.b", "", "", "", "void"), 253);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", c.TYPE_TOUTIAO_SHOW, "android.app.AlertDialog", "", "", "", "void"), 382);
    }

    public static void a(String str, String[] strArr) {
        Intent intent = new Intent(n.a(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 4);
        intent.putExtra("permission_id_key", str);
        intent.putExtra("permission_content_key", strArr);
        if (n.a() != null) {
            com.bytedance.sdk.openadsdk.utils.b.a(n.a(), intent, new com.bytedance.sdk.openadsdk.utils.b.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.1
                @Override // com.bytedance.sdk.openadsdk.utils.b.a
                public void a() {
                }

                @Override // com.bytedance.sdk.openadsdk.utils.b.a
                public void a(Throwable th) {
                    t.b("requestPermission->startActivity error :" + th.toString());
                }
            });
        }
    }

    public static void a(String str, String str2, String str3) {
        Intent intent = new Intent(n.a(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 3);
        intent.putExtra("app_download_url", str);
        intent.putExtra("dialog_title_key", str2);
        intent.putExtra("dialog_content_key", str3);
        if (n.a() != null) {
            com.bytedance.sdk.openadsdk.utils.b.a(n.a(), intent, null);
        }
    }

    public static void a(String str, String str2, String str3, String str4, String str5) {
        Intent intent = new Intent(n.a(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 5);
        intent.putExtra("app_download_url", str);
        intent.putExtra("dialog_title_key", str2);
        intent.putExtra("dialog_content_key", str3);
        intent.putExtra("dialog_btn_yes_key", str4);
        intent.putExtra("dialog_btn_no_key", str5);
        if (n.a() != null) {
            com.bytedance.sdk.openadsdk.utils.b.a(n.a(), intent, null);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a();
        this.f1358b = getIntent();
        if (n.a() == null) {
            n.a(this);
        }
    }

    private void a() {
        if (h.b().k()) {
            getWindow().addFlags(2621440);
        }
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (n.a() == null) {
            n.a(this);
        }
        try {
            setIntent(intent);
            this.f1358b = intent;
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (getIntent() != null) {
            b();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        try {
            if (this.c != null && this.c.isShowing()) {
                this.c.dismiss();
            }
        } catch (Throwable unused) {
        }
        super.onDestroy();
    }

    private void b() {
        try {
            int intExtra = this.f1358b.getIntExtra("type", 0);
            String stringExtra = this.f1358b.getStringExtra("app_download_url");
            this.f1358b.getStringExtra(ConstantCucc.APP_NAME);
            switch (intExtra) {
                case 1:
                    break;
                case 2:
                    c();
                    break;
                case 3:
                    b(stringExtra, this.f1358b.getStringExtra("dialog_title_key"), this.f1358b.getStringExtra("dialog_content_key"));
                    break;
                case 4:
                    b(this.f1358b.getStringExtra("permission_id_key"), this.f1358b.getStringArrayExtra("permission_content_key"));
                    break;
                case 5:
                    b(stringExtra, this.f1358b.getStringExtra("dialog_title_key"), this.f1358b.getStringExtra("dialog_content_key"), this.f1358b.getStringExtra("dialog_btn_yes_key"), this.f1358b.getStringExtra("dialog_btn_no_key"));
                    break;
                default:
                    finish();
                    break;
            }
        } catch (Exception unused) {
            finish();
        }
    }

    private void b(final String str, String str2, String str3, String str4, String str5) {
        AlertDialog alertDialog = this.c;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        com.bytedance.sdk.openadsdk.core.widget.b bVarA = new com.bytedance.sdk.openadsdk.core.widget.b(this).a(str2).b(str3).c(str4).d(str5).a(new com.bytedance.sdk.openadsdk.core.widget.b.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.b.a
            public void a(Dialog dialog) {
                g.a(str);
                TTDelegateActivity.this.finish();
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.b.a
            public void b(Dialog dialog) {
                g.b(str);
                TTDelegateActivity.this.finish();
            }
        }).a(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                g.c(str);
                TTDelegateActivity.this.finish();
            }
        });
        org.a.a.a aVarA = b.a(ajc$tjp_0, this, bVarA);
        try {
            bVarA.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            this.c = bVarA;
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            throw th;
        }
    }

    private void b(final String str, String[] strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            finish();
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                d.a().a(this, strArr, new e() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.4
                    @Override // com.bytedance.sdk.openadsdk.core.g.e
                    public void a() {
                        com.bytedance.sdk.openadsdk.utils.h.a(str);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.g.e
                    public void a(String str2) {
                        com.bytedance.sdk.openadsdk.utils.h.a(str, str2);
                        TTDelegateActivity.this.finish();
                    }
                });
            } catch (Exception unused) {
                finish();
            }
        } else {
            t.b(TTAdConstant.TAG, "已经有权限");
            finish();
        }
    }

    private void b(final String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            str2 = ab.a(this, "tt_tip");
        }
        String str4 = str2;
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        a(str4, str3, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                g.a(str);
                TTDelegateActivity.this.finish();
            }
        }, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                g.b(str);
                TTDelegateActivity.this.finish();
            }
        }, new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.7
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                g.c(str);
                TTDelegateActivity.this.finish();
            }
        });
    }

    private void c() {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                TTCustomController tTCustomControllerC = h.b().c();
                boolean zIsCanUseLocation = tTCustomControllerC.isCanUseLocation();
                boolean zIsCanUsePhoneState = tTCustomControllerC.isCanUsePhoneState();
                boolean zIsCanUseWriteExternal = tTCustomControllerC.isCanUseWriteExternal();
                ArrayList arrayList = new ArrayList();
                if (zIsCanUseLocation) {
                    arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                    arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                }
                if (zIsCanUsePhoneState) {
                    arrayList.add("android.permission.READ_PHONE_STATE");
                }
                if (zIsCanUseWriteExternal) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
                String[] strArr = new String[arrayList.size()];
                arrayList.toArray(strArr);
                d.a().a(this, strArr, new e() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.8
                    @Override // com.bytedance.sdk.openadsdk.core.g.e
                    public void a() {
                        TTDelegateActivity.this.f1357a.execute(new a());
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.g.e
                    public void a(String str) {
                        "android.permission.READ_PHONE_STATE".equals(str);
                        TTDelegateActivity.this.f1357a.execute(new a());
                        TTDelegateActivity.this.finish();
                    }
                });
                return;
            } catch (Exception unused) {
                finish();
                return;
            }
        }
        t.b(TTAdConstant.TAG, "已经有Read phone state权限");
        finish();
    }

    private void a(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (this.c == null) {
                this.c = new AlertDialog.Builder(this, ab.g(this, Build.VERSION.SDK_INT >= 21 ? "Theme.Dialog.TTDownload" : "Theme.Dialog.TTDownloadOld")).create();
            }
            this.c.setTitle(String.valueOf(str));
            this.c.setMessage(String.valueOf(str2));
            this.c.setButton(-1, ab.a(this, "tt_label_ok"), onClickListener);
            this.c.setButton(-2, ab.a(this, "tt_label_cancel"), onClickListener2);
            this.c.setOnCancelListener(onCancelListener);
            if (this.c.isShowing()) {
                return;
            }
            AlertDialog alertDialog = this.c;
            org.a.a.a aVarA = b.a(ajc$tjp_1, this, alertDialog);
            try {
                alertDialog.show();
            } finally {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.downloadnew.a.d.a();
            i.j(n.a());
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        d.a().a(this, strArr, iArr);
        this.f1357a.execute(new a());
        finish();
    }
}
