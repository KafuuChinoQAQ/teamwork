package com.bytedance.tea.crash.upload;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2408a = "AAA" + System.currentTimeMillis() + "AAA";
    private HttpURLConnection aHs;
    private DataOutputStream aHt;
    private GZIPOutputStream aHu;
    private String c;
    private boolean d;

    e(String str, String str2, boolean z) throws IOException {
        this.c = str2;
        this.d = z;
        this.aHs = (HttpURLConnection) new URL(str).openConnection();
        this.aHs.setUseCaches(false);
        this.aHs.setDoOutput(true);
        this.aHs.setDoInput(true);
        this.aHs.setRequestMethod("POST");
        this.aHs.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + this.f2408a);
        if (z) {
            this.aHs.setRequestProperty("Content-Encoding", "gzip");
            this.aHu = new GZIPOutputStream(this.aHs.getOutputStream());
        } else {
            this.aHt = new DataOutputStream(this.aHs.getOutputStream());
        }
    }

    public void a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.f2408a);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"");
        sb.append("\r\n");
        sb.append("Content-Type: text/plain; charset=");
        sb.append(this.c);
        sb.append("\r\n");
        sb.append("\r\n");
        sb.append(str2);
        sb.append("\r\n");
        try {
            if (this.d) {
                this.aHu.write(sb.toString().getBytes());
            } else {
                this.aHt.write(sb.toString().getBytes());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void a(String str, File file) throws IOException {
        String name = file.getName();
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.f2408a);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(name);
        sb.append("\"");
        sb.append("\r\n");
        sb.append("Content-Transfer-Encoding: binary");
        sb.append("\r\n");
        sb.append("\r\n");
        if (this.d) {
            this.aHu.write(sb.toString().getBytes());
        } else {
            this.aHt.write(sb.toString().getBytes());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[8192];
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i == -1) {
                break;
            } else if (this.d) {
                this.aHu.write(bArr, 0, i);
            } else {
                this.aHt.write(bArr, 0, i);
            }
        }
        fileInputStream.close();
        if (this.d) {
            this.aHu.write("\r\n".getBytes());
        } else {
            this.aHt.write(sb.toString().getBytes());
            this.aHt.flush();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String a() throws IOException {
        ArrayList arrayList = new ArrayList();
        byte[] bytes = ("\r\n--" + this.f2408a + "--\r\n").getBytes();
        if (this.d) {
            this.aHu.write(bytes);
            this.aHu.finish();
            this.aHu.close();
        } else {
            this.aHt.write(bytes);
            this.aHt.flush();
            this.aHt.close();
        }
        int responseCode = this.aHs.getResponseCode();
        if (responseCode == 200) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.aHs.getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                arrayList.add(line);
            }
            bufferedReader.close();
            this.aHs.disconnect();
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            return sb.toString();
        }
        throw new IOException("Server returned non-OK status: " + responseCode);
    }
}
