package com.ximalaya.ting.android.host.activity.web;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment;
import com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;

/* JADX INFO: loaded from: classes2.dex */
public class WebActivity extends BaseFragmentActivity2 {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private BaseActivityLikeFragment bEA = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("WebActivity.java", WebActivity.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onBackPressed", "com.ximalaya.ting.android.host.activity.web.WebActivity", "", "", "", "void"), 117);
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Bundle bundleExtra;
        super.onCreate(bundle);
        setContentView(com.ximalaya.ting.android.host.a.f.host_act_web);
        Intent intent = getIntent();
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("login_from_oauth_sdk", false) : false;
        String string = null;
        if (intent != null && intent.hasExtra("extra_url")) {
            string = intent.getStringExtra("extra_url");
        }
        if (TextUtils.isEmpty(string) && intent != null && (bundleExtra = intent.getBundleExtra("extra_url")) != null) {
            string = bundleExtra.getString("extra_url");
        }
        if (TextUtils.isEmpty(string)) {
            string = "www.ximalaya.com";
        }
        boolean z = intent != null && intent.getBooleanExtra("show_share_btn", false);
        String stringExtra = intent == null ? "" : intent.getStringExtra("share_cover_path");
        this.bEA = new NativeHybridFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("login_from_oauth_sdk", booleanExtra);
        bundle2.putString("extra_url", string);
        bundle2.putParcelable("loadUrl", Uri.parse(string));
        bundle2.putBoolean("show_share_btn", z);
        bundle2.putString("share_cover_path", stringExtra);
        if (intent != null) {
            if (intent.hasExtra("share_content")) {
                bundle2.putString("share_content", intent.getStringExtra("share_content"));
            }
            if (intent.hasExtra("share_title")) {
                bundle2.putString("share_title", intent.getStringExtra("share_title"));
            }
            if (intent.hasExtra("share_url")) {
                bundle2.putString("share_url", intent.getStringExtra("share_url"));
            }
            if (intent.hasExtra("is_external_url")) {
                bundle2.putBoolean("is_external_url", intent.getBooleanExtra("is_external_url", false));
            }
            if (intent.hasExtra("is_landscape")) {
                bundle2.putBoolean("is_landscape", intent.getBooleanExtra("is_landscape", false));
            }
            if (intent.hasExtra("fit_soft_keyboard")) {
                bundle2.putBoolean("fit_soft_keyboard", intent.getBooleanExtra("fit_soft_keyboard", false));
            }
        }
        this.bEA.setArguments(bundle2);
        e(com.ximalaya.ting.android.host.a.e.container_layout, this.bEA);
        com.ximalaya.ting.android.host.util.b.J(this);
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.ximalaya.ting.android.host.util.b.K(this);
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        BaseActivityLikeFragment baseActivityLikeFragment = this.bEA;
        if (baseActivityLikeFragment != null) {
            baseActivityLikeFragment.onNewIntent(intent);
        }
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        BaseActivityLikeFragment baseActivityLikeFragment = this.bEA;
        if (baseActivityLikeFragment != null) {
            baseActivityLikeFragment.onActivityResult(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        com.ximalaya.ting.android.firework.a.HT().a(org.a.b.b.b.a(ajc$tjp_0, this, this));
        BaseActivityLikeFragment baseActivityLikeFragment = this.bEA;
        if (baseActivityLikeFragment != null) {
            if (baseActivityLikeFragment.jE()) {
                return;
            }
            super.onBackPressed();
            return;
        }
        super.onBackPressed();
    }
}
