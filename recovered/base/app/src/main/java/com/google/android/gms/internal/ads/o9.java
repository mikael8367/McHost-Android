package com.google.android.gms.internal.ads;

import com.unity3d.services.core.device.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o9 implements h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ca f11229a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11233e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f11235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l3 f11236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n9 f11237i;
    public boolean j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11239l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f11234f = new boolean[3];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v9 f11230b = new v9(7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v9 f11231c = new v9(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v9 f11232d = new v9(6);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f11238k = -9223372036854775807L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final bn0 f11240m = new bn0();

    public o9(ca caVar) {
        this.f11229a = caVar;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void a(r2 r2Var, ga gaVar) {
        gaVar.a();
        gaVar.b();
        this.f11235g = gaVar.f8240e;
        gaVar.b();
        l3 l3VarB = r2Var.b(gaVar.f8239d, 2);
        this.f11236h = l3VarB;
        this.f11237i = new n9(l3VarB);
        this.f11229a.a(r2Var, gaVar);
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void b(int i4, long j) {
        this.f11238k = j;
        int i10 = i4 & 2;
        this.f11239l = (i10 != 0) | this.f11239l;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    @Override // com.google.android.gms.internal.ads.h9
    public final void c(bn0 bn0Var) {
        v9 v9Var;
        v9 v9Var2;
        v9 v9Var3;
        int i4;
        this.f11236h.getClass();
        String str = zr0.f15760a;
        int i10 = bn0Var.f6618b;
        int i11 = bn0Var.f6619c;
        byte[] bArr = bn0Var.f6617a;
        this.f11233e += (long) bn0Var.B();
        this.f11236h.a(bn0Var.B(), bn0Var);
        while (true) {
            int iO = iz.O(bArr, i10, i11, this.f11234f);
            v9Var = this.f11232d;
            v9Var2 = this.f11231c;
            v9Var3 = this.f11230b;
            if (iO == i11) {
                break;
            }
            int i12 = bArr[iO + 3] & 31;
            int i13 = 3;
            if (iO > 0) {
                i4 = iO - 1;
                if (bArr[i4] == 0) {
                    i13 = 4;
                } else {
                    i4 = iO;
                }
            } else {
                i4 = iO;
            }
            int i14 = i13;
            int i15 = i4 - i10;
            if (i15 > 0) {
                if (!this.j) {
                    v9Var3.d(bArr, i10, i4);
                    v9Var2.d(bArr, i10, i4);
                }
                v9Var.d(bArr, i10, i4);
            }
            int i16 = i11 - i4;
            long j = this.f11233e - ((long) i16);
            e(i16, i15 < 0 ? -i15 : 0, j, this.f11238k);
            d(i12, j, this.f11238k);
            i10 = i4 + i14;
        }
        if (!this.j) {
            v9Var3.d(bArr, i10, i11);
            v9Var2.d(bArr, i10, i11);
        }
        v9Var.d(bArr, i10, i11);
    }

    public final void d(int i4, long j, long j10) {
        if (!this.j) {
            this.f11230b.c(i4);
            this.f11231c.c(i4);
        }
        this.f11232d.c(i4);
        n9 n9Var = this.f11237i;
        boolean z2 = this.f11239l;
        n9Var.f10810d = i4;
        n9Var.f10812f = j10;
        n9Var.f10811e = j;
        n9Var.f10816k = z2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(int i4, int i10, long j, long j10) {
        ba0 ba0Var = this.f11229a.f6841d;
        boolean z2 = true;
        if (!this.j) {
            v9 v9Var = this.f11230b;
            v9Var.e(i10);
            v9 v9Var2 = this.f11231c;
            v9Var2.e(i10);
            if (this.j) {
                if (v9Var.f13830c) {
                    k41 k41VarF = iz.F((byte[]) v9Var.f13832e, 4, v9Var.f13831d);
                    ba0Var.t(k41VarF.f9683m);
                    this.f11237i.f10808b.append(k41VarF.f9675d, k41VarF);
                    v9Var.a();
                } else if (v9Var2.f13830c) {
                    b2 b2Var = new b2((byte[]) v9Var2.f13832e, 4, v9Var2.f13831d);
                    int iQ = b2Var.q();
                    b2Var.q();
                    b2Var.j();
                    b2Var.n();
                    this.f11237i.f10809c.append(iQ, new ap0(iQ));
                    v9Var2.a();
                }
            } else if (v9Var.f13830c && v9Var2.f13830c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf((byte[]) v9Var.f13832e, v9Var.f13831d));
                arrayList.add(Arrays.copyOf((byte[]) v9Var2.f13832e, v9Var2.f13831d));
                k41 k41VarF2 = iz.F((byte[]) v9Var.f13832e, 4, v9Var.f13831d);
                b2 b2Var2 = new b2((byte[]) v9Var2.f13832e, 4, v9Var2.f13831d);
                int iQ2 = b2Var2.q();
                b2Var2.q();
                b2Var2.j();
                b2Var2.n();
                ap0 ap0Var = new ap0(iQ2);
                int i11 = k41VarF2.f9672a;
                int i12 = k41VarF2.f9673b;
                int i13 = k41VarF2.f9674c;
                byte[] bArr = eb0.f7605a;
                String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
                l3 l3Var = this.f11236h;
                nx1 nx1Var = new nx1();
                nx1Var.f11025a = this.f11235g;
                nx1Var.d("video/mp2t");
                nx1Var.e(MimeTypes.VIDEO_H264);
                nx1Var.j = str;
                nx1Var.f11044u = k41VarF2.f9676e;
                nx1Var.f11045v = k41VarF2.f9677f;
                nx1Var.E = new bm1(k41VarF2.j, k41VarF2.f9681k, k41VarF2.f9682l, null, k41VarF2.f9679h + 8, k41VarF2.f9680i + 8);
                nx1Var.B = k41VarF2.f9678g;
                nx1Var.f11040q = arrayList;
                int i14 = k41VarF2.f9683m;
                nx1Var.f11039p = i14;
                l3Var.b(new jy1(nx1Var));
                this.j = true;
                ba0Var.t(i14);
                this.f11237i.f10808b.append(k41VarF2.f9675d, k41VarF2);
                this.f11237i.f10809c.append(iQ2, ap0Var);
                v9Var.a();
                v9Var2.a();
            }
        }
        v9 v9Var3 = this.f11232d;
        if (v9Var3.e(i10)) {
            int iC = iz.c(v9Var3.f13831d, (byte[]) v9Var3.f13832e);
            byte[] bArr2 = (byte[]) v9Var3.f13832e;
            bn0 bn0Var = this.f11240m;
            bn0Var.z(iC, bArr2);
            bn0Var.E(4);
            ba0Var.u(j10, bn0Var);
        }
        n9 n9Var = this.f11237i;
        boolean z8 = this.j;
        if (n9Var.f10810d == 9) {
            if (z8 && n9Var.f10813g) {
                long j11 = n9Var.f10811e;
                int i15 = i4 + ((int) (j - j11));
                long j12 = n9Var.f10815i;
                if (j12 != -9223372036854775807L) {
                    long j13 = n9Var.f10814h;
                    if (j11 != j13) {
                        n9Var.f10807a.e(j12, n9Var.j ? 1 : 0, (int) (j11 - j13), i15, null);
                    }
                }
            }
            n9Var.f10814h = n9Var.f10811e;
            n9Var.f10815i = n9Var.f10812f;
            n9Var.j = false;
            n9Var.f10813g = true;
        }
        boolean z10 = n9Var.f10816k;
        boolean z11 = n9Var.j;
        int i16 = n9Var.f10810d;
        if (i16 != 5 && (!z10 || i16 != 1)) {
            z2 = false;
        }
        boolean z12 = z11 | z2;
        n9Var.j = z12;
        n9Var.f10810d = 24;
        if (z12) {
            this.f11239l = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zza() {
        this.f11233e = 0L;
        this.f11239l = false;
        this.f11238k = -9223372036854775807L;
        iz.R(this.f11234f);
        this.f11230b.a();
        this.f11231c.a();
        this.f11232d.a();
        this.f11229a.f6841d.v(0);
        n9 n9Var = this.f11237i;
        if (n9Var != null) {
            n9Var.f10813g = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zzm() {
        this.f11236h.getClass();
        String str = zr0.f15760a;
        this.f11229a.f6841d.v(0);
        e(0, 0, this.f11233e, this.f11238k);
        d(9, this.f11233e, this.f11238k);
        e(0, 0, this.f11233e, this.f11238k);
    }
}
