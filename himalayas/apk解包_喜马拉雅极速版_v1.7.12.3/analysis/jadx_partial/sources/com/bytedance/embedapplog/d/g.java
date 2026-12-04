package com.bytedance.embedapplog.d;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.util.TTEncryptUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.tencent.smtt.utils.TbsLog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g extends a {
    private JSONArray aEr;
    private JSONArray aEs;
    private f aEt;
    private JSONArray aEu;
    private j aEv;
    private JSONObject aEw;
    private JSONArray aEx;
    public byte[] h;
    int i;
    public int j;

    @Override // com.bytedance.embedapplog.d.a
    @NonNull
    String d() {
        return "pack";
    }

    void a(long j, JSONObject jSONObject, f fVar, j jVar, JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, JSONArray jSONArray4) {
        this.f1223a = j;
        this.aEw = jSONObject;
        this.aEt = fVar;
        this.aEv = jVar;
        if ("baseChina".contains("Base") || "baseChina".contains("base")) {
            this.aEu = null;
        } else {
            this.aEu = jSONArray;
        }
        this.aEr = jSONArray2;
        this.aEs = jSONArray3;
        this.aEx = jSONArray4;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected String[] a() {
        return new String[]{"local_time_ms", "integer", "_data", "blob", "_fail", "integer", "_full", "integer"};
    }

    @Override // com.bytedance.embedapplog.d.a
    @NonNull
    public a g(@NonNull Cursor cursor) {
        this.f1223a = cursor.getLong(0);
        this.h = cursor.getBlob(1);
        this.i = cursor.getInt(2);
        this.aEw = null;
        this.aEt = null;
        this.aEv = null;
        this.aEu = null;
        this.aEr = null;
        this.aEs = null;
        this.aEx = null;
        return this;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("_data", AppLog.toEncryptByte(f().toString()));
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String i() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        InputStream byteArrayInputStream;
        InputStream inputStream2 = null;
        try {
            if (AppLog.getEncryptAndCompress()) {
                this.h = TTEncryptUtils.b(this.h, this.h.length);
                byteArrayInputStream = new GZIPInputStream(new ByteArrayInputStream(this.h));
            } else {
                byteArrayInputStream = new ByteArrayInputStream(this.h);
            }
            try {
                byte[] bArr = new byte[8192];
                byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int i = byteArrayInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    } catch (IOException e) {
                        e = e;
                        IOException iOException = e;
                        inputStream = byteArrayInputStream;
                        e = iOException;
                        try {
                            e.printStackTrace();
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            inputStream2 = inputStream;
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Exception unused3) {
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                    throw th;
                                } catch (Exception unused4) {
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        InputStream inputStream3 = byteArrayInputStream;
                        th = th2;
                        inputStream2 = inputStream3;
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
                String string = byteArrayOutputStream.toString();
                try {
                    byteArrayInputStream.close();
                } catch (Exception unused5) {
                }
                try {
                    byteArrayOutputStream.close();
                } catch (Exception unused6) {
                }
                return string;
            } catch (IOException e2) {
                e = e2;
                byteArrayOutputStream = null;
            } catch (Throwable th3) {
                byteArrayOutputStream = null;
                inputStream2 = byteArrayInputStream;
                th = th3;
            }
        } catch (IOException e3) {
            e = e3;
            inputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull JSONObject jSONObject) {
        com.bytedance.embedapplog.util.h.a(null);
    }

    @Override // com.bytedance.embedapplog.d.a
    protected JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put("header", this.aEw);
        jSONObject.put("time_sync", com.bytedance.embedapplog.c.a.f1218a);
        if (this.aEt != null) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.aEt.f());
            jSONObject.put("launch", jSONArray);
        }
        j jVar = this.aEv;
        if (jVar != null) {
            JSONObject jSONObjectF = jVar.f();
            JSONArray jSONArray2 = this.aEu;
            int length = jSONArray2 != null ? jSONArray2.length() : 0;
            JSONArray jSONArray3 = new JSONArray();
            for (int i = 0; i < length; i++) {
                JSONArray jSONArray4 = new JSONArray();
                JSONObject jSONObject2 = new JSONObject(new JSONObject(this.aEu.optString(i)).optString(CommandMessage.PARAMS));
                jSONArray4.put(0, jSONObject2.optString("page_key", ""));
                jSONArray4.put(1, (jSONObject2.optInt("duration", 0) + TbsLog.TBSLOG_CODE_SDK_INIT) / 1000);
                jSONArray3.put(jSONArray4);
            }
            if (length > 0) {
                jSONObjectF.put("activites", jSONArray3);
            }
            JSONArray jSONArray5 = new JSONArray();
            jSONArray5.put(jSONObjectF);
            jSONObject.put("terminate", jSONArray5);
        }
        JSONArray jSONArray6 = this.aEr;
        int length2 = jSONArray6 != null ? jSONArray6.length() : 0;
        if (length2 > 0) {
            jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT, this.aEr);
        }
        JSONArray jSONArray7 = this.aEu;
        int length3 = jSONArray7 != null ? jSONArray7.length() : 0;
        if (this.aEs == null) {
            this.aEs = this.aEu;
        } else if (length3 > 0) {
            for (int i2 = 0; i2 < length3; i2++) {
                this.aEs.put(this.aEu.get(i2));
            }
        }
        JSONArray jSONArray8 = this.aEs;
        int length4 = jSONArray8 != null ? jSONArray8.length() : 0;
        if (length4 > 0) {
            jSONObject.put("event_v3", this.aEs);
        }
        JSONArray jSONArray9 = this.aEx;
        int length5 = jSONArray9 != null ? jSONArray9.length() : 0;
        if (length5 > 0) {
            jSONObject.put("log_data", this.aEx);
        }
        StringBuilder sb = new StringBuilder("wP {");
        Object obj = this.aEt;
        if (obj == null) {
            obj = "la";
        }
        sb.append(obj);
        sb.append(", ");
        Object obj2 = this.aEv;
        if (obj2 == null) {
            obj2 = "te";
        }
        sb.append(obj2);
        sb.append(", p: ");
        sb.append(length3);
        sb.append(", v1: ");
        sb.append(length2);
        sb.append(", v3: ");
        sb.append(length4);
        sb.append("}");
        sb.append(", m: ");
        sb.append(length5);
        sb.append("}");
        com.bytedance.embedapplog.util.h.d(sb.toString(), null);
        return jSONObject;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected a r(@NonNull JSONObject jSONObject) {
        com.bytedance.embedapplog.util.h.a(null);
        return null;
    }
}
