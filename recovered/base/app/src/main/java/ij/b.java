package ij;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f23884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f23885c;

    public b(e eVar) {
        this.f23883a = 0;
        this.f23884b = eVar;
        this.f23885c = new LinkedList();
    }

    @Override // ij.f
    public final cj.e a() {
        switch (this.f23883a) {
            case 0:
                LinkedList linkedList = (LinkedList) this.f23885c;
                e eVar = this.f23884b;
                mj.b bVar = eVar.f23893a;
                mj.b bVar2 = eVar.f23893a;
                if (bVar.c(22)) {
                    linkedList.add((nj.e) bVar2.k());
                    return a();
                }
                if (bVar2.d(15, 20, 3)) {
                    eVar.f23897e = new b(eVar, linkedList);
                    return e.a(eVar, bVar2.m().f28500a);
                }
                if (!linkedList.isEmpty()) {
                    return e.b(eVar, (nj.e) linkedList.remove(0));
                }
                eVar.f23895c.i(new a(eVar, 1));
                return eVar.e(true, true);
            default:
                List list = this.f23885c;
                boolean zIsEmpty = list.isEmpty();
                e eVar2 = this.f23884b;
                return !zIsEmpty ? e.b(eVar2, (nj.e) list.remove(0)) : new a(eVar2, 1).a();
        }
    }

    public b(e eVar, LinkedList linkedList) {
        this.f23883a = 1;
        this.f23884b = eVar;
        this.f23885c = linkedList;
    }
}
