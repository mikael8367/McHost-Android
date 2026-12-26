package wd;

import id.l;
import id.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h[] f34953c = new h[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k[] f34954d = new k[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h[] f34956b;

    public g(int i4, Map map) {
        this.f34955a = i4;
        switch (i4) {
            case 1:
                Collection collection = map == null ? null : (Collection) map.get(id.d.f23844c);
                ArrayList arrayList = new ArrayList();
                if (collection != null) {
                    if (collection.contains(id.a.D)) {
                        arrayList.add(new e(0));
                    } else if (collection.contains(id.a.K)) {
                        arrayList.add(new e(3));
                    }
                    if (collection.contains(id.a.C)) {
                        arrayList.add(new e(2));
                    }
                    if (collection.contains(id.a.L)) {
                        arrayList.add(new e(1));
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(new e(0));
                    arrayList.add(new e(2));
                    arrayList.add(new e(1));
                }
                this.f34956b = (k[]) arrayList.toArray(f34954d);
                break;
            default:
                Collection collection2 = map == null ? null : (Collection) map.get(id.d.f23844c);
                boolean z2 = (map == null || map.get(id.d.C) == null) ? false : true;
                ArrayList arrayList2 = new ArrayList();
                if (collection2 != null) {
                    if (collection2.contains(id.a.D) || collection2.contains(id.a.K) || collection2.contains(id.a.C) || collection2.contains(id.a.L)) {
                        arrayList2.add(new g(1, map));
                    }
                    if (collection2.contains(id.a.f23836c)) {
                        arrayList2.add(new c(z2));
                    }
                    if (collection2.contains(id.a.f23837d)) {
                        arrayList2.add(new d());
                    }
                    if (collection2.contains(id.a.f23838e)) {
                        arrayList2.add(new b());
                    }
                    if (collection2.contains(id.a.E)) {
                        arrayList2.add(new f());
                    }
                    if (collection2.contains(id.a.f23835b)) {
                        arrayList2.add(new a());
                    }
                    if (collection2.contains(id.a.I)) {
                        arrayList2.add(new xd.e());
                    }
                    if (collection2.contains(id.a.J)) {
                        arrayList2.add(new yd.c());
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2.add(new g(1, map));
                    arrayList2.add(new c(false));
                    arrayList2.add(new a());
                    arrayList2.add(new d());
                    arrayList2.add(new b());
                    arrayList2.add(new f());
                    arrayList2.add(new xd.e());
                    arrayList2.add(new yd.c());
                }
                this.f34956b = (h[]) arrayList2.toArray(f34953c);
                break;
        }
    }

    @Override // wd.h
    public final m b(int i4, od.a aVar, Map map) throws id.i {
        switch (this.f34955a) {
            case 0:
                for (h hVar : this.f34956b) {
                    try {
                        return hVar.b(i4, aVar, map);
                    } catch (l unused) {
                    }
                }
                throw id.i.f23856c;
            default:
                int[] iArrN = k.n(aVar);
                for (k kVar : (k[]) this.f34956b) {
                    try {
                        m mVarL = kVar.l(i4, aVar, iArrN, map);
                        boolean z2 = mVarL.f23865d == id.a.D && mVarL.f23862a.charAt(0) == '0';
                        Collection collection = map == null ? null : (Collection) map.get(id.d.f23844c);
                        id.a aVar2 = id.a.K;
                        boolean z8 = collection == null || collection.contains(aVar2);
                        if (!z2 || !z8) {
                            return mVarL;
                        }
                        m mVar = new m(mVarL.f23862a.substring(1), mVarL.f23863b, mVarL.f23864c, aVar2);
                        mVar.a(mVarL.f23866e);
                        return mVar;
                    } catch (l unused2) {
                    }
                }
                throw id.i.f23856c;
        }
    }

    @Override // wd.h, id.k
    public final void reset() {
        switch (this.f34955a) {
            case 0:
                for (h hVar : this.f34956b) {
                    hVar.reset();
                }
                break;
            default:
                for (k kVar : (k[]) this.f34956b) {
                    kVar.getClass();
                }
                break;
        }
    }
}
