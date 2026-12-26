package j0;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u4 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ int C;
    public final /* synthetic */ x.h1 D;
    public final /* synthetic */ q1.z0 E;
    public final /* synthetic */ int F;
    public final /* synthetic */ int G;
    public final /* synthetic */ Integer H;
    public final /* synthetic */ ArrayList I;
    public final /* synthetic */ Integer J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f24618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f24619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f24620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f24621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.ads.q3 f24622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f24623f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, com.google.android.gms.internal.ads.q3 q3Var, int i4, int i10, x.h1 h1Var, q1.z0 z0Var, int i11, int i12, Integer num, ArrayList arrayList5, Integer num2) {
        super(1);
        this.f24618a = arrayList;
        this.f24619b = arrayList2;
        this.f24620c = arrayList3;
        this.f24621d = arrayList4;
        this.f24622e = q3Var;
        this.f24623f = i4;
        this.C = i10;
        this.D = h1Var;
        this.E = z0Var;
        this.F = i11;
        this.G = i12;
        this.H = num;
        this.I = arrayList5;
        this.J = num2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4;
        q1.p0 p0Var = (q1.p0) obj;
        ArrayList arrayList = this.f24618a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            q1.p0.d(p0Var, (q1.q0) arrayList.get(i10), 0, 0);
        }
        ArrayList arrayList2 = this.f24619b;
        int size2 = arrayList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            q1.p0.d(p0Var, (q1.q0) arrayList2.get(i11), 0, 0);
        }
        ArrayList arrayList3 = this.f24620c;
        int size3 = arrayList3.size();
        int i12 = 0;
        while (true) {
            i4 = this.F;
            if (i12 >= size3) {
                break;
            }
            q1.q0 q0Var = (q1.q0) arrayList3.get(i12);
            int i13 = (this.f24623f - this.C) / 2;
            q1.z0 z0Var = this.E;
            q1.p0.d(p0Var, q0Var, this.D.a(z0Var, z0Var.getLayoutDirection()) + i13, i4 - this.G);
            i12++;
        }
        ArrayList arrayList4 = this.f24621d;
        int size4 = arrayList4.size();
        for (int i14 = 0; i14 < size4; i14++) {
            q1.q0 q0Var2 = (q1.q0) arrayList4.get(i14);
            Integer num = this.H;
            q1.p0.d(p0Var, q0Var2, 0, i4 - (num != null ? num.intValue() : 0));
        }
        com.google.android.gms.internal.ads.q3 q3Var = this.f24622e;
        if (q3Var != null) {
            ArrayList arrayList5 = this.I;
            int size5 = arrayList5.size();
            for (int i15 = 0; i15 < size5; i15++) {
                q1.q0 q0Var3 = (q1.q0) arrayList5.get(i15);
                int i16 = q3Var.f11887b;
                Integer num2 = this.J;
                kotlin.jvm.internal.m.c(num2);
                q1.p0.d(p0Var, q0Var3, i16, i4 - num2.intValue());
            }
        }
        return vf.r.f34459a;
    }
}
