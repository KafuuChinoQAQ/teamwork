package com.ximalaya.ting.android.player;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.UUID;
import okhttp3.ac;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private String cTF;
    private long cUj;
    private int cUk;
    public volatile boolean cUl;
    private int cUm;
    private String cUn;
    public volatile BitSet cUo;
    public volatile ArrayList<Integer> cUp;
    public volatile ArrayList<Integer> cUq;
    public volatile int statusCode;
    private String url;

    private boolean aqp() throws Throwable {
        File file = new File(v.cVx);
        if (file.exists() || file.mkdirs()) {
            return true;
        }
        m.f("dl_mp3", "目录不存在，创建失败！" + v.cVx);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0129  */
    /* JADX WARN: Code duplicated, block: B:47:0x012e  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public f(String str, String str2) throws Throwable {
        DataInputStream dataInputStream;
        FileInputStream fileInputStream;
        this.cUl = false;
        m.f("dl_mp3", "======================FileDesc Constructor()");
        this.cTF = str;
        this.url = str2;
        aqp();
        String strMa = n.ma(str2);
        String str3 = str + "/" + strMa + ".index";
        File file = new File(str3);
        File file2 = new File(str + "/" + strMa + ".chunk");
        if (file.exists() != file2.exists()) {
            file.delete();
            file2.delete();
        }
        if (!file.exists()) {
            aY(str, str2);
            return;
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str3);
            try {
                dataInputStream = new DataInputStream(fileInputStream);
                try {
                    String utf = dataInputStream.readUTF();
                    if (utf != null && n.ma(utf).equals(n.ma(str2))) {
                        this.cUj = dataInputStream.readLong();
                        this.cUn = dataInputStream.readUTF();
                        int iCeil = (int) Math.ceil(this.cUj / 65536.0f);
                        m.f("dl_mp3", "calc002==comChunkNum==:" + this.cUj + ", " + iCeil);
                        this.cUk = iCeil;
                        this.cUm = dataInputStream.readInt();
                        ArrayList<Integer> arrayList = new ArrayList<>();
                        for (int i = 0; i < this.cUm; i++) {
                            arrayList.add(Integer.valueOf(dataInputStream.readInt()));
                        }
                        if (this.cUk > 0) {
                            this.cUl = true;
                            d(arrayList, iCeil);
                        }
                        fileInputStream.close();
                        dataInputStream.close();
                        return;
                    }
                    file.delete();
                    file2.delete();
                    aY(str, str2);
                    fileInputStream.close();
                    dataInputStream.close();
                } catch (Exception unused) {
                    fileInputStream2 = fileInputStream;
                    try {
                        file.delete();
                        file2.delete();
                        aY(str, str2);
                        if (fileInputStream2 != null) {
                            fileInputStream2.close();
                        }
                        if (dataInputStream == null) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (dataInputStream != null) {
                            dataInputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (dataInputStream != null) {
                        dataInputStream.close();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                dataInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                dataInputStream = null;
            }
        } catch (Exception unused3) {
            dataInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            dataInputStream = null;
            fileInputStream = null;
        }
    }

    public void aY(String str, String str2) throws Throwable {
        int i;
        ac acVarA;
        String string = UUID.randomUUID().toString();
        int i2 = 3;
        while (true) {
            i2--;
            if (i2 <= 0) {
                break;
            }
            com.ximalaya.ting.android.player.a.a aVar = new com.ximalaya.ting.android.player.a.a();
            ac acVar = null;
            string = null;
            String string2 = null;
            try {
                try {
                    String[] strArr = {str2};
                    String host = TextUtils.isEmpty(str2) ? "" : Uri.parse(str2).getHost();
                    aVar.mn(str2);
                    aVar.mo(com.ximalaya.ting.android.player.a.d.co(str2));
                    aVar.mu(string);
                    aVar.setCdnDomain(host);
                    acVarA = p.a(strArr, null, 1, false, "HEAD");
                    try {
                        str2 = strArr[0];
                        if (acVarA == null) {
                            if (acVarA != null) {
                                acVarA.close();
                            }
                            if (!this.cUl && !TextUtils.isEmpty(aVar.ard()) && !TextUtils.isEmpty(aVar.arc())) {
                                com.ximalaya.ting.android.player.a.d.a(aVar, com.ximalaya.ting.android.player.a.d.arh());
                            }
                        } else {
                            aVar.setType("play_head_fail");
                            if (acVarA.aCa() != null && acVarA.aCa().aBA() != null) {
                                string2 = acVarA.aCa().aBA().toString();
                            }
                            aVar.mn(string2);
                            aVar.mo(com.ximalaya.ting.android.player.a.d.co(string2));
                            this.statusCode = acVarA.aDD();
                            aVar.mt(acVarA.ov("via"));
                            aVar.ms(this.statusCode + "");
                            if (this.statusCode >= 400) {
                                m.w("dl_mp3", "Error response code for get head for url: " + str2 + ",status code is: " + this.statusCode + " in handler thread");
                                throw new IOException("http response status code is: " + this.statusCode);
                            }
                            this.cUl = true;
                            try {
                                this.cUj = Long.parseLong(acVarA.ov("content-length"));
                            } catch (NumberFormatException e) {
                                e.printStackTrace();
                            }
                            aVar.bo(this.cUj);
                            m.f("dl_mp3", "conn.getContentLength():" + this.cUj);
                            if (this.cUj <= 0) {
                                aVar.mr("cdn_unknown_exception");
                                aVar.mq("head request comFileLen<=0");
                                this.cUl = false;
                            }
                            this.cUn = acVarA.ov("ETag");
                            if (this.cUl) {
                                if (acVarA != null) {
                                    acVarA.close();
                                }
                                if (!this.cUl && !TextUtils.isEmpty(aVar.ard()) && !TextUtils.isEmpty(aVar.arc())) {
                                    com.ximalaya.ting.android.player.a.d.a(aVar, com.ximalaya.ting.android.player.a.d.arh());
                                    break;
                                } else {
                                    break;
                                    break;
                                    break;
                                }
                            }
                            if (acVarA != null) {
                                acVarA.close();
                            }
                            if (!this.cUl && !TextUtils.isEmpty(aVar.ard()) && !TextUtils.isEmpty(aVar.arc())) {
                            }
                            com.ximalaya.ting.android.player.a.d.a(aVar, com.ximalaya.ting.android.player.a.d.arh());
                        }
                    } catch (Exception e2) {
                        e = e2;
                        acVar = acVarA;
                        this.cUl = false;
                        aVar.mr("cdn_io_exception");
                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(e));
                        aVar.mk("failed");
                        m.f(XMediaplayerJNI.ckV, "initFileDescFormNet Exception:" + e.toString());
                        if (acVar != null) {
                            acVar.close();
                        }
                        if (!this.cUl && !TextUtils.isEmpty(aVar.ard()) && !TextUtils.isEmpty(aVar.arc())) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (acVarA != null) {
                            acVarA.close();
                        }
                        if (!this.cUl && !TextUtils.isEmpty(aVar.ard()) && !TextUtils.isEmpty(aVar.arc())) {
                            com.ximalaya.ting.android.player.a.d.a(aVar, com.ximalaya.ting.android.player.a.d.arh());
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
                acVarA = null;
            }
        }
        if (!this.cUl) {
            m.f("dl_mp3", "valid0:" + this.cUl + "comFileLen:" + this.cUj + "statusCode:" + this.statusCode);
            return;
        }
        m.f("dl_mp3", "valid1:" + this.cUl + "comFileLen:" + this.cUj + "statusCode:" + this.statusCode);
        this.cUk = (int) Math.ceil((double) (((float) this.cUj) / 65536.0f));
        m.f("dl_mp3", "calc001==comFileLen==:" + this.cUj + ",comChunkNum:" + this.cUk + "statusCode:" + this.statusCode);
        this.cUm = 0;
        this.cUo = new BitSet(this.cUk);
        int i3 = this.cUk;
        if (i3 <= 0) {
            this.cUl = false;
            this.statusCode = TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH;
            return;
        }
        this.cUp = new ArrayList<>(i3);
        for (i = 0; i < this.cUk; i++) {
            this.cUp.add(i, -1);
        }
        this.cUq = new ArrayList<>();
        this.url = str2;
        aZ(str, n.ma(str2));
        this.cUl = true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        String url = getUrl();
        if (url == null) {
            return false;
        }
        return url.equals(fVar.getUrl());
    }

    public int aqq() {
        return this.cUk;
    }

    public int aqr() {
        return (int) this.cUj;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    private void d(ArrayList<Integer> arrayList, int i) {
        this.cUo = new BitSet(i);
        this.cUp = new ArrayList<>(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.cUp.add(i2, -1);
        }
        this.cUq = arrayList;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.cUo.set(arrayList.get(i3).intValue());
            this.cUp.set(arrayList.get(i3).intValue(), Integer.valueOf(i3));
        }
    }

    public synchronized boolean mH(int i) {
        boolean z;
        z = false;
        if (this.cUo != null && i >= 0 && i < this.cUo.length()) {
            z = this.cUo.get(i);
        }
        return z;
    }

    public boolean isValid() {
        return this.cUl && this.cUk > 0;
    }

    public synchronized void aZ(String str, String str2) {
        m.f("dl_mp3", "saveDescHeadToDisk(" + str + ", " + str2 + ", " + this.cUj + ")");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str + "/" + str2 + ".index", false);
            DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
            dataOutputStream.writeUTF(this.url);
            dataOutputStream.writeLong(this.cUj);
            dataOutputStream.writeUTF(this.cUn == null ? "" : this.cUn);
            dataOutputStream.writeInt(0);
            dataOutputStream.flush();
            dataOutputStream.close();
            fileOutputStream.close();
        } catch (Exception e) {
            m.f("dl_mp3", "exception: saveDescHeadToDisk" + e.getMessage());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized boolean ba(String str, String str2) {
        String str3;
        m.f("dl_mp3", "======================saveDescToDisk(" + str + ", " + str2 + ")");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str + "/" + str2 + ".index", false);
            DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
            dataOutputStream.writeUTF(this.url);
            dataOutputStream.writeLong(this.cUj);
            if (this.cUn == null) {
                str3 = "\"\"";
            } else {
                str3 = "\"" + this.cUn + "\"";
            }
            dataOutputStream.writeUTF(str3);
            dataOutputStream.writeInt(this.cUm);
            Iterator<Integer> it = this.cUq.iterator();
            while (it.hasNext()) {
                dataOutputStream.writeInt(it.next().intValue());
            }
            dataOutputStream.flush();
            dataOutputStream.close();
            fileOutputStream.close();
        } catch (Exception unused) {
            return false;
        }
        return true;
    }

    public synchronized void update(int i) {
        if (this.cUo == null) {
            return;
        }
        int size = this.cUq.size();
        this.cUo.set(i);
        this.cUp.set(i, Integer.valueOf(size));
        this.cUq.add(Integer.valueOf(i));
        this.cUm++;
        ba(this.cTF, n.ma(this.url));
    }

    public synchronized int aqs() {
        if (this.cUq == null) {
            return 0;
        }
        return this.cUq.size();
    }
}
