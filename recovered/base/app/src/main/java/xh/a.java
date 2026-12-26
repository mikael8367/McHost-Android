package xh;

import java.util.function.ToLongFunction;
import yh.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements ToLongFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36224a;

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.f36224a) {
            case 0:
                return ((d) obj).f36242a;
            case 1:
                return ((p0) obj).I;
            default:
                return ((p0) obj).G;
        }
    }
}
