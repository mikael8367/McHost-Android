package ze;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f37285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f37286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f37287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f37288e;

    public /* synthetic */ d0(l lVar, SharedPreferences sharedPreferences, l0.t0 t0Var, l0.t0 t0Var2, int i4) {
        this.f37284a = i4;
        this.f37285b = lVar;
        this.f37286c = sharedPreferences;
        this.f37287d = t0Var;
        this.f37288e = t0Var2;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f37284a) {
            case 0:
                c.g(this.f37285b, this.f37286c, this.f37287d);
                this.f37288e.setValue(Boolean.TRUE);
                break;
            default:
                c.i(this.f37285b, this.f37286c, this.f37287d);
                this.f37288e.setValue(Boolean.TRUE);
                break;
        }
        return vf.r.f34459a;
    }
}
