package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tw extends pw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p7.u f13360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13361c;

    public /* synthetic */ tw(p7.u uVar, Object obj, int i4) {
        this.f13359a = i4;
        this.f13360b = uVar;
        this.f13361c = obj;
    }

    @Override // com.google.android.gms.internal.ads.qw
    public final void b(v7.z1 z1Var) {
        switch (this.f13359a) {
            case 0:
                b8.b bVar = (b8.b) this.f13360b;
                if (bVar != null) {
                    bVar.a(z1Var.f());
                }
                break;
            default:
                jg0 jg0Var = (jg0) this.f13360b;
                if (jg0Var != null) {
                    jg0Var.a(z1Var.f());
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.qw
    public final void e(int i4) {
        int i10 = this.f13359a;
    }

    @Override // com.google.android.gms.internal.ads.qw
    public final void zze() {
        yw ywVar;
        switch (this.f13359a) {
            case 0:
                b8.b bVar = (b8.b) this.f13360b;
                if (bVar != null) {
                    bVar.b((sw) this.f13361c);
                }
                break;
            default:
                jg0 jg0Var = (jg0) this.f13360b;
                if (jg0Var != null && (ywVar = (yw) this.f13361c) != null) {
                    jg0Var.b(ywVar);
                    break;
                }
                break;
        }
    }

    private final void i4(int i4) {
    }

    private final void j4(int i4) {
    }
}
