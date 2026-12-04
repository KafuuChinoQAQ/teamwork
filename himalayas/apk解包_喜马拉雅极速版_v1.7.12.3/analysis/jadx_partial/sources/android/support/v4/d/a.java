package android.support.v4.d;

import android.support.v4.f.l;
import android.util.Base64;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final String JW;
    private final String JX;
    private final List<List<byte[]>> JY;
    private final int JZ = 0;
    private final String Ka;
    private final String mQuery;

    public a(String str, String str2, String str3, List<List<byte[]>> list) {
        this.JW = (String) l.as(str);
        this.JX = (String) l.as(str2);
        this.mQuery = (String) l.as(str3);
        this.JY = (List) l.as(list);
        this.Ka = this.JW + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.JX + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.mQuery;
    }

    public String getProviderAuthority() {
        return this.JW;
    }

    public String getProviderPackage() {
        return this.JX;
    }

    public String getQuery() {
        return this.mQuery;
    }

    public List<List<byte[]>> getCertificates() {
        return this.JY;
    }

    public int hj() {
        return this.JZ;
    }

    public String getIdentifier() {
        return this.Ka;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.JW + ", mProviderPackage: " + this.JX + ", mQuery: " + this.mQuery + ", mCertificates:");
        for (int i = 0; i < this.JY.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.JY.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.JZ);
        return sb.toString();
    }
}
