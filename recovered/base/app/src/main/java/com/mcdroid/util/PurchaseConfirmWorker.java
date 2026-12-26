package com.mcdroid.util;

import ag.c;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bg.a;
import cf.n5;
import dagger.hilt.android.EntryPointAccessors;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.m;
import qf.a4;
import qf.e4;
import qf.g4;
import qf.p4;
import r5.r;
import r5.t;
import ue.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class PurchaseConfirmWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseConfirmWorker(Context context, WorkerParameters params) {
        super(context, params);
        m.f(context, "context");
        m.f(params, "params");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object doWork(c cVar) {
        e4 e4Var;
        p4 p4Var;
        if (cVar instanceof e4) {
            e4Var = (e4) cVar;
            int i4 = e4Var.f30615c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                e4Var.f30615c = i4 - Integer.MIN_VALUE;
            } else {
                e4Var = new e4(this, (cg.c) cVar);
            }
        } else {
            e4Var = new e4(this, (cg.c) cVar);
        }
        Object objA = e4Var.f30613a;
        a aVar = a.f2840a;
        int i10 = e4Var.f30615c;
        try {
            if (i10 == 0) {
                n5.y(objA);
                Context applicationContext = getApplicationContext();
                m.e(applicationContext, "getApplicationContext(...)");
                g4 g4Var = (g4) ((f) ((a4) EntryPointAccessors.fromApplication(applicationContext, a4.class))).f33456m.get();
                e4Var.f30615c = 1;
                objA = g4Var.a(true, e4Var);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objA);
            }
            p4Var = (p4) objA;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            p4Var = new p4(39);
        }
        return (!p4Var.f30934d || getRunAttemptCount() >= 12) ? t.a() : new r();
    }
}
