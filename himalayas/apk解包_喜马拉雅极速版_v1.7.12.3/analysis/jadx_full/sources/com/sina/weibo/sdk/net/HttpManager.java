package com.sina.weibo.sdk.net;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.sina.weibo.sdk.a.a;
import com.sina.weibo.sdk.a.b;
import com.sina.weibo.sdk.b.e;
import com.sina.weibo.sdk.b.k;
import com.sina.weibo.sdk.network.IRequestParam;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class HttpManager {
    private static final String BOUNDARY;
    private static final String END_MP_BOUNDARY;
    private static final String MP_BOUNDARY;
    private static final String TAG = "HttpManager";

    private static native String calcOauthSignNative(Context context, String str, String str2);

    public static void fillCommonRequestParam(IRequestParam iRequestParam) {
    }

    static {
        System.loadLibrary("weibosdkcore");
        BOUNDARY = getBoundry();
        MP_BOUNDARY = "--" + BOUNDARY;
        END_MP_BOUNDARY = "--" + BOUNDARY + "--";
    }

    public static String openUrl(Context context, String str, String str2, WeiboParameters weiboParameters) throws a {
        String strRequestHttpExecute = requestHttpExecute(context, str, str2, weiboParameters);
        e.d(TAG, "Response : " + strRequestHttpExecute);
        return strRequestHttpExecute;
    }

    private static String requestHttpExecute(Context context, String str, String str2, WeiboParameters weiboParameters) {
        HttpURLConnection httpURLConnectionCreateConnect;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                setHttpCommonParam(context, weiboParameters);
                if ("GET".equals(str2)) {
                    httpURLConnectionCreateConnect = ConnectionFactory.createConnect(str + "?" + weiboParameters.encodeUrl(), context);
                    httpURLConnectionCreateConnect.setRequestMethod("GET");
                    httpURLConnectionCreateConnect.setInstanceFollowRedirects(true);
                    httpURLConnectionCreateConnect.connect();
                } else {
                    httpURLConnectionCreateConnect = ConnectionFactory.createConnect(str, context);
                    httpURLConnectionCreateConnect.setInstanceFollowRedirects(true);
                    httpURLConnectionCreateConnect.connect();
                    if (weiboParameters.hasBinaryData()) {
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnectionCreateConnect.getOutputStream());
                        buildParams(dataOutputStream, weiboParameters);
                        dataOutputStream.flush();
                        dataOutputStream.close();
                    } else {
                        DataOutputStream dataOutputStream2 = new DataOutputStream(httpURLConnectionCreateConnect.getOutputStream());
                        dataOutputStream2.write(weiboParameters.encodeUrl().getBytes("UTF-8"));
                        dataOutputStream2.flush();
                        dataOutputStream2.close();
                    }
                }
                int responseCode = httpURLConnectionCreateConnect.getResponseCode();
                if (responseCode != 200) {
                    throw new b(readConnectResponse(httpURLConnectionCreateConnect, true), responseCode);
                }
                String connectResponse = readConnectResponse(httpURLConnectionCreateConnect, false);
                if (httpURLConnectionCreateConnect != null) {
                    httpURLConnectionCreateConnect.disconnect();
                }
                return connectResponse;
            } catch (IOException e) {
                e.printStackTrace();
                throw new a(e);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static String readConnectResponse(HttpURLConnection httpURLConnection, boolean z) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        InputStream inputStream;
        InputStream inputStream2 = null;
        String str = null;
        inputStream2 = null;
        try {
            byte[] bArr = new byte[8192];
            if (z) {
                inputStream = httpURLConnection.getErrorStream();
            } else {
                inputStream = httpURLConnection.getInputStream();
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                if (inputStream != null) {
                    while (true) {
                        try {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        } catch (IOException e2) {
                            e = e2;
                            inputStream2 = inputStream;
                            try {
                                throw new a(e);
                            } catch (Throwable th) {
                                th = th;
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception unused) {
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th;
                                    } catch (Exception unused2) {
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            inputStream2 = inputStream;
                            th = th2;
                            if (inputStream2 != null) {
                                inputStream2.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                                throw th;
                            }
                            throw th;
                        }
                    }
                    str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                try {
                    byteArrayOutputStream.close();
                } catch (Exception unused4) {
                }
                return str;
            } catch (IOException e3) {
                e = e3;
                byteArrayOutputStream = null;
            } catch (Throwable th3) {
                inputStream2 = inputStream;
                th = th3;
                byteArrayOutputStream = null;
            }
        } catch (IOException e4) {
            e = e4;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
    }

    private static void setHttpCommonParam(Context context, WeiboParameters weiboParameters) {
        String strJ = "";
        if (!TextUtils.isEmpty(weiboParameters.getAppKey())) {
            strJ = k.J(context, weiboParameters.getAppKey());
            if (!TextUtils.isEmpty(strJ)) {
                weiboParameters.put("aid", strJ);
            }
        }
        String timestamp = getTimestamp();
        weiboParameters.put("oauth_timestamp", timestamp);
        String str = "";
        Object obj = weiboParameters.get("access_token");
        Object obj2 = weiboParameters.get("refresh_token");
        Object obj3 = weiboParameters.get("phone");
        if (obj != null && (obj instanceof String)) {
            str = (String) obj;
        } else if (obj2 != null && (obj2 instanceof String)) {
            str = (String) obj2;
        } else if (obj3 != null && (obj3 instanceof String)) {
            str = (String) obj3;
        }
        weiboParameters.put("oauth_sign", getOauthSign(context, strJ, str, weiboParameters.getAppKey(), timestamp));
    }

    public static String openRedirectUrl4LocationUri(Context context, String str, String str2, WeiboParameters weiboParameters) {
        HttpURLConnection httpURLConnectionCreateConnect;
        if (str2.equals("GET")) {
            if (str.endsWith("?")) {
                str = str + weiboParameters.encodeUrl();
            } else {
                str = str + "?" + weiboParameters.encodeUrl();
            }
            httpURLConnectionCreateConnect = ConnectionFactory.createConnect(str, context);
        } else {
            httpURLConnectionCreateConnect = ConnectionFactory.createConnect(str, context);
        }
        try {
            httpURLConnectionCreateConnect.setInstanceFollowRedirects(false);
            httpURLConnectionCreateConnect.connect();
            int responseCode = httpURLConnectionCreateConnect.getResponseCode();
            if (responseCode != 302 && responseCode != 301) {
                return responseCode == 200 ? str : "";
            }
            return httpURLConnectionCreateConnect.getHeaderField("Location");
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized String downloadFile(Context context, String str, String str2, String str3) throws a {
        long length;
        long contentLength;
        InputStream inputStream;
        RandomAccessFile randomAccessFile;
        byte[] bArr;
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str3);
        if (file2.exists()) {
            return file2.getPath();
        }
        if (!URLUtil.isValidUrl(str)) {
            return "";
        }
        File file3 = new File(str2, str3 + "_temp");
        HttpURLConnection httpURLConnectionCreateConnect = ConnectionFactory.createConnect(str, context);
        httpURLConnectionCreateConnect.setConnectTimeout(300000);
        httpURLConnectionCreateConnect.setReadTimeout(300000);
        try {
            try {
                httpURLConnectionCreateConnect.setRequestMethod("GET");
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    randomAccessFile.write(bArr, 0, i);
                }
            } catch (Exception unused) {
            }
            if (file3.exists()) {
                length = file3.length();
            } else {
                file3.createNewFile();
                length = 0;
            }
            httpURLConnectionCreateConnect.setRequestProperty("RANGE", "bytes=" + length);
            int responseCode = httpURLConnectionCreateConnect.getResponseCode();
            if (responseCode == 206) {
                contentLength = 0;
            } else if (responseCode == 200) {
                contentLength = httpURLConnectionCreateConnect.getContentLength();
            } else {
                throw new b(readConnectResponse(httpURLConnectionCreateConnect, true), responseCode);
            }
            inputStream = httpURLConnectionCreateConnect.getInputStream();
            randomAccessFile = new RandomAccessFile(file3, "rw");
            randomAccessFile.seek(0L);
            bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
            randomAccessFile.close();
            inputStream.close();
            if (contentLength != 0 && file3.length() >= contentLength) {
                file3.renameTo(file2);
                return file2.getPath();
            }
            file3.delete();
        } catch (Exception unused2) {
        }
        return "";
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void buildParams(OutputStream outputStream, WeiboParameters weiboParameters) throws a {
        try {
            Set<String> setKeySet = weiboParameters.keySet();
            for (String str : setKeySet) {
                if (weiboParameters.get(str) instanceof String) {
                    StringBuilder sb = new StringBuilder(100);
                    sb.setLength(0);
                    sb.append(MP_BOUNDARY);
                    sb.append("\r\n");
                    sb.append("content-disposition: form-data; name=\"");
                    sb.append(str);
                    sb.append("\"\r\n\r\n");
                    sb.append(weiboParameters.get(str));
                    sb.append("\r\n");
                    outputStream.write(sb.toString().getBytes());
                }
            }
            for (String str2 : setKeySet) {
                Object obj = weiboParameters.get(str2);
                if (obj instanceof Bitmap) {
                    outputStream.write((MP_BOUNDARY + "\r\ncontent-disposition: form-data; name=\"" + str2 + "\"; filename=\"file\"\r\nContent-Type: application/octet-stream; charset=utf-8\r\n\r\n").getBytes());
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    outputStream.write(byteArrayOutputStream.toByteArray());
                    outputStream.write("\r\n".getBytes());
                } else if (obj instanceof ByteArrayOutputStream) {
                    outputStream.write((MP_BOUNDARY + "\r\ncontent-disposition: form-data; name=\"" + str2 + "\"; filename=\"file\"\r\nContent-Type: application/octet-stream; charset=utf-8\r\n\r\n").getBytes());
                    ByteArrayOutputStream byteArrayOutputStream2 = (ByteArrayOutputStream) obj;
                    outputStream.write(byteArrayOutputStream2.toByteArray());
                    outputStream.write("\r\n".getBytes());
                    byteArrayOutputStream2.close();
                }
            }
            outputStream.write(("\r\n" + END_MP_BOUNDARY).getBytes());
        } catch (IOException e) {
            throw new a(e);
        }
    }

    public static String getBoundry() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 1; i < 12; i++) {
            long jCurrentTimeMillis = System.currentTimeMillis() + ((long) i);
            long j = jCurrentTimeMillis % 3;
            if (j == 0) {
                stringBuffer.append(((char) jCurrentTimeMillis) % '\t');
            } else if (j == 1) {
                stringBuffer.append((char) ((jCurrentTimeMillis % 26) + 65));
            } else {
                stringBuffer.append((char) ((jCurrentTimeMillis % 26) + 97));
            }
        }
        return stringBuffer.toString();
    }

    private static String getTimestamp() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }

    public static String getOauthSign(Context context, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder("");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(str3);
        }
        return calcOauthSignNative(context, sb.toString(), str4);
    }
}
