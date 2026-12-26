package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import com.unity3d.services.core.device.MimeTypes;
import java.security.NoSuchAlgorithmException;
import java.security.spec.ECParameterSpec;
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class an1 {
    public static /* synthetic */ String a(int i4) {
        switch (i4) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            default:
                return "END_DOCUMENT";
        }
    }

    public static Date b(long j) {
        return new Date((j - 2082844800) * 1000);
    }

    public static int c(boolean z2) {
        List supportedPerformancePoints;
        try {
            nx1 nx1Var = new nx1();
            nx1Var.e(MimeTypes.VIDEO_H264);
            jy1 jy1Var = new jy1(nx1Var);
            if (jy1Var.f9560o != null) {
                r71 r71VarB = dz1.b(qx1.f12190e, jy1Var, z2, false);
                for (int i4 = 0; i4 < r71VarB.f12348d; i4++) {
                    MediaCodecInfo.VideoCapabilities videoCapabilities = ((uy1) r71VarB.get(i4)).f13714d.getVideoCapabilities();
                    if (videoCapabilities != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        a9.a.g();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointC = a9.a.c();
                        for (int i10 = 0; i10 < supportedPerformancePoints.size(); i10++) {
                            if (a9.a.e(supportedPerformancePoints.get(i10)).covers(performancePointC)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (az1 unused) {
        }
        return 0;
    }

    public static ECParameterSpec d(ym1 ym1Var) throws NoSuchAlgorithmException {
        int iOrdinal = ym1Var.ordinal();
        if (iOrdinal == 0) {
            return te1.f13214a;
        }
        if (iOrdinal == 1) {
            return te1.f13215b;
        }
        if (iOrdinal == 2) {
            return te1.f13216c;
        }
        throw new NoSuchAlgorithmException("curve not implemented:".concat(ym1Var.toString()));
    }

    public static byte[] e(byte[] bArr) {
        int length;
        int i4 = 0;
        while (true) {
            length = bArr.length;
            if (i4 >= length || bArr[i4] != 0) {
                break;
            }
            i4++;
        }
        if (i4 == length) {
            i4 = length - 1;
        }
        int i10 = (bArr[i4] & 128) == 128 ? 1 : 0;
        int i11 = length - i4;
        byte[] bArr2 = new byte[i11 + i10];
        System.arraycopy(bArr, i4, bArr2, i10, i11);
        return bArr2;
    }
}
