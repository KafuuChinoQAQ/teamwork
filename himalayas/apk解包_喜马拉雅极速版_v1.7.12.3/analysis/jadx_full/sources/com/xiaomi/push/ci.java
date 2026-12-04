package com.xiaomi.push;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class ci {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f4555a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private StringBuilder f205a;

    public void a() {
        try {
            FileWriter fileWriter = new FileWriter(this.f4555a, true);
            fileWriter.write(this.f205a.toString());
            fileWriter.flush();
            fileWriter.close();
            this.f205a.delete(0, this.f205a.length());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void a(ch chVar) {
        this.f205a.append(chVar.f4553a + "\t");
        this.f205a.append(chVar.f204a + "\t" + chVar.f4554b);
        this.f205a.append("\r\n");
    }
}
