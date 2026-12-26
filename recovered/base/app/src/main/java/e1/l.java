package e1;

import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f20481b;

    public /* synthetic */ l(p pVar, int i4) {
        this.f20480a = i4;
        this.f20481b = pVar;
    }

    @Override // e1.h
    public final double d(double d10) {
        switch (this.f20480a) {
            case 0:
                p pVar = this.f20481b;
                return l3.l(pVar.f20495k.d(d10), pVar.f20490e, pVar.f20491f);
            default:
                p pVar2 = this.f20481b;
                return pVar2.f20498n.d(l3.l(d10, pVar2.f20490e, pVar2.f20491f));
        }
    }
}
