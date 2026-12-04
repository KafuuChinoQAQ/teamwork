package com.ximalaya.ting.android.hybridview;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class y {
    public static a ku(String str) {
        return new a(str);
    }

    public static a ajl() {
        return new a();
    }

    public static class a {
        private StringBuilder cFG;

        public a() {
            this.cFG = new StringBuilder();
            start();
        }

        public a(int i) {
            this.cFG = new StringBuilder(i);
            start();
        }

        public a(String str) {
            this.cFG = new StringBuilder(str);
            if (str.charAt(0) != '{' || str.charAt(str.length() - 1) != '}') {
                throw new IllegalArgumentException();
            }
            StringBuilder sb = this.cFG;
            sb.delete(sb.length() - 1, this.cFG.length()).append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }

        private void start() {
            this.cFG.append("{");
        }

        public void put(String str, Object obj) {
            StringBuilder sb = this.cFG;
            sb.append("\"");
            sb.append(str);
            sb.append("\"");
            sb.append(Constants.COLON_SEPARATOR);
            String strValueOf = String.valueOf(obj);
            if (Integer.class.isInstance(obj) || Long.class.isInstance(obj) || strValueOf.startsWith("{") || strValueOf.startsWith("[") || Float.class.isInstance(obj) || Double.class.isInstance(obj) || Boolean.class.isInstance(obj)) {
                this.cFG.append(obj);
            } else {
                StringBuilder sb2 = this.cFG;
                sb2.append("\"");
                sb2.append(obj);
                sb2.append("\"");
            }
            this.cFG.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }

        public void e(String str, Object obj) {
            StringBuilder sb = this.cFG;
            sb.append("\"");
            sb.append(str);
            sb.append("\"");
            sb.append(Constants.COLON_SEPARATOR);
            String strValueOf = String.valueOf(obj);
            StringBuilder sb2 = this.cFG;
            sb2.append("\"");
            sb2.append(strValueOf);
            sb2.append("\"");
            this.cFG.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }

        public String ajm() {
            if (this.cFG.length() == 1) {
                this.cFG.append("}");
            } else {
                StringBuilder sb = this.cFG;
                sb.delete(sb.length() - 1, this.cFG.length()).append("}");
            }
            String string = this.cFG.toString();
            StringBuilder sb2 = this.cFG;
            sb2.delete(0, sb2.length());
            return string;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public static String m(Object... objArr) {
            if (objArr == null || objArr.length < 0 || objArr.length % 2 > 0) {
                throw new IllegalArgumentException();
            }
            int length = objArr.length / 2;
            StringBuilder sb = new StringBuilder();
            sb.append("{");
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                if (objArr[i2] != null && !TextUtils.isEmpty(objArr[i2].toString())) {
                    int i3 = i2 + 1;
                    if (objArr[i3] != null) {
                        String strValueOf = String.valueOf(objArr[i3]);
                        sb.append("\"");
                        sb.append(objArr[i2]);
                        sb.append("\"");
                        sb.append(Constants.COLON_SEPARATOR);
                        if (Integer.class.isInstance(objArr[i3]) || Long.class.isInstance(objArr[i3]) || strValueOf.startsWith("{") || strValueOf.startsWith("[")) {
                            sb.append(strValueOf);
                        } else {
                            sb.append("\"");
                            sb.append(strValueOf);
                            sb.append("\"");
                        }
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
            sb.delete(sb.length() - 1, sb.length());
            sb.append("}");
            return sb.toString();
        }
    }
}
