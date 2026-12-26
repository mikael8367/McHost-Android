package com.unity3d.ads.core.domain.adload;

import bg.a;
import cf.n5;
import cg.c;
import cg.e;
import cg.i;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.webviewpool.PoolEntry;
import com.unity3d.ads.adplayer.webviewpool.PooledWebViewContainerFactory;
import com.unity3d.ads.adplayer.webviewpool.WebViewPool;
import com.unity3d.ads.core.data.model.AdObject;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class PoolPreloadOnLoadStrategy extends PoolAcquireAtShowStrategy {

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$acquireForShow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy", f = "PoolPreloadOnLoadStrategy.kt", l = {45, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE}, m = "acquireForShow")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoolPreloadOnLoadStrategy.this.acquireForShow(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$onLoadSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy", f = "PoolPreloadOnLoadStrategy.kt", l = {29, 31}, m = "onLoadSuccess")
    public static final class C00781 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00781(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoolPreloadOnLoadStrategy.this.onLoadSuccess(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$onLoadSuccess$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$onLoadSuccess$2", f = "PoolPreloadOnLoadStrategy.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE, 39, 40}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        final /* synthetic */ AndroidWebViewContainer $container;
        final /* synthetic */ PoolEntry $freshEntry;
        final /* synthetic */ kg.e $loadWebView;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PoolEntry poolEntry, kg.e eVar, AndroidWebViewContainer androidWebViewContainer, ag.c cVar) {
            super(2, cVar);
            this.$freshEntry = poolEntry;
            this.$loadWebView = eVar;
            this.$container = androidWebViewContainer;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass2 anonymousClass2 = PoolPreloadOnLoadStrategy.this.new AnonymousClass2(this.$freshEntry, this.$loadWebView, this.$container, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0058  */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
        
            if (r6.enqueueRecycled(r1, r5) == r0) goto L34;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                cf.n5.y(r6)
                goto L69
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1b:
                cf.n5.y(r6)
                goto L58
            L1f:
                cf.n5.y(r6)     // Catch: java.lang.Throwable -> L23
                goto L39
            L23:
                r6 = move-exception
                goto L3c
            L25:
                cf.n5.y(r6)
                java.lang.Object r6 = r5.L$0
                ug.c0 r6 = (ug.c0) r6
                kg.e r6 = r5.$loadWebView
                com.unity3d.ads.adplayer.AndroidWebViewContainer r1 = r5.$container
                r5.label = r4     // Catch: java.lang.Throwable -> L23
                java.lang.Object r6 = r6.invoke(r1, r5)     // Catch: java.lang.Throwable -> L23
                if (r6 != r0) goto L39
                goto L68
            L39:
                com.unity3d.ads.core.domain.adload.PreloadedWebView r6 = (com.unity3d.ads.core.domain.adload.PreloadedWebView) r6     // Catch: java.lang.Throwable -> L23
                goto L40
            L3c:
                vf.h r6 = cf.n5.i(r6)
            L40:
                boolean r1 = r6 instanceof vf.h
                if (r1 == 0) goto L45
                r6 = 0
            L45:
                com.unity3d.ads.core.domain.adload.PreloadedWebView r6 = (com.unity3d.ads.core.domain.adload.PreloadedWebView) r6
                if (r6 == 0) goto L58
                com.unity3d.ads.adplayer.AdPlayer r6 = r6.getAdPlayer()
                if (r6 == 0) goto L58
                r5.label = r3
                java.lang.Object r6 = r6.destroy(r5)
                if (r6 != r0) goto L58
                goto L68
            L58:
                com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy r6 = com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy.this
                com.unity3d.ads.adplayer.webviewpool.WebViewPool r6 = r6.getPool()
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r1 = r5.$freshEntry
                r5.label = r2
                java.lang.Object r6 = r6.enqueueRecycled(r1, r5)
                if (r6 != r0) goto L69
            L68:
                return r0
            L69:
                vf.r r6 = vf.r.f34459a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoolPreloadOnLoadStrategy(WebViewPool pool, int i4, PooledWebViewContainerFactory containerFactory) {
        super(pool, i4, containerFactory);
        m.f(pool, "pool");
        m.f(containerFactory, "containerFactory");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy, com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object acquireForShow(c0 c0Var, AdObject adObject, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        c0 c0Var2;
        AdObject adObject2;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objAcquireForShow = anonymousClass1.result;
        a aVar = a.f2840a;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            n5.y(objAcquireForShow);
            WebViewPool pool = getPool();
            anonymousClass1.L$0 = c0Var;
            anonymousClass1.L$1 = adObject;
            anonymousClass1.label = 1;
            objAcquireForShow = pool.acquireForShow(anonymousClass1);
            if (objAcquireForShow != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            adObject = (AdObject) anonymousClass1.L$1;
            c0Var = (c0) anonymousClass1.L$0;
            n5.y(objAcquireForShow);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adObject2 = (AdObject) anonymousClass1.L$1;
            c0Var2 = (c0) anonymousClass1.L$0;
            n5.y(objAcquireForShow);
        }
        PoolEntry poolEntry = (PoolEntry) objAcquireForShow;
        getClaimedEntries().put(adObject2.getOpportunityId(), poolEntry);
        return new WebViewContainerResult.FromPool(getContainerFactory().create(poolEntry, c0Var2, adObject2));
        WebViewPool pool2 = getPool();
        anonymousClass1.L$0 = c0Var;
        anonymousClass1.L$1 = adObject;
        anonymousClass1.label = 2;
        objAcquireForShow = pool2.resetEntry((PoolEntry) objAcquireForShow, anonymousClass1);
        if (objAcquireForShow != aVar) {
            AdObject adObject3 = adObject;
            c0Var2 = c0Var;
            adObject2 = adObject3;
            PoolEntry poolEntry2 = (PoolEntry) objAcquireForShow;
            getClaimedEntries().put(adObject2.getOpportunityId(), poolEntry2);
            return new WebViewContainerResult.FromPool(getContainerFactory().create(poolEntry2, c0Var2, adObject2));
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy, com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onLoadSuccess(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, c0 c0Var, kg.e eVar, ag.c cVar) {
        C00781 c00781;
        AdObject adObject2;
        kg.e eVar2;
        PoolEntry poolEntry;
        r rVar;
        if (cVar instanceof C00781) {
            c00781 = (C00781) cVar;
            int i4 = c00781.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00781.label = i4 - Integer.MIN_VALUE;
            } else {
                c00781 = new C00781(cVar);
            }
        } else {
            c00781 = new C00781(cVar);
        }
        Object objAcquireFreshEntry = c00781.result;
        a aVar = a.f2840a;
        int i10 = c00781.label;
        if (i10 == 0) {
            n5.y(objAcquireFreshEntry);
            WebViewPool pool = getPool();
            int poolSize = getPoolSize();
            c00781.L$0 = adObject;
            c00781.L$1 = c0Var;
            c00781.L$2 = eVar;
            c00781.label = 1;
            if (pool.initialize(poolSize, c00781) != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            eVar = (kg.e) c00781.L$2;
            c0Var = (c0) c00781.L$1;
            adObject = (AdObject) c00781.L$0;
            n5.y(objAcquireFreshEntry);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kg.e eVar3 = (kg.e) c00781.L$2;
            c0Var = (c0) c00781.L$1;
            adObject2 = (AdObject) c00781.L$0;
            n5.y(objAcquireFreshEntry);
            eVar2 = eVar3;
        }
        poolEntry = (PoolEntry) objAcquireFreshEntry;
        rVar = r.f34459a;
        if (poolEntry == null) {
            return rVar;
        }
        e0.D(c0Var, null, null, new AnonymousClass2(poolEntry, eVar2, getContainerFactory().create(poolEntry, c0Var, adObject2), null), 3);
        return rVar;
        WebViewPool pool2 = getPool();
        c00781.L$0 = adObject;
        c00781.L$1 = c0Var;
        c00781.L$2 = eVar;
        c00781.label = 2;
        objAcquireFreshEntry = pool2.acquireFreshEntry(c00781);
        if (objAcquireFreshEntry != aVar) {
            adObject2 = adObject;
            eVar2 = eVar;
            poolEntry = (PoolEntry) objAcquireFreshEntry;
            rVar = r.f34459a;
            if (poolEntry == null) {
                return rVar;
            }
            e0.D(c0Var, null, null, new AnonymousClass2(poolEntry, eVar2, getContainerFactory().create(poolEntry, c0Var, adObject2), null), 3);
            return rVar;
        }
        return aVar;
    }
}
