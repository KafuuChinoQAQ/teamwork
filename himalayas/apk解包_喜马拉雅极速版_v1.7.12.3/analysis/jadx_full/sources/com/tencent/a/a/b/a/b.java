package com.tencent.a.a.b.a;

import com.tencent.a.a.a.j;
import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static short ae(long j) {
        return (short) j;
    }

    public static short af(long j) {
        return (short) (j >> 16);
    }

    public static short ag(long j) {
        return (short) (j >> 32);
    }

    public static short ah(long j) {
        return (short) (j >> 48);
    }

    public static int bt(int i, int i2) {
        return i - i2;
    }

    public static short il(int i) {
        return (short) i;
    }

    public static short im(int i) {
        return (short) (i >> 16);
    }

    public static int in(int i) {
        return i & 255;
    }

    public static int io(int i) {
        return (i >> 8) & 255;
    }

    public static int ip(int i) {
        return i & 15;
    }

    public static int iq(int i) {
        return (i >> 4) & 15;
    }

    public static int ir(int i) {
        return (i >> 8) & 15;
    }

    public static int is(int i) {
        return (i >> 12) & 15;
    }

    public static int iv(int i) {
        if (i == 256 || i == 512 || i == 768) {
            return 1;
        }
        switch (i) {
            case -1:
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 33:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
                return 1;
            case 26:
            case 27:
                return 3;
            case 28:
            case 31:
            case 32:
            case 34:
            case 35:
            case 36:
            case 37:
                return 2;
            default:
                switch (i) {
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
                        return 1;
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
                        return 5;
                    case 110:
                    case 111:
                    case 112:
                    case 113:
                    case 114:
                        return 4;
                    default:
                        switch (i) {
                            case 116:
                            case 117:
                            case 118:
                            case 119:
                            case TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR /* 120 */:
                                return 4;
                            default:
                                switch (i) {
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
                                        return 1;
                                    default:
                                        return 0;
                                }
                        }
                }
        }
    }

    public static short bp(int i, int i2) {
        if ((i & (-256)) != 0) {
            throw new IllegalArgumentException("bogus lowByte");
        }
        if ((i2 & (-256)) == 0) {
            return (short) (i | (i2 << 8));
        }
        throw new IllegalArgumentException("bogus highByte");
    }

    public static short r(int i, int i2, int i3, int i4) {
        if ((i & (-16)) != 0) {
            throw new IllegalArgumentException("bogus nibble0");
        }
        if ((i2 & (-16)) != 0) {
            throw new IllegalArgumentException("bogus nibble1");
        }
        if ((i3 & (-16)) != 0) {
            throw new IllegalArgumentException("bogus nibble2");
        }
        if ((i4 & (-16)) == 0) {
            return (short) (i | (i2 << 4) | (i3 << 8) | (i4 << 12));
        }
        throw new IllegalArgumentException("bogus nibble3");
    }

    public static int bq(int i, int i2) {
        if ((i & (-16)) != 0) {
            throw new IllegalArgumentException("bogus lowNibble");
        }
        if ((i2 & (-16)) == 0) {
            return i | (i2 << 4);
        }
        throw new IllegalArgumentException("bogus highNibble");
    }

    public static short ik(int i) {
        if (((-65536) & i) == 0) {
            return (short) i;
        }
        throw new IllegalArgumentException("bogus unsigned code unit");
    }

    public static int br(int i, int i2) {
        int iBt = bt(i, i2);
        if (iBt == ((byte) iBt)) {
            return iBt & 255;
        }
        throw new j("Target out of range: " + com.tencent.a.a.b.b.a.iE(iBt) + ", perhaps you need to enable force jumbo mode.");
    }

    public static short bs(int i, int i2) {
        int iBt = bt(i, i2);
        short s = (short) iBt;
        if (iBt == s) {
            return s;
        }
        throw new j("Target out of range: " + com.tencent.a.a.b.b.a.iE(iBt) + ", perhaps you need to enable force jumbo mode.");
    }

    public static int ai(long j) {
        int i = (int) j;
        if (j == ((byte) i)) {
            return i & 255;
        }
        throw new j("Literal out of range: " + com.tencent.a.a.b.b.a.am(j));
    }

    public static short aj(long j) {
        short s = (short) j;
        if (j == s) {
            return s;
        }
        throw new j("Literal out of range: " + com.tencent.a.a.b.b.a.am(j));
    }

    public static int ak(long j) {
        int i = (int) j;
        if (j == i) {
            return i;
        }
        throw new j("Literal out of range: " + com.tencent.a.a.b.b.a.am(j));
    }

    public static int al(long j) {
        if (j >= -8 && j <= 7) {
            return ((int) j) & 15;
        }
        throw new j("Literal out of range: " + com.tencent.a.a.b.b.a.am(j));
    }

    public static short it(int i) {
        if (((-65536) & i) == 0) {
            return (short) i;
        }
        throw new j("Register A out of range: " + com.tencent.a.a.b.b.a.am(i));
    }

    public static short iu(int i) {
        if (((-65536) & i) == 0) {
            return (short) i;
        }
        throw new j("Register B out of range: " + com.tencent.a.a.b.b.a.am(i));
    }
}
