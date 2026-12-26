package ef;

import gf.h3;
import java.util.List;
import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r0 implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21110a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f21112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21115f;

    public /* synthetic */ r0(q1 q1Var, List list, kg.c cVar, boolean z2, int i4, int i10) {
        this.f21114e = q1Var;
        this.f21115f = list;
        this.C = cVar;
        this.f21111b = z2;
        this.f21112c = i4;
        this.f21113d = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21110a) {
            case 0:
                ((Integer) obj2).getClass();
                p1.e((q1) this.f21114e, (List) this.f21115f, (kg.c) this.C, this.f21111b, (l0.o) obj, l0.p.X(this.f21112c | 1), this.f21113d);
                break;
            default:
                ((Integer) obj2).getClass();
                x6.s((xe.g) this.f21114e, (kg.a) this.f21115f, this.f21111b, (h3) this.C, (l0.o) obj, l0.p.X(this.f21112c | 1), this.f21113d);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ r0(xe.g gVar, kg.a aVar, boolean z2, h3 h3Var, int i4, int i10) {
        this.f21114e = gVar;
        this.f21115f = aVar;
        this.f21111b = z2;
        this.C = h3Var;
        this.f21112c = i4;
        this.f21113d = i10;
    }
}
