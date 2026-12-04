package com.cmcm.cmgame.utils;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public static final p aPp = new p();

    static final class b implements DialogInterface.OnClickListener {
        public static final b aPq = new b();

        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
        }
    }

    private p() {
    }

    public static final void a(Context context, List<String> list) {
        String string;
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        a.b.b.c.i(list, "lackedPermission");
        if (list.isEmpty()) {
            return;
        }
        if (list.contains("android.permission.READ_PHONE_STATE")) {
            string = context.getResources().getString(com.cmcm.cmgame.l.g.lacked_imei_permission_tips);
        } else {
            string = list.contains("android.permission.WRITE_EXTERNAL_STORAGE") ? context.getResources().getString(com.cmcm.cmgame.l.g.lacked_storage_permission_tips) : null;
        }
        String str = string;
        if (str == null || str.length() == 0) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(str);
        builder.setPositiveButton(com.cmcm.cmgame.l.g.go_to_detail_settings, new a(context));
        builder.setNegativeButton(R.string.cancel, b.aPq);
        builder.show();
    }

    static final class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f2627a;

        a(Context context) {
            this.f2627a = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", this.f2627a.getPackageName(), null));
            this.f2627a.startActivity(intent);
        }
    }
}
