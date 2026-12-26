package com.google.android.recaptcha.internal;

import ag.c;
import ag.f;
import ag.g;
import ag.h;
import cf.sj;
import ch.b;
import java.util.concurrent.CancellationException;
import kg.e;
import kotlin.jvm.internal.f0;
import rg.j;
import ug.h0;
import ug.h1;
import ug.i1;
import ug.j1;
import ug.p;
import ug.r;
import ug.r0;
import ug.s;
import ug.s1;
import ug.t;
import ug.t1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzbw implements h0 {
    private final /* synthetic */ s zza;

    public zzbw(s sVar) {
        this.zza = sVar;
    }

    @Override // ug.i1
    public final p attachChild(r rVar) {
        return this.zza.attachChild(rVar);
    }

    @Override // ug.h0
    public final Object await(c cVar) throws Throwable {
        Object objM = ((t) this.zza).m(cVar);
        bg.a aVar = bg.a.f2840a;
        return objM;
    }

    @Override // ug.i1
    public final void cancel(CancellationException cancellationException) {
        this.zza.cancel(cancellationException);
    }

    @Override // ag.h
    public final Object fold(Object obj, e eVar) {
        t1 t1Var = (t1) this.zza;
        t1Var.getClass();
        return sj.g(t1Var, obj, eVar);
    }

    @Override // ag.h
    public final f get(g gVar) {
        t1 t1Var = (t1) this.zza;
        t1Var.getClass();
        return sj.h(t1Var, gVar);
    }

    @Override // ug.i1
    public final CancellationException getCancellationException() {
        return this.zza.getCancellationException();
    }

    @Override // ug.i1
    public final j getChildren() {
        return this.zza.getChildren();
    }

    @Override // ug.h0
    public final Object getCompleted() {
        return ((t) this.zza).v();
    }

    @Override // ug.h0
    public final Throwable getCompletionExceptionOrNull() {
        return ((t1) this.zza).getCompletionExceptionOrNull();
    }

    @Override // ag.f
    public final g getKey() {
        this.zza.getClass();
        return h1.f33558a;
    }

    public final b getOnAwait() {
        return ((t) this.zza).y();
    }

    public final ch.a getOnJoin() {
        ((t1) this.zza).getClass();
        f0.c(3, s1.f33599a);
        return new oc.b(8);
    }

    public final i1 getParent() {
        t1 t1Var = (t1) this.zza;
        t1Var.getClass();
        p pVar = (p) t1.f33602b.get(t1Var);
        if (pVar != null) {
            return pVar.getParent();
        }
        return null;
    }

    @Override // ug.i1
    public final r0 invokeOnCompletion(kg.c cVar) {
        return this.zza.invokeOnCompletion(cVar);
    }

    @Override // ug.i1
    public final boolean isActive() {
        return this.zza.isActive();
    }

    @Override // ug.i1
    public final boolean isCancelled() {
        return this.zza.isCancelled();
    }

    @Override // ug.i1
    public final boolean isCompleted() {
        return this.zza.isCompleted();
    }

    @Override // ug.i1
    public final Object join(c cVar) {
        return this.zza.join(cVar);
    }

    @Override // ag.h
    public final h minusKey(g gVar) {
        return this.zza.minusKey(gVar);
    }

    @Override // ag.h
    public final h plus(h hVar) {
        return this.zza.plus(hVar);
    }

    @Override // ug.i1
    public final boolean start() {
        return this.zza.start();
    }

    public final /* synthetic */ void cancel() {
        ((t1) this.zza).cancel(null);
    }

    @Override // ug.i1
    public final r0 invokeOnCompletion(boolean z2, boolean z8, kg.c cVar) {
        return ((t1) this.zza).invokeOnCompletion(z2, z8, cVar);
    }

    public final i1 plus(i1 i1Var) {
        this.zza.getClass();
        return i1Var;
    }

    public final /* synthetic */ boolean cancel(Throwable th2) {
        CancellationException j1Var;
        t1 t1Var = (t1) this.zza;
        t1Var.getClass();
        if (th2 != null) {
            j1Var = t1.R(t1Var, th2);
        } else {
            j1Var = new j1(t1Var.q(), null, t1Var);
        }
        t1Var.o(j1Var);
        return true;
    }
}
