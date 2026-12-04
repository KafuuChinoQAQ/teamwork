package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f4960a = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f967a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private RandomAccessFile f968a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f969a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private FileLock f970a;

    private u(Context context) {
        this.f967a = context;
    }

    public static u a(Context context, File file) throws IOException {
        com.xiaomi.channel.commonutils.logger.b.c("Locking: " + file.getAbsolutePath());
        String str = file.getAbsolutePath() + ".LOCK";
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        if (!f4960a.add(str)) {
            throw new IOException("abtain lock failure");
        }
        u uVar = new u(context);
        uVar.f969a = str;
        try {
            uVar.f968a = new RandomAccessFile(file2, "rw");
            uVar.f970a = uVar.f968a.getChannel().lock();
            com.xiaomi.channel.commonutils.logger.b.c("Locked: " + str + " :" + uVar.f970a);
            return uVar;
        } finally {
            if (uVar.f970a == null) {
                RandomAccessFile randomAccessFile = uVar.f968a;
                if (randomAccessFile != null) {
                    y.a(randomAccessFile);
                }
                f4960a.remove(uVar.f969a);
            }
        }
    }

    public void a() {
        com.xiaomi.channel.commonutils.logger.b.c("unLock: " + this.f970a);
        FileLock fileLock = this.f970a;
        if (fileLock != null && fileLock.isValid()) {
            try {
                this.f970a.release();
            } catch (IOException unused) {
            }
            this.f970a = null;
        }
        RandomAccessFile randomAccessFile = this.f968a;
        if (randomAccessFile != null) {
            y.a(randomAccessFile);
        }
        f4960a.remove(this.f969a);
    }
}
