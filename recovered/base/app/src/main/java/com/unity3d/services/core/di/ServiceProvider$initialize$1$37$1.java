package com.unity3d.services.core.di;

import cf.n5;
import com.unity3d.ads.core.domain.HttpClientProvider;
import kotlin.jvm.internal.d0;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.services.core.di.ServiceProvider$initialize$1$37$1", f = "ServiceProvider.kt", l = {542}, m = "invokeSuspend")
public final class ServiceProvider$initialize$1$37$1 extends cg.i implements kg.e {
    final /* synthetic */ ServicesRegistry $this_registry;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceProvider$initialize$1$37$1(ServicesRegistry servicesRegistry, ag.c cVar) {
        super(2, cVar);
        this.$this_registry = servicesRegistry;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new ServiceProvider$initialize$1$37$1(this.$this_registry, cVar);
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
        HttpClientProvider httpClientProvider = (HttpClientProvider) this.$this_registry.resolveService(new ServiceKey("", d0.a(HttpClientProvider.class)));
        this.label = 1;
        Object objInvoke = httpClientProvider.invoke(this);
        return objInvoke == aVar ? aVar : objInvoke;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((ServiceProvider$initialize$1$37$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
