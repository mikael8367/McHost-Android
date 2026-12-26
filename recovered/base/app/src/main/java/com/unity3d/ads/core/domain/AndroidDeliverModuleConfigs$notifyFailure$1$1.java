package com.unity3d.ads.core.domain;

import cf.n5;
import com.unity3d.ads.UnityAdsInitModuleListener;
import kotlinx.coroutines.sync.Mutex;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.core.domain.AndroidDeliverModuleConfigs$notifyFailure$1$1", f = "AndroidDeliverModuleConfigs.kt", l = {196}, m = "invokeSuspend")
public final class AndroidDeliverModuleConfigs$notifyFailure$1$1 extends cg.i implements kg.e {
    final /* synthetic */ UnityAdsInitModuleListener $listener;
    final /* synthetic */ String $reason;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ AndroidDeliverModuleConfigs this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDeliverModuleConfigs$notifyFailure$1$1(AndroidDeliverModuleConfigs androidDeliverModuleConfigs, UnityAdsInitModuleListener unityAdsInitModuleListener, String str, ag.c cVar) {
        super(2, cVar);
        this.this$0 = androidDeliverModuleConfigs;
        this.$listener = unityAdsInitModuleListener;
        this.$reason = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new AndroidDeliverModuleConfigs$notifyFailure$1$1(this.this$0, this.$listener, this.$reason, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Mutex mutexLockFor;
        UnityAdsInitModuleListener unityAdsInitModuleListener;
        AndroidDeliverModuleConfigs androidDeliverModuleConfigs;
        String str;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.label;
        if (i4 == 0) {
            n5.y(obj);
            mutexLockFor = this.this$0.lockFor(this.$listener);
            AndroidDeliverModuleConfigs androidDeliverModuleConfigs2 = this.this$0;
            unityAdsInitModuleListener = this.$listener;
            String str2 = this.$reason;
            this.L$0 = mutexLockFor;
            this.L$1 = androidDeliverModuleConfigs2;
            this.L$2 = unityAdsInitModuleListener;
            this.L$3 = str2;
            this.label = 1;
            if (mutexLockFor.I(this) == aVar) {
                return aVar;
            }
            androidDeliverModuleConfigs = androidDeliverModuleConfigs2;
            str = str2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$3;
            unityAdsInitModuleListener = (UnityAdsInitModuleListener) this.L$2;
            androidDeliverModuleConfigs = (AndroidDeliverModuleConfigs) this.L$1;
            mutexLockFor = (Mutex) this.L$0;
            n5.y(obj);
        }
        try {
            androidDeliverModuleConfigs.fail(unityAdsInitModuleListener, str);
            return r.f34459a;
        } finally {
            mutexLockFor.Q(null);
        }
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((AndroidDeliverModuleConfigs$notifyFailure$1$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
