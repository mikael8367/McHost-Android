package q9;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f30419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30420b;

    public l0(t tVar) throws androidx.datastore.preferences.protobuf.l {
        tVar.getClass();
        this.f30419a = tVar;
        int i4 = 0;
        int i10 = 0;
        while (true) {
            i iVar = this.f30419a;
            if (i4 >= iVar.size()) {
                break;
            }
            int iA = ((t0) iVar.get(i4)).a();
            if (i10 < iA) {
                i10 = iA;
            }
            i4++;
        }
        int i11 = i10 + 1;
        this.f30420b = i11;
        if (i11 > 8) {
            throw new androidx.datastore.preferences.protobuf.l("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // q9.t0
    public final int a() {
        return this.f30420b;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        t0 t0Var = (t0) obj;
        int iZza = t0Var.zza();
        int iC = t0.c((byte) -128);
        if (iC != iZza) {
            return iC - t0Var.zza();
        }
        i iVar = ((l0) t0Var).f30419a;
        i iVar2 = this.f30419a;
        if (iVar2.size() != iVar.size()) {
            return iVar2.size() - iVar.size();
        }
        for (int i4 = 0; i4 < iVar2.size(); i4++) {
            int iCompareTo = ((t0) iVar2.get(i4)).compareTo((t0) iVar.get(i4));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l0.class == obj.getClass()) {
            return this.f30419a.equals(((l0) obj).f30419a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(t0.c((byte) -128)), this.f30419a});
    }

    public final String toString() {
        i iVar = this.f30419a;
        if (iVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int size = iVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(((t0) iVar.get(i4)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb2 = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb2.append(kj.d.m(it.next()));
                while (it.hasNext()) {
                    sb2.append((CharSequence) ",\n  ");
                    sb2.append(kj.d.m(it.next()));
                }
            }
            sb2.append("\n]");
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // q9.t0
    public final int zza() {
        return t0.c((byte) -128);
    }
}
