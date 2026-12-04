package com.ximalaya.ting.android.hybridview.a.b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.component.DebugComponent;
import com.ximalaya.ting.android.hybridview.component.PresetComponent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private File cGj;
    private com.ximalaya.ting.android.hybridview.a.b cGk;
    private Context context;

    public a(Context context, com.ximalaya.ting.android.hybridview.a.b bVar) {
        this.context = context;
        this.cGj = new File(context.getFileStreamPath("tmp").getAbsolutePath());
        this.cGk = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d2 A[Catch: all -> 0x021a, Exception -> 0x021c, TRY_LEAVE, TryCatch #1 {Exception -> 0x021c, blocks: (B:33:0x00be, B:35:0x00d2, B:38:0x0110, B:40:0x0121, B:42:0x014a, B:45:0x01a8, B:46:0x01cf), top: B:64:0x00be, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0110 A[Catch: all -> 0x021a, Exception -> 0x021c, TRY_ENTER, TryCatch #1 {Exception -> 0x021c, blocks: (B:33:0x00be, B:35:0x00d2, B:38:0x0110, B:40:0x0121, B:42:0x014a, B:45:0x01a8, B:46:0x01cf), top: B:64:0x00be, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0121 A[Catch: all -> 0x021a, Exception -> 0x021c, TryCatch #1 {Exception -> 0x021c, blocks: (B:33:0x00be, B:35:0x00d2, B:38:0x0110, B:40:0x0121, B:42:0x014a, B:45:0x01a8, B:46:0x01cf), top: B:64:0x00be, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x014a A[Catch: all -> 0x021a, Exception -> 0x021c, TRY_LEAVE, TryCatch #1 {Exception -> 0x021c, blocks: (B:33:0x00be, B:35:0x00d2, B:38:0x0110, B:40:0x0121, B:42:0x014a, B:45:0x01a8, B:46:0x01cf), top: B:64:0x00be, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x01a8 A[Catch: all -> 0x021a, Exception -> 0x021c, TRY_ENTER, TryCatch #1 {Exception -> 0x021c, blocks: (B:33:0x00be, B:35:0x00d2, B:38:0x0110, B:40:0x0121, B:42:0x014a, B:45:0x01a8, B:46:0x01cf), top: B:64:0x00be, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x01cf A[Catch: all -> 0x021a, Exception -> 0x021c, TRY_LEAVE, TryCatch #1 {Exception -> 0x021c, blocks: (B:33:0x00be, B:35:0x00d2, B:38:0x0110, B:40:0x0121, B:42:0x014a, B:45:0x01a8, B:46:0x01cf), top: B:64:0x00be, outer: #4 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x0121, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x014a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x01a8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x01cf, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public File a(PresetComponent presetComponent) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStreamOpen;
        String str;
        StringBuilder sb;
        if (presetComponent == null) {
            throw new IllegalArgumentException();
        }
        long jNanoTime = System.nanoTime();
        String[] strArrAke = presetComponent.ake();
        if (strArrAke != null && strArrAke.length > 0) {
            String id = presetComponent.getID();
            String version = presetComponent.getVersion();
            File file = new File(this.cGj, id + "." + Integer.toHexString(new Random(System.currentTimeMillis()).nextInt(61440) + Message.MESSAGE_BASE));
            File fileK = k(presetComponent);
            File fileAG = aG(id, version);
            com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
            fileAG.mkdirs();
            if (fileK.exists()) {
                com.ximalaya.ting.android.hybridview.h.b.x(fileK);
            } else {
                File parentFile = fileK.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
            }
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[Message.MESSAGE_BASE];
                    for (String str2 : strArrAke) {
                        inputStreamOpen = this.context.getAssets().open(str2);
                        try {
                            try {
                                com.ximalaya.ting.android.hybridview.component.a.b.a(inputStreamOpen, fileOutputStream, bArr);
                                fileOutputStream.flush();
                                com.ximalaya.ting.android.hybridview.component.a.b.b(inputStreamOpen);
                            } catch (IOException e) {
                                e = e;
                                com.ximalaya.ting.android.hybridview.h.b.x(file);
                                com.ximalaya.ting.android.hybridview.h.b.x(fileK);
                                com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                                Log.e("comp_assembler", "read big file to temp dir failed", e);
                                com.ximalaya.ting.android.hybridview.component.a.b.b(fileOutputStream);
                                com.ximalaya.ting.android.hybridview.component.a.b.b(inputStreamOpen);
                                try {
                                    com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                                    fileAG.mkdirs();
                                    if (!presetComponent.ajT().equals(com.ximalaya.ting.android.hybridview.h.e.D(file))) {
                                        com.ximalaya.ting.android.hybridview.h.b.x(file);
                                        Log.i("comp_assembler", "delete temp file: " + fileAG.getAbsolutePath());
                                        com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                                        Log.i("comp_assembler", "delete temp file: " + file.getAbsolutePath());
                                        com.ximalaya.ting.android.hybridview.h.b.x(file);
                                        return null;
                                    }
                                    com.ximalaya.ting.android.hybridview.h.l.aO(file.getAbsolutePath(), fileAG.getAbsolutePath());
                                    if (fileAG.renameTo(fileK)) {
                                        Log.i("comp_assembler", "unzip and rename preset comp package: " + id + "(" + version + ") success");
                                        if (presetComponent.ajS()) {
                                            Log.i("comp_assembler", "validate comp package: " + id + "(" + version + ") success");
                                            Log.i("comp_assembler", "delete temp file: " + fileAG.getAbsolutePath());
                                            com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                                            Log.i("comp_assembler", "delete temp file: " + file.getAbsolutePath());
                                            com.ximalaya.ting.android.hybridview.h.b.x(file);
                                            return fileK;
                                        }
                                        Log.w("comp_assembler", "unzip and rename succeed, but validate: " + id + "(" + version + ") failed");
                                        com.ximalaya.ting.android.hybridview.h.b.x(fileK);
                                    } else {
                                        Log.w("comp_assembler", "unzip succeed, but rename comp package: " + id + "(" + version + ") failed");
                                        com.ximalaya.ting.android.hybridview.h.b.x(fileK);
                                    }
                                    Log.i("comp_assembler", "delete temp file: " + fileAG.getAbsolutePath());
                                    com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                                    str = "comp_assembler";
                                    sb = new StringBuilder();
                                    sb.append("delete temp file: ");
                                    sb.append(file.getAbsolutePath());
                                    Log.i(str, sb.toString());
                                    com.ximalaya.ting.android.hybridview.h.b.x(file);
                                    Log.i("comp_assembler", "assemble cost " + ((System.nanoTime() - jNanoTime) / 1000000.0f) + " ms");
                                    return null;
                                } catch (Exception e2) {
                                    com.ximalaya.ting.android.hybridview.h.b.x(fileK);
                                    Log.e("comp_assembler", "unzip failed", e2);
                                    Log.i("comp_assembler", "delete temp file: " + fileAG.getAbsolutePath());
                                    com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                                    str = "comp_assembler";
                                    sb = new StringBuilder();
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            com.ximalaya.ting.android.hybridview.component.a.b.b(fileOutputStream);
                            com.ximalaya.ting.android.hybridview.component.a.b.b(inputStreamOpen);
                            throw th;
                        }
                    }
                    com.ximalaya.ting.android.hybridview.component.a.b.b(fileOutputStream);
                    com.ximalaya.ting.android.hybridview.component.a.b.b(null);
                } catch (IOException e3) {
                    e = e3;
                    inputStreamOpen = null;
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamOpen = null;
                    com.ximalaya.ting.android.hybridview.component.a.b.b(fileOutputStream);
                    com.ximalaya.ting.android.hybridview.component.a.b.b(inputStreamOpen);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                fileOutputStream = null;
                inputStreamOpen = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                inputStreamOpen = null;
            }
            try {
                com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                fileAG.mkdirs();
                if (!presetComponent.ajT().equals(com.ximalaya.ting.android.hybridview.h.e.D(file))) {
                    com.ximalaya.ting.android.hybridview.h.b.x(file);
                    Log.i("comp_assembler", "delete temp file: " + fileAG.getAbsolutePath());
                    com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                    Log.i("comp_assembler", "delete temp file: " + file.getAbsolutePath());
                    com.ximalaya.ting.android.hybridview.h.b.x(file);
                    return null;
                }
                com.ximalaya.ting.android.hybridview.h.l.aO(file.getAbsolutePath(), fileAG.getAbsolutePath());
                if (fileAG.renameTo(fileK)) {
                    Log.i("comp_assembler", "unzip and rename preset comp package: " + id + "(" + version + ") success");
                    if (presetComponent.ajS()) {
                        Log.i("comp_assembler", "validate comp package: " + id + "(" + version + ") success");
                        Log.i("comp_assembler", "delete temp file: " + fileAG.getAbsolutePath());
                        com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                        Log.i("comp_assembler", "delete temp file: " + file.getAbsolutePath());
                        com.ximalaya.ting.android.hybridview.h.b.x(file);
                        return fileK;
                    }
                    Log.w("comp_assembler", "unzip and rename succeed, but validate: " + id + "(" + version + ") failed");
                    com.ximalaya.ting.android.hybridview.h.b.x(fileK);
                } else {
                    Log.w("comp_assembler", "unzip succeed, but rename comp package: " + id + "(" + version + ") failed");
                    com.ximalaya.ting.android.hybridview.h.b.x(fileK);
                }
                Log.i("comp_assembler", "delete temp file: " + fileAG.getAbsolutePath());
                com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                str = "comp_assembler";
                sb = new StringBuilder();
                sb.append("delete temp file: ");
                sb.append(file.getAbsolutePath());
                Log.i(str, sb.toString());
                com.ximalaya.ting.android.hybridview.h.b.x(file);
            } catch (Throwable th4) {
                Log.i("comp_assembler", "delete temp file: " + fileAG.getAbsolutePath());
                com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                Log.i("comp_assembler", "delete temp file: " + file.getAbsolutePath());
                com.ximalaya.ting.android.hybridview.h.b.x(file);
                throw th4;
            }
        }
        Log.i("comp_assembler", "assemble cost " + ((System.nanoTime() - jNanoTime) / 1000000.0f) + " ms");
        return null;
    }

    public boolean b(File file, Component component) throws Exception {
        if (file == null) {
            throw new b(101);
        }
        if (component == null) {
            throw new b(102);
        }
        if (component.ajU()) {
            return c(file, component);
        }
        return d(file, component);
    }

    public synchronized boolean c(File file, Component component) throws IllegalStateException, b, IOException {
        boolean zD;
        if (file == null) {
            throw new b(101);
        }
        if (component == null) {
            throw new b(102);
        }
        if (!component.ajU() || TextUtils.isEmpty(component.ajW())) {
            throw new IllegalArgumentException();
        }
        File fileL = l(component);
        String id = component.getID();
        String version = component.getVersion();
        File fileAG = aG(id, version);
        com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
        fileAG.mkdirs();
        File fileK = k(component);
        if (fileK.exists()) {
            com.ximalaya.ting.android.hybridview.h.b.x(fileK);
        } else {
            File parentFile = fileK.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
        }
        try {
            try {
                zD = com.ximalaya.ting.android.hybridview.h.b.d(fileL, fileAG);
                if (zD) {
                    try {
                        com.ximalaya.ting.android.hybridview.h.l.aO(file.getAbsolutePath(), fileAG.getAbsolutePath());
                        Log.i("comp_assembler", "unzip delta comp package: " + id + "(" + version + ") success");
                        if (fileAG.renameTo(fileK)) {
                            Log.i("comp_assembler", "rename " + fileAG.getAbsolutePath() + " --> " + fileK.getAbsolutePath() + " succeed");
                            zD = component.ajS();
                            if (!zD) {
                                throw new b(106, "config.json miss");
                            }
                        } else {
                            throw new b(111, "rename " + fileAG.getAbsolutePath() + " --> " + fileK.getAbsolutePath() + " failed");
                        }
                    } catch (IOException e) {
                        throw new b(107, e.getMessage());
                    }
                }
                com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
                if (!zD) {
                    com.ximalaya.ting.android.hybridview.h.b.x(fileK);
                }
            } catch (IOException unused) {
                throw new b(105, "delta update:copy failed");
            }
        } catch (Throwable th) {
            com.ximalaya.ting.android.hybridview.h.b.x(fileAG);
            if (0 == 0) {
                com.ximalaya.ting.android.hybridview.h.b.x(fileK);
            }
            throw th;
        }
        return zD;
    }

    public synchronized boolean d(File file, Component component) throws b, IOException {
        boolean zAjS;
        if (file == null) {
            throw new b(101);
        }
        if (component == null) {
            throw new b(102);
        }
        String id = component.getID();
        String version = component.getVersion();
        File fileK = k(component);
        if (fileK.exists()) {
            com.ximalaya.ting.android.hybridview.h.b.x(fileK);
        } else {
            File parentFile = fileK.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
        }
        File fileAH = component instanceof DebugComponent ? aH(id, version) : aG(id, version);
        com.ximalaya.ting.android.hybridview.h.b.x(fileAH);
        fileAH.mkdirs();
        try {
            com.ximalaya.ting.android.hybridview.h.b.x(fileAH);
            fileAH.mkdirs();
            try {
                com.ximalaya.ting.android.hybridview.h.l.aO(file.getAbsolutePath(), fileAH.getAbsolutePath());
                Log.i("comp_assembler", "unzip comp package: " + component.getID() + "(" + component.getVersion() + ") success");
                if (fileAH.renameTo(fileK)) {
                    Log.i("comp_assembler", "rename from " + fileAH.getAbsolutePath() + " --> " + fileK.getAbsolutePath() + " succeed");
                    zAjS = component.ajS();
                    if (!zAjS) {
                        throw new b(106);
                    }
                    com.ximalaya.ting.android.hybridview.h.b.x(fileAH);
                    if (!zAjS) {
                        com.ximalaya.ting.android.hybridview.h.b.x(fileK);
                    }
                } else {
                    throw new b(111, "rename " + fileAH.getAbsolutePath() + " --> " + fileK.getAbsolutePath() + " failed");
                }
            } catch (IOException e) {
                throw new b(107, e.getMessage());
            }
        } catch (Throwable th) {
            com.ximalaya.ting.android.hybridview.h.b.x(fileAH);
            if (0 == 0) {
                com.ximalaya.ting.android.hybridview.h.b.x(fileK);
            }
            throw th;
        }
        return zAjS;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void i(Component component) {
        if (component == null) {
            return;
        }
        File[] fileArrListFiles = j(component).listFiles();
        if (fileArrListFiles != null) {
            if (fileArrListFiles.length > 2) {
                Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.ximalaya.ting.android.hybridview.a.b.a.1
                    @Override // java.util.Comparator
                    public int compare(File file, File file2) {
                        if (file2 == null || file == null) {
                            return 0;
                        }
                        return file2.getName().compareTo(file.getName());
                    }
                });
                Component componentKA = this.cGk != null ? this.cGk.kA(component.getID()) : null;
                for (int i = 2; i < fileArrListFiles.length; i++) {
                    File file = fileArrListFiles[i];
                    if ((TextUtils.isEmpty(component.getVersion()) || !component.getVersion().equals(file.getName())) && (componentKA == null || TextUtils.isEmpty(componentKA.getVersion()) || !componentKA.getVersion().equals(file.getName()))) {
                        Log.d("comp_assembler", " clear old version " + file.getName());
                        com.ximalaya.ting.android.hybridview.h.b.x(file);
                    }
                }
            }
        }
    }

    public File aG(String str, String str2) {
        Random random = new Random(System.currentTimeMillis());
        return new File(this.cGj, str + "." + str2 + "." + Integer.toHexString(random.nextInt(61440) + Message.MESSAGE_BASE));
    }

    public File aH(String str, String str2) {
        Random random = new Random(System.currentTimeMillis());
        return new File(com.ximalaya.ting.android.hybridview.a.b.ajv().ajy(), str + "." + str2 + "." + Integer.toHexString(random.nextInt(61440) + Message.MESSAGE_BASE));
    }

    public File j(Component component) {
        if (component == null) {
            return null;
        }
        return new File(component.akd());
    }

    public File k(Component component) {
        if (component == null) {
            return null;
        }
        return new File(component.akc());
    }

    public File l(Component component) {
        if (component == null || TextUtils.isEmpty(component.ajW())) {
            return null;
        }
        return new File(component.akd() + File.separator + component.ajW());
    }
}
