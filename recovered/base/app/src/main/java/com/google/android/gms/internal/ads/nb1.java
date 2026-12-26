package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nb1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f10838b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteArrayInputStream f10839a;

    public nb1(ByteArrayInputStream byteArrayInputStream) {
        this.f10839a = byteArrayInputStream;
    }

    public static int b(tn1 tn1Var) throws IOException {
        if (!(tn1Var instanceof xn1)) {
            throw new IOException("invalid key id: not a JSON primitive");
        }
        if (!(tn1Var.d().f14607a instanceof Number)) {
            throw new IOException("invalid key id: not a JSON number");
        }
        Number numberE = tn1Var.d().e();
        try {
            if (!(numberE instanceof ve1)) {
                throw new IllegalArgumentException("does not contain a parsed number.");
            }
            long j = Long.parseLong(((ve1) numberE).f13879a);
            if (j > 4294967295L || j < -2147483648L) {
                throw new IOException("invalid key id");
            }
            return (int) j;
        } catch (NumberFormatException e10) {
            throw new IOException(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0229 A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0221 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0132  */
    /* JADX WARN: Code duplicated, block: B:59:0x013a  */
    /* JADX WARN: Code duplicated, block: B:60:0x013c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0144  */
    /* JADX WARN: Code duplicated, block: B:63:0x0147  */
    /* JADX WARN: Code duplicated, block: B:65:0x014f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0172 A[Catch: all -> 0x0031, UnsupportedOperationException -> 0x0034, IllegalStateException -> 0x0037, wn1 -> 0x003a, TryCatch #1 {all -> 0x0031, blocks: (B:3:0x0016, B:4:0x0023, B:6:0x002b, B:15:0x003d, B:17:0x0056, B:19:0x005e, B:21:0x0068, B:23:0x0072, B:25:0x0085, B:27:0x008b, B:29:0x009d, B:31:0x00a3, B:33:0x00a9, B:35:0x00af, B:37:0x00b7, B:53:0x0102, B:69:0x015c, B:71:0x0172, B:73:0x0178, B:75:0x017e, B:89:0x01eb, B:90:0x0217, B:91:0x0220, B:92:0x0221, B:93:0x0228, B:94:0x0229, B:95:0x0232, B:96:0x0233, B:97:0x023c, B:98:0x023d, B:99:0x0244, B:100:0x0245, B:101:0x024c, B:102:0x024d, B:105:0x0257, B:106:0x025e, B:107:0x025f, B:108:0x0266, B:109:0x0267, B:110:0x026e, B:111:0x026f, B:112:0x0274), top: B:115:0x0016 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final nj1 a() throws IOException {
        int i4;
        String strA;
        int i10;
        co1 co1Var;
        String str = "status";
        String str2 = "keyData";
        ByteArrayInputStream byteArrayInputStream = this.f10839a;
        try {
            try {
                int i11 = dc1.f7250a;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i12 = byteArrayInputStream.read(bArr);
                    if (i12 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i12);
                }
                vn1 vn1VarB = yv0.t(new String(byteArrayOutputStream.toByteArray(), f10838b)).b();
                co1 co1Var2 = vn1VarB.f13951a;
                if (!co1Var2.containsKey("key")) {
                    throw new wn1("invalid keyset: no key");
                }
                tn1 tn1VarE = vn1VarB.e("key");
                if (!(tn1VarE instanceof sn1)) {
                    throw new wn1("invalid keyset: key must be an array");
                }
                ArrayList arrayList = ((sn1) tn1VarE).f12870a;
                if (arrayList.size() == 0) {
                    throw new wn1("invalid keyset: key is empty");
                }
                kj1 kj1VarE = nj1.E();
                if (co1Var2.containsKey("primaryKeyId")) {
                    int iB = b(vn1VarB.e("primaryKeyId"));
                    kj1VarE.c();
                    ((nj1) kj1VarE.f6964b).F(iB);
                }
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    vn1 vn1VarB2 = ((tn1) arrayList.get(i13)).b();
                    co1 co1Var3 = vn1VarB2.f13951a;
                    if (!co1Var3.containsKey(str2) || !co1Var3.containsKey(str) || !co1Var3.containsKey("keyId") || !co1Var3.containsKey("outputPrefixType")) {
                        throw new wn1("invalid key");
                    }
                    tn1 tn1VarE2 = vn1VarB2.e(str2);
                    if (!(tn1VarE2 instanceof vn1)) {
                        throw new wn1("invalid key: keyData must be an object");
                    }
                    lj1 lj1VarB = mj1.B();
                    String strA2 = vn1VarB2.e(str).a();
                    String str3 = str;
                    int iHashCode = strA2.hashCode();
                    String str4 = str2;
                    if (iHashCode == -891611359) {
                        if (!strA2.equals("ENABLED")) {
                            throw new wn1("unknown status: ".concat(strA2));
                        }
                        i4 = 3;
                        lj1VarB.c();
                        ((mj1) lj1VarB.f6964b).G(i4);
                        int iB2 = b(vn1VarB2.e("keyId"));
                        lj1VarB.c();
                        ((mj1) lj1VarB.f6964b).D(iB2);
                        strA = vn1VarB2.e("outputPrefixType").a();
                        int i14 = 6;
                        switch (strA.hashCode()) {
                            case -2053249079:
                                if (strA.equals("LEGACY")) {
                                    i10 = 4;
                                    lj1VarB.c();
                                    ((mj1) lj1VarB.f6964b).H(i10);
                                    vn1 vn1VarB3 = tn1VarE2.b();
                                    co1Var = vn1VarB3.f13951a;
                                    if (co1Var.containsKey("typeUrl")) {
                                    }
                                    throw new wn1("invalid keyData");
                                }
                                break;
                            case 80904:
                                if (strA.equals("RAW")) {
                                    i10 = 5;
                                    lj1VarB.c();
                                    ((mj1) lj1VarB.f6964b).H(i10);
                                    vn1 vn1VarB4 = tn1VarE2.b();
                                    co1Var = vn1VarB4.f13951a;
                                    if (co1Var.containsKey("typeUrl")) {
                                    }
                                    throw new wn1("invalid keyData");
                                }
                                break;
                            case 2575090:
                                if (strA.equals("TINK")) {
                                    i10 = 3;
                                    lj1VarB.c();
                                    ((mj1) lj1VarB.f6964b).H(i10);
                                    vn1 vn1VarB5 = tn1VarE2.b();
                                    co1Var = vn1VarB5.f13951a;
                                    if (co1Var.containsKey("typeUrl")) {
                                    }
                                    throw new wn1("invalid keyData");
                                }
                                break;
                            case 1761684556:
                                if (strA.equals("CRUNCHY")) {
                                    i10 = 6;
                                    lj1VarB.c();
                                    ((mj1) lj1VarB.f6964b).H(i10);
                                    vn1 vn1VarB6 = tn1VarE2.b();
                                    co1Var = vn1VarB6.f13951a;
                                    if (co1Var.containsKey("typeUrl")) {
                                    }
                                    throw new wn1("invalid keyData");
                                }
                                break;
                        }
                        throw new wn1("unknown output prefix type: ".concat(strA));
                    }
                    if (iHashCode == 478389753) {
                        if (!strA2.equals("DESTROYED")) {
                            throw new wn1("unknown status: ".concat(strA2));
                        }
                        i4 = 5;
                        lj1VarB.c();
                        ((mj1) lj1VarB.f6964b).G(i4);
                        int iB3 = b(vn1VarB2.e("keyId"));
                        lj1VarB.c();
                        ((mj1) lj1VarB.f6964b).D(iB3);
                        strA = vn1VarB2.e("outputPrefixType").a();
                        int i15 = 6;
                        switch (strA.hashCode()) {
                            case -2053249079:
                                if (strA.equals("LEGACY")) {
                                    i10 = 4;
                                    lj1VarB.c();
                                    ((mj1) lj1VarB.f6964b).H(i10);
                                    vn1 vn1VarB7 = tn1VarE2.b();
                                    co1Var = vn1VarB7.f13951a;
                                    if (co1Var.containsKey("typeUrl")) {
                                    }
                                    throw new wn1("invalid keyData");
                                }
                                break;
                            case 80904:
                                if (strA.equals("RAW")) {
                                    i10 = 5;
                                    lj1VarB.c();
                                    ((mj1) lj1VarB.f6964b).H(i10);
                                    vn1 vn1VarB8 = tn1VarE2.b();
                                    co1Var = vn1VarB8.f13951a;
                                    if (co1Var.containsKey("typeUrl")) {
                                    }
                                    throw new wn1("invalid keyData");
                                }
                                break;
                            case 2575090:
                                if (strA.equals("TINK")) {
                                    i10 = 3;
                                    lj1VarB.c();
                                    ((mj1) lj1VarB.f6964b).H(i10);
                                    vn1 vn1VarB9 = tn1VarE2.b();
                                    co1Var = vn1VarB9.f13951a;
                                    if (co1Var.containsKey("typeUrl")) {
                                    }
                                    throw new wn1("invalid keyData");
                                }
                                break;
                            case 1761684556:
                                if (strA.equals("CRUNCHY")) {
                                    i10 = 6;
                                    lj1VarB.c();
                                    ((mj1) lj1VarB.f6964b).H(i10);
                                    vn1 vn1VarB10 = tn1VarE2.b();
                                    co1Var = vn1VarB10.f13951a;
                                    if (co1Var.containsKey("typeUrl")) {
                                    }
                                    throw new wn1("invalid keyData");
                                }
                                break;
                        }
                        throw new wn1("unknown output prefix type: ".concat(strA));
                    }
                    if (iHashCode != 1053567612 || !strA2.equals("DISABLED")) {
                        throw new wn1("unknown status: ".concat(strA2));
                    }
                    i4 = 4;
                    lj1VarB.c();
                    ((mj1) lj1VarB.f6964b).G(i4);
                    int iB4 = b(vn1VarB2.e("keyId"));
                    lj1VarB.c();
                    ((mj1) lj1VarB.f6964b).D(iB4);
                    strA = vn1VarB2.e("outputPrefixType").a();
                    int i16 = 6;
                    switch (strA.hashCode()) {
                        case -2053249079:
                            if (strA.equals("LEGACY")) {
                                i10 = 4;
                                lj1VarB.c();
                                ((mj1) lj1VarB.f6964b).H(i10);
                                vn1 vn1VarB11 = tn1VarE2.b();
                                co1Var = vn1VarB11.f13951a;
                                if (co1Var.containsKey("typeUrl") || !co1Var.containsKey("value") || !co1Var.containsKey("keyMaterialType")) {
                                    throw new wn1("invalid keyData");
                                }
                                byte[] bArrA = wm1.a(vn1VarB11.e("value").a());
                                fj1 fj1VarB = gj1.B();
                                String strA3 = vn1VarB11.e("typeUrl").a();
                                fj1VarB.c();
                                ((gj1) fj1VarB.f6964b).D(strA3);
                                oo1 oo1VarT = qo1.t(bArrA, 0, bArrA.length);
                                fj1VarB.c();
                                ((gj1) fj1VarB.f6964b).E(oo1VarT);
                                String strA4 = vn1VarB11.e("keyMaterialType").a();
                                switch (strA4.hashCode()) {
                                    case -1881281466:
                                        if (!strA4.equals("REMOTE")) {
                                            throw new wn1("unknown key material type: ".concat(strA4));
                                        }
                                        break;
                                        break;
                                    case -1609477353:
                                        if (!strA4.equals("SYMMETRIC")) {
                                            throw new wn1("unknown key material type: ".concat(strA4));
                                        }
                                        i16 = 3;
                                        break;
                                        break;
                                    case 249237018:
                                        if (!strA4.equals("ASYMMETRIC_PRIVATE")) {
                                            throw new wn1("unknown key material type: ".concat(strA4));
                                        }
                                        i16 = 4;
                                        break;
                                        break;
                                    case 1534613202:
                                        if (!strA4.equals("ASYMMETRIC_PUBLIC")) {
                                            throw new wn1("unknown key material type: ".concat(strA4));
                                        }
                                        i16 = 5;
                                        break;
                                        break;
                                    default:
                                        throw new wn1("unknown key material type: ".concat(strA4));
                                }
                                fj1VarB.c();
                                ((gj1) fj1VarB.f6964b).G(i16);
                                lj1VarB.h((gj1) fj1VarB.e());
                                mj1 mj1Var = (mj1) lj1VarB.e();
                                kj1VarE.c();
                                ((nj1) kj1VarE.f6964b).G(mj1Var);
                                i13++;
                                str = str3;
                                str2 = str4;
                            }
                            break;
                        case 80904:
                            if (strA.equals("RAW")) {
                                i10 = 5;
                                lj1VarB.c();
                                ((mj1) lj1VarB.f6964b).H(i10);
                                vn1 vn1VarB12 = tn1VarE2.b();
                                co1Var = vn1VarB12.f13951a;
                                if (co1Var.containsKey("typeUrl")) {
                                }
                                throw new wn1("invalid keyData");
                            }
                            break;
                        case 2575090:
                            if (strA.equals("TINK")) {
                                i10 = 3;
                                lj1VarB.c();
                                ((mj1) lj1VarB.f6964b).H(i10);
                                vn1 vn1VarB13 = tn1VarE2.b();
                                co1Var = vn1VarB13.f13951a;
                                if (co1Var.containsKey("typeUrl")) {
                                }
                                throw new wn1("invalid keyData");
                            }
                            break;
                        case 1761684556:
                            if (strA.equals("CRUNCHY")) {
                                i10 = 6;
                                lj1VarB.c();
                                ((mj1) lj1VarB.f6964b).H(i10);
                                vn1 vn1VarB14 = tn1VarE2.b();
                                co1Var = vn1VarB14.f13951a;
                                if (co1Var.containsKey("typeUrl")) {
                                }
                                throw new wn1("invalid keyData");
                            }
                            break;
                    }
                    throw new wn1("unknown output prefix type: ".concat(strA));
                }
                nj1 nj1Var = (nj1) kj1VarE.e();
                byteArrayInputStream.close();
                return nj1Var;
            } catch (Throwable th2) {
                byteArrayInputStream.close();
                throw th2;
            }
        } catch (wn1 e10) {
            e = e10;
            throw new IOException(e);
        } catch (IllegalStateException e11) {
            e = e11;
            throw new IOException(e);
        } catch (UnsupportedOperationException e12) {
            e = e12;
            throw new IOException(e);
        }
    }
}
