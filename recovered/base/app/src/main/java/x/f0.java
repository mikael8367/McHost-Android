package x;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f35157b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f35158c = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35159a = 1;

    @Override // x.b1
    public final x0.o b(float f10, boolean z2) {
        switch (this.f35159a) {
            case 0:
                if (f10 <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", f10, "; must be greater than zero").toString());
                }
                if (f10 > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                }
                return new LayoutWeightElement(f10, z2);
            default:
                if (f10 <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", f10, "; must be greater than zero").toString());
                }
                if (f10 > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                }
                return new LayoutWeightElement(f10, z2);
        }
    }
}
