package com.ss.android.downloadlib.b;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import com.ss.android.a.a.a.i;
import com.ss.android.a.a.c.c;

/* JADX INFO: loaded from: classes.dex */
public class a implements i {
    @Override // com.ss.android.a.a.a.i
    public void a(Context context, String str, Drawable drawable, int i) {
        Toast.makeText(context, str, 0).show();
    }

    @Override // com.ss.android.a.a.a.i
    public Dialog b(c cVar) {
        return d(cVar);
    }

    private static Dialog d(final c cVar) {
        if (cVar == null) {
            return null;
        }
        AlertDialog alertDialogShow = new AlertDialog.Builder(cVar.f3122a).setTitle(cVar.f3123b).setMessage(cVar.c).setPositiveButton(cVar.d, new DialogInterface.OnClickListener() { // from class: com.ss.android.downloadlib.b.a.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (cVar.bbZ != null) {
                    cVar.bbZ.a(dialogInterface);
                }
            }
        }).setNegativeButton(cVar.e, new DialogInterface.OnClickListener() { // from class: com.ss.android.downloadlib.b.a.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (cVar.bbZ != null) {
                    cVar.bbZ.b(dialogInterface);
                }
            }
        }).show();
        alertDialogShow.setCanceledOnTouchOutside(cVar.f);
        alertDialogShow.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.ss.android.downloadlib.b.a.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (cVar.bbZ != null) {
                    cVar.bbZ.c(dialogInterface);
                }
            }
        });
        if (cVar.g != null) {
            alertDialogShow.setIcon(cVar.g);
        }
        return alertDialogShow;
    }
}
