package d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f18922b;

    public /* synthetic */ f(o oVar, int i4) {
        this.f18921a = i4;
        this.f18922b = oVar;
    }

    @Override // f.b
    public final void a(o oVar) {
        switch (this.f18921a) {
            case 0:
                o.e(this.f18922b, oVar);
                break;
            default:
                g4.o oVar2 = (g4.o) ((g4.p) this.f18922b).f22038a.f30337b;
                oVar2.D.b(oVar2, oVar2, null);
                break;
        }
    }
}
