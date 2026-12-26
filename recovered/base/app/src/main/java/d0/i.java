package d0;

import cf.j5;
import cf.sj;
import j0.a7;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Object obj, int i4, int i10, Object obj2) {
        super(2);
        this.f19077a = i10;
        this.f19079c = obj;
        this.f19080d = obj2;
        this.f19078b = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f19077a) {
            case 0:
                ((Number) obj2).intValue();
                j.a((a2.g) this.f19079c, (List) this.f19080d, (l0.o) obj, l0.p.X(this.f19078b | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                a7.a((a2.b0) this.f19079c, (t0.a) this.f19080d, (l0.o) obj, l0.p.X(this.f19078b | 1));
                break;
            case 2:
                ((Number) obj2).intValue();
                l0.h1[] h1VarArr = (l0.h1[]) this.f19079c;
                l0.p.c((l0.h1[]) Arrays.copyOf(h1VarArr, h1VarArr.length), (kg.e) this.f19080d, (l0.o) obj, l0.p.X(this.f19078b | 1));
                break;
            case 3:
                ((Number) obj2).intValue();
                l0.p.a((l0.h1) this.f19079c, (kg.e) this.f19080d, (l0.o) obj, l0.p.X(this.f19078b | 1));
                break;
            case 4:
                ((Number) obj2).intValue();
                j5.b((x0.o) this.f19079c, (t0.a) this.f19080d, (l0.o) obj, l0.p.X(this.f19078b | 1));
                break;
            case 5:
                ((Number) obj2).intValue();
                v6.a.b((u0.c) this.f19079c, (t0.a) this.f19080d, (l0.o) obj, l0.p.X(this.f19078b | 1));
                break;
            case 6:
                ((Number) obj2).intValue();
                t0.a aVar = (t0.a) this.f19079c;
                int iX = l0.p.X(this.f19078b) | 1;
                aVar.h(this.f19080d, (l0.o) obj, iX);
                break;
            default:
                ((Number) obj2).intValue();
                sj.a((x0.o) this.f19079c, (kg.c) this.f19080d, (l0.o) obj, l0.p.X(this.f19078b | 1));
                break;
        }
        return vf.r.f34459a;
    }
}
