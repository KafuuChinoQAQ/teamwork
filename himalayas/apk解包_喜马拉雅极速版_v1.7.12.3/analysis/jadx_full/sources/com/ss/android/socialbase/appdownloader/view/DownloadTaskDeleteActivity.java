package com.ss.android.socialbase.appdownloader.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.ss.android.socialbase.appdownloader.b.d;
import com.ss.android.socialbase.appdownloader.b.h;
import com.ss.android.socialbase.appdownloader.i;
import com.ss.android.socialbase.downloader.c.ag;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.f.c;

/* JADX INFO: loaded from: classes.dex */
public class DownloadTaskDeleteActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Intent f3230b;
    private h beq;

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a();
    }

    private void a() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f3230b = getIntent();
        b();
        h hVar = this.beq;
        if (hVar != null && !hVar.b()) {
            this.beq.a();
        } else if (this.beq == null) {
            finish();
        }
    }

    private void b() {
        Intent intent;
        if (this.beq != null || (intent = this.f3230b) == null) {
            return;
        }
        try {
            final int intExtra = intent.getIntExtra("extra_click_download_ids", 0);
            final c cVarGV = f.bq(getApplicationContext()).gV(intExtra);
            if (cVarGV == null) {
                return;
            }
            String strI = cVarGV.i();
            if (TextUtils.isEmpty(strI)) {
                Log.w("DeleteActivity", "Missing appName; skipping handle");
                return;
            }
            String str = String.format(getString(i.b(this, "appdownloader_notification_download_delete")), strI);
            com.ss.android.socialbase.appdownloader.b.c cVarCX = com.ss.android.socialbase.appdownloader.c.Da().CX();
            com.ss.android.socialbase.appdownloader.b.i iVarBo = cVarCX != null ? cVarCX.bo(this) : null;
            if (iVarBo == null) {
                iVarBo = new com.ss.android.socialbase.appdownloader.c.a(this);
            }
            if (iVarBo != null) {
                iVarBo.gz(i.b(this, "appdownloader_tip")).dP(str).a(i.b(this, "appdownloader_label_ok"), new DialogInterface.OnClickListener() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        d dVarCY = com.ss.android.socialbase.appdownloader.c.Da().CY();
                        if (dVarCY != null) {
                            dVarCY.a(cVarGV);
                        }
                        ag agVarGW = f.bq(b.DQ()).gW(intExtra);
                        if (agVarGW != null) {
                            agVarGW.a(10, cVarGV, "", "");
                        }
                        if (b.DQ() != null) {
                            f.bq(b.DQ()).b(intExtra);
                        }
                        DownloadTaskDeleteActivity.this.finish();
                    }
                }).b(i.b(this, "appdownloader_label_cancel"), new DialogInterface.OnClickListener() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        DownloadTaskDeleteActivity.this.finish();
                    }
                }).b(new DialogInterface.OnCancelListener() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.1
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        DownloadTaskDeleteActivity.this.finish();
                    }
                });
                this.beq = iVarBo.CS();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
