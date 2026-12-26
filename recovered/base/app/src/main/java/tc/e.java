package tc;

import vc.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f32902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f32903c;

    public /* synthetic */ e(f fVar, h hVar, int i4) {
        this.f32901a = i4;
        this.f32902b = fVar;
        this.f32903c = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32901a) {
            case 0:
                h hVar = this.f32903c;
                f fVar = this.f32902b;
                wc.f fVarB = fVar.b(hVar);
                if (fVarB != null) {
                    fVar.f32906b.add(fVarB);
                }
                break;
            default:
                h hVar2 = this.f32903c;
                f fVar2 = this.f32902b;
                wc.f fVarB2 = fVar2.b(hVar2);
                if (fVarB2 != null) {
                    fVar2.f32906b.add(fVarB2);
                }
                break;
        }
    }
}
