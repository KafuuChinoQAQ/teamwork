package com.huawei.hms.update.e;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.huawei.android.hms.base.R;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes.dex */
public class h extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ProgressBar f2929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f2930b;
    private DialogInterface.OnKeyListener c = new a();

    @Override // com.huawei.hms.update.e.b
    public AlertDialog a() {
        AlertDialog.Builder builder = new AlertDialog.Builder(f(), g());
        View viewInflate = View.inflate(f(), R.layout.hms_download_progress, null);
        builder.setView(viewInflate);
        builder.setCancelable(false);
        builder.setOnKeyListener(this.c);
        this.f2929a = (ProgressBar) viewInflate.findViewById(R.id.download_info_progress);
        this.f2930b = (TextView) viewInflate.findViewById(R.id.hms_progress_text);
        a(0, 0);
        return builder.create();
    }

    void a(int i, int i2) {
        Activity activityF = f();
        if (activityF == null || activityF.isFinishing()) {
            com.huawei.hms.support.log.a.c("DownloadProgress", "In setDownloading, The activity is null or finishing.");
            return;
        }
        if (this.f2930b == null || this.f2929a == null) {
            return;
        }
        int i3 = 0;
        if (i >= 0 && i2 > 0) {
            i3 = (int) ((((long) i) * 100) / ((long) i2));
        }
        this.f2929a.setProgress(i3);
        this.f2930b.setText(NumberFormat.getPercentInstance().format(i3 / 100.0f));
    }

    private static class a implements DialogInterface.OnKeyListener {
        private a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            return i == 4 && keyEvent.getRepeatCount() == 0;
        }
    }
}
