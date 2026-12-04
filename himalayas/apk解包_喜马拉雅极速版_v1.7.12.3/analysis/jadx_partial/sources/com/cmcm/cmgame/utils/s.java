package com.cmcm.cmgame.utils;

import android.content.Context;
import android.os.Environment;
import com.tencent.smtt.sdk.TbsReaderView;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static final s aPx = new s();

    private s() {
    }

    public final File a(Context context) {
        if (context == null) {
            return null;
        }
        File externalFilesDir = context.getExternalFilesDir(null);
        return (externalFilesDir == null || !a.b.b.c.m(Environment.getExternalStorageState(), "mounted")) ? context.getFilesDir() : externalFilesDir;
    }

    public final void a(String str, String str2) {
        a.b.b.c.i(str, TbsReaderView.KEY_FILE_PATH);
        a.b.b.c.i(str2, "content");
        FileWriter fileWriter = (FileWriter) null;
        try {
            FileWriter fileWriter2 = new FileWriter(str);
            try {
                fileWriter2.write(str2);
                fileWriter2.close();
            } catch (IOException unused) {
                fileWriter = fileWriter2;
                if (fileWriter != null) {
                    try {
                        fileWriter.close();
                    } catch (Exception unused2) {
                    }
                }
            }
        } catch (IOException unused3) {
        }
    }

    public final String a(String str) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        Exception e;
        a.b.b.c.i(str, TbsReaderView.KEY_FILE_PATH);
        try {
            FileReader fileReader = new FileReader(str);
            BufferedReader bufferedReader2 = (BufferedReader) null;
            try {
                bufferedReader = new BufferedReader(fileReader);
                try {
                    try {
                        String str2 = "";
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            str2 = str2 + line;
                        }
                        x.a(fileReader);
                        x.a(bufferedReader);
                        return str2;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        x.a(fileReader);
                        x.a(bufferedReader);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    x.a(fileReader);
                    x.a(bufferedReader);
                    throw th;
                }
            } catch (Exception e3) {
                bufferedReader = bufferedReader2;
                e = e3;
            } catch (Throwable th3) {
                bufferedReader = bufferedReader2;
                th = th3;
                x.a(fileReader);
                x.a(bufferedReader);
                throw th;
            }
        } catch (FileNotFoundException unused) {
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }
}
