package sdk.meizu.auth;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private String dUM;
    private String dUN;
    private b dUO;
    private String dUP;
    private String dUQ;
    private String dUR;
    private String dUS;
    private String dUT;
    private String mScope;

    private a(String str, String str2, String str3, String str4, b bVar, String str5, String str6) {
        this.dUM = str3;
        this.dUN = str4;
        this.dUO = bVar;
        this.mScope = str5;
        this.dUP = str6;
        this.dUS = str;
        this.dUT = str2;
    }

    public String aGX() {
        return this.dUN;
    }

    public b aGY() {
        return this.dUO;
    }

    public boolean aGZ() {
        return !TextUtils.isEmpty(this.dUP);
    }

    public String aHa() {
        if (this.dUQ == null) {
            this.dUQ = Uri.parse(this.dUS).buildUpon().appendQueryParameter("response_type", this.dUO.aHc()).appendQueryParameter("redirect_uri", this.dUN).appendQueryParameter(XiaomiOAuthConstants.EXTRA_SCOPE_2, this.mScope).appendQueryParameter("client_id", this.dUM).build().toString();
        }
        return this.dUQ;
    }

    public String aHb() {
        if (this.dUR == null) {
            this.dUR = Uri.parse(this.dUT).buildUpon().appendQueryParameter("autoLoginCode", this.dUP).appendQueryParameter("redirect_url", aHa()).build().toString();
        }
        return this.dUR;
    }

    public static a s(Intent intent) {
        return new a(intent.getStringExtra("auth_url"), intent.getStringExtra("sys_auth_url"), intent.getStringExtra("client_id"), intent.getStringExtra("redirect_uri"), b.t(intent), intent.getStringExtra(XiaomiOAuthConstants.EXTRA_SCOPE_2), intent.getStringExtra("autoLoginCode"));
    }
}
