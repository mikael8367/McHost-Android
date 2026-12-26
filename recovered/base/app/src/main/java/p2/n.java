package p2;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import bf.x0;
import l0.r;
import s1.b1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends h {
    public final View S;
    public final m1.d T;
    public u0.i U;
    public kg.c V;
    public kg.c W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public kg.c f29617a0;

    public n(Context context, kg.c cVar, r rVar, u0.j jVar, int i4, b1 b1Var) {
        View view = (View) cVar.invoke(context);
        m1.d dVar = new m1.d();
        super(context, rVar, i4, dVar, view, b1Var);
        this.S = view;
        this.T = dVar;
        setClipChildren(false);
        String strValueOf = String.valueOf(i4);
        Object objB = jVar != null ? jVar.b(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objB instanceof SparseArray ? (SparseArray) objB : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (jVar != null) {
            setSavableRegistryEntry(jVar.c(strValueOf, new g(this, 2)));
        }
        b bVar = b.f29576e;
        this.V = bVar;
        this.W = bVar;
        this.f29617a0 = bVar;
    }

    public static final void l(n nVar) {
        nVar.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(u0.i iVar) {
        u0.i iVar2 = this.U;
        if (iVar2 != null) {
            ((x0) iVar2).z();
        }
        this.U = iVar;
    }

    public final m1.d getDispatcher() {
        return this.T;
    }

    public final kg.c getReleaseBlock() {
        return this.f29617a0;
    }

    public final kg.c getResetBlock() {
        return this.W;
    }

    public /* bridge */ /* synthetic */ t1.a getSubCompositionView() {
        return null;
    }

    public final kg.c getUpdateBlock() {
        return this.V;
    }

    public final void setReleaseBlock(kg.c cVar) {
        this.f29617a0 = cVar;
        setRelease(new g(this, 3));
    }

    public final void setResetBlock(kg.c cVar) {
        this.W = cVar;
        setReset(new g(this, 4));
    }

    public final void setUpdateBlock(kg.c cVar) {
        this.V = cVar;
        setUpdate(new g(this, 5));
    }

    public View getViewRoot() {
        return this;
    }
}
