package com.google.android.gms.internal.ads;

import com.unity3d.ads.BuildConfig;
import com.unity3d.services.core.device.MimeTypes;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v3 implements p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v61 f13780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13781b;

    public v3(int i4, r71 r71Var) {
        this.f13781b = i4;
        this.f13780a = r71Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static v3 a(int i4, bn0 bn0Var) {
        String str;
        String str2;
        p3 w3Var;
        String str3;
        r41.w(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i10 = bn0Var.f6619c;
        int iA = -2;
        int i11 = 0;
        while (bn0Var.B() > 8) {
            int iC = bn0Var.c();
            int iC2 = bn0Var.f6618b + bn0Var.c();
            bn0Var.C(iC2);
            if (iC != 1414744396) {
                t3 t3Var = null;
                switch (iC) {
                    case 1718776947:
                        if (iA != 2) {
                            if (iA == 1) {
                                int iM = bn0Var.M();
                                if (iM == 1) {
                                    str2 = "audio/raw";
                                } else if (iM == 85) {
                                    str2 = "audio/mpeg";
                                } else if (iM == 255) {
                                    str2 = "audio/mp4a-latm";
                                } else if (iM != 8192) {
                                    str2 = iM != 8193 ? null : "audio/vnd.dts";
                                } else {
                                    str2 = "audio/ac3";
                                }
                                if (str2 != null) {
                                    int iM2 = bn0Var.M();
                                    int iC3 = bn0Var.c();
                                    bn0Var.G(6);
                                    int iB = zr0.b(bn0Var.M(), ByteOrder.LITTLE_ENDIAN);
                                    int iM3 = bn0Var.B() > 0 ? bn0Var.M() : 0;
                                    nx1 nx1Var = new nx1();
                                    nx1Var.e(str2);
                                    nx1Var.G = iM2;
                                    nx1Var.I = iC3;
                                    if (str2.equals("audio/raw") && iB != 0) {
                                        nx1Var.J = iB;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && iM3 > 0) {
                                        byte[] bArr = new byte[iM3];
                                        bn0Var.H(bArr, 0, iM3);
                                        nx1Var.f11040q = v61.j(bArr);
                                    }
                                    w3Var = new w3(new jy1(nx1Var));
                                } else {
                                    a4.a.s(new StringBuilder(String.valueOf(iM).length() + 43), "Ignoring track with unsupported format tag ", iM, "StreamFormatChunk");
                                }
                            } else {
                                String str4 = zr0.f15760a;
                                switch (iA) {
                                    case -2:
                                        str = "none";
                                        break;
                                    case -1:
                                        str = "unknown";
                                        break;
                                    case 0:
                                        str = BuildConfig.FLAVOR;
                                        break;
                                    case 1:
                                        str = MimeTypes.BASE_TYPE_AUDIO;
                                        break;
                                    case 2:
                                        str = MimeTypes.BASE_TYPE_VIDEO;
                                        break;
                                    case 3:
                                        str = "text";
                                        break;
                                    case 4:
                                        str = "image";
                                        break;
                                    case 5:
                                        str = "metadata";
                                        break;
                                    default:
                                        str = "camera motion";
                                        break;
                                }
                                yv0.A("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(str));
                            }
                            w3Var = t3Var;
                            break;
                        } else {
                            bn0Var.G(4);
                            int iC4 = bn0Var.c();
                            int iC5 = bn0Var.c();
                            bn0Var.G(4);
                            int iC6 = bn0Var.c();
                            switch (iC6) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str3 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str3 = MimeTypes.VIDEO_H264;
                                    break;
                                case 842289229:
                                    str3 = "video/mp42";
                                    break;
                                case 859066445:
                                    str3 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str3 = "video/mjpeg";
                                    break;
                                default:
                                    str3 = null;
                                    break;
                            }
                            if (str3 != null) {
                                nx1 nx1Var2 = new nx1();
                                nx1Var2.f11044u = iC4;
                                nx1Var2.f11045v = iC5;
                                nx1Var2.e(str3);
                                w3Var = new w3(new jy1(nx1Var2));
                            } else {
                                a4.a.s(new StringBuilder(String.valueOf(iC6).length() + 44), "Ignoring track with unsupported compression ", iC6, "StreamFormatChunk");
                                w3Var = t3Var;
                            }
                        }
                        break;
                    case 1751742049:
                        int iC7 = bn0Var.c();
                        bn0Var.G(8);
                        int iC8 = bn0Var.c();
                        int iC9 = bn0Var.c();
                        bn0Var.G(4);
                        bn0Var.c();
                        bn0Var.G(12);
                        w3Var = new s3(iC7, iC8, iC9);
                        break;
                    case 1752331379:
                        int iC10 = bn0Var.c();
                        bn0Var.G(12);
                        bn0Var.c();
                        int iC11 = bn0Var.c();
                        int iC12 = bn0Var.c();
                        bn0Var.G(4);
                        int iC13 = bn0Var.c();
                        int iC14 = bn0Var.c();
                        bn0Var.G(4);
                        t3Var = new t3(iC10, iC11, iC12, iC13, iC14, bn0Var.c());
                        w3Var = t3Var;
                        break;
                    case 1852994675:
                        w3Var = new x3(bn0Var.k(bn0Var.B(), StandardCharsets.UTF_8));
                        break;
                    default:
                        w3Var = t3Var;
                        break;
                }
            } else {
                w3Var = a(bn0Var.c(), bn0Var);
            }
            if (w3Var != null) {
                if (w3Var.zza() == 1752331379) {
                    iA = ((t3) w3Var).a();
                }
                int length = objArrCopyOf.length;
                int i12 = i11 + 1;
                int iD = p61.d(length, i12);
                if (iD > length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
                }
                objArrCopyOf[i11] = w3Var;
                i11 = i12;
            }
            bn0Var.E(iC2);
            bn0Var.C(i10);
        }
        return new v3(i4, v61.p(objArrCopyOf, i11));
    }

    public final p3 b(Class cls) {
        v61 v61Var = this.f13780a;
        int size = v61Var.size();
        int i4 = 0;
        while (i4 < size) {
            p3 p3Var = (p3) v61Var.get(i4);
            i4++;
            if (p3Var.getClass() == cls) {
                return p3Var;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.p3
    public final int zza() {
        return this.f13781b;
    }
}
