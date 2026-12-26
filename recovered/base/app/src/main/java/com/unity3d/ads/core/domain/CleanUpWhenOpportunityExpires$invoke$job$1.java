package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1", f = "CleanUpWhenOpportunityExpires.kt", l = {37, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE}, m = "invokeSuspend")
public final class CleanUpWhenOpportunityExpires$invoke$job$1 extends cg.i implements kg.e {
    final /* synthetic */ AdObject $adObject;
    int label;
    final /* synthetic */ CleanUpWhenOpportunityExpires this$0;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1", f = "CleanUpWhenOpportunityExpires.kt", l = {45, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends cg.i implements kg.e {
        final /* synthetic */ AdObject $adObject;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ CleanUpWhenOpportunityExpires this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdObject adObject, CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires, ag.c cVar) {
            super(2, cVar);
            this.$adObject = adObject;
            this.this$0 = cleanUpWhenOpportunityExpires;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$adObject, this.this$0, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
        
            if (r5.onAdExpired(r1, r4) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
        
            if (r5.destroy(r4) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
        
            return r0;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                cf.n5.y(r5)
                goto L61
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L18:
                cf.n5.y(r5)     // Catch: java.lang.Throwable -> L1c
                goto L46
            L1c:
                r5 = move-exception
                goto L43
            L1e:
                cf.n5.y(r5)
                java.lang.Object r5 = r4.L$0
                ug.c0 r5 = (ug.c0) r5
                com.unity3d.ads.core.data.model.AdObject r5 = r4.$adObject
                xg.q0 r5 = r5.getState()
                com.unity3d.ads.core.data.model.AdObjectState r1 = com.unity3d.ads.core.data.model.AdObjectState.EXPIRED
                xg.h1 r5 = (xg.h1) r5
                r5.j(r1)
                com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires r5 = r4.this$0
                com.unity3d.ads.core.data.model.AdObject r1 = r4.$adObject
                com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy r5 = com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires.access$getPreShowStrategy$p(r5)     // Catch: java.lang.Throwable -> L1c
                r4.label = r3     // Catch: java.lang.Throwable -> L1c
                java.lang.Object r5 = r5.onAdExpired(r1, r4)     // Catch: java.lang.Throwable -> L1c
                if (r5 != r0) goto L46
                goto L56
            L43:
                cf.n5.i(r5)
            L46:
                com.unity3d.ads.core.data.model.AdObject r5 = r4.$adObject
                com.unity3d.ads.adplayer.AdPlayer r5 = r5.getAdPlayer()
                if (r5 == 0) goto L57
                r4.label = r2
                java.lang.Object r5 = r5.destroy(r4)
                if (r5 != r0) goto L61
            L56:
                return r0
            L57:
                com.unity3d.ads.core.data.model.AdObject r5 = r4.$adObject
                ug.c0 r5 = r5.getAdScope()
                r0 = 0
                ug.e0.j(r5, r0)
            L61:
                vf.r r5 = vf.r.f34459a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanUpWhenOpportunityExpires$invoke$job$1(AdObject adObject, CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires, ag.c cVar) {
        super(2, cVar);
        this.$adObject = adObject;
        this.this$0 = cleanUpWhenOpportunityExpires;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new CleanUpWhenOpportunityExpires$invoke$job$1(this.$adObject, this.this$0, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        if (r8 == r0) goto L29;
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
            vf.r r2 = vf.r.f34459a
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L26
            if (r1 == r5) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            cf.n5.y(r8)
            goto L8b
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            cf.n5.y(r8)
            goto L66
        L22:
            cf.n5.y(r8)
            goto L51
        L26:
            cf.n5.y(r8)
            com.unity3d.ads.core.data.model.AdObject r8 = r7.$adObject
            xg.q0 r8 = r8.getTtl()
            xg.h1 r8 = (xg.h1) r8
            java.lang.Object r8 = r8.getValue()
            tg.a r8 = (tg.a) r8
            if (r8 == 0) goto L3c
            long r5 = r8.f33004a
            goto L55
        L3c:
            com.unity3d.ads.core.data.model.AdObject r8 = r7.$adObject
            xg.q0 r8 = r8.getTtl()
            df.b3 r1 = new df.b3
            r6 = 6
            r1.<init>(r8, r6)
            r7.label = r5
            java.lang.Object r8 = xg.k.o(r1, r7)
            if (r8 != r0) goto L51
            goto L8a
        L51:
            tg.a r8 = (tg.a) r8
            long r5 = r8.f33004a
        L55:
            r7.label = r4
            long r4 = ug.e0.M(r5)
            java.lang.Object r8 = ug.e0.n(r4, r7)
            if (r8 != r0) goto L62
            goto L63
        L62:
            r8 = r2
        L63:
            if (r8 != r0) goto L66
            goto L8a
        L66:
            com.unity3d.ads.core.data.model.AdObject r8 = r7.$adObject
            xg.q0 r8 = r8.getState()
            xg.h1 r8 = (xg.h1) r8
            java.lang.Object r8 = r8.getValue()
            com.unity3d.ads.core.data.model.AdObjectState r1 = com.unity3d.ads.core.data.model.AdObjectState.SHOWING
            if (r8 == r1) goto L8b
            ug.x1 r8 = ug.x1.f33620a
            com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1 r1 = new com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1
            com.unity3d.ads.core.data.model.AdObject r4 = r7.$adObject
            com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires r5 = r7.this$0
            r6 = 0
            r1.<init>(r4, r5, r6)
            r7.label = r3
            java.lang.Object r8 = ug.e0.P(r8, r1, r7)
            if (r8 != r0) goto L8b
        L8a:
            return r0
        L8b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((CleanUpWhenOpportunityExpires$invoke$job$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
