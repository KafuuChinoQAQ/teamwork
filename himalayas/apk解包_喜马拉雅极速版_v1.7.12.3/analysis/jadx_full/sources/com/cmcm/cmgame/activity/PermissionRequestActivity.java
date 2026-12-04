package com.cmcm.cmgame.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.cmcm.cmgame.l;
import com.cmcm.cmgame.utils.ah;

/* JADX INFO: loaded from: classes.dex */
public class PermissionRequestActivity extends com.cmcm.cmgame.activity.a {
    private static a aNm;

    public interface a {
        void a();
    }

    public static void a(Context context, a aVar, int i) {
        if (context == null) {
            Log.i("gamesdk_permission", "start error context is null");
            return;
        }
        try {
            aNm = aVar;
            Intent intent = new Intent(context, (Class<?>) PermissionRequestActivity.class);
            intent.addFlags(268435456);
            intent.putExtra("type", i);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.cmcm.cmgame.activity.a, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(l.e.cmgame_sdk_activity_permission_request);
        Intent intent = getIntent();
        if (intent != null) {
            int intExtra = intent.getIntExtra("type", 0);
            Log.d("gamesdk_permission", "PermissionRequestActivity type: $type");
            switch (intExtra) {
                case 1:
                case 2:
                    ah.a(this, intExtra, 100);
                    break;
                default:
                    Log.d("gamesdk_permission", "PermissionRequestActivity finish");
                    finish();
                    break;
            }
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.support.v4.app.a.InterfaceC0014a
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Log.d("gamesdk_permission", "onRequestPermissionsResult requestCode: " + i);
        try {
            if (aNm != null) {
                aNm.a();
                aNm = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        finish();
    }
}
