package s;

import cf.c1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0 f31787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f31788c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(b0 b0Var, long j, int i4) {
        super(1);
        this.f31786a = i4;
        this.f31787b = b0Var;
        this.f31788c = j;
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [kg.c, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r0v32, types: [kg.c, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r14v14, types: [kg.c, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r14v23, types: [kg.c, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r14v6, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // kg.c
    public final Object invoke(Object obj) {
        int iOrdinal;
        long jA;
        int i4 = this.f31786a;
        long j = this.f31788c;
        b0 b0Var = this.f31787b;
        switch (i4) {
            case 0:
                int iOrdinal2 = ((u) obj).ordinal();
                if (iOrdinal2 == 0) {
                    s sVar = b0Var.N.f31696a.f31746c;
                    if (sVar != null) {
                        j = ((m2.k) sVar.f31758b.invoke(new m2.k(j))).f28117a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        throw new bb.m(false);
                    }
                    s sVar2 = b0Var.O.f31705a.f31746c;
                    if (sVar2 != null) {
                        j = ((m2.k) sVar2.f31758b.invoke(new m2.k(j))).f28117a;
                    }
                }
                return new m2.k(j);
            case 1:
                u uVar = (u) obj;
                if (b0Var.R == null || b0Var.z0() == null || kotlin.jvm.internal.m.a(b0Var.R, b0Var.z0()) || (iOrdinal = uVar.ordinal()) == 0 || iOrdinal == 1) {
                    jA = m2.i.f28110b;
                } else {
                    if (iOrdinal != 2) {
                        throw new bb.m(false);
                    }
                    s sVar3 = b0Var.O.f31705a.f31746c;
                    if (sVar3 != null) {
                        ?? r14 = sVar3.f31758b;
                        long j10 = this.f31788c;
                        long j11 = ((m2.k) r14.invoke(new m2.k(j10))).f28117a;
                        x0.g gVarZ0 = b0Var.z0();
                        kotlin.jvm.internal.m.c(gVarZ0);
                        m2.l lVar = m2.l.f28118a;
                        long jA2 = gVarZ0.a(j10, j11, lVar);
                        x0.g gVar = b0Var.R;
                        kotlin.jvm.internal.m.c(gVar);
                        long jA3 = gVar.a(j10, j11, lVar);
                        int i10 = m2.i.f28111c;
                        jA = c1.a(((int) (jA2 >> 32)) - ((int) (jA3 >> 32)), ((int) (jA2 & 4294967295L)) - ((int) (jA3 & 4294967295L)));
                    } else {
                        jA = m2.i.f28110b;
                    }
                }
                return new m2.i(jA);
            default:
                u uVar2 = (u) obj;
                l0 l0Var = b0Var.N.f31696a.f31745b;
                long j12 = l0Var != null ? ((m2.i) l0Var.f31733a.invoke(new m2.k(j))).f28112a : m2.i.f28110b;
                l0 l0Var2 = b0Var.O.f31705a.f31745b;
                long j13 = l0Var2 != null ? ((m2.i) l0Var2.f31733a.invoke(new m2.k(j))).f28112a : m2.i.f28110b;
                int iOrdinal3 = uVar2.ordinal();
                if (iOrdinal3 != 0) {
                    if (iOrdinal3 == 1) {
                        j12 = m2.i.f28110b;
                    } else {
                        if (iOrdinal3 != 2) {
                            throw new bb.m(false);
                        }
                        j12 = j13;
                    }
                }
                return new m2.i(j12);
        }
    }
}
