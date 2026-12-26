package q0;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends wf.i implements o0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f30150b;

    public /* synthetic */ j(c cVar, int i4) {
        this.f30149a = i4;
        this.f30150b = cVar;
    }

    @Override // wf.a
    public final int a() {
        switch (this.f30149a) {
            case 0:
                c cVar = this.f30150b;
                cVar.getClass();
                return cVar.f30132b;
            default:
                c cVar2 = this.f30150b;
                cVar2.getClass();
                return cVar2.f30132b;
        }
    }

    @Override // wf.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.f30149a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                c cVar = this.f30150b;
                Object obj2 = cVar.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && cVar.containsKey(entry.getKey());
            default:
                return this.f30150b.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f30149a) {
            case 0:
                m mVar = this.f30150b.f30131a;
                n[] nVarArr = new n[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    nVarArr[i4] = new o(0);
                }
                return new k(mVar, nVarArr);
            default:
                m mVar2 = this.f30150b.f30131a;
                n[] nVarArr2 = new n[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    nVarArr2[i10] = new o(1);
                }
                return new k(mVar2, nVarArr2);
        }
    }
}
