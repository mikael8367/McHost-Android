package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nc implements fd {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ nc f10840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ nc f10841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ nc f10842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ nc f10843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ nc f10844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ nc f10845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ nc f10846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ nc f10847i;
    public static final /* synthetic */ nc j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ nc f10848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ nc f10849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ nc f10850m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ nc f10851n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ nc f10852o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ nc f10853p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ nc f10854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ nc f10855r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ nc f10856s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ nc f10857t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ nc f10858u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ nc f10859v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10860a;

    static {
        int i4 = (((((~574682290) & 203332142) | 828655825) + ((574682290 & 488280686) | 1367367889)) - 2039730118) ^ (1891066487 % 382926234);
        int i10 = (((((~138700754) & 1311190796) | 1098494210) + ((138700754 & 235277837) | 2126145)) - 1303500118) ^ (631340353 % 54449299);
        int i11 = (((((~429857344) & 761470753) | 244716435) + ((429857344 & 862030880) | 1585885407)) - (-1912977126)) ^ (1209597698 % 1200977805);
        int i12 = (((((~353056618) & 587352576) | 1209239528) + ((353056618 & 1728108930) | 1420269559)) - (-1847305937)) ^ (1896236448 % 1127167744);
        int i13 = (((((~899633766) & 123837830) | 368257288) + ((899633766 & 167810182) | 1023429240)) - 1335244442) ^ (2104001379 % 2013966848);
        int i14 = (((((~1451163042) & 1144033732) | 979119168) + ((1451163042 & 1142985108) | 17523737)) - 1635219142) ^ (1178835412 % 674426555);
        int i15 = (((((~2129768394) & 1627076842) | 1930240353) + ((2129768394 & 384997514) | 369722160)) - (-1995771891)) ^ (1450967523 % 42186306);
        f10859v = new nc((((((~880944650) & 1717883648) | 10231720) + ((880944650 & 1718140932) | 277359766)) - 1470954277) ^ (2122533302 % 1588279465));
        f10858u = new nc((((((~2105342203) & 63587109) | 1700430907) + ((2105342203 & 42025732) | 358031402)) - 2053339984) ^ (1059789835 % 1012707329));
        f10857t = new nc((((((~217704412) & 144255288) | 1174857666) + ((217704412 & 1788447288) | 1667270208)) - (-1441824169)) ^ (1234644696 % 220282619));
        f10856s = new nc(i15);
        f10855r = new nc(i12);
        f10854q = new nc(i13);
        nc ncVar = new nc(i14);
        int i16 = (((((~363159161) & 562794784) | 672605403) + ((363159161 & 25727904) | 2081572569)) - (-1616076716)) ^ (912078408 % 135177290);
        int i17 = (((((~1362243428) & 18451060) | 1179867339) + ((1362243428 & 558662325) | 550966467)) - 1623872455) ^ (1106211926 % 327305250);
        int i18 = (((((~1725362297) & 1360741300) | 1109702041) + ((1725362297 & 354116135) | 1147188355)) - (-1834394863)) ^ (1760481135 % 279527351);
        int i19 = (((((~167368542) & 67146177) | 1656237739) + ((167368542 & 1145098568) | 1113671327)) - (-1733089599)) ^ (1999038585 % 574620392);
        int i20 = (((((~1855103807) & 659964675) | 1290440236) + ((1855103807 & 588562691) | 482511980)) - 1987315200) ^ (988506952 % 614340012);
        int i21 = (((((~309667127) & 3230344) | 101519449) + ((309667127 & 607439488) | 793023522)) - 846909944) ^ (1953534826 % 1902736997);
        int i22 = (((((~682736626) & 1985796848) | 208315317) + ((682736626 & 1922324801) | 8464129)) - 2089727599) ^ (649022765 % 608034986);
        int i23 = (((((~2068224547) & 575179716) | 1587938398) + ((2068224547 & 1013484418) | 1605526586)) - (-1152499266)) ^ (1603386966 % 1010764797);
        int i24 = (((((~1281944976) & 1463473736) | 847256033) + ((1281944976 & 1698424328) | 948255187)) - (-1974214194)) ^ (1727952741 % 1091714937);
        f10853p = ncVar;
        f10852o = new nc(i11);
        f10851n = new nc(i16);
        f10850m = new nc(i17);
        f10849l = new nc(i18);
        f10848k = new nc(i10);
        j = new nc(i19);
        f10847i = new nc(i20);
        f10846h = new nc(i21);
        f10845g = new nc(i4);
        f10844f = new nc(i22);
        f10843e = new nc(i23);
        f10842d = new nc(i24);
        f10841c = new nc(1);
        f10840b = new nc(0);
    }

    public /* synthetic */ nc(int i4) {
        this.f10860a = i4;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        ec ecVar;
        long j10 = 1;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        switch (this.f10860a) {
                                            case 0:
                                                hd hdVar = (hd) obj;
                                                ed edVar = hdVar.f8613a;
                                                long jM = edVar.e().m();
                                                if (edVar.e().m() != 0) {
                                                    hdVar.f8615c.b(jM);
                                                }
                                                return Optional.empty();
                                            case 1:
                                                try {
                                                    ed edVar2 = ((hd) obj).f8613a;
                                                    long jM2 = edVar2.e().m();
                                                    ld ldVarE = edVar2.e();
                                                    ld ldVarE2 = edVar2.e();
                                                    List listO = ldVarE2.o();
                                                    if (jM2 < 0) {
                                                        jM2 += (long) (((ArrayList) listO).size() + 1);
                                                    }
                                                    if (jM2 >= 0) {
                                                        ArrayList arrayList = (ArrayList) listO;
                                                        if (jM2 < arrayList.size() + 1) {
                                                            arrayList.add((int) jM2, ldVarE);
                                                            edVar2.d(ldVarE2);
                                                            return Optional.empty();
                                                        }
                                                    }
                                                    throw new kd();
                                                } catch (kd unused) {
                                                    ecVar = ec.f7620f0;
                                                }
                                                break;
                                            case 2:
                                                hd hdVar2 = (hd) obj;
                                                ed edVar3 = hdVar2.f8613a;
                                                long jM3 = edVar3.e().m();
                                                if (edVar3.e().m() == 0) {
                                                    hdVar2.f8615c.b(jM3);
                                                }
                                                return Optional.empty();
                                            case 3:
                                                ed edVar4 = ((hd) obj).f8613a;
                                                edVar4.d(ld.b(((ArrayList) edVar4.e().o()).size()));
                                                return Optional.empty();
                                            case 4:
                                                ed edVar5 = ((hd) obj).f8613a;
                                                edVar5.d(ld.b(edVar5.e().n().f12374a.length));
                                                return Optional.empty();
                                            case 5:
                                                ed edVar6 = ((hd) obj).f8613a;
                                                edVar6.d(ld.c(Math.log(edVar6.e().q())));
                                                return Optional.empty();
                                            case 6:
                                                ed edVar7 = ((hd) obj).f8613a;
                                                long jM4 = edVar7.e().m();
                                                long jM5 = edVar7.e().m();
                                                if (jM4 == 0 || jM5 == 0) {
                                                    j10 = 0;
                                                }
                                                edVar7.d(ld.b(j10));
                                                return Optional.empty();
                                            case 7:
                                                ed edVar8 = ((hd) obj).f8613a;
                                                if (edVar8.e().m() != 0) {
                                                    j10 = 0;
                                                }
                                                edVar8.d(ld.b(j10));
                                                return Optional.empty();
                                            case 8:
                                                ed edVar9 = ((hd) obj).f8613a;
                                                long jM6 = edVar9.e().m();
                                                long jM7 = edVar9.e().m();
                                                if (jM6 == 0 && jM7 == 0) {
                                                    j10 = 0;
                                                }
                                                edVar9.d(ld.b(j10));
                                                return Optional.empty();
                                            case 9:
                                                hd hdVar3 = (hd) obj;
                                                ed edVar10 = hdVar3.f8613a;
                                                try {
                                                    int iCompare = new id(false).compare(edVar10.e(), edVar10.e());
                                                    ed edVar11 = hdVar3.f8613a;
                                                    if (iCompare >= 0) {
                                                        j10 = 0;
                                                    }
                                                    edVar11.d(ld.b(j10));
                                                    return Optional.empty();
                                                } catch (IllegalArgumentException unused2) {
                                                    return Optional.of(ec.f7617e);
                                                }
                                            case 10:
                                                hd hdVar4 = (hd) obj;
                                                try {
                                                    ed edVar12 = hdVar4.f8613a;
                                                    long jM8 = edVar12.e().m();
                                                    ed edVar13 = new ed(0);
                                                    for (int i4 = 0; i4 < edVar12.f7623b; i4++) {
                                                        try {
                                                            edVar13.d(ld.j((ld) edVar12.f7622a.get(i4)));
                                                        } catch (cd e10) {
                                                            throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e10);
                                                        }
                                                    }
                                                    wc wcVar = hdVar4.f8615c;
                                                    rc rcVar = (rc) wcVar.f14160b;
                                                    int i10 = wcVar.f14159a;
                                                    kc kcVarMo35zzc = ((kc) wcVar.f14161c).mo35zzc();
                                                    bc1 bc1Var = (bc1) wcVar.f14162d;
                                                    wc wcVar2 = new wc(rcVar, i10, kcVarMo35zzc);
                                                    wcVar2.f14162d = bc1Var;
                                                    new dl0(7);
                                                    wcVar2.b(jM8);
                                                    edVar12.d(ld.a(new bc1(22)));
                                                    return Optional.empty();
                                                } catch (uc | vc unused3) {
                                                    ecVar = ec.Q;
                                                }
                                                break;
                                            case 11:
                                                try {
                                                    ed edVar14 = ((hd) obj).f8613a;
                                                    edVar14.d(ld.a(edVar14.e().i((Class) edVar14.e().l())));
                                                    return Optional.empty();
                                                } catch (jd unused4) {
                                                    ecVar = ec.M;
                                                }
                                                break;
                                            case 12:
                                                ed edVar15 = ((hd) obj).f8613a;
                                                long jM9 = edVar15.e().m();
                                                long jM10 = edVar15.e().m();
                                                if (jM9 == 0) {
                                                    return Optional.of(ec.f7614c0);
                                                }
                                                edVar15.d(ld.b(jM10 % jM9));
                                                return Optional.empty();
                                            case 13:
                                                ed edVar16 = ((hd) obj).f8613a;
                                                edVar16.d(ld.c(edVar16.e().q() * edVar16.e().q()));
                                                return Optional.empty();
                                            case 14:
                                                ed edVar17 = ((hd) obj).f8613a;
                                                edVar17.d(ld.b(edVar17.e().m() * edVar17.e().m()));
                                                return Optional.empty();
                                            case 15:
                                                ed edVar18 = ((hd) obj).f8613a;
                                                long jM11 = edVar18.e().m();
                                                ArrayList arrayList2 = new ArrayList();
                                                for (long j11 = 0; j11 < jM11; j11++) {
                                                    arrayList2.add(edVar18.e());
                                                }
                                                Collections.reverse(arrayList2);
                                                edVar18.d(ld.e(arrayList2));
                                                return Optional.empty();
                                            case 16:
                                                ed edVar19 = ((hd) obj).f8613a;
                                                edVar19.d(ld.c(Math.pow(edVar19.e().q(), edVar19.e().q())));
                                                return Optional.empty();
                                            case 17:
                                                ((hd) obj).f8613a.d(ld.a(null));
                                                return Optional.empty();
                                            case 18:
                                                hd hdVar5 = (hd) obj;
                                                ByteBuffer byteBufferWrap = ByteBuffer.wrap(hdVar5.f8615c.h(64L).a());
                                                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                                                hdVar5.f8613a.d(ld.c(Double.longBitsToDouble(byteBufferWrap.getLong())));
                                                return Optional.empty();
                                            case 19:
                                                hd hdVar6 = (hd) obj;
                                                hdVar6.f8613a.d(ld.b(hdVar6.f8615c.g()));
                                                return Optional.empty();
                                            default:
                                                hd hdVar7 = (hd) obj;
                                                wc wcVar3 = hdVar7.f8615c;
                                                long jG = wcVar3.g();
                                                if (jG >= 0 && jG <= 2147483647L) {
                                                    if ((7 & jG) != 0) {
                                                        return Optional.of(ec.f7619f);
                                                    }
                                                    hdVar7.f8613a.d(ld.d(wcVar3.h(jG)));
                                                    return Optional.empty();
                                                }
                                                return Optional.of(ec.W);
                                        }
                                    } catch (cd e11) {
                                        e = e11;
                                        throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
                                    }
                                } catch (cd unused5) {
                                    ecVar = ec.f7611b;
                                }
                            } catch (tc unused6) {
                                ecVar = ec.f7610a0;
                            }
                        } catch (uc | vc unused7) {
                            ecVar = ec.F;
                        }
                    } catch (vc unused8) {
                        ecVar = ec.W;
                    }
                } catch (uc e12) {
                    e = e12;
                    throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
                }
            } catch (bd unused9) {
                ecVar = ec.U;
            }
        } catch (jd unused10) {
            ecVar = ec.V;
        }
        return Optional.of(ecVar);
    }
}
