package u;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i1 implements g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i1 f33090b = new i1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i1 f33091c = new i1(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33092a;

    public /* synthetic */ i1(int i4) {
        this.f33092a = i4;
    }

    @Override // u.g1
    public final boolean a() {
        switch (this.f33092a) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // u.g1
    public final f1 b(View view, long j, m2.b bVar) {
        switch (this.f33092a) {
            case 0:
                return new h1(new Magnifier(view));
            default:
                return new j1(new Magnifier(view));
        }
    }
}
