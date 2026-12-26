package hf;

import android.content.SharedPreferences;
import l0.t0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f23406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f23407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f23408d;

    public /* synthetic */ g(kg.a aVar, SharedPreferences sharedPreferences, t0 t0Var, int i4) {
        this.f23405a = i4;
        this.f23406b = aVar;
        this.f23407c = sharedPreferences;
        this.f23408d = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f23405a) {
            case 0:
                a.d(this.f23407c, this.f23408d);
                this.f23406b.invoke();
                break;
            default:
                a.d(this.f23407c, this.f23408d);
                this.f23406b.invoke();
                break;
        }
        return r.f34459a;
    }
}
