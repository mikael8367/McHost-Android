package w;

import java.util.ArrayList;
import l0.t0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f34475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f34476c;

    public /* synthetic */ f(ArrayList arrayList, t0 t0Var, int i4) {
        this.f34474a = i4;
        this.f34475b = arrayList;
        this.f34476c = t0Var;
    }

    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) {
        switch (this.f34474a) {
            case 0:
                j jVar = (j) obj;
                boolean z2 = jVar instanceof d;
                ArrayList arrayList = this.f34475b;
                if (z2) {
                    arrayList.add(jVar);
                } else if (jVar instanceof e) {
                    arrayList.remove(((e) jVar).f34473a);
                }
                this.f34476c.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            case 1:
                j jVar2 = (j) obj;
                boolean z8 = jVar2 instanceof h;
                ArrayList arrayList2 = this.f34475b;
                if (z8) {
                    arrayList2.add(jVar2);
                } else if (jVar2 instanceof i) {
                    arrayList2.remove(((i) jVar2).f34481a);
                }
                this.f34476c.setValue(Boolean.valueOf(!arrayList2.isEmpty()));
                break;
            default:
                j jVar3 = (j) obj;
                boolean z10 = jVar3 instanceof m;
                ArrayList arrayList3 = this.f34475b;
                if (z10) {
                    arrayList3.add(jVar3);
                } else if (jVar3 instanceof n) {
                    arrayList3.remove(((n) jVar3).f34485a);
                } else if (jVar3 instanceof l) {
                    arrayList3.remove(((l) jVar3).f34483a);
                }
                this.f34476c.setValue(Boolean.valueOf(!arrayList3.isEmpty()));
                break;
        }
        return r.f34459a;
    }
}
