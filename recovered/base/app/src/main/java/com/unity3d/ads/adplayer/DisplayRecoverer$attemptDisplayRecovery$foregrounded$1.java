package com.unity3d.ads.adplayer;

import android.app.Activity;
import cf.n5;
import cg.i;
import com.unity3d.ads.core.data.repository.FocusState;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.lang.ref.WeakReference;
import ug.c0;
import vf.r;
import xg.k;
import xg.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1", f = "DisplayRecoverer.kt", l = {154}, m = "invokeSuspend")
public final class DisplayRecoverer$attemptDisplayRecovery$foregrounded$1 extends i implements kg.e {
    int label;
    final /* synthetic */ DisplayRecoverer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRecoverer$attemptDisplayRecovery$foregrounded$1(DisplayRecoverer displayRecoverer, ag.c cVar) {
        super(2, cVar);
        this.this$0 = displayRecoverer;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new DisplayRecoverer$attemptDisplayRecovery$foregrounded$1(this.this$0, cVar);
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
        final t0 focusState = this.this$0.focusRepository.getFocusState();
        xg.g gVar = new xg.g() { // from class: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class AnonymousClass2<T> implements xg.h {
                final /* synthetic */ xg.h $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "DisplayRecoverer.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE}, m = "emit")
                public static final class AnonymousClass1 extends cg.c {
                    Object L$0;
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

                public AnonymousClass2(xg.h hVar) {
                    this.$this_unsafeFlow = hVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // xg.h
                public final Object emit(Object obj, ag.c cVar) {
                    AnonymousClass1 anonymousClass1;
                    WeakReference<Activity> activity;
                    Activity activity2;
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
                        xg.h hVar = this.$this_unsafeFlow;
                        FocusState focusState = (FocusState) obj;
                        Activity activity3 = null;
                        FocusState.Focused focused = focusState instanceof FocusState.Focused ? (FocusState.Focused) focusState : null;
                        if (focused != null && (activity = focused.getActivity()) != null && (activity2 = activity.get()) != null && !(activity2 instanceof FullScreenWebViewDisplay)) {
                            activity3 = activity2;
                        }
                        if (activity3 != null) {
                            anonymousClass1.label = 1;
                            if (hVar.emit(activity3, anonymousClass1) == aVar) {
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
            public Object collect(xg.h hVar, ag.c cVar) {
                Object objCollect = focusState.collect(new AnonymousClass2(hVar), cVar);
                return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
            }
        };
        this.label = 1;
        Object objO = k.o(gVar, this);
        return objO == aVar ? aVar : objO;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((DisplayRecoverer$attemptDisplayRecovery$foregrounded$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
