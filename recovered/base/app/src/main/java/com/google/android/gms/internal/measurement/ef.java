package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ef implements pa.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17154a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ td f17155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f17156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f17157d;

    public /* synthetic */ ef(td tdVar, int i4, ArrayList arrayList) {
        this.f17155b = tdVar;
        this.f17157d = i4;
        this.f17156c = arrayList;
    }

    @Override // pa.z
    public final ListenableFuture apply(Object obj) {
        switch (this.f17154a) {
            case 0:
                int i4 = this.f17157d;
                ArrayList arrayList = new ArrayList(i4);
                for (int i10 = 0; i10 < i4; i10++) {
                    if (((Boolean) pa.m0.b((Future) this.f17156c.get(i10))).booleanValue()) {
                        ((List) this.f17155b.f17661b).get(i10).getClass();
                        throw new ClassCastException();
                    }
                }
                la.g gVarJ = la.g.j(arrayList);
                pa.a0 a0Var = new pa.a0();
                pa.c0 c0Var = new pa.c0(gVarJ, true);
                c0Var.J = new pa.b0(c0Var, a0Var);
                c0Var.t();
                return c0Var;
            default:
                ArrayList arrayList2 = this.f17156c;
                la.g gVarJ2 = la.g.j(arrayList2);
                td tdVar = this.f17155b;
                d6 d6VarA = lg.a(new u8.m(tdVar, (l0) obj, this.f17157d, arrayList2));
                Executor executor = (Executor) tdVar.f17662c;
                pa.c0 c0Var2 = new pa.c0(gVarJ2, false);
                c0Var2.J = new pa.b0(c0Var2, d6VarA, executor);
                c0Var2.t();
                return c0Var2;
        }
    }

    public /* synthetic */ ef(td tdVar, ArrayList arrayList, int i4) {
        this.f17155b = tdVar;
        this.f17156c = arrayList;
        this.f17157d = i4;
    }
}
