package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;

/* JADX INFO: loaded from: classes.dex */
public class s extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4206a = "uuid";
    private static final String e = "yosuid";
    private static final String f = "23346339";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4207b;
    private String c;
    private String d;

    public s(Context context) {
        super(f4206a);
        this.f4207b = null;
        this.c = null;
        this.d = null;
        this.f4207b = context;
        this.c = null;
        this.d = null;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        try {
            if (TextUtils.isEmpty(a("ro.yunos.version", "")) || this.f4207b == null || (sharedPreferences = PreferenceWrapper.getDefault(this.f4207b)) == null) {
                return null;
            }
            String string = sharedPreferences.getString(e, "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            this.d = b(f);
            if (!TextUtils.isEmpty(this.d) && this.f4207b != null && sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
                editorEdit.putString(e, this.d).commit();
            }
            return this.d;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0124  */
    /* JADX WARN: Code duplicated, block: B:86:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.InputStream] */
    private String b(String str) throws Throwable {
        HttpsURLConnection httpsURLConnection;
        Throwable th;
        HttpsURLConnection httpsURLConnection2;
        ?? r0;
        this.d = a("ro.yunos.openuuid", "");
        if (!TextUtils.isEmpty(this.d)) {
            return this.d;
        }
        this.c = a("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(this.c)) {
            this.c = a("ro.sys.aliyun.clouduuid", "");
        }
        if (!TextUtils.isEmpty(this.c)) {
            DataOutputStream dataOutputStream = null;
            BufferedReader bufferedReader = null;
            inputStream = null;
            InputStream inputStream = null;
            dataOutputStream = null;
            dataOutputStream = null;
            DataOutputStream dataOutputStream2 = null;
            try {
                httpsURLConnection2 = (HttpsURLConnection) new URL("https://cmnsguider.yunos.com:443/genDeviceToken").openConnection();
                try {
                    httpsURLConnection2.setConnectTimeout(30000);
                    httpsURLConnection2.setReadTimeout(30000);
                    httpsURLConnection2.setRequestMethod("POST");
                    httpsURLConnection2.setDoInput(true);
                    httpsURLConnection2.setDoOutput(true);
                    httpsURLConnection2.setUseCaches(false);
                    httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                    httpsURLConnection2.setHostnameVerifier(new HostnameVerifier() { // from class: com.umeng.commonsdk.statistics.idtracking.s.1
                        @Override // javax.net.ssl.HostnameVerifier
                        public boolean verify(String str2, SSLSession sSLSession) {
                            return new BrowserCompatHostnameVerifier().verify("cmnsguider.yunos.com", sSLSession);
                        }
                    });
                    String str2 = "appKey=" + URLEncoder.encode("23338940", "UTF-8") + "&uuid=" + URLEncoder.encode("FC1FE84794417B1BEF276234F6FB4E63", "UTF-8");
                    DataOutputStream dataOutputStream3 = new DataOutputStream(httpsURLConnection2.getOutputStream());
                    try {
                        try {
                            dataOutputStream3.writeBytes(str2);
                            dataOutputStream3.flush();
                            if (httpsURLConnection2.getResponseCode() == 200) {
                                try {
                                    InputStream inputStream2 = httpsURLConnection2.getInputStream();
                                    try {
                                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream2));
                                        try {
                                            StringBuffer stringBuffer = new StringBuffer();
                                            while (true) {
                                                String line = bufferedReader.readLine();
                                                if (line == null) {
                                                    break;
                                                }
                                                stringBuffer.append(line);
                                            }
                                            this.d = stringBuffer.toString();
                                            inputStream = inputStream2;
                                        } catch (Exception unused) {
                                            inputStream = inputStream2;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            dataOutputStream = dataOutputStream3;
                                            httpsURLConnection = httpsURLConnection2;
                                            r0 = inputStream2;
                                            if (dataOutputStream != null) {
                                                try {
                                                    dataOutputStream.close();
                                                } catch (Exception unused2) {
                                                }
                                            }
                                            if (bufferedReader != null) {
                                                try {
                                                    bufferedReader.close();
                                                } catch (Exception unused3) {
                                                }
                                            }
                                            if (r0 != 0) {
                                                try {
                                                    r0.close();
                                                } catch (Exception unused4) {
                                                }
                                            }
                                            if (httpsURLConnection != null) {
                                                throw th;
                                            }
                                            httpsURLConnection.disconnect();
                                            throw th;
                                        }
                                    } catch (Exception unused5) {
                                        bufferedReader = null;
                                    } catch (Throwable th3) {
                                        bufferedReader = null;
                                        dataOutputStream = dataOutputStream3;
                                        httpsURLConnection = httpsURLConnection2;
                                        r0 = inputStream2;
                                        th = th3;
                                    }
                                } catch (Exception unused6) {
                                    bufferedReader = null;
                                }
                            } else {
                                bufferedReader = null;
                            }
                            try {
                                dataOutputStream3.close();
                            } catch (Exception unused7) {
                            }
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused8) {
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception unused9) {
                                }
                            }
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                        } catch (Exception unused10) {
                            dataOutputStream2 = dataOutputStream3;
                            if (dataOutputStream2 != null) {
                                try {
                                    dataOutputStream2.close();
                                } catch (Exception unused11) {
                                }
                            }
                            if (httpsURLConnection2 != null) {
                            }
                            return this.d;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        dataOutputStream = dataOutputStream3;
                        httpsURLConnection = httpsURLConnection2;
                        r0 = bufferedReader;
                        if (dataOutputStream != null) {
                            dataOutputStream.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (r0 != 0) {
                            r0.close();
                        }
                        if (httpsURLConnection != null) {
                            throw th;
                        }
                        httpsURLConnection.disconnect();
                        throw th;
                    }
                } catch (Exception unused12) {
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Exception unused13) {
                httpsURLConnection2 = null;
            } catch (Throwable th6) {
                httpsURLConnection = null;
                bufferedReader = null;
                th = th6;
            }
        }
        return this.d;
    }

    public static String a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }
}
