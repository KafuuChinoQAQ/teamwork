package com.ta.utdid2.b.a;

import com.umeng.commonsdk.proguard.ap;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f3342a = !b.class.desiredAssertionStatus();

    static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f3344b;

        a() {
        }
    }

    public static byte[] decode(String str, int i) {
        return decode(str.getBytes(), i);
    }

    public static byte[] decode(byte[] bArr, int i) {
        return decode(bArr, 0, bArr.length, i);
    }

    public static byte[] decode(byte[] bArr, int i, int i2, int i3) {
        C0154b c0154b = new C0154b(i3, new byte[(i2 * 3) / 4]);
        if (!c0154b.a(bArr, i, i2, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        if (c0154b.f3343a == c0154b.f3344b.length) {
            return c0154b.f3344b;
        }
        byte[] bArr2 = new byte[c0154b.f3343a];
        System.arraycopy(c0154b.f3344b, 0, bArr2, 0, c0154b.f3343a);
        return bArr2;
    }

    /* JADX INFO: renamed from: com.ta.utdid2.b.a.b$b, reason: collision with other inner class name */
    static class C0154b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int[] f3345a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int[] f3346b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        private final int[] c;
        private int state;
        private int value;

        public C0154b(int i, byte[] bArr) {
            this.f3344b = bArr;
            this.c = (i & 8) == 0 ? f3345a : f3346b;
            this.state = 0;
            this.value = 0;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x005c  */
        /* JADX WARN: Code duplicated, block: B:20:0x0063  */
        /* JADX WARN: Code duplicated, block: B:22:0x0067  */
        /* JADX WARN: Code duplicated, block: B:24:0x006a  */
        /* JADX WARN: Code duplicated, block: B:25:0x0079  */
        /* JADX WARN: Code duplicated, block: B:26:0x0082  */
        public boolean a(byte[] bArr, int i, int i2, boolean z) {
            int i3 = this.state;
            if (i3 == 6) {
                return false;
            }
            int i4 = i2 + i;
            int i5 = this.value;
            byte[] bArr2 = this.f3344b;
            int[] iArr = this.c;
            int i6 = 0;
            while (i < i4) {
                if (i3 == 0) {
                    while (true) {
                        int i7 = i + 4;
                        if (i7 <= i4 && (i5 = (iArr[bArr[i] & 255] << 18) | (iArr[bArr[i + 1] & 255] << 12) | (iArr[bArr[i + 2] & 255] << 6) | iArr[bArr[i + 3] & 255]) >= 0) {
                            bArr2[i6 + 2] = (byte) i5;
                            bArr2[i6 + 1] = (byte) (i5 >> 8);
                            bArr2[i6] = (byte) (i5 >> 16);
                            i6 += 3;
                            i = i7;
                        }
                    }
                    if (i >= i4) {
                        if (!z) {
                            this.state = i3;
                            this.value = i5;
                            this.f3343a = i6;
                            return true;
                        }
                        switch (i3) {
                            case 1:
                                this.state = 6;
                                return false;
                            case 2:
                                bArr2[i6] = (byte) (i5 >> 4);
                                i6++;
                                break;
                            case 3:
                                int i8 = i6 + 1;
                                bArr2[i6] = (byte) (i5 >> 10);
                                i6 = i8 + 1;
                                bArr2[i8] = (byte) (i5 >> 2);
                                break;
                            case 4:
                                this.state = 6;
                                return false;
                        }
                        this.state = i3;
                        this.f3343a = i6;
                        return true;
                    }
                }
                i++;
                int i9 = iArr[bArr[i] & 255];
                switch (i3) {
                    case 0:
                        if (i9 >= 0) {
                            i3++;
                            i5 = i9;
                        } else if (i9 != -1) {
                            this.state = 6;
                            return false;
                        }
                        break;
                    case 1:
                        if (i9 >= 0) {
                            i5 = (i5 << 6) | i9;
                            i3++;
                        } else if (i9 != -1) {
                            this.state = 6;
                            return false;
                        }
                        break;
                    case 2:
                        if (i9 >= 0) {
                            i5 = (i5 << 6) | i9;
                            i3++;
                        } else if (i9 == -2) {
                            bArr2[i6] = (byte) (i5 >> 4);
                            i6++;
                            i3 = 4;
                        } else if (i9 != -1) {
                            this.state = 6;
                            return false;
                        }
                        break;
                    case 3:
                        if (i9 >= 0) {
                            i5 = (i5 << 6) | i9;
                            bArr2[i6 + 2] = (byte) i5;
                            bArr2[i6 + 1] = (byte) (i5 >> 8);
                            bArr2[i6] = (byte) (i5 >> 16);
                            i6 += 3;
                            i3 = 0;
                        } else if (i9 == -2) {
                            bArr2[i6 + 1] = (byte) (i5 >> 2);
                            bArr2[i6] = (byte) (i5 >> 10);
                            i6 += 2;
                            i3 = 5;
                        } else if (i9 != -1) {
                            this.state = 6;
                            return false;
                        }
                        break;
                    case 4:
                        if (i9 == -2) {
                            i3++;
                        } else if (i9 != -1) {
                            this.state = 6;
                            return false;
                        }
                        break;
                    case 5:
                        if (i9 != -1) {
                            this.state = 6;
                            return false;
                        }
                        break;
                    default:
                        break;
                }
            }
            if (!z) {
                this.state = i3;
                this.value = i5;
                this.f3343a = i6;
                return true;
            }
            switch (i3) {
                case 1:
                    this.state = 6;
                    return false;
                case 2:
                    bArr2[i6] = (byte) (i5 >> 4);
                    i6++;
                    break;
                case 3:
                    int i10 = i6 + 1;
                    bArr2[i6] = (byte) (i5 >> 10);
                    i6 = i10 + 1;
                    bArr2[i10] = (byte) (i5 >> 2);
                    break;
                case 4:
                    this.state = 6;
                    return false;
            }
            this.state = i3;
            this.f3343a = i6;
            return true;
        }
    }

    public static String encodeToString(byte[] bArr, int i) {
        try {
            return new String(encode(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public static byte[] encode(byte[] bArr, int i) {
        return encode(bArr, 0, bArr.length, i);
    }

    public static byte[] encode(byte[] bArr, int i, int i2, int i3) {
        c cVar = new c(i3, null);
        int i4 = (i2 / 3) * 4;
        if (!cVar.f7b) {
            switch (i2 % 3) {
                case 1:
                    i4 += 2;
                    break;
                case 2:
                    i4 += 3;
                    break;
            }
        } else if (i2 % 3 > 0) {
            i4 += 4;
        }
        if (cVar.f8c && i2 > 0) {
            i4 += (((i2 - 1) / 57) + 1) * (cVar.f9d ? 2 : 1);
        }
        cVar.f3344b = new byte[i4];
        cVar.a(bArr, i, i2, true);
        if (f3342a || cVar.f3343a == i4) {
            return cVar.f3344b;
        }
        throw new AssertionError();
    }

    static class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ boolean f3347a = !b.class.desiredAssertionStatus();
        private static final byte[] c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        private static final byte[] d = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3348b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public final boolean f7b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        public final boolean f8c;
        private int count;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        public final boolean f9d;
        private final byte[] e;
        private final byte[] f;

        public c(int i, byte[] bArr) {
            this.f3344b = bArr;
            this.f7b = (i & 1) == 0;
            this.f8c = (i & 2) == 0;
            this.f9d = (i & 4) != 0;
            this.f = (i & 8) == 0 ? c : d;
            this.e = new byte[2];
            this.f3348b = 0;
            this.count = this.f8c ? 19 : -1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:11:0x004f  */
        public boolean a(byte[] bArr, int i, int i2, boolean z) {
            int i3;
            int i4;
            int i5;
            int i6;
            byte b2;
            int i7;
            byte b3;
            int i8;
            byte b4;
            int i9;
            int i10;
            int i11;
            byte[] bArr2 = this.f;
            byte[] bArr3 = this.f3344b;
            int i12 = this.count;
            int i13 = i2 + i;
            int i14 = 0;
            switch (this.f3348b) {
                case 0:
                default:
                    i3 = i;
                    i4 = -1;
                    break;
                case 1:
                    if (i + 2 > i13) {
                        i3 = i;
                        i4 = -1;
                    } else {
                        int i15 = i + 1;
                        i3 = i15 + 1;
                        i4 = ((this.e[0] & 255) << 16) | ((bArr[i] & 255) << 8) | (bArr[i15] & 255);
                        this.f3348b = 0;
                    }
                    break;
                case 2:
                    int i16 = i + 1;
                    if (i16 > i13) {
                        i3 = i;
                        i4 = -1;
                    } else {
                        byte[] bArr4 = this.e;
                        int i17 = ((bArr4[1] & 255) << 8) | ((bArr4[0] & 255) << 16) | (bArr[i] & 255);
                        this.f3348b = 0;
                        i3 = i16;
                        i4 = i17;
                    }
                    break;
            }
            if (i4 != -1) {
                bArr3[0] = bArr2[(i4 >> 18) & 63];
                bArr3[1] = bArr2[(i4 >> 12) & 63];
                bArr3[2] = bArr2[(i4 >> 6) & 63];
                bArr3[3] = bArr2[i4 & 63];
                i12--;
                if (i12 == 0) {
                    if (this.f9d) {
                        i11 = 5;
                        bArr3[4] = ap.k;
                    } else {
                        i11 = 4;
                    }
                    i5 = i11 + 1;
                    bArr3[i11] = 10;
                    i12 = 19;
                } else {
                    i5 = 4;
                }
            } else {
                i5 = 0;
            }
            while (true) {
                i3 += 3;
                if (i3 <= i13) {
                    int i18 = ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3] & 255) << 16) | (bArr[i3 + 2] & 255);
                    bArr3[i5] = bArr2[(i18 >> 18) & 63];
                    bArr3[i5 + 1] = bArr2[(i18 >> 12) & 63];
                    bArr3[i5 + 2] = bArr2[(i18 >> 6) & 63];
                    bArr3[i5 + 3] = bArr2[i18 & 63];
                    i5 += 4;
                    i12--;
                    if (i12 == 0) {
                        if (this.f9d) {
                            i10 = i5 + 1;
                            bArr3[i5] = ap.k;
                        } else {
                            i10 = i5;
                        }
                        i5 = i10 + 1;
                        bArr3[i10] = 10;
                        i12 = 19;
                        i14 = 0;
                    } else {
                        i14 = 0;
                    }
                } else {
                    if (z) {
                        int i19 = this.f3348b;
                        if (i3 - i19 == i13 - 1) {
                            if (i19 > 0) {
                                b4 = this.e[i14];
                                i14 = 1;
                            } else {
                                byte b5 = bArr[i3];
                                i3++;
                                b4 = b5;
                            }
                            int i20 = (b4 & 255) << 4;
                            this.f3348b -= i14;
                            int i21 = i5 + 1;
                            bArr3[i5] = bArr2[(i20 >> 6) & 63];
                            i5 = i21 + 1;
                            bArr3[i21] = bArr2[i20 & 63];
                            if (this.f7b) {
                                int i22 = i5 + 1;
                                bArr3[i5] = 61;
                                i5 = i22 + 1;
                                bArr3[i22] = 61;
                            }
                            if (this.f8c) {
                                if (this.f9d) {
                                    i9 = i5 + 1;
                                    bArr3[i5] = ap.k;
                                } else {
                                    i9 = i5;
                                }
                                i5 = i9 + 1;
                                bArr3[i9] = 10;
                            }
                        } else if (i3 - i19 == i13 - 2) {
                            if (i19 > 1) {
                                b2 = this.e[i14];
                                i14 = 1;
                            } else {
                                byte b6 = bArr[i3];
                                i3++;
                                b2 = b6;
                            }
                            int i23 = (b2 & 255) << 10;
                            if (this.f3348b > 0) {
                                i7 = i14 + 1;
                                b3 = this.e[i14];
                            } else {
                                i7 = i14;
                                b3 = bArr[i3];
                                i3++;
                            }
                            int i24 = i23 | ((b3 & 255) << 2);
                            this.f3348b -= i7;
                            int i25 = i5 + 1;
                            bArr3[i5] = bArr2[(i24 >> 12) & 63];
                            int i26 = i25 + 1;
                            bArr3[i25] = bArr2[(i24 >> 6) & 63];
                            int i27 = i26 + 1;
                            bArr3[i26] = bArr2[i24 & 63];
                            if (this.f7b) {
                                i8 = i27 + 1;
                                bArr3[i27] = 61;
                            } else {
                                i8 = i27;
                            }
                            if (this.f8c) {
                                if (this.f9d) {
                                    bArr3[i8] = ap.k;
                                    i8++;
                                }
                                i5 = i8 + 1;
                                bArr3[i8] = 10;
                            } else {
                                i5 = i8;
                            }
                        } else if (this.f8c && i5 > 0 && i12 != 19) {
                            if (this.f9d) {
                                i6 = i5 + 1;
                                bArr3[i5] = ap.k;
                            } else {
                                i6 = i5;
                            }
                            i5 = i6 + 1;
                            bArr3[i6] = 10;
                        }
                        if (!f3347a && this.f3348b != 0) {
                            throw new AssertionError();
                        }
                        if (!f3347a && i3 != i13) {
                            throw new AssertionError();
                        }
                    } else if (i3 == i13 - 1) {
                        byte[] bArr5 = this.e;
                        int i28 = this.f3348b;
                        this.f3348b = i28 + 1;
                        bArr5[i28] = bArr[i3];
                    } else if (i3 == i13 - 2) {
                        byte[] bArr6 = this.e;
                        int i29 = this.f3348b;
                        this.f3348b = i29 + 1;
                        bArr6[i29] = bArr[i3];
                        int i30 = this.f3348b;
                        this.f3348b = i30 + 1;
                        bArr6[i30] = bArr[i3 + 1];
                    }
                    this.f3343a = i5;
                    this.count = i12;
                    return true;
                }
            }
        }
    }

    private b() {
    }
}
