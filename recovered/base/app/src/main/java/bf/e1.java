package bf;

import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e1 implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2421a;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f2421a) {
            case 0:
                return (Long) z1.f2835a.invoke(obj, obj2);
            case 1:
                return (Long) u1.f2753a.invoke(obj, obj2);
            default:
                return (Long) q1.f2675a.invoke(obj, obj2);
        }
    }
}
