package lf;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d5 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26839a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f26841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26843e;

    public /* synthetic */ d5(ArrayList arrayList, int i4, boolean z2, kg.c cVar, int i10) {
        this.f26842d = arrayList;
        this.f26840b = i4;
        this.f26841c = z2;
        this.f26843e = cVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f26839a) {
            case 0:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(this.f26840b | 1);
                x.b0(this.f26841c, (kg.a) this.f26842d, (x0.o) this.f26843e, (l0.o) obj, iX);
                break;
            default:
                ((Integer) obj2).getClass();
                int iX2 = l0.p.X(1);
                q6.b((ArrayList) this.f26842d, this.f26840b, this.f26841c, (kg.c) this.f26843e, (l0.o) obj, iX2);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ d5(boolean z2, kg.a aVar, x0.o oVar, int i4) {
        this.f26841c = z2;
        this.f26842d = aVar;
        this.f26843e = oVar;
        this.f26840b = i4;
    }
}
