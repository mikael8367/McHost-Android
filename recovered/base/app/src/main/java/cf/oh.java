package cf;

import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oh implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4526b;

    public /* synthetic */ oh(Object obj, int i4) {
        this.f4525a = i4;
        this.f4526b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4525a) {
            case 0:
                return ((Boolean) ((androidx.room.c0) this.f4526b).invoke(obj)).booleanValue();
            case 1:
                return ((mi.a0) obj).f28188b.isAssignableFrom((Class) this.f4526b);
            default:
                return ((String) obj).equalsIgnoreCase((String) this.f4526b);
        }
    }
}
