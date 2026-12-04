package com.cmcm.cmgame.utils;

import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class d {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.BufferedReader, java.io.Closeable] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String a(Context context, String str) throws Throwable {
        InputStreamReader inputStreamReader;
        ?? bufferedReader;
        Throwable th;
        InputStream inputStreamOpen;
        if (context == null) {
            return null;
        }
        try {
            inputStreamOpen = context.getAssets().open(str);
            if (inputStreamOpen == null) {
                x.a(inputStreamOpen);
                x.a(null);
                x.a(null);
                return null;
            }
            try {
                inputStreamReader = new InputStreamReader(inputStreamOpen);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        try {
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    String string = sb.toString();
                                    x.a(inputStreamOpen);
                                    x.a(inputStreamReader);
                                    x.a(bufferedReader);
                                    return string;
                                }
                                sb.append(line);
                                th = th;
                                x.a(inputStreamOpen);
                                x.a(inputStreamReader);
                                x.a(bufferedReader);
                                throw th;
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            x.a(inputStreamOpen);
                            x.a(inputStreamReader);
                            x.a(bufferedReader);
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    bufferedReader = 0;
                } catch (Throwable th3) {
                    bufferedReader = 0;
                    th = th3;
                }
            } catch (Exception e3) {
                e = e3;
                inputStreamReader = null;
                bufferedReader = inputStreamReader;
                e.printStackTrace();
                x.a(inputStreamOpen);
                x.a(inputStreamReader);
                x.a(bufferedReader);
                return null;
            } catch (Throwable th4) {
                bufferedReader = 0;
                th = th4;
                inputStreamReader = null;
            }
        } catch (Exception e4) {
            e = e4;
            inputStreamOpen = null;
            inputStreamReader = null;
        } catch (Throwable th5) {
            inputStreamReader = null;
            bufferedReader = 0;
            th = th5;
            inputStreamOpen = null;
        }
    }
}
