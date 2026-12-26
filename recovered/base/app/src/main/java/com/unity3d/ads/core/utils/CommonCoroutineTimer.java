package com.unity3d.ads.core.utils;

import ag.c;
import cf.n5;
import cg.e;
import cg.i;
import kg.a;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.c2;
import ug.e0;
import ug.i1;
import ug.u;
import ug.y;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonCoroutineTimer implements CoroutineTimer {
    private final y dispatcher;
    private final u job;
    private final c0 scope;

    /* JADX INFO: renamed from: com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1", f = "CommonCoroutineTimer.kt", l = {21, 24}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        final /* synthetic */ a $action;
        final /* synthetic */ long $delayStartMillis;
        final /* synthetic */ long $repeatMillis;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, a aVar, long j10, c cVar) {
            super(2, cVar);
            this.$delayStartMillis = j;
            this.$action = aVar;
            this.$repeatMillis = j10;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$delayStartMillis, this.$action, this.$repeatMillis, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            c0 c0Var;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                c0Var = (c0) this.L$0;
                long j = this.$delayStartMillis;
                this.L$0 = c0Var;
                this.label = 1;
                if (e0.n(j, this) != aVar) {
                }
                return aVar;
            }
            if (i4 != 1 && i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = (c0) this.L$0;
            n5.y(obj);
            while (e0.z(c0Var)) {
                this.$action.invoke();
                long j10 = this.$repeatMillis;
                this.L$0 = c0Var;
                this.label = 2;
                if (e0.n(j10, this) == aVar) {
                    return aVar;
                }
            }
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public CommonCoroutineTimer(y dispatcher) {
        m.f(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
        c2 c2VarE = e0.e();
        this.job = c2VarE;
        this.scope = e0.b(dispatcher.plus(c2VarE));
    }

    @Override // com.unity3d.ads.core.utils.CoroutineTimer
    public i1 start(long j, long j10, a action) {
        m.f(action, "action");
        return e0.D(this.scope, this.dispatcher, null, new AnonymousClass1(j, action, j10, null), 2);
    }
}
