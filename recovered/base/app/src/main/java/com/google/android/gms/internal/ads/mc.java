package com.google.android.gms.internal.ads;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mc implements fd {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ mc f10543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ mc f10544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ mc f10545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ mc f10546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ mc f10547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ mc f10548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ mc f10549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ mc f10550i;
    public static final /* synthetic */ mc j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ mc f10551k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ mc f10552l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ mc f10553m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ mc f10554n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ mc f10555o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ mc f10556p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ mc f10557q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ mc f10558r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ mc f10559s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ mc f10560t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ mc f10561u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ mc f10562v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10563a;

    static {
        int i4 = (((((~1272469786) & 1097507524) | 723881402) + ((1272469786 & 1078604356) | 746642480)) - (-1830851820)) ^ (1544617505 % 243268139);
        int i10 = (((((~1722060049) & 1087578905) | 70644109) + ((1722060049 & 1625428690) | 673239279)) - 1747544094) ^ (860516127 % 777720504);
        int i11 = (((((~168057522) & 567809569) | 2007585082) + ((168057522 & 1112917761) | 1200484666)) - (-1753249985)) ^ (1761250573 % 1089653714);
        int i12 = (((((~386839851) & 502322088) | 1879579687) + ((386839851 & 1341449096) | 1376723987)) - (-1804183292)) ^ (2118801173 % 1119399015);
        int i13 = (((((~627992393) & 399075139) | 1263590114) + ((627992393 & 1418280193) | 1644468862)) - (-1502362592)) ^ (1449228398 % 989241888);
        int i14 = (((((~1687776787) & 1627592001) | 771768986) + ((1687776787 & 1226806633) | 136094264)) - 1910482017) ^ (992028067 % 180785147);
        int i15 = (((((~1111088131) & 1881672142) | 1222111317) + ((1111088131 & 807995786) | 38123124)) - 1508183881) ^ (1348361729 % 788380902);
        f10562v = new mc((((((~636453333) & 363983206) | 1075208291) + ((636453333 & 2146013964) | 1783382730)) - (-1139191409)) ^ (1564003050 % 99885196));
        f10561u = new mc((((((~338346092) & 646267944) | 2030210865) + ((338346092 & 109431182) | 1768591350)) - (-956795148)) ^ (1912163036 % 671068506));
        f10560t = new mc((((((~1374600938) & 269492393) | 962980710) + ((1374600938 & (-2079309685)) | (-1096234186))) - (-724963331)) ^ (1587992726 % 995234140));
        f10559s = new mc(i15);
        f10558r = new mc(i12);
        f10557q = new mc(i13);
        mc mcVar = new mc(i14);
        int i16 = (((((~406011017) & 1269108768) | 73167649) + ((406011017 & 2074166272) | 872470299)) - 1878158194) ^ (1615935710 % 639806732);
        int i17 = (((((~257675105) & 286888065) | 1680106172) + ((257675105 & 353998857) | 216033710)) - (-2120570644)) ^ (2033505236 % 29777560);
        int i18 = (((((~2137100237) & 243279585) | 1476690352) + ((2137100237 & 1182836297) | 1215531406)) - (-1785612177)) ^ (1251300606 % 959372260);
        int i19 = (((((~1280321648) & 1509448282) | 1074834725) + ((1280321648 & 434689663) | 67544101)) - 1396684682) ^ (1309383303 % 1129033333);
        int i20 = (((((~1635905385) & 436500164) | 1627617040) + ((1635905385 & 1527677388) | 1092341018)) - (-1251599253)) ^ (1253207672 % 570073850);
        int i21 = (((((~2058657199) & 1077280871) | 426331554) + ((2058657199 & 1242960213) | 260153146)) - 1453981149) ^ (711845894 % 404158660);
        int i22 = (((((~2077486715) & 1348527492) | 196553360) + ((2077486715 & 1547749134) | 218380923)) - 1621461405) ^ (1713258270 % 1573363368);
        int i23 = (((((~1194953865) & 541827704) | 1410336387) + ((1194953865 & 676044922) | 221517442)) - 2090845028) ^ (485560280 % 402724286);
        int i24 = (((((~1424268980) & 433259076) | 136627722) + ((1424268980 & 299303110) | 33824130)) - 448747429) ^ (1129566413 % 184803526);
        f10556p = mcVar;
        f10555o = new mc(i11);
        f10554n = new mc(i16);
        f10553m = new mc(i17);
        f10552l = new mc(i18);
        f10551k = new mc(i10);
        j = new mc(i19);
        f10550i = new mc(i20);
        f10549h = new mc(i21);
        f10548g = new mc(i4);
        f10547f = new mc(i22);
        f10546e = new mc(i23);
        f10545d = new mc(i24);
        f10544c = new mc(1);
        f10543b = new mc(0);
    }

    public /* synthetic */ mc(int i4) {
        this.f10563a = i4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:96:0x01b6 A[Catch: cd -> 0x0044, ad | bd -> 0x00c4, ClassNotFoundException -> 0x01c6, jd -> 0x01ca, TryCatch #2 {ad | bd -> 0x00c4, blocks: (B:5:0x0016, B:9:0x0032, B:11:0x003a, B:16:0x004b, B:18:0x0056, B:31:0x00b5, B:19:0x005f, B:20:0x0064, B:21:0x0065, B:23:0x006d, B:24:0x0072, B:28:0x007a, B:30:0x0082, B:34:0x00bd, B:35:0x00c2, B:36:0x00c3, B:41:0x00d3, B:42:0x00e5, B:44:0x00eb, B:46:0x00f9, B:48:0x0100, B:49:0x0107, B:52:0x0120, B:59:0x013f, B:64:0x015d, B:97:0x01ba, B:68:0x0168, B:72:0x0173, B:79:0x0187, B:83:0x0192, B:87:0x019d, B:91:0x01a8, B:95:0x01b3, B:96:0x01b6, B:103:0x01d2, B:107:0x01e9, B:117:0x0227, B:117:0x0227, B:123:0x0251, B:133:0x0283, B:135:0x0299, B:143:0x02c7, B:136:0x029c, B:140:0x02ad, B:142:0x02c5, B:145:0x02cc, B:149:0x02dd, B:168:0x035d, B:170:0x0389, B:172:0x0390, B:175:0x039a, B:177:0x03a0, B:181:0x03c0, B:183:0x03c6, B:184:0x03db, B:187:0x03e6, B:205:0x042f, B:211:0x045d, B:215:0x0480, B:219:0x04cc, B:223:0x04e9, B:236:0x0534, B:240:0x055a, B:244:0x057d), top: B:250:0x000f }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        ec ecVar;
        long j10;
        ec ecVar2;
        int i4 = this.f10563a;
        long j11 = 1;
        Class<?> cls = Void.TYPE;
        long j12 = 0;
        int i10 = 0;
        try {
            try {
                try {
                    try {
                        switch (i4) {
                            case 0:
                                ed edVar = ((hd) obj).f8613a;
                                edVar.d(ld.b(edVar.e().m() + edVar.e().m()));
                                return Optional.empty();
                            case 1:
                                ed edVar2 = ((hd) obj).f8613a;
                                edVar2.d(ld.c(edVar2.e().q() + edVar2.e().q()));
                                return Optional.empty();
                            case 2:
                                ed edVar3 = ((hd) obj).f8613a;
                                edVar3.d(ld.d(edVar3.e().n().d(edVar3.e().n())));
                                return Optional.empty();
                            case 3:
                                hd hdVar = (hd) obj;
                                try {
                                    long jG = hdVar.f8615c.g();
                                    for (long j13 = 0; j13 < jG; j13++) {
                                        hdVar.f8613a.d(ld.a(null));
                                    }
                                    return Optional.empty();
                                } catch (cd unused) {
                                    ecVar = ec.f7611b;
                                    return Optional.of(ecVar);
                                }
                            case 4:
                                ed edVar4 = ((hd) obj).f8613a;
                                edVar4.d(ld.b(edVar4.e().m() & edVar4.e().m()));
                                return Optional.empty();
                            case 5:
                                long[] jArr = {916768482, 1259538933, 805446160, -15648283, -1266372608, 883303887, 6538657, 384868448, 102194872};
                                long j14 = jArr[0];
                                long j15 = jArr[1];
                                long j16 = jArr[2];
                                long j17 = jArr[3];
                                long j18 = jArr[4];
                                long j19 = jArr[5];
                                long j20 = jArr[6];
                                long j21 = jArr[7];
                                long j22 = (((((~j14) & j15) | j16) + (j18 | (j14 & j17))) - j19) + j20;
                                long j23 = j21 % 102194872;
                                ed edVar5 = ((hd) obj).f8613a;
                                edVar5.d(ld.b((j22 ^ j23) ^ edVar5.e().m()));
                                return Optional.empty();
                            case 6:
                                ed edVar6 = ((hd) obj).f8613a;
                                edVar6.d(ld.b(edVar6.e().m() | edVar6.e().m()));
                                return Optional.empty();
                            case 7:
                                ed edVar7 = ((hd) obj).f8613a;
                                edVar7.d(ld.b(edVar7.e().m() ^ edVar7.e().m()));
                                return Optional.empty();
                            case 8:
                                hd hdVar2 = (hd) obj;
                                try {
                                    ed edVar8 = hdVar2.f8613a;
                                    long jM = edVar8.e().m();
                                    dl0 dl0Var = hdVar2.f8614b;
                                    wc wcVar = hdVar2.f8615c;
                                    dl0Var.a(wcVar.c(), 0L, edVar8.f7623b);
                                    wcVar.b(jM);
                                    return Optional.empty();
                                } catch (uc | vc unused2) {
                                    ecVar = ec.O;
                                    return Optional.of(ecVar);
                                } catch (zc unused3) {
                                    ecVar = ec.Y;
                                    return Optional.of(ecVar);
                                }
                            case 9:
                                try {
                                    ed edVar9 = ((hd) obj).f8613a;
                                    long jM2 = edVar9.e().m();
                                    ArrayList arrayList = (ArrayList) edVar9.e().o();
                                    int size = arrayList.size();
                                    Object objH = edVar9.e().h();
                                    Object objL = edVar9.e().l();
                                    if (objL instanceof Method) {
                                        Method method = (Method) objL;
                                        Class<?>[] parameterTypes = method.getParameterTypes();
                                        if (parameterTypes.length == size) {
                                            Object[] objArr = new Object[size];
                                            if (objH instanceof Constructor) {
                                                Class<?>[] parameterTypes2 = ((Constructor) objH).getParameterTypes();
                                                int length = parameterTypes2.length;
                                                Object[] objArr2 = new Object[length];
                                                ArrayList arrayList2 = (ArrayList) ((ld) arrayList.get(0)).o();
                                                if (arrayList2.size() == length) {
                                                    int i11 = 0;
                                                    while (i11 < arrayList2.size()) {
                                                        objArr2[i11] = ((ld) arrayList2.get(i11)).i(parameterTypes2[i11]);
                                                        i11++;
                                                        j12 = j12;
                                                    }
                                                    j10 = j12;
                                                    objArr[0] = objArr2;
                                                }
                                            } else {
                                                j10 = 0;
                                                while (i10 < size) {
                                                    objArr[i10] = ((ld) arrayList.get(i10)).i(parameterTypes[i10]);
                                                    i10++;
                                                }
                                            }
                                            try {
                                                Object objInvoke = method.invoke(objH, objArr);
                                                edVar9.d((method.getReturnType() == Void.class || method.getReturnType() == cls) ? ld.a(0) : jM2 != j10 ? ld.g(objInvoke) : ld.a(objInvoke));
                                                return Optional.empty();
                                            } catch (Throwable unused4) {
                                                ecVar = ec.N;
                                                return Optional.of(ecVar);
                                            }
                                        }
                                    }
                                    return Optional.of(ec.M);
                                } catch (jd unused5) {
                                    ecVar = ec.M;
                                }
                                break;
                            case 10:
                                hd hdVar3 = (hd) obj;
                                ed edVar10 = hdVar3.f8613a;
                                int intExact = Math.toIntExact(edVar10.e().m());
                                rc rcVarN = edVar10.e().n();
                                rc rcVarN2 = edVar10.e().n();
                                if (rcVarN.f12374a.length != 16) {
                                    return Optional.of(ec.f7618e0);
                                }
                                int[] iArr = new int[4];
                                ByteBuffer.wrap(rcVarN.a()).asIntBuffer().get(iArr);
                                lc lcVar = new lc(iArr, intExact);
                                byte[] bArrA = rcVarN2.a();
                                byte[] bArr = new byte[8];
                                int i12 = 0;
                                while (i12 < bArrA.length) {
                                    if (i12 % 8 == 0) {
                                        lcVar.g(i12 >>> 3, bArr);
                                    } else if (i12 == 0) {
                                        i12 = 0;
                                        lcVar.g(i12 >>> 3, bArr);
                                    }
                                    bArrA[i12] = (byte) (((bArrA[i12] ^ bArr[i12 % 8]) << 24) >> 24);
                                    i12++;
                                }
                                hdVar3.f8613a.d(ld.d(rc.e(bArrA)));
                                return Optional.empty();
                            case 11:
                                ed edVar11 = ((hd) obj).f8613a;
                                double dQ = edVar11.e().q();
                                double dQ2 = edVar11.e().q();
                                if (dQ == 0.0d) {
                                    ecVar2 = ec.f7614c0;
                                    return Optional.of(ecVar2);
                                }
                                edVar11.d(ld.c(dQ2 / dQ));
                                return Optional.empty();
                            case 12:
                                ed edVar12 = ((hd) obj).f8613a;
                                long jM3 = edVar12.e().m();
                                long jM4 = edVar12.e().m();
                                if (jM3 == 0) {
                                    ecVar2 = ec.f7614c0;
                                    return Optional.of(ecVar2);
                                }
                                edVar12.d(ld.b(jM4 / jM3));
                                return Optional.empty();
                            case 13:
                                try {
                                    ((hd) obj).f8613a.e();
                                    return Optional.empty();
                                } catch (bd unused6) {
                                    ecVar = ec.X;
                                    return Optional.of(ecVar);
                                }
                            case 14:
                                hd hdVar4 = (hd) obj;
                                long jM5 = hdVar4.f8613a.e().m();
                                ed edVar13 = hdVar4.f8613a;
                                edVar13.d(ld.j(edVar13.f(jM5)));
                                return Optional.empty();
                            case 15:
                                hd hdVar5 = (hd) obj;
                                long jM6 = hdVar5.f8614b.m().f14832b + hdVar5.f8613a.e().m();
                                ed edVar14 = hdVar5.f8613a;
                                edVar14.d(ld.j(edVar14.f(-jM6)));
                                return Optional.empty();
                            case 16:
                                hd hdVar6 = (hd) obj;
                                long jG2 = hdVar6.f8614b.m().f14832b + hdVar6.f8615c.g();
                                ed edVar15 = hdVar6.f8613a;
                                edVar15.d(ld.j(edVar15.f(-jG2)));
                                return Optional.empty();
                            case 17:
                                try {
                                    ed edVar16 = ((hd) obj).f8613a;
                                    if (new id(true).compare(edVar16.e(), edVar16.e()) != 0) {
                                        j11 = 0;
                                    }
                                    edVar16.d(ld.b(j11));
                                    return Optional.empty();
                                } catch (IllegalArgumentException unused7) {
                                    ecVar = ec.f7617e;
                                    return Optional.of(ecVar);
                                }
                            case 18:
                                try {
                                    ed edVar17 = ((hd) obj).f8613a;
                                    String strC = edVar17.e().n().c();
                                    switch (strC.hashCode()) {
                                        case -1325958191:
                                            if (strC.equals("double")) {
                                                cls = Double.TYPE;
                                            } else {
                                                cls = Class.forName(strC);
                                            }
                                            break;
                                        case 104431:
                                            if (strC.equals("int")) {
                                                cls = Integer.TYPE;
                                            } else {
                                                cls = Class.forName(strC);
                                            }
                                            break;
                                        case 3039496:
                                            if (strC.equals("byte")) {
                                                cls = Byte.TYPE;
                                            } else {
                                                cls = Class.forName(strC);
                                            }
                                            break;
                                        case 3052374:
                                            if (strC.equals("char")) {
                                                cls = Character.TYPE;
                                            } else {
                                                cls = Class.forName(strC);
                                            }
                                            break;
                                        case 3327612:
                                            if (strC.equals("long")) {
                                                cls = Long.TYPE;
                                            } else {
                                                cls = Class.forName(strC);
                                            }
                                            break;
                                        case 3625364:
                                            if (!strC.equals("void")) {
                                                cls = Class.forName(strC);
                                            }
                                            break;
                                        case 64711720:
                                            if (strC.equals("boolean")) {
                                                cls = Boolean.TYPE;
                                            } else {
                                                cls = Class.forName(strC);
                                            }
                                            break;
                                        case 97526364:
                                            if (strC.equals("float")) {
                                                cls = Float.TYPE;
                                            } else {
                                                cls = Class.forName(strC);
                                            }
                                            break;
                                        case 109413500:
                                            if (strC.equals("short")) {
                                                cls = Short.TYPE;
                                            } else {
                                                cls = Class.forName(strC);
                                            }
                                            break;
                                        default:
                                            cls = Class.forName(strC);
                                            break;
                                    }
                                    edVar17.d(ld.a(cls));
                                    return Optional.empty();
                                } catch (jd unused8) {
                                    ecVar = ec.I;
                                    return Optional.of(ecVar);
                                } catch (ClassNotFoundException unused9) {
                                    ecVar = ec.J;
                                    return Optional.of(ecVar);
                                }
                            case 19:
                                try {
                                    ed edVar18 = ((hd) obj).f8613a;
                                    ArrayList arrayList3 = (ArrayList) edVar18.e().o();
                                    Class<?>[] clsArr = new Class[arrayList3.size()];
                                    while (i10 < arrayList3.size()) {
                                        Object objL2 = ((ld) arrayList3.get(i10)).l();
                                        if (!(objL2 instanceof Class)) {
                                            return Optional.of(ec.K);
                                        }
                                        clsArr[i10] = (Class) objL2;
                                        i10++;
                                    }
                                    String strC2 = edVar18.e().n().c();
                                    Object objL3 = edVar18.e().l();
                                    if (!(objL3 instanceof Class)) {
                                        return Optional.of(ec.K);
                                    }
                                    edVar18.d(ld.a(((Class) objL3).getMethod(strC2, clsArr)));
                                    return Optional.empty();
                                } catch (jd unused10) {
                                    ecVar = ec.K;
                                    return Optional.of(ecVar);
                                } catch (NoSuchMethodException unused11) {
                                    ecVar = ec.L;
                                    return Optional.of(ecVar);
                                } catch (SecurityException unused12) {
                                    ecVar = ec.Z;
                                    return Optional.of(ecVar);
                                }
                            default:
                                ed edVar19 = ((hd) obj).f8613a;
                                long jM7 = edVar19.e().m();
                                ld ldVarE = edVar19.e();
                                ld ldVarE2 = edVar19.e();
                                int i13 = ldVarE2.f10110g;
                                int i14 = i13 - 1;
                                if (i13 == 0) {
                                    throw null;
                                }
                                if (i14 == 3) {
                                    rc rcVarN3 = ldVarE2.n();
                                    if (jM7 < 0) {
                                        jM7 += (long) rcVarN3.f12374a.length;
                                    }
                                    if (ldVarE.f10110g != 4) {
                                        throw new jd();
                                    }
                                    if (jM7 >= 0 && jM7 < rcVarN3.f12374a.length) {
                                        char cCharAt = rcVarN3.c().charAt((int) jM7);
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(cCharAt).length());
                                        sb2.append(cCharAt);
                                        ldVarE = ld.d(rc.e(sb2.toString().getBytes(Charset.forName(qc.a("Hn2H4l0=")))));
                                    }
                                } else {
                                    if (i14 != 4) {
                                        throw new jd();
                                    }
                                    List listO = ldVarE2.o();
                                    if (jM7 < 0) {
                                        jM7 += (long) ((ArrayList) listO).size();
                                    }
                                    if (jM7 >= 0) {
                                        ArrayList arrayList4 = (ArrayList) listO;
                                        if (jM7 < arrayList4.size()) {
                                            ldVarE = (ld) arrayList4.get((int) jM7);
                                        }
                                    }
                                }
                                edVar19.d(ldVarE);
                                return Optional.empty();
                        }
                    } catch (ad | bd unused13) {
                        ecVar = ec.U;
                    }
                } catch (jd | tc | vc unused14) {
                    ecVar = ec.V;
                }
            } catch (bd unused15) {
                ecVar = ec.C;
            }
        } catch (cd e10) {
            throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e10);
        }
    }
}
