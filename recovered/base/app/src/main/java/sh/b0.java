package sh;

import java.util.EmptyStackException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f32218b = new b0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f32219c = new b0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b0 f32220d = new b0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32221a;

    public /* synthetic */ b0(int i4) {
        this.f32221a = i4;
    }

    @Override // sh.v
    public final void a(ni.a aVar) {
        switch (this.f32221a) {
            case 0:
                aVar.f31653m = -2;
                return;
            case 1:
                uh.b bVar = aVar.f31654n;
                if (bVar.f33633b == 0) {
                    throw new EmptyStackException();
                }
                aVar.f31655o = bVar.a();
                return;
            default:
                aVar.f31653m = -3;
                return;
        }
    }

    @Override // sh.v
    public final boolean b() {
        switch (this.f32221a) {
        }
        return false;
    }

    public final boolean equals(Object obj) {
        switch (this.f32221a) {
            case 0:
                return obj == this;
            case 1:
                return obj == this;
            default:
                return obj == this;
        }
    }

    public final int hashCode() {
        switch (this.f32221a) {
            case 0:
                return cf.v.y(cf.v.P(0, 3), 1);
            case 1:
                return cf.v.y(cf.v.P(0, 4), 1);
            default:
                return cf.v.y(cf.v.P(0, 6), 1);
        }
    }

    public final String toString() {
        switch (this.f32221a) {
            case 0:
                return "more";
            case 1:
                return "popMode";
            default:
                return "skip";
        }
    }
}
