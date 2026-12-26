package com.unity3d.ads.adplayer;

import cf.n5;
import cg.i;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.s;
import ug.t;
import vf.r;
import xg.k;
import xg.m1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1", f = "DisplayRecoverer.kt", l = {178}, m = "invokeSuspend")
public final class DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1 extends i implements kg.e {
    final /* synthetic */ s $listenerStarted;
    int label;
    final /* synthetic */ DisplayRecoverer this$0;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1$1", f = "DisplayRecoverer.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        final /* synthetic */ s $listenerStarted;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(s sVar, ag.c cVar) {
            super(2, cVar);
            this.$listenerStarted = sVar;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass1(this.$listenerStarted, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            t tVar = (t) this.$listenerStarted;
            r rVar = r.f34459a;
            tVar.G(rVar);
            return rVar;
        }

        @Override // kg.e
        public final Object invoke(xg.h hVar, ag.c cVar) {
            return ((AnonymousClass1) create(hVar, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1$2", f = "DisplayRecoverer.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DisplayRecoverer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DisplayRecoverer displayRecoverer, ag.c cVar) {
            super(2, cVar);
            this.this$0 = displayRecoverer;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kg.e
        public final Object invoke(DisplayMessage displayMessage, ag.c cVar) {
            return ((AnonymousClass2) create(displayMessage, cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            DisplayMessage displayMessage = (DisplayMessage) this.L$0;
            return Boolean.valueOf((displayMessage instanceof DisplayMessage.DisplayReady) && m.a(displayMessage.getOpportunityId(), this.this$0.opportunityId));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1(s sVar, DisplayRecoverer displayRecoverer, ag.c cVar) {
        super(2, cVar);
        this.$listenerStarted = sVar;
        this.this$0 = displayRecoverer;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1(this.$listenerStarted, this.this$0, cVar);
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
        m1 m1Var = new m1(AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages(), new AnonymousClass1(this.$listenerStarted, null));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
        this.label = 1;
        Object objP = k.p(m1Var, anonymousClass2, this);
        return objP == aVar ? aVar : objP;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
