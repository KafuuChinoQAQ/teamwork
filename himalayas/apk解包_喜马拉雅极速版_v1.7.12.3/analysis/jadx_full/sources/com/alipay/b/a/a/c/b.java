package com.alipay.b.a.a.c;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f1116a;
    private com.alipay.b.a.a.e.b.a aCP;

    public b(String str, com.alipay.b.a.a.e.b.a aVar) {
        this.f1116a = null;
        this.aCP = null;
        this.f1116a = new File(str);
        this.aCP = aVar;
    }

    private static String a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "id");
            jSONObject.put("error", str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void b() {
        if (this.f1116a == null) {
            return;
        }
        if (this.f1116a.exists() && this.f1116a.isDirectory() && this.f1116a.list().length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : this.f1116a.list()) {
                arrayList.add(str);
            }
            Collections.sort(arrayList);
            String str2 = (String) arrayList.get(arrayList.size() - 1);
            int size = arrayList.size();
            if (str2.equals(new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log")) {
                if (arrayList.size() < 2) {
                    return;
                }
                str2 = (String) arrayList.get(arrayList.size() - 2);
                size--;
            }
            if (!this.aCP.a(a(com.alipay.b.a.a.a.b.a(this.f1116a.getAbsolutePath(), str2)))) {
                size--;
            }
            for (int i = 0; i < size; i++) {
                new File(this.f1116a, (String) arrayList.get(i)).delete();
            }
        }
    }

    public final void a() {
        new Thread(new c(this)).start();
    }
}
