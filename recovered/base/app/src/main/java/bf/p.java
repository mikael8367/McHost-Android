package bf;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f2630b;

    public /* synthetic */ p(kg.c cVar, int i4) {
        this.f2629a = i4;
        this.f2630b = cVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        boolean z2;
        switch (this.f2629a) {
            case 0:
                String str = ((se.s) obj).f32149a;
                if (str != null) {
                    this.f2630b.invoke(str);
                }
                return vf.r.f34459a;
            case 1:
                String it = (String) obj;
                kotlin.jvm.internal.m.f(it, "it");
                if (it.length() <= 300) {
                    this.f2630b.invoke(it);
                }
                return vf.r.f34459a;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f2630b.invoke(bool);
                break;
            case 3:
                List left = (List) obj;
                kotlin.jvm.internal.m.f(left, "left");
                if (left.isEmpty()) {
                    z2 = false;
                } else {
                    Iterator it2 = left.iterator();
                    while (it2.hasNext()) {
                        if (((Boolean) this.f2630b.invoke(it2.next())).booleanValue()) {
                            z2 = true;
                        }
                    }
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            default:
                String id2 = (String) obj;
                kotlin.jvm.internal.m.f(id2, "id");
                this.f2630b.invoke(id2);
                break;
        }
        return vf.r.f34459a;
    }
}
