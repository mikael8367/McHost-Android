package com.unity3d.ads;

import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.core.data.model.AdObjectState;
import df.b3;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import ug.c0;
import vf.r;
import xg.g;
import xg.h;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.ads.RewardedOffersAd$1$1", f = "RewardedOffersAd.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_COMPLETED_TIME_VALUE}, m = "invokeSuspend")
public final class RewardedOffersAd$1$1 extends i implements kg.e {
    int label;
    final /* synthetic */ RewardedOffersAd this$0;

    /* JADX INFO: renamed from: com.unity3d.ads.RewardedOffersAd$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class AnonymousClass2<T> implements h {
        final /* synthetic */ RewardedOffersAd this$0;

        public AnonymousClass2(RewardedOffersAd rewardedOffersAd) {
            this.this$0 = rewardedOffersAd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r emit$lambda$0(RewardedOffersAd rewardedOffersAd) {
            AdExpiredListener<RewardedOffersAd> onAdExpired = rewardedOffersAd.getOnAdExpired();
            if (onAdExpired != null) {
                onAdExpired.onAdExpired(rewardedOffersAd);
            }
            return r.f34459a;
        }

        @Override // xg.h
        public final Object emit(AdObjectState adObjectState, ag.c cVar) {
            this.this$0.safeCallbackInvoke.invoke(new a(this.this$0, 3));
            return r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardedOffersAd$1$1(RewardedOffersAd rewardedOffersAd, ag.c cVar) {
        super(2, cVar);
        this.this$0 = rewardedOffersAd;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new RewardedOffersAd$1$1(this.this$0, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.label;
        if (i4 == 0) {
            n5.y(obj);
            final q0 state = this.this$0.adObject.getState();
            final AdObjectState adObjectState = AdObjectState.EXPIRED;
            b3 b3Var = new b3(new g() { // from class: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
                public static final class AnonymousClass2<T> implements h {
                    final /* synthetic */ h $this_unsafeFlow;
                    final /* synthetic */ AdObjectState receiver$inlined;

                    /* JADX INFO: renamed from: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @e(c = "com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2", f = "RewardedOffersAd.kt", l = {50}, m = "emit")
                    public static final class AnonymousClass1 extends cg.c {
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
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(h hVar, AdObjectState adObjectState) {
                        this.$this_unsafeFlow = hVar;
                        this.receiver$inlined = adObjectState;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // xg.h
                    public final Object emit(Object obj, ag.c cVar) {
                        AnonymousClass1 anonymousClass1;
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
                        Object obj2 = anonymousClass1.result;
                        bg.a aVar = bg.a.f2840a;
                        int i10 = anonymousClass1.label;
                        if (i10 == 0) {
                            n5.y(obj2);
                            h hVar = this.$this_unsafeFlow;
                            if (this.receiver$inlined.equals(obj)) {
                                anonymousClass1.label = 1;
                                if (hVar.emit(obj, anonymousClass1) == aVar) {
                                    return aVar;
                                }
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            n5.y(obj2);
                        }
                        return r.f34459a;
                    }
                }

                @Override // xg.g
                public Object collect(h hVar, ag.c cVar) {
                    Object objCollect = state.collect(new AnonymousClass2(hVar, adObjectState), cVar);
                    return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
                }
            }, 5);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0);
            this.label = 1;
            if (b3Var.collect(anonymousClass2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return r.f34459a;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((RewardedOffersAd$1$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
