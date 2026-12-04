package com.tencent.a.a.b.a;

import com.tencent.a.a.a.j;
import com.tencent.smtt.sdk.TbsListener;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    private final h bmJ;

    public d(h hVar) {
        this.bmJ = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01cb A[SYNTHETIC] */
    public void a(e eVar) throws EOFException {
        int iIn;
        int iIr;
        int iIs;
        int i;
        int iIp;
        int iIq;
        int iIr2;
        int iIs2;
        int iIv;
        this.bmJ.reset();
        while (this.bmJ.hasMore()) {
            int iGN = this.bmJ.GN();
            int i2 = this.bmJ.read();
            int iIy = g.iy(i2);
            int i3 = 0;
            if (iIy == 256) {
                int iGO = this.bmJ.GO();
                int i4 = this.bmJ.read();
                int i5 = this.bmJ.readInt();
                int[] iArr = new int[i4];
                while (i3 < i4) {
                    iArr[i3] = this.bmJ.readInt() + iGO;
                    i3++;
                }
                eVar.a(iGN, i2, i5, iArr);
            } else if (iIy == 512) {
                int iGO2 = this.bmJ.GO();
                int i6 = this.bmJ.read();
                int[] iArr2 = new int[i6];
                int[] iArr3 = new int[i6];
                for (int i7 = 0; i7 < i6; i7++) {
                    iArr2[i7] = this.bmJ.readInt();
                }
                while (i3 < i6) {
                    iArr3[i3] = this.bmJ.readInt() + iGO2;
                    i3++;
                }
                eVar.a(iGN, i2, iArr2, iArr3);
            } else if (iIy != 768) {
                switch (iIy) {
                    case -1:
                        eVar.a(iGN, i2, 0, 1, 0, 0L);
                        break;
                    case 0:
                    case 14:
                        eVar.a(iGN, b.in(i2), 0, 1, 0, b.io(i2));
                        break;
                    case 1:
                    case 4:
                    case 7:
                    case 33:
                        eVar.a(iGN, b.in(i2), 0, 1, 0, 0L, b.ir(i2), b.is(i2));
                        break;
                    case 2:
                    case 5:
                    case 8:
                        eVar.a(iGN, b.in(i2), 0, 1, 0, 0L, b.io(i2), this.bmJ.read());
                        break;
                    case 3:
                    case 6:
                    case 9:
                        eVar.a(iGN, b.in(i2), 0, 1, 0, b.io(i2), this.bmJ.read(), this.bmJ.read());
                        break;
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 15:
                    case 16:
                    case 17:
                    case 29:
                    case 30:
                    case 39:
                        eVar.a(iGN, b.in(i2), 0, 1, 0, 0L, b.io(i2));
                        break;
                    case 18:
                        eVar.a(iGN, b.in(i2), 0, 1, 0, (b.is(i2) << 28) >> 28, b.ir(i2));
                        break;
                    case 19:
                    case 22:
                        eVar.a(iGN, b.in(i2), 0, 1, 0, (short) this.bmJ.read(), b.io(i2));
                        break;
                    case 20:
                    case 23:
                        eVar.a(iGN, b.in(i2), 0, 1, 0, this.bmJ.readInt(), b.io(i2));
                        break;
                    case 21:
                    case 25:
                        int iIn2 = b.in(i2);
                        eVar.a(iGN, iIn2, 0, 1, 0, ((long) ((short) this.bmJ.read())) << (iIn2 == 21 ? (char) 16 : '0'), b.io(i2));
                        break;
                    case 24:
                        eVar.a(iGN, b.in(i2), 0, 1, 0, this.bmJ.readLong(), b.io(i2));
                        break;
                    case 26:
                    case 28:
                    case 31:
                    case 34:
                        int iIn3 = b.in(i2);
                        eVar.a(iGN, iIn3, this.bmJ.read(), b.iv(iIn3), 0, 0L, b.io(i2));
                        break;
                    case 27:
                        int iIn4 = b.in(i2);
                        eVar.a(iGN, iIn4, this.bmJ.readInt(), b.iv(iIn4), 0, 0L, b.io(i2));
                        break;
                    case 32:
                    case 35:
                        int iIn5 = b.in(i2);
                        eVar.a(iGN, iIn5, this.bmJ.read(), b.iv(iIn5), 0, 0L, b.ir(i2), b.is(i2));
                        break;
                    case 36:
                        iIn = b.in(i2);
                        iIr = b.ir(i2);
                        iIs = b.is(i2);
                        i = this.bmJ.read();
                        int i8 = this.bmJ.read();
                        iIp = b.ip(i8);
                        iIq = b.iq(i8);
                        iIr2 = b.ir(i8);
                        iIs2 = b.is(i8);
                        iIv = b.iv(iIn);
                        switch (iIs) {
                            case 0:
                                eVar.a(iGN, iIn, i, iIv, 0, 0L);
                                break;
                            case 1:
                                eVar.a(iGN, iIn, i, iIv, 0, 0L, iIp);
                                break;
                            case 2:
                                eVar.a(iGN, iIn, i, iIv, 0, 0L, iIp, iIq);
                                break;
                            case 3:
                                eVar.a(iGN, iIn, i, iIv, 0, 0L, iIp, iIq, iIr2);
                                break;
                            case 4:
                                eVar.a(iGN, iIn, i, iIv, 0, 0L, iIp, iIq, iIr2, iIs2);
                                break;
                            case 5:
                                eVar.a(iGN, iIn, i, iIv, 0, 0L, iIp, iIq, iIr2, iIs2, iIr);
                                break;
                            default:
                                throw new j("bogus registerCount: " + com.tencent.a.a.b.b.a.iD(iIs));
                        }
                        break;
                    case 37:
                        int iIn6 = b.in(i2);
                        eVar.b(iGN, iIn6, this.bmJ.read(), b.iv(iIn6), 0, 0L, this.bmJ.read(), b.io(i2));
                        break;
                    case 38:
                    case 43:
                    case 44:
                        int iIn7 = b.in(i2);
                        int iIo = b.io(i2);
                        int i9 = iGN + this.bmJ.readInt();
                        switch (iIn7) {
                            case 43:
                            case 44:
                                this.bmJ.bo(i9 + 1, iGN);
                                break;
                        }
                        eVar.a(iGN, iIn7, 0, 1, i9, 0L, iIo);
                        break;
                    case 40:
                        eVar.a(iGN, b.in(i2), 0, 1, iGN + ((byte) b.io(i2)), 0L);
                        break;
                    case 41:
                        eVar.a(iGN, b.in(i2), 0, 1, iGN + ((short) this.bmJ.read()), b.io(i2));
                        break;
                    case 42:
                        eVar.a(iGN, b.in(i2), 0, 1, iGN + this.bmJ.readInt(), b.io(i2));
                        break;
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        int iIn8 = b.in(i2);
                        int iIo2 = b.io(i2);
                        int i10 = this.bmJ.read();
                        eVar.a(iGN, iIn8, 0, 1, 0, 0L, iIo2, b.in(i10), b.io(i10));
                        break;
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                        eVar.a(iGN, b.in(i2), 0, 1, iGN + ((short) this.bmJ.read()), 0L, b.ir(i2), b.is(i2));
                        break;
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                        eVar.a(iGN, b.in(i2), 0, 1, iGN + ((short) this.bmJ.read()), 0L, b.io(i2));
                        break;
                    default:
                        switch (iIy) {
                            case 68:
                            case 69:
                            case 70:
                            case 71:
                            case 72:
                            case 73:
                            case 74:
                            case 75:
                            case 76:
                            case 77:
                            case 78:
                            case 79:
                            case 80:
                            case 81:
                                int iIn9 = b.in(i2);
                                int iIo3 = b.io(i2);
                                int i11 = this.bmJ.read();
                                eVar.a(iGN, iIn9, 0, 1, 0, 0L, iIo3, b.in(i11), b.io(i11));
                                break;
                            case 82:
                            case 83:
                            case 84:
                            case 85:
                            case 86:
                            case 87:
                            case 88:
                            case 89:
                            case 90:
                            case 91:
                            case 92:
                            case 93:
                            case 94:
                            case 95:
                                int iIn10 = b.in(i2);
                                eVar.a(iGN, iIn10, this.bmJ.read(), b.iv(iIn10), 0, 0L, b.ir(i2), b.is(i2));
                                break;
                            case 96:
                            case 97:
                            case 98:
                            case 99:
                            case 100:
                            case 101:
                            case 102:
                            case 103:
                            case 104:
                            case 105:
                            case 106:
                            case 107:
                            case 108:
                            case 109:
                                int iIn11 = b.in(i2);
                                eVar.a(iGN, iIn11, this.bmJ.read(), b.iv(iIn11), 0, 0L, b.io(i2));
                                break;
                            case 110:
                            case 111:
                            case 112:
                            case 113:
                            case 114:
                                iIn = b.in(i2);
                                iIr = b.ir(i2);
                                iIs = b.is(i2);
                                i = this.bmJ.read();
                                int i12 = this.bmJ.read();
                                iIp = b.ip(i12);
                                iIq = b.iq(i12);
                                iIr2 = b.ir(i12);
                                iIs2 = b.is(i12);
                                iIv = b.iv(iIn);
                                switch (iIs) {
                                    case 0:
                                        eVar.a(iGN, iIn, i, iIv, 0, 0L);
                                        break;
                                    case 1:
                                        eVar.a(iGN, iIn, i, iIv, 0, 0L, iIp);
                                        break;
                                    case 2:
                                        eVar.a(iGN, iIn, i, iIv, 0, 0L, iIp, iIq);
                                        break;
                                    case 3:
                                        eVar.a(iGN, iIn, i, iIv, 0, 0L, iIp, iIq, iIr2);
                                        break;
                                    case 4:
                                        eVar.a(iGN, iIn, i, iIv, 0, 0L, iIp, iIq, iIr2, iIs2);
                                        break;
                                    case 5:
                                        eVar.a(iGN, iIn, i, iIv, 0, 0L, iIp, iIq, iIr2, iIs2, iIr);
                                        break;
                                    default:
                                        throw new j("bogus registerCount: " + com.tencent.a.a.b.b.a.iD(iIs));
                                }
                                break;
                            default:
                                switch (iIy) {
                                    case 116:
                                    case 117:
                                    case 118:
                                    case 119:
                                    case TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR /* 120 */:
                                        int iIn12 = b.in(i2);
                                        eVar.b(iGN, iIn12, this.bmJ.read(), b.iv(iIn12), 0, 0L, this.bmJ.read(), b.io(i2));
                                        break;
                                    default:
                                        switch (iIy) {
                                            case TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED /* 123 */:
                                            case TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY /* 124 */:
                                            case TbsListener.ErrorCode.DOWNLOAD_THROWABLE /* 125 */:
                                            case TbsListener.ErrorCode.PV_UPLOAD_ERROR /* 126 */:
                                            case 127:
                                            case TbsListener.ErrorCode.DOWNLOAD_INTERRUPT /* 128 */:
                                            case 129:
                                            case 130:
                                            case 131:
                                            case 132:
                                            case 133:
                                            case 134:
                                            case 135:
                                            case 136:
                                            case 137:
                                            case 138:
                                            case 139:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_1 /* 140 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_2 /* 141 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_3 /* 142 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_4 /* 143 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6 /* 176 */:
                                            case TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING /* 177 */:
                                            case 178:
                                            case 179:
                                            case 180:
                                            case 181:
                                            case 182:
                                            case 183:
                                            case 184:
                                            case 185:
                                            case 186:
                                            case 187:
                                            case 188:
                                            case 189:
                                            case 190:
                                            case 191:
                                            case 192:
                                            case 193:
                                            case 194:
                                            case 195:
                                            case 196:
                                            case 197:
                                            case 198:
                                            case 199:
                                            case 200:
                                            case TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM /* 201 */:
                                            case TbsListener.ErrorCode.APK_PATH_ERROR /* 202 */:
                                            case TbsListener.ErrorCode.APK_VERSION_ERROR /* 203 */:
                                            case TbsListener.ErrorCode.APK_INVALID /* 204 */:
                                            case TbsListener.ErrorCode.UNZIP_DIR_ERROR /* 205 */:
                                            case TbsListener.ErrorCode.UNZIP_IO_ERROR /* 206 */:
                                            case TbsListener.ErrorCode.UNZIP_OTHER_ERROR /* 207 */:
                                                eVar.a(iGN, b.in(i2), 0, 1, 0, 0L, b.ir(i2), b.is(i2));
                                                break;
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_5 /* 144 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_6 /* 145 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_7 /* 146 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_8 /* 147 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_9 /* 148 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_10 /* 149 */:
                                            case 150:
                                            case 151:
                                            case 152:
                                            case 153:
                                            case 154:
                                            case 155:
                                            case 156:
                                            case 157:
                                            case 158:
                                            case 159:
                                            case TbsListener.ErrorCode.STARTDOWNLOAD_1 /* 160 */:
                                            case TbsListener.ErrorCode.STARTDOWNLOAD_2 /* 161 */:
                                            case TbsListener.ErrorCode.STARTDOWNLOAD_3 /* 162 */:
                                            case TbsListener.ErrorCode.STARTDOWNLOAD_4 /* 163 */:
                                            case TbsListener.ErrorCode.STARTDOWNLOAD_5 /* 164 */:
                                            case TbsListener.ErrorCode.STARTDOWNLOAD_6 /* 165 */:
                                            case TbsListener.ErrorCode.STARTDOWNLOAD_7 /* 166 */:
                                            case TbsListener.ErrorCode.STARTDOWNLOAD_8 /* 167 */:
                                            case TbsListener.ErrorCode.STARTDOWNLOAD_9 /* 168 */:
                                            case TbsListener.ErrorCode.STARTDOWNLOAD_10 /* 169 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE /* 170 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1 /* 171 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2 /* 172 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3 /* 173 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4 /* 174 */:
                                            case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5 /* 175 */:
                                                int iIn13 = b.in(i2);
                                                int iIo4 = b.io(i2);
                                                int i13 = this.bmJ.read();
                                                eVar.a(iGN, iIn13, 0, 1, 0, 0L, iIo4, b.in(i13), b.io(i13));
                                                break;
                                            case TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM /* 208 */:
                                            case TbsListener.ErrorCode.DEXOPT_EXCEPTION /* 209 */:
                                            case TbsListener.ErrorCode.ROM_NOT_ENOUGH /* 210 */:
                                            case 211:
                                            case 212:
                                            case TbsListener.ErrorCode.COPY_SRCDIR_ERROR /* 213 */:
                                            case TbsListener.ErrorCode.COPY_TMPDIR_ERROR /* 214 */:
                                            case TbsListener.ErrorCode.COPY_EXCEPTION /* 215 */:
                                                eVar.a(iGN, b.in(i2), 0, 1, 0, (short) this.bmJ.read(), b.ir(i2), b.is(i2));
                                                break;
                                            case TbsListener.ErrorCode.INCR_UPDATE_ERROR /* 216 */:
                                            case TbsListener.ErrorCode.INCR_UPDATE_FAIL /* 217 */:
                                            case TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION /* 218 */:
                                            case TbsListener.ErrorCode.RENAME_EXCEPTION /* 219 */:
                                            case TbsListener.ErrorCode.COPY_INSTALL_SUCCESS /* 220 */:
                                            case TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS /* 221 */:
                                            case TbsListener.ErrorCode.UNLZMA_FAIURE /* 222 */:
                                            case TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM /* 223 */:
                                            case TbsListener.ErrorCode.EXCEED_INCR_UPDATE /* 224 */:
                                            case TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR /* 225 */:
                                            case TbsListener.ErrorCode.DEXOAT_EXCEPTION /* 226 */:
                                                int iIn14 = b.in(i2);
                                                int iIo5 = b.io(i2);
                                                int i14 = this.bmJ.read();
                                                eVar.a(iGN, iIn14, 0, 1, 0, (byte) b.io(i14), iIo5, b.in(i14));
                                                break;
                                            default:
                                                throw new IllegalStateException("Unknown opcode: " + com.tencent.a.a.b.b.a.iA(iIy));
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                int i15 = this.bmJ.read();
                int i16 = this.bmJ.readInt();
                if (i15 == 4) {
                    int[] iArr4 = new int[i16];
                    while (i3 < i16) {
                        iArr4[i3] = this.bmJ.readInt();
                        i3++;
                    }
                    eVar.a(iGN, i2, iArr4, iArr4.length, 4);
                } else if (i15 != 8) {
                    switch (i15) {
                        case 1:
                            byte[] bArr = new byte[i16];
                            boolean z = true;
                            int i17 = 0;
                            while (i3 < i16) {
                                if (z) {
                                    i17 = this.bmJ.read();
                                }
                                bArr[i3] = (byte) (i17 & 255);
                                i17 >>= 8;
                                i3++;
                                z = !z;
                            }
                            eVar.a(iGN, i2, bArr, bArr.length, 1);
                            break;
                        case 2:
                            short[] sArr = new short[i16];
                            while (i3 < i16) {
                                sArr[i3] = (short) this.bmJ.read();
                                i3++;
                            }
                            eVar.a(iGN, i2, sArr, sArr.length, 2);
                            break;
                        default:
                            throw new j("bogus element_width: " + com.tencent.a.a.b.b.a.iB(i15));
                    }
                } else {
                    long[] jArr = new long[i16];
                    while (i3 < i16) {
                        jArr[i3] = this.bmJ.readLong();
                        i3++;
                    }
                    eVar.a(iGN, i2, jArr, jArr.length, 8);
                }
            }
        }
    }
}
