package com.ximalaya.ting.android.activity.account;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.ximalaya.ting.android.host.manager.bundleframework.model.a;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.util.a.l;

/* JADX INFO: loaded from: classes.dex */
public class LoginActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            i.f(new i.a() { // from class: com.ximalaya.ting.android.activity.account.LoginActivity.1
                @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
                public void a(a aVar) {
                    Class clsUa;
                    i.a(this);
                    if (com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bundleName.equals(aVar.bundleName)) {
                        try {
                            if (!l.Q(LoginActivity.this) || (clsUa = i.UU().UG().Ua()) == null) {
                                return;
                            }
                            Intent intent = new Intent(LoginActivity.this, (Class<?>) clsUa);
                            Intent intent2 = LoginActivity.this.getIntent();
                            if (intent2 != null && intent2.getExtras() != null) {
                                intent.putExtras(intent2.getExtras());
                            }
                            LoginActivity.this.startActivityForResult(intent, 256);
                        } catch (Exception e) {
                            LoginActivity.this.Hp();
                            e.printStackTrace();
                        }
                    }
                }
            });
        } catch (Exception e) {
            Hp();
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hp() {
        if (isFinishing()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_xmly_ting_app_package", getPackageName());
        Intent intent = new Intent();
        intent.putExtras(bundle);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 256) {
            if (i2 == -1) {
                Intent intent2 = new Intent();
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = new Bundle();
                }
                extras.putString("_xmly_ting_app_package", getPackageName());
                intent2.putExtras(extras);
                setResult(-1, intent2);
            } else if (i2 == 0) {
                if (intent != null) {
                    Bundle extras2 = intent.getExtras();
                    if (extras2 == null) {
                        extras2 = new Bundle();
                    }
                    extras2.putString("_xmly_ting_app_package", getPackageName());
                    A(extras2);
                } else {
                    setResult(0);
                }
            }
        }
        finish();
    }

    private void A(Bundle bundle) {
        Intent intent = new Intent();
        intent.putExtras(bundle);
        setResult(0, intent);
    }
}
