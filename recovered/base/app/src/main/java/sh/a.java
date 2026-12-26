package sh;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Cloneable f32204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Cloneable f32205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Cloneable f32206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Cloneable f32207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Cloneable f32208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f32209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f32210i;

    public a(int i4, int i10, int i11) {
        switch (i11) {
            case 1:
                this.f32202a = i4;
                this.f32203b = i10;
                this.f32204c = new SparseArray();
                this.f32205d = new SparseArray();
                this.f32206e = new SparseArray();
                this.f32207f = new SparseArray();
                this.f32208g = new SparseArray();
                break;
            default:
                this.f32204c = new ArrayList();
                this.f32205d = new ArrayList();
                new LinkedHashMap();
                this.f32206e = new ArrayList();
                this.f32202a = i4;
                this.f32203b = i10;
                break;
        }
    }

    public q a(int i4) {
        ArrayList arrayList = (ArrayList) this.f32205d;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (q) arrayList.get(i4);
    }

    public uh.d b(int i4, rh.q qVar) {
        ArrayList arrayList = (ArrayList) this.f32204c;
        if (i4 < 0 || i4 >= arrayList.size()) {
            throw new IllegalArgumentException("Invalid state number.");
        }
        uh.d dVarC = c((h) arrayList.get(i4));
        if (!dVarC.d(-2)) {
            return dVarC;
        }
        uh.d dVar = new uh.d(new int[0]);
        dVar.c(dVarC);
        dVar.f();
        while (qVar != null) {
            int i10 = qVar.f31677b;
            if (i10 < 0 || !dVarC.d(-2)) {
                break;
            }
            dVarC = c(((s0) ((h) arrayList.get(i10)).c(0)).f32287d);
            dVar.c(dVarC);
            dVar.f();
            qVar = qVar.f31676a;
        }
        if (dVarC.d(-2)) {
            dVar.a(-1);
        }
        return dVar;
    }

    public uh.d c(h hVar) {
        uh.d dVar = hVar.f32253f;
        if (dVar != null) {
            return dVar;
        }
        uh.d dVarD = d(hVar, null);
        hVar.f32253f = dVarD;
        dVarD.f33638b = true;
        return dVarD;
    }

    public uh.d d(h hVar, rh.q qVar) {
        n6.d dVar = new n6.d(this);
        uh.d dVar2 = new uh.d(new int[0]);
        dVar.a(hVar, qVar != null ? n0.a(hVar.f32248a, qVar) : null, dVar2, new HashSet(), new BitSet());
        return dVar2;
    }
}
