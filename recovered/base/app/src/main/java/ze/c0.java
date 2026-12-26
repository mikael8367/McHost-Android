package ze;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f37279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f37280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f37281d;

    public /* synthetic */ c0(l lVar, SharedPreferences sharedPreferences, l0.t0 t0Var, int i4) {
        this.f37278a = i4;
        this.f37279b = lVar;
        this.f37280c = sharedPreferences;
        this.f37281d = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f37278a) {
            case 0:
                c.g(this.f37279b, this.f37280c, this.f37281d);
                break;
            case 1:
                c.g(this.f37279b, this.f37280c, this.f37281d);
                break;
            case 2:
                c.i(this.f37279b, this.f37280c, this.f37281d);
                break;
            default:
                c.i(this.f37279b, this.f37280c, this.f37281d);
                break;
        }
        return vf.r.f34459a;
    }
}
