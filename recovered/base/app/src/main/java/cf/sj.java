package cf;

import android.database.SQLException;
import com.google.android.gms.internal.ads.ko1;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.RoundingMode;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f4866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4869d;

    public static int A(byte[] bArr, int i4, com.google.android.gms.internal.play_billing.h2 h2Var, ko1 ko1Var) throws com.google.android.gms.internal.play_billing.l2 {
        com.google.android.gms.internal.play_billing.d2 d2Var = (com.google.android.gms.internal.play_billing.d2) h2Var;
        int iD = D(bArr, i4, ko1Var);
        int i10 = ko1Var.f9895a + iD;
        while (iD < i10) {
            iD = D(bArr, iD, ko1Var);
            d2Var.d(ko1Var.f9895a);
        }
        if (iD == i10) {
            return iD;
        }
        throw new com.google.android.gms.internal.play_billing.l2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3 A[PHI: r5
      0x00a3: PHI (r5v6 byte) = (r5v5 byte), (r5v9 byte) binds: [B:45:0x009e, B:47:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00bb A[SYNTHETIC] */
    public static int B(byte[] bArr, int i4, ko1 ko1Var) throws com.google.android.gms.internal.play_billing.l2 {
        int iD = D(bArr, i4, ko1Var);
        int i10 = ko1Var.f9895a;
        if (i10 < 0) {
            throw new com.google.android.gms.internal.play_billing.l2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i10 == 0) {
            ko1Var.f9897c = "";
            return iD;
        }
        int i11 = com.google.android.gms.internal.play_billing.r3.f18088a;
        int length = bArr.length;
        if ((((length - iD) - i10) | iD | i10) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iD), Integer.valueOf(i10)));
        }
        int i12 = iD + i10;
        char[] cArr = new char[i10];
        int i13 = 0;
        while (iD < i12) {
            byte b10 = bArr[iD];
            if (b10 < 0) {
                break;
            }
            iD++;
            cArr[i13] = (char) b10;
            i13++;
        }
        while (iD < i12) {
            int i14 = iD + 1;
            byte b11 = bArr[iD];
            if (b11 >= 0) {
                cArr[i13] = (char) b11;
                i13++;
                iD = i14;
                while (iD < i12) {
                    byte b12 = bArr[iD];
                    if (b12 < 0) {
                        break;
                    }
                    iD++;
                    cArr[i13] = (char) b12;
                    i13++;
                }
            } else {
                if (b11 >= -32) {
                    if (b11 >= -16) {
                        if (i14 >= i12 - 2) {
                            throw new com.google.android.gms.internal.play_billing.l2("Protocol message had invalid UTF-8.");
                        }
                        byte b13 = bArr[i14];
                        int i15 = iD + 3;
                        byte b14 = bArr[iD + 2];
                        iD += 4;
                        byte b15 = bArr[i15];
                        if (!androidx.datastore.preferences.protobuf.l1.B(b13)) {
                            if ((((b13 + 112) + (b11 << 28)) >> 30) == 0 && !androidx.datastore.preferences.protobuf.l1.B(b14) && !androidx.datastore.preferences.protobuf.l1.B(b15)) {
                                int i16 = ((b13 & 63) << 12) | ((b11 & 7) << 18) | ((b14 & 63) << 6) | (b15 & 63);
                                cArr[i13] = (char) ((i16 >>> 10) + 55232);
                                cArr[i13 + 1] = (char) ((i16 & 1023) + 56320);
                                i13 += 2;
                            }
                        }
                        throw new com.google.android.gms.internal.play_billing.l2("Protocol message had invalid UTF-8.");
                    }
                    if (i14 >= i12 - 1) {
                        throw new com.google.android.gms.internal.play_billing.l2("Protocol message had invalid UTF-8.");
                    }
                    int i17 = i13 + 1;
                    int i18 = iD + 2;
                    byte b16 = bArr[i14];
                    iD += 3;
                    byte b17 = bArr[i18];
                    if (!androidx.datastore.preferences.protobuf.l1.B(b16)) {
                        if (b11 != -32) {
                            if (b11 != -19) {
                                if (!androidx.datastore.preferences.protobuf.l1.B(b17)) {
                                    cArr[i13] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i13 = i17;
                                }
                            } else if (b16 < -96) {
                                b11 = -19;
                                if (!androidx.datastore.preferences.protobuf.l1.B(b17)) {
                                    cArr[i13] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i13 = i17;
                                }
                            }
                        } else if (b16 >= -96) {
                            b11 = -32;
                            if (b11 != -19) {
                                if (!androidx.datastore.preferences.protobuf.l1.B(b17)) {
                                    cArr[i13] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i13 = i17;
                                }
                            } else if (b16 < -96) {
                                b11 = -19;
                                if (!androidx.datastore.preferences.protobuf.l1.B(b17)) {
                                    cArr[i13] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i13 = i17;
                                }
                            }
                        }
                    }
                    throw new com.google.android.gms.internal.play_billing.l2("Protocol message had invalid UTF-8.");
                }
                if (i14 >= i12) {
                    throw new com.google.android.gms.internal.play_billing.l2("Protocol message had invalid UTF-8.");
                }
                int i19 = i13 + 1;
                iD += 2;
                byte b18 = bArr[i14];
                if (b11 < -62 || androidx.datastore.preferences.protobuf.l1.B(b18)) {
                    throw new com.google.android.gms.internal.play_billing.l2("Protocol message had invalid UTF-8.");
                }
                cArr[i13] = (char) ((b18 & 63) | ((b11 & 31) << 6));
                i13 = i19;
            }
        }
        ko1Var.f9897c = new String(cArr, 0, i13);
        return i12;
    }

    public static int C(int i4, byte[] bArr, int i10, int i11, com.google.android.gms.internal.play_billing.k3 k3Var, ko1 ko1Var) throws com.google.android.gms.internal.play_billing.l2 {
        if ((i4 >>> 3) == 0) {
            throw new com.google.android.gms.internal.play_billing.l2("Protocol message contained an invalid tag (zero).");
        }
        int i12 = i4 & 7;
        if (i12 == 0) {
            int iG = G(bArr, i10, ko1Var);
            k3Var.c(i4, Long.valueOf(ko1Var.f9896b));
            return iG;
        }
        if (i12 == 1) {
            k3Var.c(i4, Long.valueOf(K(bArr, i10)));
            return i10 + 8;
        }
        if (i12 == 2) {
            int iD = D(bArr, i10, ko1Var);
            int i13 = ko1Var.f9895a;
            if (i13 < 0) {
                throw new com.google.android.gms.internal.play_billing.l2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i13 > bArr.length - iD) {
                throw new com.google.android.gms.internal.play_billing.l2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i13 == 0) {
                k3Var.c(i4, com.google.android.gms.internal.play_billing.s1.f18090b);
            } else {
                k3Var.c(i4, com.google.android.gms.internal.play_billing.s1.j(bArr, iD, i13));
            }
            return iD + i13;
        }
        if (i12 != 3) {
            if (i12 != 5) {
                throw new com.google.android.gms.internal.play_billing.l2("Protocol message contained an invalid tag (zero).");
            }
            k3Var.c(i4, Integer.valueOf(y(bArr, i10)));
            return i10 + 4;
        }
        int i14 = (i4 & (-8)) | 4;
        com.google.android.gms.internal.play_billing.k3 k3VarB = com.google.android.gms.internal.play_billing.k3.b();
        int i15 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i15;
        if (i15 >= 100) {
            throw new com.google.android.gms.internal.play_billing.l2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i16 = 0;
        while (i10 < i11) {
            int iD2 = D(bArr, i10, ko1Var);
            int i17 = ko1Var.f9895a;
            if (i17 == i14) {
                i16 = i17;
                i10 = iD2;
                break;
            }
            i10 = C(i17, bArr, iD2, i11, k3VarB, ko1Var);
            i16 = i17;
        }
        ko1Var.f9898d--;
        if (i10 > i11 || i16 != i14) {
            throw new com.google.android.gms.internal.play_billing.l2("Failed to parse the message.");
        }
        k3Var.c(i4, k3VarB);
        return i10;
    }

    public static int D(byte[] bArr, int i4, ko1 ko1Var) {
        int i10 = i4 + 1;
        byte b10 = bArr[i4];
        if (b10 < 0) {
            return E(b10, i10, ko1Var, bArr);
        }
        ko1Var.f9895a = b10;
        return i10;
    }

    public static int E(int i4, int i10, ko1 ko1Var, byte[] bArr) {
        byte b10 = bArr[i10];
        int i11 = i10 + 1;
        int i12 = i4 & 127;
        if (b10 >= 0) {
            ko1Var.f9895a = i12 | (b10 << 7);
            return i11;
        }
        int i13 = i12 | ((b10 & 127) << 7);
        int i14 = i10 + 2;
        byte b11 = bArr[i11];
        if (b11 >= 0) {
            ko1Var.f9895a = i13 | (b11 << 14);
            return i14;
        }
        int i15 = i13 | ((b11 & 127) << 14);
        int i16 = i10 + 3;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            ko1Var.f9895a = i15 | (b12 << 21);
            return i16;
        }
        int i17 = i15 | ((b12 & 127) << 21);
        int i18 = i10 + 4;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            ko1Var.f9895a = i17 | (b13 << 28);
            return i18;
        }
        int i19 = i17 | ((b13 & 127) << 28);
        while (true) {
            int i20 = i18 + 1;
            if (bArr[i18] >= 0) {
                ko1Var.f9895a = i19;
                return i20;
            }
            i18 = i20;
        }
    }

    public static int F(int i4, byte[] bArr, int i10, int i11, com.google.android.gms.internal.play_billing.h2 h2Var, ko1 ko1Var) {
        com.google.android.gms.internal.play_billing.d2 d2Var = (com.google.android.gms.internal.play_billing.d2) h2Var;
        int iD = D(bArr, i10, ko1Var);
        d2Var.d(ko1Var.f9895a);
        while (iD < i11) {
            int iD2 = D(bArr, iD, ko1Var);
            if (i4 != ko1Var.f9895a) {
                break;
            }
            iD = D(bArr, iD2, ko1Var);
            d2Var.d(ko1Var.f9895a);
        }
        return iD;
    }

    public static int G(byte[] bArr, int i4, ko1 ko1Var) {
        long j = bArr[i4];
        int i10 = i4 + 1;
        if (j >= 0) {
            ko1Var.f9896b = j;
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
        ko1Var.f9896b = j10;
        return i11;
    }

    public static int H(Object obj, com.google.android.gms.internal.play_billing.c3 c3Var, byte[] bArr, int i4, int i10, int i11, ko1 ko1Var) throws com.google.android.gms.internal.play_billing.l2 {
        com.google.android.gms.internal.play_billing.w2 w2Var = (com.google.android.gms.internal.play_billing.w2) c3Var;
        int i12 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i12;
        if (i12 >= 100) {
            throw new com.google.android.gms.internal.play_billing.l2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iR = w2Var.r(obj, bArr, i4, i10, i11, ko1Var);
        ko1Var.f9898d--;
        ko1Var.f9897c = obj;
        return iR;
    }

    public static int I(Object obj, com.google.android.gms.internal.play_billing.c3 c3Var, byte[] bArr, int i4, int i10, ko1 ko1Var) throws com.google.android.gms.internal.play_billing.l2 {
        int iE = i4 + 1;
        int i11 = bArr[i4];
        if (i11 < 0) {
            iE = E(i11, iE, ko1Var, bArr);
            i11 = ko1Var.f9895a;
        }
        int i12 = iE;
        if (i11 < 0 || i11 > i10 - i12) {
            throw new com.google.android.gms.internal.play_billing.l2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i13 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i13;
        if (i13 >= 100) {
            throw new com.google.android.gms.internal.play_billing.l2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i14 = i12 + i11;
        c3Var.b(obj, bArr, i12, i14, ko1Var);
        ko1Var.f9898d--;
        ko1Var.f9897c = obj;
        return i14;
    }

    public static int J(int i4, byte[] bArr, int i10, int i11, ko1 ko1Var) throws com.google.android.gms.internal.play_billing.l2 {
        if ((i4 >>> 3) == 0) {
            throw new com.google.android.gms.internal.play_billing.l2("Protocol message contained an invalid tag (zero).");
        }
        int i12 = i4 & 7;
        if (i12 == 0) {
            return G(bArr, i10, ko1Var);
        }
        if (i12 == 1) {
            return i10 + 8;
        }
        if (i12 == 2) {
            return D(bArr, i10, ko1Var) + ko1Var.f9895a;
        }
        if (i12 != 3) {
            if (i12 == 5) {
                return i10 + 4;
            }
            throw new com.google.android.gms.internal.play_billing.l2("Protocol message contained an invalid tag (zero).");
        }
        int i13 = (i4 & (-8)) | 4;
        int i14 = 0;
        while (i10 < i11) {
            i10 = D(bArr, i10, ko1Var);
            i14 = ko1Var.f9895a;
            if (i14 == i13) {
                break;
            }
            i10 = J(i14, bArr, i10, i11, ko1Var);
        }
        if (i10 > i11 || i14 != i13) {
            throw new com.google.android.gms.internal.play_billing.l2("Failed to parse the message.");
        }
        return i10;
    }

    public static long K(byte[] bArr, int i4) {
        return (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48) | ((((long) bArr[i4 + 7]) & 255) << 56);
    }

    public static final void a(x0.o oVar, kg.c cVar, l0.o oVar2, int i4) throws Throwable {
        int i10;
        oVar2.X(-932836462);
        if ((i4 & 14) == 0) {
            i10 = (oVar2.g(oVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 112) == 0) {
            i10 |= oVar2.i(cVar) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            we.c.c(oVar2, androidx.compose.ui.draw.a.a(oVar, cVar));
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.i(oVar, i4, 7, cVar);
        }
    }

    public static final void b(t0.a aVar, l0.o oVar, int i4) throws Throwable {
        oVar.X(674185128);
        if ((i4 & 11) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            l0.i2 i2Var = u0.l.f33224a;
            u0.j jVar = (u0.j) oVar.l(i2Var);
            z.d0 d0Var = new z.d0(jVar, 1);
            u0.m mVar = u0.n.f33227a;
            z.f0 f0Var = (z.f0) we.c.k(new Object[]{jVar}, new u0.m(z.e0.f36817a, d0Var), new s1.f0(jVar, 22), oVar, 4);
            l0.p.a(i2Var.a(f0Var), t0.f.b(oVar, 1863926504, new f0.a0(f0Var, aVar, 21)), oVar, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new j0.e(aVar, i4, 5);
        }
    }

    public static final Exception c(k3.a aVar, String str, Exception exc) throws m3.a {
        if (!(exc instanceof l3.a)) {
            if (exc instanceof l3.b) {
                return new l3.b(aVar, str);
            }
            throw new m3.a();
        }
        String type = "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/".concat(aVar.f25423a);
        kotlin.jvm.internal.m.f(type, "type");
        l3.a aVar2 = new l3.a(str, type);
        if (type.length() > 0) {
            return aVar2;
        }
        throw new IllegalArgumentException("type must not be empty");
    }

    public static rj d(File file, String minecraft, q7 q7Var, String str, int i4) throws IOException {
        File[] fileArrListFiles;
        long j;
        int i10;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (!minecraft.equals("1.20.1") || q7Var != q7.f4674c || !str.equals("0.15.11") || i4 != 17 || !file.isDirectory() || Files.isSymbolicLink(file.toPath())) {
            return null;
        }
        File file2 = new File(file, "mods");
        if (!file2.isDirectory() || Files.isSymbolicLink(file2.toPath()) || !kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) || (fileArrListFiles = file2.listFiles()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file3 : fileArrListFiles) {
            if (a4.a.w(file3, file3, "jar")) {
                arrayList.add(file3);
            }
        }
        int size = arrayList.size();
        boolean z2 = true;
        if (1 > size || size >= 513) {
            return null;
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj = arrayList.get(i11);
                i11++;
                File file4 = (File) obj;
                if (!file4.isFile() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                    return null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i12 = 0;
        while (true) {
            j = 495729;
            if (i12 >= size3) {
                break;
            }
            Object obj2 = arrayList.get(i12);
            i12++;
            File file5 = (File) obj2;
            if (file5.length() == 495729 && a4.a.y(file5, "SHA-256", "12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f")) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() != 1) {
            return null;
        }
        File file6 = (File) wf.m.E0(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        int size4 = arrayList.size();
        int i13 = 0;
        while (i13 < size4) {
            Object obj3 = arrayList.get(i13);
            i13++;
            boolean z8 = z2;
            if (!kotlin.jvm.internal.m.a((File) obj3, file6)) {
                arrayList3.add(obj3);
            }
            z2 = z8;
        }
        boolean z10 = z2;
        int iJ0 = wf.a0.j0(wf.n.T(arrayList3, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        int size5 = arrayList3.size();
        int i14 = 0;
        while (i14 < size5) {
            Object obj4 = arrayList3.get(i14);
            i14++;
            long j10 = j;
            File file7 = (File) obj4;
            a4.a.p(file7, file7, "SHA-256", linkedHashMap, obj4);
            j = j10;
        }
        long j11 = j;
        InputStream resourceAsStream = sj.class.getResourceAsStream("/mchost-compat/stacc-153-original-field-annotation.jar");
        if (resourceAsStream == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        try {
            byte[] bArr = new byte[490392];
            int i15 = 0;
            while (i15 < 490392 && (i10 = resourceAsStream.read(bArr, i15, 490392 - i15)) >= 0) {
                if (i10 <= 0) {
                    throw new IllegalStateException("Check failed.");
                }
                i15 += i10;
            }
            if (i15 != 490391) {
                throw new IllegalStateException("Check failed.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i15);
            kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
            resourceAsStream.close();
            File file8 = new File(file, ".mchost-compat-backups");
            if (Files.isSymbolicLink(file8.toPath()) || !kotlin.jvm.internal.m.a(file8.getCanonicalFile().getParentFile(), file.getCanonicalFile())) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file8.isDirectory() && !file8.mkdir()) {
                throw new IllegalStateException("Check failed.");
            }
            File file9 = new File(file8, "12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f.jar.original");
            if (Files.isSymbolicLink(file9.toPath())) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file9.exists()) {
                if (!file9.createNewFile()) {
                    throw new IllegalStateException("Check failed.");
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file9);
                try {
                    kotlin.jvm.internal.m.c(file6);
                    FileInputStream fileInputStream = new FileInputStream(file6);
                    try {
                        s5.r.g(fileInputStream, fileOutputStream, 8192);
                        fileInputStream.close();
                        fileOutputStream.getFD().sync();
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(fileInputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        v6.a.e(fileOutputStream, th4);
                        throw th5;
                    }
                }
            } else if (!file9.isFile() || !a4.a.y(file9, "SHA-256", "12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f")) {
                throw new IllegalStateException("Check failed.");
            }
            if (file9.length() != j11 || !a4.a.y(file9, "SHA-256", "12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f")) {
                throw new IllegalStateException("Check failed.");
            }
            File file10 = Files.createTempFile(file2.toPath(), "mchost-stacc-", ".tmp", new FileAttribute[0]).toFile();
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file10);
                try {
                    fileOutputStream2.write(bArrCopyOf);
                    fileOutputStream2.getFD().sync();
                    fileOutputStream2.close();
                    if (file10.length() == 490391) {
                        int i16 = 8;
                        if (kotlin.jvm.internal.m.a(d.m(file10, "SHA-256", new af.w0(i16)), "e5413557dd885b90540e9993a5023cab2f05078731337ef9249969dd99ba7649")) {
                            if (file6.length() != j11 || !kotlin.jvm.internal.m.a(d.m(file6, "SHA-256", new af.w0(i16)), "12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f")) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (!linkedHashMap.isEmpty()) {
                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                    File file11 = (File) entry.getKey();
                                    String str2 = (String) entry.getValue();
                                    kotlin.jvm.internal.m.c(file11);
                                    if (!kotlin.jvm.internal.m.a(d.m(file11, "SHA-256", new af.w0(i16)), str2)) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                }
                            }
                            Path path = file10.toPath();
                            Path path2 = file6.toPath();
                            CopyOption[] copyOptionArr = new CopyOption[2];
                            copyOptionArr[0] = StandardCopyOption.ATOMIC_MOVE;
                            copyOptionArr[z10 ? 1 : 0] = StandardCopyOption.REPLACE_EXISTING;
                            Files.move(path, path2, copyOptionArr);
                            if (file10.exists() && !file10.delete()) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (!a4.a.y(file6, "SHA-256", "e5413557dd885b90540e9993a5023cab2f05078731337ef9249969dd99ba7649")) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (!linkedHashMap.isEmpty()) {
                                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                    File file12 = (File) entry2.getKey();
                                    if (!a4.a.x(file12, file12, "SHA-256", (String) entry2.getValue())) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                }
                            }
                            File[] fileArrListFiles2 = file2.listFiles();
                            kotlin.jvm.internal.m.c(fileArrListFiles2);
                            int i17 = 0;
                            for (File file13 : fileArrListFiles2) {
                                if (a4.a.w(file13, file13, "jar")) {
                                    i17++;
                                }
                            }
                            if (i17 == arrayList.size()) {
                                return new rj(hg.l.w(hg.l.B(file9, file)), arrayList.size());
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                    }
                    throw new IllegalStateException("Check failed.");
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        v6.a.e(fileOutputStream2, th6);
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                if (!file10.exists() || file10.delete()) {
                    throw th8;
                }
                throw new IllegalStateException("Check failed.");
            }
        } catch (Throwable th9) {
            try {
                throw th9;
            } catch (Throwable th10) {
                v6.a.e(resourceAsStream, th9);
                throw th10;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (r0 > 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r4 > 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (r4 < 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int e(int r4, int r5) {
        /*
            java.math.RoundingMode r0 = java.math.RoundingMode.CEILING
            r0.getClass()
            if (r5 == 0) goto L4c
            int r1 = r4 / r5
            int r2 = r5 * r1
            int r2 = r4 - r2
            if (r2 != 0) goto L10
            goto L43
        L10:
            r4 = r4 ^ r5
            int r4 = r4 >> 31
            r4 = r4 | 1
            int[] r3 = oa.a.f28579a
            int r0 = r0.ordinal()
            r0 = r3[r0]
            switch(r0) {
                case 1: goto L41;
                case 2: goto L43;
                case 3: goto L3d;
                case 4: goto L3f;
                case 5: goto L3a;
                case 6: goto L26;
                case 7: goto L26;
                case 8: goto L26;
                default: goto L20;
            }
        L20:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>()
            throw r4
        L26:
            int r0 = java.lang.Math.abs(r2)
            int r5 = java.lang.Math.abs(r5)
            int r5 = r5 - r0
            int r0 = r0 - r5
            if (r0 != 0) goto L37
            java.math.RoundingMode r4 = java.math.RoundingMode.HALF_UP
            java.math.RoundingMode r4 = java.math.RoundingMode.HALF_EVEN
            goto L43
        L37:
            if (r0 <= 0) goto L43
            goto L3f
        L3a:
            if (r4 <= 0) goto L43
            goto L3f
        L3d:
            if (r4 >= 0) goto L43
        L3f:
            int r1 = r1 + r4
            return r1
        L41:
            if (r2 != 0) goto L44
        L43:
            return r1
        L44:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "mode was UNNECESSARY, but rounding was necessary"
            r4.<init>(r5)
            throw r4
        L4c:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "/ by zero"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.sj.e(int, int):int");
    }

    public static final void f(g5.a aVar, String sql) {
        kotlin.jvm.internal.m.f(aVar, "<this>");
        kotlin.jvm.internal.m.f(sql, "sql");
        g5.c cVarJ0 = aVar.j0(sql);
        try {
            cVarJ0.c0();
            t5.e(cVarJ0, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                t5.e(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public static Object g(ag.f fVar, Object obj, kg.e operation) {
        kotlin.jvm.internal.m.f(operation, "operation");
        return operation.invoke(obj, fVar);
    }

    public static ag.f h(ag.f fVar, ag.g key) {
        kotlin.jvm.internal.m.f(key, "key");
        if (kotlin.jvm.internal.m.a(fVar.getKey(), key)) {
            return fVar;
        }
        return null;
    }

    public static final h1.f i() {
        h1.f fVar = f4866a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.DeleteForever", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(6.0f, 19.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVarG.g(8.0f);
        gVarG.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVarG.h(18.0f, 7.0f);
        gVarG.h(6.0f, 7.0f);
        gVarG.o(12.0f);
        gVarG.c();
        gVarG.j(8.46f, 11.88f);
        gVarG.i(1.41f, -1.41f);
        gVarG.h(12.0f, 12.59f);
        gVarG.i(2.12f, -2.12f);
        gVarG.i(1.41f, 1.41f);
        gVarG.h(13.41f, 14.0f);
        gVarG.i(2.12f, 2.12f);
        gVarG.i(-1.41f, 1.41f);
        gVarG.h(12.0f, 15.41f);
        gVarG.i(-2.12f, 2.12f);
        gVarG.i(-1.41f, -1.41f);
        gVarG.h(10.59f, 14.0f);
        gVarG.i(-2.13f, -2.12f);
        gVarG.c();
        gVarG.j(15.5f, 4.0f);
        gVarG.i(-1.0f, -1.0f);
        gVarG.g(-5.0f);
        gVarG.i(-1.0f, 1.0f);
        gVarG.h(5.0f, 4.0f);
        gVarG.o(2.0f);
        gVarG.g(14.0f);
        gVarG.h(19.0f, 4.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4866a = fVarB;
        return fVarB;
    }

    public static final h1.f j() {
        h1.f fVar = f4867b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.KeyboardArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(7.41f, 8.59f));
        arrayList.add(new h1.n(12.0f, 13.17f));
        arrayList.add(new h1.v(4.59f, -4.58f));
        arrayList.add(new h1.n(18.0f, 10.0f));
        arrayList.add(new h1.v(-6.0f, 6.0f));
        arrayList.add(new h1.v(-6.0f, -6.0f));
        arrayList.add(new h1.v(1.41f, -1.41f));
        h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
        f4867b = fVarF;
        return fVarF;
    }

    public static final r5.w k(r5.w tracer, String label, androidx.room.a1 executor, kg.a aVar) {
        kotlin.jvm.internal.m.f(tracer, "tracer");
        kotlin.jvm.internal.m.f(label, "label");
        kotlin.jvm.internal.m.f(executor, "executor");
        nh.i(new n3.c(executor, tracer, label, aVar, new androidx.lifecycle.e0(0)));
        return new r5.w();
    }

    public static int l(int i4) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i4 <= 0) {
            StringBuilder sb2 = new StringBuilder(27);
            sb2.append("x (");
            sb2.append(i4);
            sb2.append(") must be > 0");
            throw new IllegalArgumentException(sb2.toString());
        }
        switch (oa.a.f28579a[roundingMode.ordinal()]) {
            case 1:
                if (!((i4 > 0) & (((i4 + (-1)) & i4) == 0))) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i4 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i4);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i4))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i4);
    }

    public static ag.h m(ag.f fVar, ag.g key) {
        kotlin.jvm.internal.m.f(key, "key");
        return kotlin.jvm.internal.m.a(fVar.getKey(), key) ? ag.i.f965a : fVar;
    }

    public static void n(File extracted, File destination, Set skipFiles, z3 z3Var) throws sc {
        kotlin.jvm.internal.m.f(extracted, "extracted");
        kotlin.jvm.internal.m.f(destination, "destination");
        kotlin.jvm.internal.m.f(skipFiles, "skipFiles");
        Iterator it = th.F("overrides", "server-overrides").iterator();
        while (it.hasNext()) {
            File file = new File(extracted, (String) it.next());
            if (file.exists()) {
                if (!file.isDirectory()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                hg.h hVar = new hg.h(hg.l.F(file));
                while (hVar.hasNext()) {
                    File file2 = (File) hVar.next();
                    z3Var.invoke();
                    boolean zIsSymbolicLink = Files.isSymbolicLink(file2.toPath());
                    wf.u uVar = wf.u.f35061a;
                    if (zIsSymbolicLink) {
                        throw new sc("UNSAFE_PATH", "Symbolic override links are not permitted.", uVar);
                    }
                    if (!file2.equals(file)) {
                        String strW = hg.l.w(hg.l.B(file2, file));
                        if (!file2.isFile() || !skipFiles.contains(strW)) {
                            File fileT = t(destination, strW);
                            if (file2.isDirectory()) {
                                if (fileT.isFile() || (!fileT.exists() && !fileT.mkdirs())) {
                                    throw new sc("PATH_COLLISION", "Override directory collision.", uVar);
                                }
                            } else {
                                if (fileT.isDirectory()) {
                                    throw new sc("PATH_COLLISION", "Override file collision.", uVar);
                                }
                                if (destination.getUsableSpace() < file2.length() + 67108864) {
                                    throw new sc("INSUFFICIENT_STORAGE", "Not enough space for overrides.", uVar);
                                }
                                File parentFile = fileT.getParentFile();
                                kotlin.jvm.internal.m.c(parentFile);
                                parentFile.mkdirs();
                                hg.l.t(file2, fileT, true, 4);
                            }
                        }
                    }
                }
            }
        }
    }

    public static ob o(String text) throws sc {
        String string;
        jb jbVar;
        String string2;
        String str = "env";
        String str2 = "compile(...)";
        kotlin.jvm.internal.m.f(text, "text");
        int length = text.length();
        wf.u uVar = wf.u.f35061a;
        if (length > 8388608) {
            throw new sc("INVALID_MANIFEST", "Manifest exceeds limit.", uVar);
        }
        try {
            JSONObject jSONObject = new JSONObject(text);
            if (jSONObject.getInt("formatVersion") != 1 || !kotlin.jvm.internal.m.a(jSONObject.getString("game"), "minecraft")) {
                throw new IllegalArgumentException("Unsupported modpack format or game.");
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("dependencies");
            Iterator<String> itKeys = jSONObject2.keys();
            kotlin.jvm.internal.m.e(itKeys, "keys(...)");
            rg.j jVarB = rg.l.B(itKeys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : (rg.a) jVarB) {
                linkedHashMap.put(obj, jSONObject2.getString((String) obj));
            }
            String str3 = (String) linkedHashMap.get("minecraft");
            if (str3 != null) {
                Pattern patternCompile = Pattern.compile("[0-9]+(?:\\.[0-9]+){1,2}");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                if (patternCompile.matcher(str3).matches()) {
                    JSONArray jSONArray = jSONObject.getJSONArray("files");
                    if (jSONArray.length() > 10000) {
                        throw new IllegalArgumentException("Too many modpack files.");
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    pg.g gVarL = l3.L(0, jSONArray.length());
                    ArrayList arrayList = new ArrayList();
                    pg.f fVarA = gVarL.iterator();
                    while (fVarA.f29952c) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(fVarA.nextInt());
                        String string3 = jSONObject3.getString("path");
                        kotlin.jvm.internal.m.e(string3, "getString(...)");
                        p(string3);
                        JSONObject jSONObject4 = jSONObject3.getJSONObject("hashes");
                        String string4 = jSONObject4.getString("sha512");
                        JSONArray jSONArray2 = jSONArray;
                        String string5 = jSONObject4.getString("sha1");
                        kotlin.jvm.internal.m.c(string4);
                        Pattern patternCompile2 = Pattern.compile("[0-9a-fA-F]{128}");
                        kotlin.jvm.internal.m.e(patternCompile2, str2);
                        if (patternCompile2.matcher(string4).matches()) {
                            kotlin.jvm.internal.m.c(string5);
                            Pattern patternCompile3 = Pattern.compile("[0-9a-fA-F]{40}");
                            kotlin.jvm.internal.m.e(patternCompile3, str2);
                            if (patternCompile3.matcher(string5).matches()) {
                                JSONArray jSONArray3 = jSONObject3.getJSONArray("downloads");
                                String str4 = str2;
                                pg.g gVarL2 = l3.L(0, jSONArray3.length());
                                pg.f fVar = fVarA;
                                ArrayList arrayList2 = new ArrayList(wf.n.T(gVarL2, 10));
                                pg.f fVarA2 = gVarL2.iterator();
                                while (fVarA2.f29952c) {
                                    int iNextInt = fVarA2.nextInt();
                                    w8 w8Var = w8.f5168a;
                                    String string6 = jSONArray3.getString(iNextInt);
                                    kotlin.jvm.internal.m.e(string6, "getString(...)");
                                    arrayList2.add(w8.a(string6));
                                }
                                if (arrayList2.isEmpty() || arrayList2.size() > 8) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                long j = jSONObject3.getLong("fileSize");
                                if (1 > j || j >= 1073741825) {
                                    throw new IllegalArgumentException("Unsupported file size.");
                                }
                                if (jSONObject3.has(str) && !(jSONObject3.get(str) instanceof JSONObject)) {
                                    throw new IllegalArgumentException("Invalid file environment.");
                                }
                                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject(str);
                                String str5 = "required";
                                if (jSONObjectOptJSONObject != null && !wf.l.W(new String[]{"required", "optional", "unsupported"}).contains(jSONObjectOptJSONObject.getString("client"))) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (jSONObjectOptJSONObject == null || (string = jSONObjectOptJSONObject.getString("server")) == null) {
                                    string = "required";
                                }
                                if (!wf.l.W(new String[]{"required", "optional", "unsupported"}).contains(string)) {
                                    throw new IllegalArgumentException("Unknown server environment.");
                                }
                                jb jbVar2 = new jb(string3, j, string4, string5, arrayList2, string);
                                if (jSONObjectOptJSONObject != null && (string2 = jSONObjectOptJSONObject.getString("client")) != null) {
                                    str5 = string2;
                                }
                                Locale ROOT = Locale.ROOT;
                                kotlin.jvm.internal.m.e(ROOT, "ROOT");
                                String lowerCase = string3.toLowerCase(ROOT);
                                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                vf.g gVar = (vf.g) linkedHashMap2.get(lowerCase);
                                if (gVar == null) {
                                    linkedHashMap2.put(lowerCase, new vf.g(jbVar2, str5));
                                    jbVar = jbVar2;
                                } else {
                                    if (!gVar.equals(new vf.g(jbVar2, str5))) {
                                        throw new IllegalArgumentException(("Conflicting duplicate modpack path: " + sg.k.T0(100, string3) + '.').toString());
                                    }
                                    jbVar = null;
                                }
                                if (jbVar != null) {
                                    arrayList.add(jbVar);
                                }
                                jSONArray = jSONArray2;
                                str2 = str4;
                                fVarA = fVar;
                                str = str;
                            }
                        }
                        throw new IllegalArgumentException("Invalid file checksum.");
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        if (!((jb) obj2).f4061f.equals("unsupported")) {
                            arrayList3.add(obj2);
                        }
                    }
                    int size2 = arrayList3.size();
                    long j10 = 0;
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj3 = arrayList3.get(i10);
                        i10++;
                        j10 += ((jb) obj3).f4057b;
                    }
                    if (j10 > 4294967296L) {
                        throw new IllegalArgumentException("Modpack exceeds device installation limits.");
                    }
                    String string7 = jSONObject.getString("versionId");
                    kotlin.jvm.internal.m.e(string7, "getString(...)");
                    String string8 = jSONObject.getString(MediationMetaData.KEY_NAME);
                    kotlin.jvm.internal.m.e(string8, "getString(...)");
                    String strOptString = jSONObject.optString("summary");
                    kotlin.jvm.internal.m.c(strOptString);
                    return new ob(string7, string8, !sg.k.s0(strOptString) ? strOptString : null, linkedHashMap, arrayList);
                }
            }
            throw new IllegalArgumentException("Minecraft release is missing or unsupported.");
        } catch (sc e10) {
            throw e10;
        } catch (Exception e11) {
            String message = e11.getMessage();
            throw new sc("INVALID_MANIFEST", message != null ? sg.k.T0(160, message) : "Invalid modpack manifest.", uVar);
        }
    }

    public static void p(String value) throws sc {
        kotlin.jvm.internal.m.f(value, "value");
        if (!sg.k.s0(value) && value.length() <= 1024 && !sg.k.J0(value)) {
            for (int i4 = 0; i4 < value.length(); i4++) {
                char cCharAt = value.charAt(i4);
                if (cCharAt != '\\' && cCharAt != ':' && cCharAt >= ' ') {
                }
            }
            List<String> listG0 = sg.k.G0(value, new char[]{'/'}, 6);
            if (listG0.isEmpty()) {
                return;
            }
            for (String str : listG0) {
                if (wf.l.W(new String[]{"", ".", ".."}).contains(str) || ((File.separatorChar == '\\' && sg.k.j0(str, '.')) || sg.k.j0(str, ' '))) {
                }
            }
            return;
        }
        throw new sc("UNSAFE_PATH", "Unsafe modpack file path.", wf.u.f35061a);
    }

    public static ag.h q(ag.f fVar, ag.h context) {
        kotlin.jvm.internal.m.f(context, "context");
        return context == ag.i.f965a ? fVar : (ag.h) context.fold(fVar, new af.a(21));
    }

    public static final List r(g5.c cVar) {
        int iJ = pj.j(cVar, "id");
        int iJ2 = pj.j(cVar, "seq");
        int iJ3 = pj.j(cVar, "from");
        int iJ4 = pj.j(cVar, "to");
        xf.b bVarR = th.r();
        while (cVar.c0()) {
            bVarR.add(new e5.h(cVar.S(iJ3), (int) cVar.getLong(iJ), (int) cVar.getLong(iJ2), cVar.S(iJ4)));
        }
        return wf.m.G0(th.g(bVarR));
    }

    public static final e5.k s(g5.a aVar, String str, boolean z2) {
        g5.c cVarJ0 = aVar.j0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iJ = pj.j(cVarJ0, "seqno");
            int iJ2 = pj.j(cVarJ0, "cid");
            int iJ3 = pj.j(cVarJ0, MediationMetaData.KEY_NAME);
            int iJ4 = pj.j(cVarJ0, "desc");
            if (iJ != -1 && iJ2 != -1 && iJ3 != -1 && iJ4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (cVarJ0.c0()) {
                    if (((int) cVarJ0.getLong(iJ2)) >= 0) {
                        int i4 = (int) cVarJ0.getLong(iJ);
                        String strS = cVarJ0.S(iJ3);
                        String str2 = cVarJ0.getLong(iJ4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i4), strS);
                        linkedHashMap2.put(Integer.valueOf(i4), str2);
                    }
                }
                List listH0 = wf.m.H0(linkedHashMap.entrySet(), new a2.f(2));
                ArrayList arrayList = new ArrayList(wf.n.T(listH0, 10));
                Iterator it = listH0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listN0 = wf.m.N0(arrayList);
                List listH1 = wf.m.H0(linkedHashMap2.entrySet(), new a2.f(3));
                ArrayList arrayList2 = new ArrayList(wf.n.T(listH1, 10));
                Iterator it2 = listH1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                e5.k kVar = new e5.k(str, z2, listN0, wf.m.N0(arrayList2));
                t5.e(cVarJ0, null);
                return kVar;
            }
            t5.e(cVarJ0, null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                t5.e(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public static File t(File root, String value) throws sc {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(value, "value");
        p(value);
        File file = new File(root, value);
        if (file.getCanonicalFile().toPath().startsWith(root.getCanonicalFile().toPath())) {
            return file;
        }
        throw new sc("UNSAFE_PATH", "File escapes server staging.", wf.u.f35061a);
    }

    public static final void u(int i4, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error code: " + i4);
        if (str != null) {
            sb2.append(", message: ".concat(str));
        }
        throw new SQLException(sb2.toString());
    }

    public static final String v(float f10) {
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f11 = f10 * fPow;
        int i4 = (int) f11;
        if (f11 - i4 >= 0.5f) {
            i4++;
        }
        float f12 = i4 / fPow;
        return iMax > 0 ? String.valueOf(f12) : String.valueOf((int) f12);
    }

    public static final void w(wg.x xVar, Object obj) {
        Object objF = xVar.f(obj);
        if (!(objF instanceof wg.n)) {
            return;
        }
        Object obj2 = ((wg.o) ug.e0.I(ag.i.f965a, new v.c(xVar, obj, (ag.c) null, 13))).f35109a;
    }

    public static int x(byte[] bArr, int i4, ko1 ko1Var) throws com.google.android.gms.internal.play_billing.l2 {
        int iD = D(bArr, i4, ko1Var);
        int i10 = ko1Var.f9895a;
        if (i10 < 0) {
            throw new com.google.android.gms.internal.play_billing.l2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i10 > bArr.length - iD) {
            throw new com.google.android.gms.internal.play_billing.l2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i10 == 0) {
            ko1Var.f9897c = com.google.android.gms.internal.play_billing.s1.f18090b;
            return iD;
        }
        ko1Var.f9897c = com.google.android.gms.internal.play_billing.s1.j(bArr, iD, i10);
        return iD + i10;
    }

    public static int y(byte[] bArr, int i4) {
        int i10 = bArr[i4] & 255;
        int i11 = bArr[i4 + 1] & 255;
        int i12 = bArr[i4 + 2] & 255;
        return ((bArr[i4 + 3] & 255) << 24) | (i11 << 8) | i10 | (i12 << 16);
    }

    public static int z(com.google.android.gms.internal.play_billing.c3 c3Var, int i4, byte[] bArr, int i10, int i11, com.google.android.gms.internal.play_billing.h2 h2Var, ko1 ko1Var) throws com.google.android.gms.internal.play_billing.l2 {
        com.google.android.gms.internal.play_billing.c2 c2VarZze = c3Var.zze();
        com.google.android.gms.internal.play_billing.c3 c3Var2 = c3Var;
        byte[] bArr2 = bArr;
        int i12 = i11;
        ko1 ko1Var2 = ko1Var;
        int I = I(c2VarZze, c3Var2, bArr2, i10, i12, ko1Var2);
        c3Var2.zzf(c2VarZze);
        ko1Var2.f9897c = c2VarZze;
        h2Var.add(c2VarZze);
        while (I < i12) {
            ko1 ko1Var3 = ko1Var2;
            int i13 = i12;
            int iD = D(bArr2, I, ko1Var3);
            if (i4 != ko1Var3.f9895a) {
                break;
            }
            byte[] bArr3 = bArr2;
            com.google.android.gms.internal.play_billing.c3 c3Var3 = c3Var2;
            com.google.android.gms.internal.play_billing.c2 c2VarZze2 = c3Var3.zze();
            I = I(c2VarZze2, c3Var3, bArr3, iD, i13, ko1Var3);
            c3Var2 = c3Var3;
            bArr2 = bArr3;
            i12 = i13;
            ko1Var2 = ko1Var3;
            c3Var2.zzf(c2VarZze2);
            ko1Var2.f9897c = c2VarZze2;
            h2Var.add(c2VarZze2);
        }
        return I;
    }
}
