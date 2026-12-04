package com.ss.android.socialbase.appdownloader.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.format.Formatter;
import com.ss.android.socialbase.appdownloader.b.h;
import com.ss.android.socialbase.appdownloader.i;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.f.c;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class DownloadSizeLimitActivity extends Activity implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<Intent> f3229b = new LinkedList();
    private h beq;
    private Intent c;
    private boolean d;
    private int e;

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Intent intent = getIntent();
        if (intent != null) {
            this.f3229b.add(intent);
            setIntent(null);
            a();
        }
        h hVar = this.beq;
        if (hVar == null || hVar.b()) {
            return;
        }
        this.beq.a();
    }

    private void a() {
        if (this.beq != null) {
            return;
        }
        if (this.f3229b.isEmpty()) {
            finish();
            return;
        }
        this.c = this.f3229b.poll();
        c cVarGV = f.bq(getApplicationContext()).gV(this.c.getIntExtra("extra_click_download_ids", 0));
        if (cVarGV == null) {
            b();
            return;
        }
        this.e = cVarGV.g();
        this.d = cVarGV.x();
        String fileSize = Formatter.formatFileSize(this, cVarGV.ED());
        String string = getString(i.b(this, "appdownloader_button_queue_for_wifi"));
        com.ss.android.socialbase.appdownloader.b.c cVarCX = com.ss.android.socialbase.appdownloader.c.Da().CX();
        if (cVarCX != null) {
            com.ss.android.socialbase.appdownloader.b.i iVarBo = cVarCX.bo(this);
            if (iVarBo == null) {
                iVarBo = new com.ss.android.socialbase.appdownloader.c.a(this);
            }
            if (iVarBo != null) {
                if (this.d) {
                    int iB = i.b(this, "appdownloader_wifi_required_title");
                    int iB2 = i.b(this, "appdownloader_wifi_required_body");
                    iVarBo.gz(iB).dP(getString(iB2, new Object[]{fileSize, string})).a(i.b(this, "appdownloader_button_queue_for_wifi"), this).b(i.b(this, "appdownloader_button_cancel_download"), this);
                } else {
                    int iB3 = i.b(this, "appdownloader_wifi_recommended_title");
                    int iB4 = i.b(this, "appdownloader_wifi_recommended_body");
                    iVarBo.gz(iB3).dP(getString(iB4, new Object[]{fileSize, string})).a(i.b(this, "appdownloader_button_start_now"), this).b(i.b(this, "appdownloader_button_queue_for_wifi"), this);
                }
                this.beq = iVarBo.b(new DialogInterface.OnCancelListener() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadSizeLimitActivity.1
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        DownloadSizeLimitActivity.this.finish();
                    }
                }).CS();
            }
        }
    }

    private void b() {
        this.beq = null;
        this.d = false;
        this.e = 0;
        a();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (this.d && i == -2) {
            if (this.e != 0) {
                f.bq(getApplicationContext()).i(this.e);
            }
        } else if (!this.d && i == -1) {
            f.bq(getApplicationContext()).j(this.e);
        }
        b();
    }
}
