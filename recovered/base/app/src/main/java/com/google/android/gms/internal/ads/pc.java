package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pc implements fd {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ pc f11594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ pc f11595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ pc f11596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ pc f11597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ pc f11598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ pc f11599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ pc f11600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ pc f11601i;
    public static final /* synthetic */ pc j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ pc f11602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ pc f11603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ pc f11604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ pc f11605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ pc f11606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ pc f11607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ pc f11608q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11609a;

    static {
        int i4 = (((((~358984857) & 11257432) | 369424399) + ((358984857 & 615188052) | 873771151)) - 1245366369) ^ (1985433483 % 395279207);
        int i10 = (((((~1402492972) & 1009329808) | 1643537068) + ((1402492972 & 503911450) | 580170602)) - (-2136216298)) ^ (1489001354 % 953691761);
        int i11 = (((((~1389079342) & 405954790) | 5768193) + ((1389079342 & 967468022) | 1640566552)) - 1618010502) ^ (1588695568 % 1155465115);
        int i12 = (((((~1666231349) & 289538432) | 621649449) + ((1666231349 & 406985104) | 264059443)) - 1093855303) ^ (1698487330 % 272312086);
        int i13 = (((((~1953161956) & 2021553924) | 1308628610) + ((1953161956 & 813590916) | 134225131)) - 2074905685) ^ (1172063133 % 990526343);
        int i14 = (((((~1889804310) & 69748745) | 707083896) + ((1889804310 & 604795185) | 951435262)) - 1284100923) ^ (1663080928 % 610506582);
        int i15 = (((((~279121308) & 136482862) | 293951273) + ((279121308 & 1302561302) | 1440046744)) - 1857458389) ^ (1404515797 % 695748720);
        int i16 = (((((~1460082195) & 849562858) | 543970048) + ((1460082195 & 381881578) | 1279262981)) - 1872584419) ^ (1122336503 % 861109485);
        int i17 = (((((~70788355) & 1377181904) | 713084892) + ((70788355 & 1410740224) | 99160279)) - 1955016785) ^ (1156541312 % 318561886);
        int i18 = (((((~12895151) & 1277237303) | 185162640) + ((12895151 & 1411547303) | 306429832)) - 1475739783) ^ (1498617647 % 669908538);
        int i19 = (((((~1566288819) & 1018167620) | 793479703) + ((1566288819 & 284165456) | 1648575546)) - (-1895196318)) ^ (846942590 % 524688209);
        int i20 = (((((~1540846267) & 571107379) | 1484708373) + ((1540846267 & 709108258) | 1568035525)) - (-834164565)) ^ (2037335344 % 1874960596);
        f11608q = new pc((((((~1245644428) & 268473430) | 2019232319) + ((1245644428 & 2266696) | 1693582250)) - (-827594116)) ^ (1308581515 % 354367395));
        f11607p = new pc((((((~464837581) & 1181588952) | 603091067) + ((464837581 & 1544523140) | 967967255)) - (-2124025763)) ^ (1295815494 % 753959819));
        f11606o = new pc(i20);
        f11605n = new pc(i11);
        f11604m = new pc(i12);
        f11603l = new pc(i13);
        f11602k = new pc(i10);
        j = new pc(i14);
        f11601i = new pc(i15);
        f11600h = new pc(i16);
        f11599g = new pc(i4);
        f11598f = new pc(i17);
        f11597e = new pc(i18);
        f11596d = new pc(i19);
        f11595c = new pc(1);
        f11594b = new pc(0);
    }

    public /* synthetic */ pc(int i4) {
        this.f11609a = i4;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        ec ecVar;
        ld ldVarE;
        int i4 = 0;
        try {
            try {
                try {
                    try {
                        try {
                            switch (this.f11609a) {
                                case 0:
                                    return ((hd) obj).a();
                                case 1:
                                    try {
                                        ed edVar = ((hd) obj).f8613a;
                                        long jM = edVar.e().m();
                                        ld ldVarE2 = edVar.e();
                                        List listO = ldVarE2.o();
                                        if (jM < 0) {
                                            jM += (long) ((ArrayList) listO).size();
                                        }
                                        if (jM >= 0) {
                                            ArrayList arrayList = (ArrayList) listO;
                                            if (jM < arrayList.size()) {
                                                arrayList.remove((int) jM);
                                                edVar.d(ldVarE2);
                                                return Optional.empty();
                                            }
                                        }
                                        throw new kd();
                                    } catch (kd unused) {
                                        ecVar = ec.f7620f0;
                                    }
                                    break;
                                case 2:
                                    hd hdVar = (hd) obj;
                                    ed edVar2 = hdVar.f8613a;
                                    ld ldVarE3 = edVar2.e();
                                    rc rcVarN = edVar2.e().n();
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    ldVarE3.k(byteArrayOutputStream);
                                    hdVar.f8613a.d(ld.d(rcVarN.d(rc.e(byteArrayOutputStream.toByteArray()))));
                                    return Optional.empty();
                                case 3:
                                    hd hdVar2 = (hd) obj;
                                    ed edVar3 = hdVar2.f8613a;
                                    ld ldVarE4 = edVar3.e();
                                    rc rcVarN2 = edVar3.e().n();
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    bc1.q(ldVarE4.m(), new ry0(byteArrayOutputStream2, 5), false);
                                    hdVar2.f8613a.d(ld.d(rcVarN2.d(rc.e(byteArrayOutputStream2.toByteArray()))));
                                    return Optional.empty();
                                case 4:
                                    hd hdVar3 = (hd) obj;
                                    wc wcVar = hdVar3.f8615c;
                                    ed edVar4 = hdVar3.f8613a;
                                    edVar4.f7622a.set(edVar4.c(-(hdVar3.f8614b.m().f14832b + wcVar.g())), edVar4.e());
                                    return Optional.empty();
                                case 5:
                                    ed edVar5 = ((hd) obj).f8613a;
                                    edVar5.d(ld.b(edVar5.e().m() << ((int) edVar5.e().m())));
                                    return Optional.empty();
                                case 6:
                                    ed edVar6 = ((hd) obj).f8613a;
                                    edVar6.d(ld.b(edVar6.e().m() >>> ((int) edVar6.e().m())));
                                    return Optional.empty();
                                case 7:
                                    ed edVar7 = ((hd) obj).f8613a;
                                    edVar7.d(ld.c(edVar7.e().q() - edVar7.e().q()));
                                    return Optional.empty();
                                case 8:
                                    ed edVar8 = ((hd) obj).f8613a;
                                    edVar8.d(ld.b(edVar8.e().m() - edVar8.e().m()));
                                    return Optional.empty();
                                case 9:
                                    hd hdVar4 = (hd) obj;
                                    ed edVar9 = hdVar4.f8613a;
                                    long jM2 = edVar9.e().m();
                                    ld ldVarE5 = edVar9.e();
                                    ed edVar10 = hdVar4.f8613a;
                                    ld ldVarF = edVar10.f(jM2);
                                    edVar10.f7622a.set(edVar10.c(jM2), ldVarE5);
                                    edVar10.d(ldVarF);
                                    return Optional.empty();
                                case 10:
                                    hd hdVar5 = (hd) obj;
                                    ed edVar11 = hdVar5.f8613a;
                                    long jM3 = hdVar5.f8614b.m().f14832b + edVar11.e().m();
                                    ld ldVarE6 = edVar11.e();
                                    ed edVar12 = hdVar5.f8613a;
                                    long j10 = -jM3;
                                    ld ldVarF2 = edVar12.f(j10);
                                    edVar12.f7622a.set(edVar12.c(j10), ldVarE6);
                                    edVar12.d(ldVarF2);
                                    return Optional.empty();
                                case 11:
                                    hd hdVar6 = (hd) obj;
                                    wc wcVar2 = hdVar6.f8615c;
                                    ed edVar13 = hdVar6.f8613a;
                                    long jG = hdVar6.f8614b.m().f14832b + wcVar2.g();
                                    ld ldVarE7 = edVar13.e();
                                    long j11 = -jG;
                                    ld ldVarF3 = edVar13.f(j11);
                                    edVar13.f7622a.set(edVar13.c(j11), ldVarE7);
                                    edVar13.d(ldVarF3);
                                    return Optional.empty();
                                case 12:
                                    hd hdVar7 = (hd) obj;
                                    long jM4 = hdVar7.f8613a.e().m();
                                    try {
                                        ed edVar14 = hdVar7.f8613a;
                                        if (jM4 == 0) {
                                            ldVarE = edVar14.e();
                                        } else {
                                            int iC = edVar14.c(jM4);
                                            edVar14.f7623b--;
                                            ldVarE = (ld) edVar14.f7622a.remove(iC);
                                        }
                                        edVar14.d(ldVarE);
                                        return Optional.empty();
                                    } catch (bd unused2) {
                                        ecVar = ec.D;
                                    }
                                    break;
                                case 13:
                                    hd hdVar8 = (hd) obj;
                                    try {
                                        ed edVar15 = hdVar8.f8613a;
                                        long jM5 = edVar15.e().m();
                                        long jM6 = edVar15.e().m();
                                        dl0 dl0Var = hdVar8.f8614b;
                                        wc wcVar3 = hdVar8.f8615c;
                                        dl0Var.a(wcVar3.c(), jM6, dl0Var.m().f14832b);
                                        wcVar3.b(jM5);
                                        return Optional.empty();
                                    } catch (ad unused3) {
                                        ecVar = ec.T;
                                    } catch (uc | vc unused4) {
                                        ecVar = ec.O;
                                    } catch (zc unused5) {
                                        ecVar = ec.Y;
                                    }
                                    break;
                                case 14:
                                    hd hdVar9 = (hd) obj;
                                    try {
                                        hdVar9.f8613a.d(ld.g(hdVar9.f8613a.e().l()));
                                        return Optional.empty();
                                    } catch (jd unused6) {
                                        ecVar = ec.M;
                                    }
                                    break;
                                default:
                                    try {
                                        ed edVar16 = ((hd) obj).f8613a;
                                        ArrayList arrayList2 = (ArrayList) edVar16.e().o();
                                        int size = arrayList2.size();
                                        while (i4 < size) {
                                            Object obj2 = arrayList2.get(i4);
                                            i4++;
                                            edVar16.d((ld) obj2);
                                        }
                                        return Optional.empty();
                                    } catch (cd unused7) {
                                        ecVar = ec.f7611b;
                                    }
                                    break;
                            }
                        } catch (bd unused8) {
                            ecVar = ec.E;
                        }
                    } catch (cd e10) {
                        e = e10;
                        throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
                    }
                } catch (ad | bd unused9) {
                    ecVar = ec.U;
                }
            } catch (jd | tc | vc unused10) {
                ecVar = ec.V;
            }
        } catch (jd unused11) {
            ecVar = ec.H;
        } catch (IOException e11) {
            e = e11;
            throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
        }
        return Optional.of(ecVar);
    }
}
