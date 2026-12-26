package ff;

import l0.o;
import l0.p;
import lf.g6;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21771a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f21772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.c f21773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f21774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f21775e;

    public /* synthetic */ j(String str, String str2, boolean z2, kg.c cVar, int i4) {
        this.f21772b = str;
        this.f21774d = str2;
        this.f21775e = z2;
        this.f21773c = cVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f21771a) {
            case 0:
                ((Integer) obj2).getClass();
                g.a(p.X(1), this.f21772b, this.f21774d, this.f21773c, (o) obj, this.f21775e);
                break;
            default:
                ((Integer) obj2).getClass();
                g6.d(p.X(1), this.f21772b, this.f21774d, this.f21773c, (o) obj, this.f21775e);
                break;
        }
        return r.f34459a;
    }

    public /* synthetic */ j(String str, kg.c cVar, String str2, boolean z2, int i4) {
        this.f21772b = str;
        this.f21773c = cVar;
        this.f21774d = str2;
        this.f21775e = z2;
    }
}
