package com.unity3d.ads.adplayer;

import android.app.Activity;
import cf.n5;
import cg.i;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import ug.c0;
import ug.e0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1", f = "DisplayRecoverer.kt", l = {173}, m = "invokeSuspend")
public final class DisplayRecoverer$attemptDisplayRecovery$confirmed$1 extends i implements kg.e {
    final /* synthetic */ Activity $foregrounded;
    int label;
    final /* synthetic */ DisplayRecoverer this$0;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1", f = "DisplayRecoverer.kt", l = {180, ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        final /* synthetic */ Activity $foregrounded;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DisplayRecoverer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DisplayRecoverer displayRecoverer, Activity activity, ag.c cVar) {
            super(2, cVar);
            this.this$0 = displayRecoverer;
            this.$foregrounded = activity;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$foregrounded, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
        
            if (r8 == r0) goto L20;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r7.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                cf.n5.y(r8)
                goto L5f
            L11:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L19:
                java.lang.Object r1 = r7.L$0
                ug.h0 r1 = (ug.h0) r1
                cf.n5.y(r8)
                goto L44
            L21:
                cf.n5.y(r8)
                java.lang.Object r8 = r7.L$0
                ug.c0 r8 = (ug.c0) r8
                ug.t r1 = ug.e0.a()
                com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1 r5 = new com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1
                com.unity3d.ads.adplayer.DisplayRecoverer r6 = r7.this$0
                r5.<init>(r1, r6, r4)
                r6 = 3
                ug.i0 r8 = ug.e0.g(r8, r4, r5, r6)
                r7.L$0 = r8
                r7.label = r3
                java.lang.Object r1 = r1.m(r7)
                if (r1 != r0) goto L43
                goto L5e
            L43:
                r1 = r8
            L44:
                com.unity3d.ads.adplayer.DisplayRecoverer r8 = r7.this$0
                android.app.Activity r3 = r7.$foregrounded
                java.lang.Object r8 = com.unity3d.ads.adplayer.DisplayRecoverer.m126access$launchDisplayIoAF18A(r8, r3)
                boolean r8 = r8 instanceof vf.h
                if (r8 == 0) goto L54
                r1.cancel(r4)
                return r4
            L54:
                r7.L$0 = r4
                r7.label = r2
                java.lang.Object r8 = r1.await(r7)
                if (r8 != r0) goto L5f
            L5e:
                return r0
            L5f:
                com.unity3d.ads.adplayer.DisplayMessage r8 = (com.unity3d.ads.adplayer.DisplayMessage) r8
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRecoverer$attemptDisplayRecovery$confirmed$1(DisplayRecoverer displayRecoverer, Activity activity, ag.c cVar) {
        super(2, cVar);
        this.this$0 = displayRecoverer;
        this.$foregrounded = activity;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new DisplayRecoverer$attemptDisplayRecovery$confirmed$1(this.this$0, this.$foregrounded, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.label;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$foregrounded, null);
        this.label = 1;
        Object objM = e0.m(anonymousClass1, this);
        return objM == aVar ? aVar : objM;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((DisplayRecoverer$attemptDisplayRecovery$confirmed$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
