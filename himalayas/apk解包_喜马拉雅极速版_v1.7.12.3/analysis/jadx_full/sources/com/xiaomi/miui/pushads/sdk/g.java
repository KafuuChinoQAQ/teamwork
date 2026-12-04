package com.xiaomi.miui.pushads.sdk;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f4475a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private StringBuilder f106a;

    public void a() {
        try {
            FileWriter fileWriter = new FileWriter(this.f4475a, true);
            fileWriter.write(this.f106a.toString());
            fileWriter.flush();
            fileWriter.close();
            this.f106a.delete(0, this.f106a.length());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void a(String str, long j, int i) {
        this.f106a.append(str + "\t" + j + "\t" + i);
        this.f106a.append("\r\n");
    }
}
