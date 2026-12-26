package rg;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import lf.e4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f31597c;

    public /* synthetic */ b(j jVar, Object obj, int i4) {
        this.f31595a = i4;
        this.f31596b = jVar;
        this.f31597c = obj;
    }

    @Override // rg.j
    public final Iterator iterator() {
        switch (this.f31595a) {
            case 0:
                return new hg.h(((j) this.f31596b).iterator(), (e4) this.f31597c);
            case 1:
                return new r0.c(this, (byte) 0);
            case 2:
                j jVar = (j) this.f31596b;
                ArrayList arrayList = new ArrayList();
                Iterator it = jVar.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                wf.q.X(arrayList, (Comparator) this.f31597c);
                return arrayList.iterator();
            case 3:
                return new g(this);
            default:
                return new r0.c(this);
        }
    }

    public b(j sequence, kg.c cVar) {
        this.f31595a = 3;
        kotlin.jvm.internal.m.f(sequence, "sequence");
        this.f31596b = sequence;
        this.f31597c = cVar;
    }

    public b(kg.a aVar, kg.c getNextValue) {
        this.f31595a = 1;
        kotlin.jvm.internal.m.f(getNextValue, "getNextValue");
        this.f31596b = aVar;
        this.f31597c = getNextValue;
    }
}
