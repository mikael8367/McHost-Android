package we;

import af.x2;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f35025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xe.g f35026c;

    public /* synthetic */ k(m mVar, xe.g gVar, int i4) {
        this.f35024a = i4;
        this.f35025b = mVar;
        this.f35026c = gVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f35024a) {
            case 0:
                m mVar = this.f35025b;
                mVar.getClass();
                return m.q(mVar, this.f35026c, (ag.c) obj);
            case 1:
                ((c) this.f35025b.f35034d).i((g5.a) obj, this.f35026c);
                return r.f34459a;
            case 2:
                ((c) this.f35025b.f35033c).i((g5.a) obj, this.f35026c);
                return r.f34459a;
            case 3:
                m mVar2 = this.f35025b;
                mVar2.getClass();
                return m.n(mVar2, this.f35026c, (ag.c) obj);
            default:
                ((x2) this.f35025b.f35032b).l((g5.a) obj, this.f35026c);
                return r.f34459a;
        }
    }
}
