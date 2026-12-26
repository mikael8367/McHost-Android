package f0;

import cf.jg;
import java.util.Comparator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21456b;

    public /* synthetic */ u0(Object obj, int i4) {
        this.f21455a = i4;
        this.f21456b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f21455a) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f21456b;
                return jg.i((Comparable) linkedHashMap.get(Long.valueOf(jLongValue)), (Comparable) linkedHashMap.get(Long.valueOf(((Number) obj2).longValue())));
            case 1:
                int iCompare = ((Comparator) this.f21456b).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return androidx.compose.ui.node.a.g0.compare(((y1.n) obj).f36428c, ((y1.n) obj2).f36428c);
            case 2:
                int iCompare2 = ((u0) this.f21456b).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : jg.i(Integer.valueOf(((y1.n) obj).f36432g), Integer.valueOf(((y1.n) obj2).f36432g));
            case 3:
                int iCompare3 = ((a2.f) this.f21456b).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : jg.i(Long.valueOf(((xe.g) obj).f35956c), Long.valueOf(((xe.g) obj2).f35956c));
            case 4:
                int iCompare4 = ((u0) this.f21456b).compare(obj, obj2);
                return iCompare4 != 0 ? iCompare4 : jg.i(((xe.g) obj).f35954a, ((xe.g) obj2).f35954a);
            default:
                int iCompare5 = ((a2.f) this.f21456b).compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : jg.i(((xe.g) obj).f35954a, ((xe.g) obj2).f35954a);
        }
    }

    public u0(Comparator comparator) {
        this.f21455a = 1;
        this.f21456b = comparator;
    }
}
