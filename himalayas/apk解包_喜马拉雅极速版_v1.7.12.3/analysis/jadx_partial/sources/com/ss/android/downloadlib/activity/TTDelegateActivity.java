package com.ss.android.downloadlib.activity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.a;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.ss.android.a.a.a.l;
import com.ss.android.downloadlib.a.k;
import com.ss.android.downloadlib.d.e;
import com.ss.android.downloadlib.d.h;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class TTDelegateActivity extends Activity implements a.InterfaceC0014a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Intent f3184a = null;

    public static void a(String str, String[] strArr) {
        Intent intent = new Intent(k.a(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 1);
        intent.putExtra("permission_id_key", str);
        intent.putExtra("permission_content_key", strArr);
        if (k.a() != null) {
            k.a().startActivity(intent);
        }
    }

    public static void a(String str) {
        Intent intent = new Intent(k.a(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 2);
        intent.putExtra("open_url", str);
        if (k.a() != null) {
            k.a().startActivity(intent);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a();
        this.f3184a = getIntent();
        if (k.a() == null) {
            k.a(this);
        }
    }

    private void a() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f3184a = intent;
        if (k.a() == null) {
            k.a(this);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        b();
    }

    @Override // android.app.Activity, android.support.v4.app.a.InterfaceC0014a
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        k.CJ().a(this, i, strArr, iArr);
    }

    private void b() {
        Intent intent = this.f3184a;
        if (intent == null) {
            return;
        }
        switch (intent.getIntExtra("type", 0)) {
            case 1:
                b(this.f3184a.getStringExtra("permission_id_key"), this.f3184a.getStringArrayExtra("permission_content_key"));
                break;
            case 2:
                b(this.f3184a.getStringExtra("open_url"));
                break;
            default:
                h.a((Activity) this);
                break;
        }
        this.f3184a = null;
    }

    private void b(final String str, String[] strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            h.a((Activity) this);
            return;
        }
        l lVar = new l() { // from class: com.ss.android.downloadlib.activity.TTDelegateActivity.1
            private WeakReference<Activity> c;

            {
                this.c = new WeakReference<>(TTDelegateActivity.this);
            }

            @Override // com.ss.android.a.a.a.l
            public void a() {
                e.a(str);
                h.a(this.c.get());
            }

            @Override // com.ss.android.a.a.a.l
            public void a(String str2) {
                e.a(str, str2);
                h.a(this.c.get());
            }
        };
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                k.CJ().a(this, strArr, lVar);
                return;
            } catch (Exception unused) {
                lVar.a();
                return;
            }
        }
        lVar.a();
    }

    private void b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                h.a((Activity) this);
                return;
            }
            try {
                Uri uri = Uri.parse(str);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                intent.putExtra("open_url", str);
                intent.addFlags(268435456);
                startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            h.a((Activity) this);
        }
    }
}
