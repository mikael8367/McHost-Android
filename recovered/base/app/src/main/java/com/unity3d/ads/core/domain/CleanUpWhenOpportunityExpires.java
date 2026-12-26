package com.unity3d.ads.core.domain;

import cf.sj;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy;
import com.unity3d.ads.core.log.Logger;
import kotlin.jvm.internal.m;
import ug.a0;
import ug.b2;
import ug.c0;
import ug.e0;
import ug.i1;
import ug.y;
import ug.z;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CleanUpWhenOpportunityExpires {
    private final a0 coroutineExceptionHandler;
    private final c0 coroutineScope;
    private final Logger logger;
    private final PreShowWebViewStrategy preShowStrategy;

    public CleanUpWhenOpportunityExpires(y defaultDispatcher, Logger logger, PreShowWebViewStrategy preShowStrategy) {
        m.f(defaultDispatcher, "defaultDispatcher");
        m.f(logger, "logger");
        m.f(preShowStrategy, "preShowStrategy");
        this.logger = logger;
        this.preShowStrategy = preShowStrategy;
        CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 = new CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1(z.f33624a, this);
        this.coroutineExceptionHandler = cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1;
        this.coroutineScope = e0.b(sj.q(e0.e(), defaultDispatcher).plus(cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r invoke$lambda$2(i1 i1Var, Throwable th2) {
        i1Var.cancel(null);
        return r.f34459a;
    }

    public final void invoke(AdObject adObject) {
        c0 adScope;
        m.f(adObject, "adObject");
        if (adObject.getAdScope() == null) {
            throw new IllegalArgumentException("AdObject does not have an adScope.");
        }
        final b2 b2VarD = e0.D(this.coroutineScope, null, null, new CleanUpWhenOpportunityExpires$invoke$job$1(adObject, this, null), 3);
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (adScope = adPlayer.getScope()) == null) {
            adScope = adObject.getAdScope();
        }
        e0.u(adScope.getCoroutineContext()).invokeOnCompletion(new kg.c() { // from class: com.unity3d.ads.core.domain.c
            @Override // kg.c
            public final Object invoke(Object obj) {
                return CleanUpWhenOpportunityExpires.invoke$lambda$2(b2VarD, (Throwable) obj);
            }
        });
    }
}
