package com.unity3d.ads.core.domain.adload;

import bg.a;
import cf.n5;
import cg.c;
import cg.e;
import com.google.protobuf.ByteString;
import com.unity3d.ads.adplayer.webviewpool.PoolEntry;
import com.unity3d.ads.adplayer.webviewpool.PooledWebViewContainerFactory;
import com.unity3d.ads.adplayer.webviewpool.WebViewPool;
import com.unity3d.ads.core.data.model.AdObject;
import gatewayprotocol.v1.AdResponseOuterClass;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.m;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class PoolAcquireAtShowStrategy implements PreShowWebViewStrategy {
    private final ConcurrentHashMap<ByteString, PoolEntry> claimedEntries;
    private final PooledWebViewContainerFactory containerFactory;
    private final WebViewPool pool;
    private final int poolSize;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy$acquireForShow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy", f = "PoolAcquireAtShowStrategy.kt", l = {29}, m = "acquireForShow$suspendImpl")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoolAcquireAtShowStrategy.acquireForShow$suspendImpl(PoolAcquireAtShowStrategy.this, null, null, this);
        }
    }

    public PoolAcquireAtShowStrategy(WebViewPool pool, int i4, PooledWebViewContainerFactory containerFactory) {
        m.f(pool, "pool");
        m.f(containerFactory, "containerFactory");
        this.pool = pool;
        this.poolSize = i4;
        this.containerFactory = containerFactory;
        this.claimedEntries = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object acquireForShow$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, c0 c0Var, AdObject adObject, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = poolAcquireAtShowStrategy.new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = poolAcquireAtShowStrategy.new AnonymousClass1(cVar);
        }
        Object objAcquireForShow = anonymousClass1.result;
        a aVar = a.f2840a;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            n5.y(objAcquireForShow);
            WebViewPool webViewPool = poolAcquireAtShowStrategy.pool;
            anonymousClass1.L$0 = poolAcquireAtShowStrategy;
            anonymousClass1.L$1 = c0Var;
            anonymousClass1.L$2 = adObject;
            anonymousClass1.label = 1;
            objAcquireForShow = webViewPool.acquireForShow(anonymousClass1);
            if (objAcquireForShow == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adObject = (AdObject) anonymousClass1.L$2;
            c0Var = (c0) anonymousClass1.L$1;
            poolAcquireAtShowStrategy = (PoolAcquireAtShowStrategy) anonymousClass1.L$0;
            n5.y(objAcquireForShow);
        }
        PoolEntry poolEntry = (PoolEntry) objAcquireForShow;
        poolAcquireAtShowStrategy.claimedEntries.put(adObject.getOpportunityId(), poolEntry);
        return new WebViewContainerResult.FromPool(poolAcquireAtShowStrategy.containerFactory.create(poolEntry, c0Var, adObject));
    }

    public static Object onAdExpired$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, AdObject adObject, ag.c cVar) {
        Object objOnShowComplete = poolAcquireAtShowStrategy.onShowComplete(adObject, cVar);
        return objOnShowComplete == a.f2840a ? objOnShowComplete : r.f34459a;
    }

    public static Object onLoadSuccess$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, c0 c0Var, kg.e eVar, ag.c cVar) {
        Object objInitialize = poolAcquireAtShowStrategy.pool.initialize(poolAcquireAtShowStrategy.poolSize, cVar);
        return objInitialize == a.f2840a ? objInitialize : r.f34459a;
    }

    public static Object onShowComplete$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, AdObject adObject, ag.c cVar) {
        Object objRelease;
        PoolEntry poolEntryRemove = poolAcquireAtShowStrategy.claimedEntries.remove(adObject.getOpportunityId());
        return (poolEntryRemove == null || (objRelease = poolAcquireAtShowStrategy.pool.release(poolEntryRemove, cVar)) != a.f2840a) ? r.f34459a : objRelease;
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object acquireForShow(c0 c0Var, AdObject adObject, ag.c cVar) {
        return acquireForShow$suspendImpl(this, c0Var, adObject, cVar);
    }

    public final ConcurrentHashMap<ByteString, PoolEntry> getClaimedEntries() {
        return this.claimedEntries;
    }

    public final PooledWebViewContainerFactory getContainerFactory() {
        return this.containerFactory;
    }

    public final WebViewPool getPool() {
        return this.pool;
    }

    public final int getPoolSize() {
        return this.poolSize;
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onAdExpired(AdObject adObject, ag.c cVar) {
        return onAdExpired$suspendImpl(this, adObject, cVar);
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onLoadSuccess(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, c0 c0Var, kg.e eVar, ag.c cVar) {
        return onLoadSuccess$suspendImpl(this, adObject, str, adResponse, c0Var, eVar, cVar);
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onShowComplete(AdObject adObject, ag.c cVar) {
        return onShowComplete$suspendImpl(this, adObject, cVar);
    }
}
