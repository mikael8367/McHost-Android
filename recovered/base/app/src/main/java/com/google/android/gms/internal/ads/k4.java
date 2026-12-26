package com.google.android.gms.internal.ads;

import java.io.StringReader;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k4 implements p2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r2 f9661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9664e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o4 f9666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q2 f9667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h3 f9668i;
    public s6 j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bn0 f9660a = new bn0(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9665f = -1;

    public final void a() {
        r2 r2Var = this.f9661b;
        r2Var.getClass();
        r2Var.z();
        this.f9661b.A(new t2(-9223372036854775807L, 0L));
        this.f9662c = 6;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        String strM;
        bn0 bn0Var = this.f9660a;
        bn0Var.y(2);
        q2Var.i(bn0Var.f6617a, 0, 2);
        if (bn0Var.L() == 65496) {
            while (true) {
                bn0Var.y(2);
                q2Var.i(bn0Var.f6617a, 0, 2);
                int iL = bn0Var.L();
                this.f9663d = iL;
                if (iL == 65498) {
                    break;
                }
                bn0Var.y(2);
                q2Var.i(bn0Var.f6617a, 0, 2);
                int iL2 = bn0Var.L() - 2;
                if (iL2 < 0) {
                    break;
                }
                if (this.f9663d != 65505) {
                    q2Var.c(iL2);
                } else {
                    bn0Var.y(iL2);
                    q2Var.i(bn0Var.f6617a, 0, iL2);
                    if (Objects.equals(bn0Var.m(), "http://ns.adobe.com/xap/1.0/") && (strM = bn0Var.m()) != null) {
                        String[] strArr = hf1.f8630a;
                        for (int i4 = 0; i4 < 4; i4++) {
                            if (strM.contains(String.valueOf(strArr[i4]).concat("=\"1\""))) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f9661b = r2Var;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        if (j == 0) {
            this.f9662c = 0;
            this.j = null;
        } else if (this.f9662c == 5) {
            s6 s6Var = this.j;
            s6Var.getClass();
            s6Var.e(j, j10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x020c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0224  */
    /* JADX WARN: Code duplicated, block: B:115:0x0229  */
    /* JADX WARN: Code duplicated, block: B:117:0x0234  */
    /* JADX WARN: Code duplicated, block: B:123:0x0245  */
    /* JADX WARN: Code duplicated, block: B:125:0x0249  */
    /* JADX WARN: Code duplicated, block: B:170:0x024b A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) throws ra {
        String strM;
        long j;
        h3 h3Var;
        r71 r71Var;
        int i4;
        int i10;
        long j10;
        long j11;
        long j12;
        long j13;
        l4 l4Var;
        String str;
        boolean z2;
        long j14;
        long j15;
        int i11 = this.f9662c;
        bn0 bn0Var = this.f9660a;
        long j16 = -1;
        if (i11 == 0) {
            bn0Var.y(2);
            q2Var.d(bn0Var.f6617a, 0, 2);
            int iL = bn0Var.L();
            this.f9663d = iL;
            if (iL == 65498) {
                if (this.f9665f != -1) {
                    this.f9662c = 4;
                    return 0;
                }
                a();
                return 0;
            }
            if ((iL < 65488 || iL > 65497) && iL != 65281) {
                this.f9662c = 1;
            }
            return 0;
        }
        if (i11 == 1) {
            bn0Var.y(2);
            q2Var.i(bn0Var.f6617a, 0, 2);
            this.f9664e = bn0Var.L() - 2;
            q2Var.e(2);
            this.f9662c = 2;
            return 0;
        }
        if (i11 != 2) {
            if (i11 != 4) {
                if (i11 != 5) {
                    if (i11 == 6) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                if (this.f9668i == null || q2Var != this.f9667h) {
                    this.f9667h = q2Var;
                    this.f9668i = new h3(q2Var, this.f9665f);
                }
                s6 s6Var = this.j;
                s6Var.getClass();
                int iF = s6Var.f(this.f9668i, e4Var);
                if (iF == 1) {
                    e4Var.f3573a += this.f9665f;
                }
                return iF;
            }
            long jZzn = q2Var.zzn();
            long j17 = this.f9665f;
            if (jZzn != j17) {
                e4Var.f3573a = j17;
                return 1;
            }
            if (!q2Var.l(bn0Var.f6617a, 0, 1, true)) {
                a();
                return 0;
            }
            q2Var.zzl();
            if (this.j == null) {
                this.j = new s6(p7.f11546n, 8);
            }
            h3 h3Var2 = new h3(q2Var, this.f9665f);
            this.f9668i = h3Var2;
            if (!this.j.c(h3Var2)) {
                a();
                return 0;
            }
            s6 s6Var2 = this.j;
            long j18 = this.f9665f;
            r2 r2Var = this.f9661b;
            r2Var.getClass();
            s6Var2.d(new h3(j18, r2Var));
            o4 o4Var = this.f9666g;
            o4Var.getClass();
            r2 r2Var2 = this.f9661b;
            r2Var2.getClass();
            l3 l3VarB = r2Var2.b(1024, 4);
            nx1 nx1Var = new nx1();
            nx1Var.d("image/jpeg");
            nx1Var.f11034k = new d8(o4Var);
            l3VarB.b(new jy1(nx1Var));
            this.f9662c = 5;
            return 0;
        }
        if (this.f9663d == 65505) {
            bn0 bn0Var2 = new bn0(this.f9664e);
            q2Var.d(bn0Var2.f6617a, 0, this.f9664e);
            if (this.f9666g == null && "http://ns.adobe.com/xap/1.0/".equals(bn0Var2.m()) && (strM = bn0Var2.m()) != null) {
                long jZzo = q2Var.zzo();
                o4 o4Var2 = null;
                if (jZzo != -1) {
                    try {
                        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                        xmlPullParserNewPullParser.setInput(new StringReader(strM));
                        xmlPullParserNewPullParser.next();
                        try {
                            if (!s80.A(xmlPullParserNewPullParser, "x:xmpmeta")) {
                                throw ra.a(null, "Couldn't find xmp metadata");
                            }
                            s61 s61Var = v61.f13811b;
                            r71 r71VarK = r71.f12346e;
                            long j19 = -9223372036854775807L;
                            loop0: while (true) {
                                xmlPullParserNewPullParser.next();
                                j = j16;
                                if (s80.A(xmlPullParserNewPullParser, "rdf:Description")) {
                                    String[] strArr = hf1.f8630a;
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < 4) {
                                            String strD = s80.D(xmlPullParserNewPullParser, strArr[i12]);
                                            if (strD == null) {
                                                i12++;
                                            } else if (Integer.parseInt(strD) == 1) {
                                                String[] strArr2 = hf1.f8631b;
                                                int i13 = 0;
                                                while (true) {
                                                    if (i13 < 4) {
                                                        String strD2 = s80.D(xmlPullParserNewPullParser, strArr2[i13]);
                                                        if (strD2 != null) {
                                                            long j20 = Long.parseLong(strD2);
                                                            if (j20 != j) {
                                                                j19 = j20;
                                                                break;
                                                            }
                                                            break;
                                                        }
                                                        i13++;
                                                    }
                                                    j19 = -9223372036854775807L;
                                                    break;
                                                }
                                                String[] strArr3 = hf1.f8632c;
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= 2) {
                                                        r71VarK = r71.f12346e;
                                                        break;
                                                    }
                                                    String strD3 = s80.D(xmlPullParserNewPullParser, strArr3[i14]);
                                                    if (strD3 != null) {
                                                        r71VarK = v61.k(new l4("image/jpeg", 0L, 0L), new l4("video/mp4", Long.parseLong(strD3), 0L));
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                        }
                                        h3Var = null;
                                        break loop0;
                                    }
                                }
                                if (s80.A(xmlPullParserNewPullParser, "Container:Directory")) {
                                    r71VarK = hf1.s(xmlPullParserNewPullParser, "Container", "Item");
                                } else if (s80.A(xmlPullParserNewPullParser, "GContainer:Directory")) {
                                    r71VarK = hf1.s(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
                                }
                                long j21 = j19;
                                if (s80.r(xmlPullParserNewPullParser, "x:xmpmeta")) {
                                    if (!r71VarK.isEmpty()) {
                                        h3Var = new h3(j21, r71VarK);
                                        break;
                                    }
                                    h3Var = null;
                                    break loop0;
                                }
                                j19 = j21;
                                j16 = j;
                            }
                            if (h3Var != null && (i4 = (r71Var = (r71) h3Var.f8520b).f12348d) >= 2) {
                                j10 = j;
                                j11 = j10;
                                j12 = j11;
                                j13 = j12;
                                for (i10 = i4 - 1; i10 >= 0; i10--) {
                                    l4Var = (l4) r71Var.get(i10);
                                    str = l4Var.f10029a;
                                    if (!str.equals("video/mp4") || str.equals("video/quicktime")) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (i10 == 0) {
                                        jZzo -= l4Var.f10031c;
                                        j14 = 0;
                                    } else {
                                        j14 = jZzo - l4Var.f10030b;
                                    }
                                    long j22 = j14;
                                    j15 = jZzo;
                                    jZzo = j22;
                                    if (z2 && jZzo != j15) {
                                        j13 = j15 - jZzo;
                                        j12 = jZzo;
                                    }
                                    if (i10 == 0) {
                                        j11 = j15;
                                    }
                                    if (i10 == 0) {
                                        j10 = jZzo;
                                    }
                                }
                                if (j12 != j && j13 != j && j10 != j && j11 != j) {
                                    o4Var2 = new o4(j10, j11, h3Var.f8519a, j12, j13);
                                }
                            }
                        } catch (ra | NumberFormatException | XmlPullParserException unused) {
                            yv0.A("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        }
                    } catch (ra | NumberFormatException | XmlPullParserException unused2) {
                        j = j16;
                    }
                    yv0.A("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                    h3Var = null;
                    if (h3Var != null) {
                        j10 = j;
                        j11 = j10;
                        j12 = j11;
                        j13 = j12;
                        while (i10 >= 0) {
                            l4Var = (l4) r71Var.get(i10);
                            str = l4Var.f10029a;
                            if (str.equals("video/mp4")) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            if (i10 == 0) {
                                jZzo -= l4Var.f10031c;
                                j14 = 0;
                            } else {
                                j14 = jZzo - l4Var.f10030b;
                            }
                            long j23 = j14;
                            j15 = jZzo;
                            jZzo = j23;
                            if (z2) {
                                j13 = j15 - jZzo;
                                j12 = jZzo;
                            }
                            if (i10 == 0) {
                                j11 = j15;
                            }
                            if (i10 == 0) {
                                j10 = jZzo;
                            }
                        }
                        if (j12 != j) {
                            o4Var2 = new o4(j10, j11, h3Var.f8519a, j12, j13);
                        }
                    }
                }
                this.f9666g = o4Var2;
                if (o4Var2 != null) {
                    this.f9665f = o4Var2.f11171d;
                }
            }
        } else {
            q2Var.e(this.f9664e);
        }
        this.f9662c = 0;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}
