package aj;

import bb.m;
import cf.ie;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ie f1012b;

    public /* synthetic */ h(ie ieVar, int i4) {
        this.f1011a = i4;
        this.f1012b = ieVar;
    }

    @Override // aj.c
    public final void a(hj.d dVar, Object obj) {
        switch (this.f1011a) {
            case 0:
                if (dVar.f23481e) {
                    this.f1012b.e((hj.c) dVar, (Map) obj);
                    return;
                } else {
                    throw new m("Unexpected recursive mapping structure. Node: " + dVar, 1);
                }
            case 1:
                if (!dVar.f23481e) {
                    throw new m("Unexpected recursive sequence structure. Node: " + dVar, 1);
                }
                List list = (List) obj;
                ArrayList arrayList = ((hj.h) dVar).j;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    list.add(this.f1012b.a((hj.d) obj2));
                }
                return;
            default:
                if (dVar.f23481e) {
                    this.f1012b.f((hj.c) dVar, (Set) obj);
                    return;
                } else {
                    throw new m("Unexpected recursive set structure. Node: " + dVar, 1);
                }
        }
    }

    @Override // aj.c
    public final Object b(hj.d dVar) {
        switch (this.f1011a) {
            case 0:
                hj.c cVar = (hj.c) dVar;
                if (dVar.f23481e) {
                    return new LinkedHashMap(cVar.j.size());
                }
                ie ieVar = this.f1012b;
                Object objC = ieVar.c(Map.class, cVar);
                Map linkedHashMap = objC != b.f991n ? (Map) objC : new LinkedHashMap(cVar.j.size());
                ieVar.e(cVar, linkedHashMap);
                return linkedHashMap;
            case 1:
                hj.h hVar = (hj.h) dVar;
                boolean z2 = dVar.f23481e;
                Object obj = b.f991n;
                ie ieVar2 = this.f1012b;
                if (z2) {
                    Object objC2 = ieVar2.c(List.class, hVar);
                    return objC2 != obj ? (List) objC2 : new ArrayList(hVar.j.size());
                }
                Object objC3 = ieVar2.c(List.class, hVar);
                ArrayList arrayList = hVar.j;
                List arrayList2 = objC3 != obj ? (List) objC3 : new ArrayList(arrayList.size());
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    arrayList2.add(ieVar2.a((hj.d) obj2));
                }
                return arrayList2;
            default:
                ie ieVar3 = this.f1012b;
                HashMap map = ieVar3.f995d;
                if (dVar.f23481e) {
                    return map.containsKey(dVar) ? map.get(dVar) : new LinkedHashSet(((hj.c) dVar).j.size());
                }
                hj.c cVar2 = (hj.c) dVar;
                Object objC4 = ieVar3.c(Set.class, cVar2);
                Set linkedHashSet = objC4 != b.f991n ? (Set) objC4 : new LinkedHashSet(cVar2.j.size());
                ieVar3.f(cVar2, linkedHashSet);
                return linkedHashSet;
        }
    }
}
