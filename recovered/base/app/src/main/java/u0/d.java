package u0;

import java.util.LinkedHashMap;
import java.util.Map;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f33205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f33206c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33207a;

    static {
        int i4 = 2;
        f33205b = new d(i4, 0);
        f33206c = new d(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i4, int i10) {
        super(i4);
        this.f33207a = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f33207a) {
            case 0:
                g gVar = (g) obj2;
                LinkedHashMap linkedHashMapZ0 = z.z0(gVar.f33215a);
                for (f fVar : gVar.f33216b.values()) {
                    Object obj3 = fVar.f33211a;
                    if (fVar.f33212b) {
                        Map mapD = fVar.f33213c.d();
                        if (mapD.isEmpty()) {
                            linkedHashMapZ0.remove(obj3);
                        } else {
                            linkedHashMapZ0.put(obj3, mapD);
                        }
                    }
                }
                if (linkedHashMapZ0.isEmpty()) {
                    return null;
                }
                return linkedHashMapZ0;
            default:
                return obj2;
        }
    }
}
