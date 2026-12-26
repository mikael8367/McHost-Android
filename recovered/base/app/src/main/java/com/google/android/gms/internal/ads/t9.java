package com.google.android.gms.internal.ads;

import com.google.protobuf.CodedOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t9 implements h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f13166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f13173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f13174i;
    public final Object j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f13175k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f13176l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f13177m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f13178n;

    public t9(String str, int i4, String str2) {
        this.f13169d = 0;
        bn0 bn0Var = new bn0(4);
        this.f13174i = bn0Var;
        bn0Var.f6617a[0] = -1;
        this.j = new a3();
        this.f13173h = -9223372036854775807L;
        this.f13175k = str;
        this.f13168c = i4;
        this.f13176l = str2;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public void a(r2 r2Var, ga gaVar) {
        gaVar.a();
        gaVar.b();
        this.f13177m = gaVar.f8240e;
        gaVar.b();
        this.f13178n = r2Var.b(gaVar.f8239d, 1);
    }

    @Override // com.google.android.gms.internal.ads.h9
    public void b(int i4, long j) {
        this.f13173h = j;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public void c(bn0 bn0Var) {
        bn0 bn0Var2 = (bn0) this.f13174i;
        ((l3) this.f13178n).getClass();
        while (bn0Var.B() > 0) {
            int i4 = this.f13169d;
            if (i4 == 0) {
                byte[] bArr = bn0Var.f6617a;
                int i10 = bn0Var.f6618b;
                int i11 = bn0Var.f6619c;
                while (true) {
                    if (i10 >= i11) {
                        bn0Var.E(i11);
                        break;
                    }
                    int i12 = i10 + 1;
                    byte b10 = bArr[i10];
                    boolean z2 = (b10 & 255) == 255;
                    boolean z8 = this.f13170e && (b10 & 224) == 224;
                    this.f13170e = z2;
                    if (z8) {
                        bn0Var.E(i12);
                        this.f13170e = false;
                        bn0Var2.f6617a[1] = bArr[i10];
                        this.f13171f = 2;
                        this.f13169d = 1;
                        break;
                    }
                    i10 = i12;
                }
            } else if (i4 != 1) {
                int iMin = Math.min(bn0Var.B(), this.f13172g - this.f13171f);
                ((l3) this.f13178n).a(iMin, bn0Var);
                int i13 = this.f13171f + iMin;
                this.f13171f = i13;
                if (i13 >= this.f13172g) {
                    iz.N(this.f13173h != -9223372036854775807L);
                    ((l3) this.f13178n).e(this.f13173h, 1, this.f13172g, 0, null);
                    this.f13173h += this.f13166a;
                    this.f13171f = 0;
                    this.f13169d = 0;
                }
            } else {
                int iMin2 = Math.min(bn0Var.B(), 4 - this.f13171f);
                bn0Var.H(bn0Var2.f6617a, this.f13171f, iMin2);
                int i14 = this.f13171f + iMin2;
                this.f13171f = i14;
                if (i14 >= 4) {
                    bn0Var2.E(0);
                    a3 a3Var = (a3) this.j;
                    if (a3Var.d(bn0Var2.b())) {
                        this.f13172g = a3Var.f6111b;
                        if (!this.f13167b) {
                            this.f13166a = (((long) a3Var.f6115f) * 1000000) / ((long) a3Var.f6112c);
                            nx1 nx1Var = new nx1();
                            nx1Var.f11025a = (String) this.f13177m;
                            nx1Var.d((String) this.f13176l);
                            nx1Var.e((String) a3Var.f6116g);
                            nx1Var.f11038o = CodedOutputStream.DEFAULT_BUFFER_SIZE;
                            nx1Var.G = a3Var.f6113d;
                            nx1Var.I = a3Var.f6112c;
                            nx1Var.f11028d = (String) this.f13175k;
                            nx1Var.f11030f = this.f13168c;
                            ((l3) this.f13178n).b(new jy1(nx1Var));
                            this.f13167b = true;
                        }
                        bn0Var2.E(0);
                        ((l3) this.f13178n).a(4, bn0Var2);
                        this.f13169d = 2;
                    } else {
                        this.f13171f = 0;
                        this.f13169d = 1;
                    }
                }
            }
        }
    }

    public y.r d(int i4) {
        y.k kVar = (y.k) this.f13174i;
        Object objD = kVar.d(i4);
        Object objB = kVar.b(i4);
        z.t tVar = (z.t) this.j;
        long j = this.f13166a;
        y.k kVar2 = tVar.f36864c;
        HashMap map = tVar.f36865d;
        List list = (List) map.get(Integer.valueOf(i4));
        List list2 = list;
        if (list == null) {
            Object objD2 = kVar2.d(i4);
            List listT = tVar.f36863b.t(objD2, tVar.f36862a.a(i4, objD2, kVar2.b(i4)));
            int size = listT.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(((q1.g0) listT.get(i10)).B(j));
            }
            map.put(Integer.valueOf(i4), arrayList);
            list2 = arrayList;
        }
        return new y.r(i4, list2, this.f13167b, (x0.c) this.f13176l, (x0.f) this.f13177m, ((z.t) this.f13175k).f36863b.getLayoutDirection(), this.f13170e, this.f13171f, this.f13172g, i4 != this.f13168c + (-1) ? this.f13169d : 0, this.f13173h, objD, objB, ((y.v) this.f13178n).f36368q);
    }

    @Override // com.google.android.gms.internal.ads.h9
    public void zza() {
        this.f13169d = 0;
        this.f13171f = 0;
        this.f13170e = false;
        this.f13173h = -9223372036854775807L;
    }

    public t9(long j, boolean z2, y.k kVar, z.t tVar, int i4, int i10, x0.c cVar, x0.f fVar, boolean z8, int i11, int i12, long j10, y.v vVar) {
        this.f13167b = z2;
        this.f13175k = tVar;
        this.f13168c = i4;
        this.f13169d = i10;
        this.f13176l = cVar;
        this.f13177m = fVar;
        this.f13170e = z8;
        this.f13171f = i11;
        this.f13172g = i12;
        this.f13173h = j10;
        this.f13178n = vVar;
        this.f13174i = kVar;
        this.j = tVar;
        this.f13166a = cf.v.b(z2 ? m2.a.h(j) : Integer.MAX_VALUE, z2 ? Integer.MAX_VALUE : m2.a.g(j), 5);
    }
}
