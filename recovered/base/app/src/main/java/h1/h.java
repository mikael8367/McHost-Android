package h1;

import android.graphics.PathMeasure;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f22981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f22982c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22983a;

    static {
        int i4 = 0;
        f22981b = new h(i4, 0);
        f22982c = new h(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i4, int i10) {
        super(i4);
        this.f22983a = i10;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f22983a) {
            case 0:
                return new d1.k(new PathMeasure());
            default:
                return vf.r.f34459a;
        }
    }
}
