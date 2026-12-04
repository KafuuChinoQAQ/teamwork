package com.ximalaya.ting.lite.main.login;

import android.R;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class LoginActivity extends BaseFragmentActivity2 {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    @Nullable
    private LoginFragment dvu;

    @Nullable
    private Method dvv;

    @Nullable
    private Object dvw;
    private String[] dvx = {"Activity", "FragmentActivity"};

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("LoginActivity.java", LoginActivity.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onBackPressed", "com.ximalaya.ting.lite.main.login.LoginActivity", "", "", "", "void"), 82);
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        Bundle bundle2 = new Bundle();
        if (intent != null && intent.getExtras() != null) {
            bundle2.putAll(intent.getExtras());
        }
        this.dvu = LoginFragment.S(bundle2);
        d(R.id.content, this.dvu);
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        com.ximalaya.ting.android.firework.a.HT().a(org.a.b.b.b.a(ajc$tjp_0, this, this));
        if (axQ()) {
            return;
        }
        super.onBackPressed();
    }

    private boolean axQ() {
        if (axR() == null || !(axR() instanceof LoginFragment)) {
            return false;
        }
        return axR().jE();
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            finish();
        }
    }

    @Nullable
    private BaseFragment2 axR() {
        if (getSupportFragmentManager() == null || getSupportFragmentManager().bb(R.id.content) == null || !(getSupportFragmentManager().bb(R.id.content) instanceof BaseFragment2)) {
            return null;
        }
        return (BaseFragment2) getSupportFragmentManager().bb(R.id.content);
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        axS();
    }

    private void axS() {
        if (Build.VERSION.SDK_INT < 11) {
            return;
        }
        try {
            if (this.dvv != null && this.dvw != null) {
                this.dvv.invoke(this.dvw, new Object[0]);
                return;
            }
            Class<?> superclass = getClass();
            do {
                superclass = superclass.getSuperclass();
                if (superclass == null || this.dvx[0].equals(superclass.getSimpleName())) {
                    break;
                    break;
                }
            } while (!this.dvx[1].equals(superclass.getSimpleName()));
            Field fieldE = e(superclass, "mFragments");
            if (fieldE != null) {
                this.dvw = fieldE.get(this);
                this.dvv = d(this.dvw, "noteStateNotSaved", new Class[0]);
                if (this.dvv != null) {
                    this.dvv.invoke(this.dvw, new Object[0]);
                }
            }
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e(e);
            e.printStackTrace();
        }
    }

    private Field e(Class<?> cls, String str) throws NoSuchFieldException {
        if (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } finally {
                cls.getSuperclass();
            }
        }
        throw new NoSuchFieldException();
    }

    @Nullable
    private Method d(Object obj, String str, Class<?>... clsArr) {
        for (Class<?> superclass = obj.getClass(); superclass != Object.class && superclass != null; superclass = superclass.getSuperclass()) {
            try {
                return superclass.getDeclaredMethod(str, clsArr);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.ximalaya.ting.android.host.util.a.l.es(this);
        com.ximalaya.ting.android.host.util.a.l.ZT();
    }
}
