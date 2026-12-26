package tc;

import vc.h;
import wc.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f32884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f32885c;

    public /* synthetic */ a(b bVar, h hVar, int i4) {
        this.f32883a = i4;
        this.f32884b = bVar;
        this.f32885c = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32883a) {
            case 0:
                h hVar = this.f32885c;
                b bVar = this.f32884b;
                o oVarB = bVar.b(hVar);
                if (oVarB != null) {
                    bVar.f32888a.add(oVarB);
                }
                break;
            default:
                h hVar2 = this.f32885c;
                b bVar2 = this.f32884b;
                o oVarB2 = bVar2.b(hVar2);
                if (oVarB2 != null) {
                    bVar2.f32888a.add(oVarB2);
                }
                break;
        }
    }
}
