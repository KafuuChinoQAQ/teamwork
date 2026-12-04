package com.google.gson.b;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final int aRk = zp();

    private static int zp() {
        return bY(System.getProperty("java.version"));
    }

    static int bY(String str) {
        int iBZ = bZ(str);
        if (iBZ == -1) {
            iBZ = ca(str);
        }
        if (iBZ == -1) {
            return 6;
        }
        return iBZ;
    }

    private static int bZ(String str) {
        try {
            String[] strArrSplit = str.split("[._]");
            int i = Integer.parseInt(strArrSplit[0]);
            return (i != 1 || strArrSplit.length <= 1) ? i : Integer.parseInt(strArrSplit[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    private static int ca(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!Character.isDigit(cCharAt)) {
                    break;
                }
                sb.append(cCharAt);
            }
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static int zq() {
        return aRk;
    }

    public static boolean zr() {
        return aRk >= 9;
    }
}
