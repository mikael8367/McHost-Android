package cf;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eh f3636a = new eh();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f3637b = th.F(new dh("mace3d", "c2be6fe7fa620ab137ac58cbc02fa83df7e412d76a7693734571ff0e6d6e39e6", "6457bcffd23f10dd8322a7b85550a01846411dd78e8d73d1ebcac701a1450ce9"), new dh("holdmyitems", "d1d424b7a5f7ba6a1320a9bad42165b9137e4878afe4646c5aaf8297332b4ded", "60bb45c74b55ce9cf368f7fae85f0b9d171cd4f7c6434af6a89a6b14a69e6c53"), new dh("continuity", "1e44a580d2aced08640e58f2946eec8e474b3669deb24cee3c4cb60ed00e5590", "9c94b99a7f8042b4083b8bf274340c51ff93665f26dfd3e4920743945ed92df7"));

    public static String a(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new of(11), 30);
    }

    public static byte[] b(byte[] raw) throws IOException {
        kotlin.jvm.internal.m.f(raw, "raw");
        int length = raw.length;
        if (18 > length || length >= 65536) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Iterator it = f3637b.iterator();
        Object obj = null;
        int i4 = 0;
        Object obj2 = null;
        boolean z2 = false;
        while (true) {
            if (!it.hasNext()) {
                if (!z2) {
                    break;
                }
                obj = obj2;
                break;
            }
            Object next = it.next();
            if (((dh) next).f3549b.equals(a(raw))) {
                if (z2) {
                    break;
                }
                obj2 = next;
                z2 = true;
            }
        }
        dh dhVar = (dh) obj;
        if (dhVar == null) {
            throw new IllegalStateException("Unreviewed entrypoint");
        }
        if (Arrays.equals(wf.l.C(raw, 0, 4), new byte[]{-54, -2, -70, -66})) {
            char c10 = 6;
            if (c(6, raw) == 65) {
                int iC = c(8, raw);
                if (iC >= 65532) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i10 = 1;
                int i11 = 10;
                while (i10 < iC) {
                    if (i11 >= raw.length) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    int i12 = i11 + 1;
                    int i13 = raw[i11] & 255;
                    switch (i13) {
                        case 1:
                            int i14 = i11 + 3;
                            int iC2 = c(i12, raw) + i14;
                            if (iC2 > raw.length) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            linkedHashMap.put(Integer.valueOf(i10), wf.l.C(raw, i14, iC2));
                            i11 = iC2;
                            break;
                            break;
                        case 2:
                        case 13:
                        case 14:
                        default:
                            throw new IllegalStateException(l.c.e(i13, "Unknown pool tag ").toString());
                        case 3:
                        case 4:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 17:
                        case 18:
                            i11 += 5;
                            break;
                        case 5:
                        case 6:
                            i11 += 9;
                            i10++;
                            break;
                        case 7:
                        case 8:
                        case 16:
                        case 19:
                        case 20:
                            i11 += 3;
                            break;
                        case 15:
                            i11 += 4;
                            break;
                    }
                    if (i11 > raw.length) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    i10++;
                }
                int i15 = i11 + 6;
                int i16 = 2;
                int iC3 = (c(i15, raw) * 2) + 2 + i15;
                if (iC3 > raw.length) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i17 = 0;
                while (i17 < i16) {
                    char c11 = c10;
                    int iC4 = c(iC3, raw);
                    iC3 += 2;
                    if (iC4 > 2048) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    for (int i18 = i4; i18 < iC4; i18++) {
                        int iC5 = c(iC3 + 6, raw);
                        iC3 += 8;
                        if (iC5 > 64) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        int i19 = 0;
                        while (i19 < iC5) {
                            int i20 = i16;
                            iC3 += d(iC3 + 2, raw) + 6;
                            if (iC3 > raw.length) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            i19++;
                            i16 = i20;
                        }
                    }
                    i17++;
                    c10 = c11;
                    i4 = 0;
                }
                int i21 = i16;
                int iC6 = c(iC3, raw);
                int i22 = iC3 + 2;
                if (iC6 > 64) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i23 = -1;
                int i24 = 0;
                while (i24 < iC6) {
                    int iD = d(i22 + 2, raw);
                    int i25 = iD + 6 + i22;
                    if (i25 > raw.length) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    byte[] bArr = (byte[]) wf.z.m0(Integer.valueOf(c(i22, raw)), linkedHashMap);
                    Charset charset = sg.a.f32172a;
                    byte[] bytes = "RuntimeVisibleAnnotations".getBytes(charset);
                    kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                    if (Arrays.equals(bArr, bytes)) {
                        if (i23 >= 0 || iD != 11 || c(i22 + 6, raw) != 1 || c(i22 + 10, raw) != 1) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        byte[] bArr2 = (byte[]) wf.z.m0(Integer.valueOf(c(i22 + 8, raw)), linkedHashMap);
                        byte[] bytes2 = "Lnet/neoforged/fml/common/Mod;".getBytes(charset);
                        kotlin.jvm.internal.m.e(bytes2, "getBytes(...)");
                        if (!Arrays.equals(bArr2, bytes2)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        byte[] bArr3 = (byte[]) wf.z.m0(Integer.valueOf(c(i22 + 12, raw)), linkedHashMap);
                        byte[] bytes3 = "value".getBytes(charset);
                        kotlin.jvm.internal.m.e(bytes3, "getBytes(...)");
                        if (!Arrays.equals(bArr3, bytes3) || raw[i22 + 14] != 115) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        byte[] bArr4 = (byte[]) wf.z.m0(Integer.valueOf(c(i22 + 15, raw)), linkedHashMap);
                        byte[] bytes4 = dhVar.f3548a.getBytes(charset);
                        kotlin.jvm.internal.m.e(bytes4, "getBytes(...)");
                        if (!Arrays.equals(bArr4, bytes4)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        i23 = i22;
                    }
                    i24++;
                    i22 = i25;
                }
                if (i22 != raw.length || i23 < i11) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    Iterator it2 = th.F("dist", "Lnet/neoforged/api/distmarker/Dist;", "CLIENT").iterator();
                    while (it2.hasNext()) {
                        byte[] bytes5 = ((String) it2.next()).getBytes(sg.a.f32173b);
                        kotlin.jvm.internal.m.e(bytes5, "getBytes(...)");
                        dataOutputStream.writeByte(1);
                        dataOutputStream.writeShort(bytes5.length);
                        dataOutputStream.write(bytes5);
                    }
                    dataOutputStream.close();
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
                    try {
                        dataOutputStream2.write(raw, i23 + 6, 4);
                        dataOutputStream2.writeShort(i21);
                        dataOutputStream2.write(raw, i23 + 12, 5);
                        dataOutputStream2.writeShort(iC);
                        dataOutputStream2.writeByte(91);
                        dataOutputStream2.writeShort(1);
                        dataOutputStream2.writeByte(101);
                        dataOutputStream2.writeShort(iC + 1);
                        dataOutputStream2.writeShort(iC + 2);
                        dataOutputStream2.close();
                        if (byteArrayOutputStream2.size() != 21) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                        DataOutputStream dataOutputStream3 = new DataOutputStream(byteArrayOutputStream3);
                        try {
                            dataOutputStream3.write(raw, 0, 8);
                            dataOutputStream3.writeShort(iC + 3);
                            dataOutputStream3.write(raw, 10, i11 - 10);
                            dataOutputStream3.write(byteArrayOutputStream.toByteArray());
                            dataOutputStream3.write(raw, i11, i23 - i11);
                            dataOutputStream3.writeShort(c(i23, raw));
                            dataOutputStream3.writeInt(21);
                            dataOutputStream3.write(byteArrayOutputStream2.toByteArray());
                            dataOutputStream3.write(raw, i23 + 17, (raw.length - i23) - 17);
                            dataOutputStream3.close();
                            byte[] byteArray = byteArrayOutputStream3.toByteArray();
                            kotlin.jvm.internal.m.c(byteArray);
                            if (kotlin.jvm.internal.m.a(a(byteArray), dhVar.f3550c)) {
                                return byteArray;
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                v6.a.e(dataOutputStream3, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            v6.a.e(dataOutputStream2, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        v6.a.e(dataOutputStream, th6);
                        throw th7;
                    }
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final int c(int i4, byte[] bArr) {
        if (i4 < 0 || i4 + 2 > bArr.length) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return (bArr[i4 + 1] & 255) | ((bArr[i4] & 255) << 8);
    }

    public static final int d(int i4, byte[] bArr) {
        if (i4 < 0 || i4 + 4 > bArr.length) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Iterator it = new pg.g(0, 3, 1).iterator();
        long j = 0;
        while (it.hasNext()) {
            j = (j << 8) | (((long) bArr[((wf.x) it).nextInt() + i4]) & 255);
        }
        if (j <= 65535) {
            return (int) j;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
