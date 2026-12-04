package com.sdk.base.module.permission;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class PermissionActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f3081a;

    public static void a(a aVar) {
        f3081a = aVar;
    }

    @Override // android.app.Activity
    @SuppressLint({"NewApi"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String[] stringArrayExtra = getIntent().getStringArrayExtra("KEY_INPUT_PERMISSIONS");
        if (stringArrayExtra == null) {
            finish();
        } else if (f3081a != null) {
            requestPermissions(stringArrayExtra, 1);
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        a aVar = f3081a;
        if (aVar != null) {
            aVar.a(strArr, iArr);
        }
        f3081a = null;
        finish();
    }
}
