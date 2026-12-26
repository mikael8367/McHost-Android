package ab;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements com.google.android.gms.common.api.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f370b;

    public /* synthetic */ q(Object obj, int i4) {
        this.f369a = i4;
        this.f370b = obj;
    }

    @Override // com.google.android.gms.common.api.internal.b
    public final void a(boolean z2) {
        switch (this.f369a) {
            case 0:
                q5.j jVar = (q5.j) this.f370b;
                if (!z2) {
                    jVar.getClass();
                    jVar.getClass();
                } else {
                    jVar.getClass();
                    f fVar = (f) jVar.f30337b;
                    fVar.f343c.removeCallbacks(fVar.f344d);
                }
                break;
            default:
                Boolean boolValueOf = Boolean.valueOf(z2);
                com.google.android.gms.common.api.internal.e eVar = (com.google.android.gms.common.api.internal.e) this.f370b;
                eVar.I.sendMessage(eVar.I.obtainMessage(1, boolValueOf));
                break;
        }
    }
}
