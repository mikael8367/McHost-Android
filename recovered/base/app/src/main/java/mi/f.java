package mi;

import java.util.AbstractMap;
import java.util.LinkedList;
import java.util.function.Consumer;
import yh.p0;
import yh.s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28203b;

    public /* synthetic */ f(Object obj, int i4) {
        this.f28202a = i4;
        this.f28203b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f28202a) {
            case 0:
                AbstractMap.SimpleEntry simpleEntry = (AbstractMap.SimpleEntry) obj;
                ((g) this.f28203b).f28206g.putIfAbsent((p) simpleEntry.getKey(), (x) simpleEntry.getValue());
                break;
            case 1:
                AbstractMap.SimpleEntry simpleEntry2 = (AbstractMap.SimpleEntry) obj;
                ((h) this.f28203b).f28211i.putIfAbsent((p) simpleEntry2.getKey(), (x) simpleEntry2.getValue());
                break;
            default:
                s0 s0Var = (s0) this.f28203b;
                p0 p0Var = (p0) obj;
                ((LinkedList) s0Var.f36753b.computeIfAbsent(p0Var.getName(), new hb.j(9))).addLast(p0Var);
                break;
        }
    }
}
