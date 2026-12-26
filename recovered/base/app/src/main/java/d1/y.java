package d1;

import com.google.protobuf.CodedOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class y implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final oc.b f19356a = new oc.b(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f19357b;

    static {
        a(1.0f);
        a(-1.0f);
        f19357b = Float.intBitsToFloat(1056964608);
    }

    public static short a(float f10) {
        int i4;
        f19356a.getClass();
        int iFloatToRawIntBits = Float.floatToRawIntBits(f10);
        int i10 = iFloatToRawIntBits >>> 31;
        int i11 = (iFloatToRawIntBits >>> 23) & 255;
        int i12 = 8388607 & iFloatToRawIntBits;
        int i13 = 31;
        int i14 = 0;
        if (i11 != 255) {
            int i15 = i11 - 112;
            if (i15 >= 31) {
                i13 = 49;
            } else {
                if (i15 > 0) {
                    i14 = i12 >> 13;
                    if ((iFloatToRawIntBits & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        i4 = (((i15 << 10) | i14) + 1) | (i10 << 15);
                    } else {
                        i13 = i15;
                    }
                    return (short) i4;
                }
                if (i15 >= -10) {
                    int i16 = (8388608 | i12) >> (1 - i15);
                    if ((i16 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        i16 += 8192;
                    }
                    i13 = 0;
                    i14 = i16 >> 13;
                } else {
                    i13 = 0;
                }
            }
        } else if (i12 != 0) {
            i14 = 512;
        }
        i4 = (i10 << 15) | (i13 << 10) | i14;
        return (short) i4;
    }

    public static final float b(short s3) {
        int i4;
        int i10;
        int i11;
        int i12 = Short.MIN_VALUE & s3;
        int i13 = ((65535 & s3) >>> 10) & 31;
        int i14 = s3 & 1023;
        if (i13 != 0) {
            int i15 = i14 << 13;
            if (i13 == 31) {
                i4 = 255;
                if (i15 != 0) {
                    i15 |= 4194304;
                }
            } else {
                i4 = i13 + 112;
            }
            int i16 = i4;
            i10 = i15;
            i11 = i16;
        } else {
            if (i14 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i14 + 1056964608) - f19357b;
                return i12 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i11 = 0;
            i10 = 0;
        }
        return Float.intBitsToFloat((i11 << 23) | (i12 << 16) | i10);
    }
}
