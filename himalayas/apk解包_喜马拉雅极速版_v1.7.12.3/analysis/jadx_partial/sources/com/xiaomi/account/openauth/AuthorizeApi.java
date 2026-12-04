package com.xiaomi.account.openauth;

import android.content.Context;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

/* JADX INFO: loaded from: classes.dex */
public class AuthorizeApi {
    private static final int CONNECTION_TIMEOUT = 10000;
    private static final String HOST = "open.account.xiaomi.com";
    private static final String METHOD_GET = "GET";
    private static final String OAUTH_URL_BASE = "https://open.account.xiaomi.com";
    private static final int READ_TIMEOUT = 15000;
    private static final String UTF8 = "UTF-8";

    @Deprecated
    public static String doHttpGet(Context context, String str, long j, String str2) throws XMAuthericationException {
        return doHttpGet(str, j, str2, null, null);
    }

    public static String doHttpGet(String str, long j, String str2) throws XMAuthericationException {
        return doHttpGet(str, j, str2, null, null);
    }

    @Deprecated
    public static String doHttpGet(Context context, String str, long j, String str2, String str3, String str4) throws XMAuthericationException {
        return doHttpGet(str, j, str2, str3, str4);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String doHttpGet(String str, long j, String str2, String str3, String str4) throws Throwable {
        InputStream errorStream;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("clientId", String.valueOf(j)));
        arrayList.add(new BasicNameValuePair("token", str2));
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    URL url = new URL(AuthorizeHelper.generateUrl(OAUTH_URL_BASE + str, arrayList));
                    HttpURLConnection.setFollowRedirects(true);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setRequestMethod(METHOD_GET);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(READ_TIMEOUT);
                    HashMap<String, String> mapMakeHeaders = makeHeaders(str, str2, str3, str4, arrayList);
                    if (mapMakeHeaders != null) {
                        for (String str5 : mapMakeHeaders.keySet()) {
                            httpURLConnection.setRequestProperty(str5, mapMakeHeaders.get(str5));
                        }
                    }
                    httpURLConnection.connect();
                    try {
                        errorStream = httpURLConnection.getInputStream();
                    } catch (IOException unused) {
                        errorStream = httpURLConnection.getErrorStream();
                    }
                    if (errorStream == null) {
                        throw new XMAuthericationException(new IOException());
                    }
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(errorStream), WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
                    try {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader2.readLine();
                            if (line != null) {
                                sb.append(line);
                            } else {
                                String string = sb.toString();
                                closeQuietly(bufferedReader2);
                                return string;
                            }
                        }
                    } catch (UnsupportedEncodingException e) {
                        e = e;
                        throw new XMAuthericationException(e);
                    } catch (IOException e2) {
                        e = e2;
                        throw new XMAuthericationException(e);
                    } catch (InvalidKeyException e3) {
                        e = e3;
                        throw new XMAuthericationException(e);
                    } catch (NoSuchAlgorithmException e4) {
                        e = e4;
                        throw new XMAuthericationException(e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        closeQuietly(bufferedReader);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e5) {
                e = e5;
            }
        } catch (UnsupportedEncodingException e6) {
            e = e6;
        } catch (InvalidKeyException e7) {
            e = e7;
        } catch (NoSuchAlgorithmException e8) {
            e = e8;
        }
    }

    private static void closeQuietly(BufferedReader bufferedReader) {
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException unused) {
            }
        }
    }

    private static HashMap<String, String> makeHeaders(String str, String str2, String str3, String str4, List<NameValuePair> list) throws NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
        if (str3 == null && str4 == null) {
            return null;
        }
        String strGenerateNonce = AuthorizeHelper.generateNonce();
        return AuthorizeHelper.buildMacRequestHead(str2, strGenerateNonce, AuthorizeHelper.getMacAccessTokenSignatureString(strGenerateNonce, METHOD_GET, HOST, str, URLEncodedUtils.format(list, UTF8), str3, str4));
    }
}
