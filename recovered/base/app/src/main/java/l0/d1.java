package l0;

import cf.j5;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f26246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f26249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f26250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final vf.k f26251f;

    public d1(int i4, ArrayList arrayList) {
        this.f26246a = arrayList;
        this.f26247b = i4;
        if (i4 < 0) {
            throw new IllegalArgumentException("Invalid start index");
        }
        this.f26249d = new ArrayList();
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            k0 k0Var = (k0) this.f26246a.get(i11);
            int i12 = k0Var.f26313c;
            int i13 = k0Var.f26314d;
            map.put(Integer.valueOf(i12), new f0(i11, i10, i13));
            i10 += i13;
        }
        this.f26250e = map;
        this.f26251f = j5.z(new a2.a(this, 21));
    }

    public final int a(k0 k0Var) {
        f0 f0Var = (f0) this.f26250e.get(Integer.valueOf(k0Var.f26313c));
        if (f0Var != null) {
            return f0Var.f26268b;
        }
        return -1;
    }

    public final boolean b(int i4, int i10) {
        int i11;
        Integer numValueOf = Integer.valueOf(i4);
        HashMap map = this.f26250e;
        f0 f0Var = (f0) map.get(numValueOf);
        if (f0Var == null) {
            return false;
        }
        int i12 = f0Var.f26268b;
        int i13 = i10 - f0Var.f26269c;
        f0Var.f26269c = i10;
        if (i13 == 0) {
            return true;
        }
        for (f0 f0Var2 : map.values()) {
            if (f0Var2.f26268b >= i12 && !f0Var2.equals(f0Var) && (i11 = f0Var2.f26268b + i13) >= 0) {
                f0Var2.f26268b = i11;
            }
        }
        return true;
    }
}
