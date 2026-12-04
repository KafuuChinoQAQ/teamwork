package com.tencent.tauth;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.connect.common.AssistActivity;
import com.tencent.open.a.f;
import com.tencent.open.d.g;
import com.tencent.open.d.i;
import com.tencent.smtt.sdk.TbsConfig;

/* JADX INFO: loaded from: classes.dex */
public class AuthActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f3888a;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() == null) {
            f.d("openSDK_LOG.AuthActivity", "-->onCreate, getIntent() return null");
            finish();
            return;
        }
        Uri data = null;
        try {
            data = getIntent().getData();
        } catch (Exception e) {
            f.e("openSDK_LOG.AuthActivity", "-->onCreate, getIntent().getData() has exception! " + e.getMessage());
        }
        f.a("openSDK_LOG.AuthActivity", "-->onCreate, uri: " + data);
        a(data);
    }

    private void a(Uri uri) {
        f.c("openSDK_LOG.AuthActivity", "-->handleActionUri--start");
        if (uri == null || uri.toString() == null || uri.toString().equals("")) {
            f.d("openSDK_LOG.AuthActivity", "-->handleActionUri, uri invalid");
            finish();
            return;
        }
        String string = uri.toString();
        Bundle bundleEw = i.ew(string.substring(string.indexOf("#") + 1));
        if (bundleEw == null) {
            f.d("openSDK_LOG.AuthActivity", "-->handleActionUri, bundle is null");
            finish();
            return;
        }
        String string2 = bundleEw.getString(com.ximalaya.ting.android.hybridview.e.a.ACTION);
        f.c("openSDK_LOG.AuthActivity", "-->handleActionUri, action: " + string2);
        if (string2 == null) {
            finish();
            return;
        }
        if (string2.equals("shareToQQ") || string2.equals("shareToQzone") || string2.equals("sendToMyComputer") || string2.equals("shareToTroopBar")) {
            if (string2.equals("shareToQzone") && g.a(this, TbsConfig.APP_QQ) != null && g.c(this, "5.2.0") < 0) {
                f3888a++;
                if (f3888a == 2) {
                    f3888a = 0;
                    finish();
                    return;
                }
            }
            f.c("openSDK_LOG.AuthActivity", "-->handleActionUri, most share action, start assistactivity");
            Intent intent = new Intent(this, (Class<?>) AssistActivity.class);
            intent.putExtras(bundleEw);
            intent.setFlags(603979776);
            startActivity(intent);
            finish();
            return;
        }
        if (string2.equals("addToQQFavorites")) {
            Intent intent2 = getIntent();
            intent2.putExtras(bundleEw);
            intent2.putExtra("key_action", "action_share");
            b bVarEu = com.tencent.connect.common.b.FN().eu(string2);
            if (bVarEu != null) {
                com.tencent.connect.common.b.FN().a(intent2, bVarEu);
            }
            finish();
            return;
        }
        if (string2.equals("sharePrize")) {
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            String string3 = "";
            try {
                string3 = i.aL(bundleEw.getString("response")).getString("activityid");
            } catch (Exception e) {
                f.b("openSDK_LOG.AuthActivity", "sharePrize parseJson has exception.", e);
            }
            if (!TextUtils.isEmpty(string3)) {
                launchIntentForPackage.putExtra("sharePrize", true);
                Bundle bundle = new Bundle();
                bundle.putString("activityid", string3);
                launchIntentForPackage.putExtras(bundle);
            }
            startActivity(launchIntentForPackage);
            finish();
            return;
        }
        finish();
    }
}
