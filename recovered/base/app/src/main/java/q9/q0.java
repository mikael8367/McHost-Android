package q9;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f30434b;

    public q0(n nVar) throws androidx.datastore.preferences.protobuf.l {
        nVar.getClass();
        this.f30434b = nVar;
        z zVarE = nVar.entrySet().e();
        int i4 = 0;
        while (zVarE.hasNext()) {
            Map.Entry entry = (Map.Entry) zVarE.next();
            int iA = ((t0) entry.getKey()).a();
            i4 = i4 < iA ? iA : i4;
            int iA2 = ((t0) entry.getValue()).a();
            if (i4 < iA2) {
                i4 = iA2;
            }
        }
        int i10 = i4 + 1;
        this.f30433a = i10;
        if (i10 > 8) {
            throw new androidx.datastore.preferences.protobuf.l("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // q9.t0
    public final int a() {
        return this.f30433a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int iCompareTo;
        t0 t0Var = (t0) obj;
        int iZza = t0Var.zza();
        int iC = t0.c((byte) -96);
        if (iC != iZza) {
            return iC - t0Var.zza();
        }
        n nVar = ((q0) t0Var).f30434b;
        n nVar2 = this.f30434b;
        if (nVar2.f30425d.size() != nVar.f30425d.size()) {
            return nVar2.f30425d.size() - nVar.f30425d.size();
        }
        z zVarE = nVar2.entrySet().e();
        z zVarE2 = nVar.entrySet().e();
        do {
            if (!zVarE.hasNext() && !zVarE2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) zVarE.next();
            Map.Entry entry2 = (Map.Entry) zVarE2.next();
            int iCompareTo2 = ((t0) entry.getKey()).compareTo((t0) entry2.getKey());
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            iCompareTo = ((t0) entry.getValue()).compareTo((t0) entry2.getValue());
        } while (iCompareTo == 0);
        return iCompareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q0.class == obj.getClass()) {
            return this.f30434b.equals(((q0) obj).f30434b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(t0.c((byte) -96)), this.f30434b});
    }

    public final String toString() {
        n nVar = this.f30434b;
        if (nVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        z zVarE = nVar.entrySet().e();
        while (zVarE.hasNext()) {
            Map.Entry entry = (Map.Entry) zVarE.next();
            linkedHashMap.put(((t0) entry.getKey()).toString().replace("\n", "\n  "), ((t0) entry.getValue()).toString().replace("\n", "\n  "));
        }
        kj.d dVar = new kj.d(12);
        StringBuilder sb2 = new StringBuilder("{\n  ");
        try {
            a.g(sb2, linkedHashMap.entrySet().iterator(), dVar);
            sb2.append("\n}");
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // q9.t0
    public final int zza() {
        return t0.c((byte) -96);
    }
}
