package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static int a(byte[] bArr, int i4, g gVar) {
        int iR = r(bArr, i4, gVar);
        int i10 = gVar.f18466a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i10 > bArr.length - iR) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i10 == 0) {
            gVar.f18468c = ByteString.EMPTY;
            return iR;
        }
        gVar.f18468c = ByteString.copyFrom(bArr, iR, i10);
        return iR + i10;
    }

    public static int b(int i4, byte[] bArr) {
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }

    public static long c(int i4, byte[] bArr) {
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }

    public static int d(x3 x3Var, byte[] bArr, int i4, int i10, int i11, g gVar) {
        Object objD = x3Var.d();
        int iU = u(objD, x3Var, bArr, i4, i10, i11, gVar);
        x3Var.b(objD);
        gVar.f18468c = objD;
        return iU;
    }

    public static int e(x3 x3Var, byte[] bArr, int i4, int i10, g gVar) {
        Object objD = x3Var.d();
        int iV = v(objD, x3Var, bArr, i4, i10, gVar);
        x3Var.b(objD);
        gVar.f18468c = objD;
        return iV;
    }

    public static int f(x3 x3Var, int i4, byte[] bArr, int i10, int i11, Internal.ProtobufList protobufList, g gVar) {
        int iE = e(x3Var, bArr, i10, i11, gVar);
        protobufList.add(gVar.f18468c);
        while (iE < i11) {
            int iR = r(bArr, iE, gVar);
            if (i4 != gVar.f18466a) {
                break;
            }
            iE = e(x3Var, bArr, iR, i11, gVar);
            protobufList.add(gVar.f18468c);
        }
        return iE;
    }

    public static int g(byte[] bArr, int i4, Internal.ProtobufList protobufList, g gVar) {
        j jVar = (j) protobufList;
        int iR = r(bArr, i4, gVar);
        int i10 = gVar.f18466a + iR;
        while (iR < i10) {
            iR = t(bArr, iR, gVar);
            jVar.addBoolean(gVar.f18467b != 0);
        }
        if (iR == i10) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int h(byte[] bArr, int i4, Internal.ProtobufList protobufList, g gVar) {
        z0 z0Var = (z0) protobufList;
        int iR = r(bArr, i4, gVar);
        int i10 = gVar.f18466a + iR;
        while (iR < i10) {
            z0Var.addDouble(Double.longBitsToDouble(c(iR, bArr)));
            iR += 8;
        }
        if (iR == i10) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int i(byte[] bArr, int i4, Internal.ProtobufList protobufList, g gVar) {
        f2 f2Var = (f2) protobufList;
        int iR = r(bArr, i4, gVar);
        int i10 = gVar.f18466a + iR;
        while (iR < i10) {
            f2Var.addInt(b(iR, bArr));
            iR += 4;
        }
        if (iR == i10) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int j(byte[] bArr, int i4, Internal.ProtobufList protobufList, g gVar) {
        s2 s2Var = (s2) protobufList;
        int iR = r(bArr, i4, gVar);
        int i10 = gVar.f18466a + iR;
        while (iR < i10) {
            s2Var.addLong(c(iR, bArr));
            iR += 8;
        }
        if (iR == i10) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int k(byte[] bArr, int i4, Internal.ProtobufList protobufList, g gVar) {
        y1 y1Var = (y1) protobufList;
        int iR = r(bArr, i4, gVar);
        int i10 = gVar.f18466a + iR;
        while (iR < i10) {
            y1Var.addFloat(Float.intBitsToFloat(b(iR, bArr)));
            iR += 4;
        }
        if (iR == i10) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int l(byte[] bArr, int i4, Internal.ProtobufList protobufList, g gVar) {
        f2 f2Var = (f2) protobufList;
        int iR = r(bArr, i4, gVar);
        int i10 = gVar.f18466a + iR;
        while (iR < i10) {
            iR = r(bArr, iR, gVar);
            f2Var.addInt(CodedInputStream.decodeZigZag32(gVar.f18466a));
        }
        if (iR == i10) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int m(byte[] bArr, int i4, Internal.ProtobufList protobufList, g gVar) {
        s2 s2Var = (s2) protobufList;
        int iR = r(bArr, i4, gVar);
        int i10 = gVar.f18466a + iR;
        while (iR < i10) {
            iR = t(bArr, iR, gVar);
            s2Var.addLong(CodedInputStream.decodeZigZag64(gVar.f18467b));
        }
        if (iR == i10) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int n(byte[] bArr, int i4, Internal.ProtobufList protobufList, g gVar) {
        f2 f2Var = (f2) protobufList;
        int iR = r(bArr, i4, gVar);
        int i10 = gVar.f18466a + iR;
        while (iR < i10) {
            iR = r(bArr, iR, gVar);
            f2Var.addInt(gVar.f18466a);
        }
        if (iR == i10) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int o(byte[] bArr, int i4, g gVar) {
        int iR = r(bArr, i4, gVar);
        int i10 = gVar.f18466a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i10 == 0) {
            gVar.f18468c = "";
            return iR;
        }
        gVar.f18468c = new String(bArr, iR, i10, Internal.UTF_8);
        return iR + i10;
    }

    public static int p(int i4, byte[] bArr, int i10, int i11, UnknownFieldSetLite unknownFieldSetLite, g gVar) {
        if (WireFormat.getTagFieldNumber(i4) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = WireFormat.getTagWireType(i4);
        if (tagWireType == 0) {
            int iT = t(bArr, i10, gVar);
            unknownFieldSetLite.storeField(i4, Long.valueOf(gVar.f18467b));
            return iT;
        }
        if (tagWireType == 1) {
            unknownFieldSetLite.storeField(i4, Long.valueOf(c(i10, bArr)));
            return i10 + 8;
        }
        if (tagWireType == 2) {
            int iR = r(bArr, i10, gVar);
            int i12 = gVar.f18466a;
            if (i12 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i12 > bArr.length - iR) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i12 == 0) {
                unknownFieldSetLite.storeField(i4, ByteString.EMPTY);
            } else {
                unknownFieldSetLite.storeField(i4, ByteString.copyFrom(bArr, iR, i12));
            }
            return iR + i12;
        }
        if (tagWireType != 3) {
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            unknownFieldSetLite.storeField(i4, Integer.valueOf(b(i10, bArr)));
            return i10 + 4;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        int i13 = (i4 & (-8)) | 4;
        int i14 = gVar.f18470e + 1;
        gVar.f18470e = i14;
        if (i14 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int i15 = 0;
        while (i10 < i11) {
            int iR2 = r(bArr, i10, gVar);
            i15 = gVar.f18466a;
            if (i15 == i13) {
                i10 = iR2;
                break;
            }
            i10 = p(i15, bArr, iR2, i11, unknownFieldSetLiteNewInstance, gVar);
        }
        gVar.f18470e--;
        if (i10 > i11 || i15 != i13) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        unknownFieldSetLite.storeField(i4, unknownFieldSetLiteNewInstance);
        return i10;
    }

    public static int q(int i4, byte[] bArr, int i10, g gVar) {
        int i11 = i4 & 127;
        int i12 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 >= 0) {
            gVar.f18466a = i11 | (b10 << 7);
            return i12;
        }
        int i13 = i11 | ((b10 & 127) << 7);
        int i14 = i10 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            gVar.f18466a = i13 | (b11 << 14);
            return i14;
        }
        int i15 = i13 | ((b11 & 127) << 14);
        int i16 = i10 + 3;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            gVar.f18466a = i15 | (b12 << 21);
            return i16;
        }
        int i17 = i15 | ((b12 & 127) << 21);
        int i18 = i10 + 4;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            gVar.f18466a = i17 | (b13 << 28);
            return i18;
        }
        int i19 = i17 | ((b13 & 127) << 28);
        while (true) {
            int i20 = i18 + 1;
            if (bArr[i18] >= 0) {
                gVar.f18466a = i19;
                return i20;
            }
            i18 = i20;
        }
    }

    public static int r(byte[] bArr, int i4, g gVar) {
        int i10 = i4 + 1;
        byte b10 = bArr[i4];
        if (b10 < 0) {
            return q(b10, bArr, i10, gVar);
        }
        gVar.f18466a = b10;
        return i10;
    }

    public static int s(int i4, byte[] bArr, int i10, int i11, Internal.ProtobufList protobufList, g gVar) {
        f2 f2Var = (f2) protobufList;
        int iR = r(bArr, i10, gVar);
        f2Var.addInt(gVar.f18466a);
        while (iR < i11) {
            int iR2 = r(bArr, iR, gVar);
            if (i4 != gVar.f18466a) {
                break;
            }
            iR = r(bArr, iR2, gVar);
            f2Var.addInt(gVar.f18466a);
        }
        return iR;
    }

    public static int t(byte[] bArr, int i4, g gVar) {
        int i10 = i4 + 1;
        long j = bArr[i4];
        if (j >= 0) {
            gVar.f18467b = j;
            return i10;
        }
        int i11 = i4 + 2;
        byte b10 = bArr[i10];
        long j10 = (j & 127) | (((long) (b10 & 127)) << 7);
        int i12 = 7;
        while (b10 < 0) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            i12 += 7;
            j10 |= ((long) (b11 & 127)) << i12;
            b10 = b11;
            i11 = i13;
        }
        gVar.f18467b = j10;
        return i11;
    }

    public static int u(Object obj, x3 x3Var, byte[] bArr, int i4, int i10, int i11, g gVar) {
        e3 e3Var = (e3) x3Var;
        int i12 = gVar.f18470e + 1;
        gVar.f18470e = i12;
        if (i12 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iH = e3Var.H(obj, bArr, i4, i10, i11, gVar);
        gVar.f18470e--;
        gVar.f18468c = obj;
        return iH;
    }

    public static int v(Object obj, x3 x3Var, byte[] bArr, int i4, int i10, g gVar) {
        int iQ = i4 + 1;
        int i11 = bArr[i4];
        if (i11 < 0) {
            iQ = q(i11, bArr, iQ, gVar);
            i11 = gVar.f18466a;
        }
        int i12 = iQ;
        if (i11 < 0 || i11 > i10 - i12) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i13 = gVar.f18470e + 1;
        gVar.f18470e = i13;
        if (i13 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int i14 = i12 + i11;
        x3Var.g(obj, bArr, i12, i14, gVar);
        gVar.f18470e--;
        gVar.f18468c = obj;
        return i14;
    }

    public static int w(int i4, byte[] bArr, int i10, int i11, g gVar) {
        if (WireFormat.getTagFieldNumber(i4) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = WireFormat.getTagWireType(i4);
        if (tagWireType == 0) {
            return t(bArr, i10, gVar);
        }
        if (tagWireType == 1) {
            return i10 + 8;
        }
        if (tagWireType == 2) {
            return r(bArr, i10, gVar) + gVar.f18466a;
        }
        if (tagWireType != 3) {
            if (tagWireType == 5) {
                return i10 + 4;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i12 = (i4 & (-8)) | 4;
        int i13 = 0;
        while (i10 < i11) {
            i10 = r(bArr, i10, gVar);
            i13 = gVar.f18466a;
            if (i13 == i12) {
                break;
            }
            i10 = w(i13, bArr, i10, i11, gVar);
        }
        if (i10 > i11 || i13 != i12) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i10;
    }
}
