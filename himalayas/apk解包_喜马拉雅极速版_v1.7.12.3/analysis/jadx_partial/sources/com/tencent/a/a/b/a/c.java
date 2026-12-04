package com.tencent.a.a.b.a;

import com.tencent.a.a.a.j;
import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e {
    private final com.tencent.a.a.c.b bmH;
    private int bmI;

    public c() {
        super(null);
        this.bmH = new com.tencent.a.a.c.b();
        this.bmI = 0;
    }

    private void iw(int i) {
        int i2 = this.bmI;
        if (i != i2) {
            this.bmH.append(i, i2);
        }
    }

    public int ix(int i) {
        int iIndexOfKey = this.bmH.indexOfKey(i);
        return iIndexOfKey < 0 ? i : this.bmH.valueAt(iIndexOfKey);
    }

    @Override // com.tencent.a.a.b.a.e
    public void a(int i, int i2, int i3, int i4, int i5, long j) {
        iw(i);
        if (i2 != 14) {
            if (i2 != 36) {
                switch (i2) {
                    case -1:
                    case 0:
                        break;
                    default:
                        switch (i2) {
                            case 40:
                                int iBt = b.bt(i5, this.bmI);
                                if (iBt == ((byte) iBt)) {
                                    this.bmI++;
                                    return;
                                } else if (iBt != ((short) iBt)) {
                                    this.bmI += 3;
                                    return;
                                } else {
                                    this.bmI += 2;
                                    return;
                                }
                            case 41:
                                int iBt2 = b.bt(i5, this.bmI);
                                if (iBt2 != ((short) iBt2)) {
                                    this.bmI += 3;
                                    return;
                                } else {
                                    this.bmI += 2;
                                    return;
                                }
                            case 42:
                                this.bmI += 3;
                                return;
                            default:
                                switch (i2) {
                                    case 110:
                                    case 111:
                                    case 112:
                                    case 113:
                                    case 114:
                                        break;
                                    default:
                                        throw new IllegalStateException("unexpected opcode: " + com.tencent.a.a.b.b.a.iC(i2));
                                }
                                break;
                        }
                        break;
                }
            }
            this.bmI += 3;
            return;
        }
        this.bmI++;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.tencent.a.a.b.a.e
    public void a(int i, int i2, int i3, int i4, int i5, long j, int i6) {
        iw(i);
        if (i2 != 34) {
            if (i2 != 36) {
                switch (i2) {
                    default:
                        switch (i2) {
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 29:
                            case 30:
                                break;
                            case 19:
                            case 21:
                            case 22:
                            case 25:
                            case 28:
                            case 31:
                                break;
                            case 20:
                            case 23:
                                break;
                            case 24:
                                this.bmI += 5;
                                return;
                            case 26:
                                if (i3 > 65535) {
                                    this.bmI += 3;
                                    return;
                                } else {
                                    this.bmI += 2;
                                    return;
                                }
                            case 27:
                                this.bmI += 3;
                                return;
                            default:
                                switch (i2) {
                                    case 38:
                                        break;
                                    case 39:
                                        break;
                                    default:
                                        switch (i2) {
                                            default:
                                                switch (i2) {
                                                    default:
                                                        switch (i2) {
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
                                                                break;
                                                            case 110:
                                                            case 111:
                                                            case 112:
                                                            case 113:
                                                            case 114:
                                                                break;
                                                            default:
                                                                throw new IllegalStateException("unexpected opcode: " + com.tencent.a.a.b.b.a.iC(i2));
                                                        }
                                                    case 56:
                                                    case 57:
                                                    case 58:
                                                    case 59:
                                                    case 60:
                                                    case 61:
                                                        this.bmI += 2;
                                                }
                                            case 43:
                                            case 44:
                                                this.bmI += 3;
                                                return;
                                        }
                                        break;
                                }
                                break;
                        }
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        this.bmI++;
                        return;
                }
            }
            this.bmI += 3;
            return;
        }
        this.bmI += 2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    @Override // com.tencent.a.a.b.a.e
    public void a(int i, int i2, int i3, int i4, int i5, long j, int i6, int i7) {
        iw(i);
        switch (i2) {
            case 1:
            case 4:
            case 7:
                this.bmI++;
                return;
            case 2:
            case 5:
            case 8:
                this.bmI += 2;
                return;
            case 3:
            case 6:
            case 9:
                this.bmI += 3;
                return;
            default:
                switch (i2) {
                    case 32:
                        this.bmI += 2;
                        return;
                    case 33:
                        this.bmI++;
                        return;
                    default:
                        switch (i2) {
                            case 35:
                                this.bmI += 2;
                                return;
                            case 36:
                                this.bmI += 3;
                                return;
                            default:
                                switch (i2) {
                                    default:
                                        switch (i2) {
                                            default:
                                                switch (i2) {
                                                    case 110:
                                                    case 111:
                                                    case 112:
                                                    case 113:
                                                    case 114:
                                                        this.bmI += 3;
                                                        return;
                                                    default:
                                                        switch (i2) {
                                                            default:
                                                                switch (i2) {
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
                                                                        break;
                                                                    case TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM /* 208 */:
                                                                    case TbsListener.ErrorCode.DEXOPT_EXCEPTION /* 209 */:
                                                                    case TbsListener.ErrorCode.ROM_NOT_ENOUGH /* 210 */:
                                                                    case 211:
                                                                    case 212:
                                                                    case TbsListener.ErrorCode.COPY_SRCDIR_ERROR /* 213 */:
                                                                    case TbsListener.ErrorCode.COPY_TMPDIR_ERROR /* 214 */:
                                                                    case TbsListener.ErrorCode.COPY_EXCEPTION /* 215 */:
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
                                                                        break;
                                                                    default:
                                                                        throw new IllegalStateException("unexpected opcode: " + com.tencent.a.a.b.b.a.iC(i2));
                                                                }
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
                                                                this.bmI++;
                                                                return;
                                                        }
                                                        break;
                                                }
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
                                                this.bmI += 2;
                                                return;
                                        }
                                    case 50:
                                    case 51:
                                    case 52:
                                    case 53:
                                    case 54:
                                    case 55:
                                        this.bmI += 2;
                                        return;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e A[FALL_THROUGH] */
    @Override // com.tencent.a.a.b.a.e
    public void a(int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8) {
        iw(i);
        if (i2 != 36) {
            switch (i2) {
                default:
                    switch (i2) {
                        default:
                            switch (i2) {
                                case 110:
                                case 111:
                                case 112:
                                case 113:
                                case 114:
                                    break;
                                default:
                                    switch (i2) {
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
                                            break;
                                        default:
                                            throw new IllegalStateException("unexpected opcode: " + com.tencent.a.a.b.b.a.iC(i2));
                                    }
                                    break;
                            }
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
                            this.bmI += 2;
                            return;
                    }
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.bmI += 2;
                    return;
            }
        }
        this.bmI += 3;
    }

    @Override // com.tencent.a.a.b.a.e
    public void a(int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8, int i9) {
        iw(i);
        if (i2 != 36) {
            switch (i2) {
                case 110:
                case 111:
                case 112:
                case 113:
                case 114:
                    break;
                default:
                    throw new IllegalStateException("unexpected opcode: " + com.tencent.a.a.b.b.a.iC(i2));
            }
        }
        this.bmI += 3;
    }

    @Override // com.tencent.a.a.b.a.e
    public void a(int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8, int i9, int i10) {
        iw(i);
        if (i2 != 36) {
            switch (i2) {
                case 110:
                case 111:
                case 112:
                case 113:
                case 114:
                    break;
                default:
                    throw new IllegalStateException("unexpected opcode: " + com.tencent.a.a.b.b.a.iC(i2));
            }
        }
        this.bmI += 3;
    }

    @Override // com.tencent.a.a.b.a.e
    public void b(int i, int i2, int i3, int i4, int i5, long j, int i6, int i7) {
        iw(i);
        if (i2 != 37) {
            switch (i2) {
                case 116:
                case 117:
                case 118:
                case 119:
                case TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR /* 120 */:
                    break;
                default:
                    throw new IllegalStateException("unexpected opcode: " + com.tencent.a.a.b.b.a.iC(i2));
            }
        }
        this.bmI += 3;
    }

    @Override // com.tencent.a.a.b.a.e
    public void a(int i, int i2, int[] iArr, int[] iArr2) {
        iw(i);
        this.bmI += 2;
        this.bmI += iArr.length * 2;
        this.bmI += iArr2.length * 2;
    }

    @Override // com.tencent.a.a.b.a.e
    public void a(int i, int i2, int i3, int[] iArr) {
        iw(i);
        this.bmI += 4;
        this.bmI += iArr.length * 2;
    }

    @Override // com.tencent.a.a.b.a.e
    public void a(int i, int i2, Object obj, int i3, int i4) {
        iw(i);
        this.bmI += 4;
        if (i4 == 4) {
            this.bmI += ((int[]) obj).length * 2;
            return;
        }
        if (i4 != 8) {
            switch (i4) {
                case 1:
                    int length = ((byte[]) obj).length;
                    this.bmI += (length >> 1) + (length & 1);
                    return;
                case 2:
                    this.bmI += ((short[]) obj).length * 1;
                    return;
                default:
                    throw new j("bogus element_width: " + com.tencent.a.a.b.b.a.iB(i4));
            }
        }
        this.bmI += ((long[]) obj).length * 4;
    }
}
