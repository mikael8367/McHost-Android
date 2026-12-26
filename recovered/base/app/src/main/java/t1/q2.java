package t1;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q2 implements androidx.lifecycle.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zg.d f32660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.c1 f32661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.m1 f32662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f32663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f32664e;

    public q2(zg.d dVar, l0.c1 c1Var, l0.m1 m1Var, kotlin.jvm.internal.c0 c0Var, View view) {
        this.f32660a = dVar;
        this.f32661b = c1Var;
        this.f32662c = m1Var;
        this.f32663d = c0Var;
        this.f32664e = view;
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(androidx.lifecycle.v vVar, androidx.lifecycle.n nVar) {
        boolean z2;
        int i4 = p2.f32637a[nVar.ordinal()];
        ug.l lVarS = null;
        if (i4 == 1) {
            ug.e0.D(this.f32660a, null, ug.d0.f33525d, new af.f1(this.f32663d, this.f32662c, vVar, this, this.f32664e, (ag.c) null, 15), 1);
            return;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                if (i4 != 4) {
                    return;
                }
                this.f32662c.r();
                return;
            } else {
                l0.m1 m1Var = this.f32662c;
                synchronized (m1Var.f26342b) {
                    m1Var.f26356q = true;
                }
                return;
            }
        }
        l0.c1 c1Var = this.f32661b;
        if (c1Var != null) {
            com.google.android.gms.common.api.internal.z zVar = (com.google.android.gms.common.api.internal.z) c1Var.f26243c;
            synchronized (zVar.f6057b) {
                try {
                    synchronized (zVar.f6057b) {
                        z2 = zVar.f6056a;
                    }
                    if (!z2) {
                        ArrayList arrayList = (ArrayList) zVar.f6058c;
                        zVar.f6058c = (ArrayList) zVar.f6059d;
                        zVar.f6059d = arrayList;
                        zVar.f6056a = true;
                        int size = arrayList.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            ((ag.c) arrayList.get(i10)).resumeWith(vf.r.f34459a);
                        }
                        arrayList.clear();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        l0.m1 m1Var2 = this.f32662c;
        synchronized (m1Var2.f26342b) {
            if (m1Var2.f26356q) {
                m1Var2.f26356q = false;
                lVarS = m1Var2.s();
            }
        }
        if (lVarS != null) {
            ((ug.m) lVarS).resumeWith(vf.r.f34459a);
        }
    }
}
