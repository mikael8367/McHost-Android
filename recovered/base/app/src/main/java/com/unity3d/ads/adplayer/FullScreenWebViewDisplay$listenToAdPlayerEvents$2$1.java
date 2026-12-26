package com.unity3d.ads.adplayer;

import androidx.lifecycle.t0;
import cf.n5;
import cg.i;
import ug.c0;
import ug.e0;
import ug.l;
import vf.r;
import xg.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1", f = "FullScreenWebViewDisplay.kt", l = {}, m = "invokeSuspend")
public final class FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1 extends i implements kg.e {
    final /* synthetic */ l $continuation;
    int label;
    final /* synthetic */ FullScreenWebViewDisplay this$0;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1", f = "FullScreenWebViewDisplay.kt", l = {140, 156}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        final /* synthetic */ l $continuation;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FullScreenWebViewDisplay this$0;

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1$1", f = "FullScreenWebViewDisplay.kt", l = {144}, m = "invokeSuspend")
        public static final class C00011 extends i implements kg.e {
            int label;
            final /* synthetic */ FullScreenWebViewDisplay this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00011(FullScreenWebViewDisplay fullScreenWebViewDisplay, ag.c cVar) {
                super(2, cVar);
                this.this$0 = fullScreenWebViewDisplay;
            }

            @Override // cg.a
            public final ag.c create(Object obj, ag.c cVar) {
                return new C00011(this.this$0, cVar);
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                bg.a aVar = bg.a.f2840a;
                int i4 = this.label;
                if (i4 == 0) {
                    n5.y(obj);
                    p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                    DisplayMessage.DisplayError displayError = new DisplayMessage.DisplayError(this.this$0.opportunityId, "Error loading webView");
                    this.label = 1;
                    if (displayMessages.emit(displayError, this) == aVar) {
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
                return ((C00011) create(c0Var, cVar)).invokeSuspend(r.f34459a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FullScreenWebViewDisplay fullScreenWebViewDisplay, l lVar, ag.c cVar) {
            super(2, cVar);
            this.this$0 = fullScreenWebViewDisplay;
            this.$continuation = lVar;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$continuation, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0065  */
        /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
        
            if (r7 == r0) goto L31;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r6.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r0 = r6.L$0
                ug.c0 r0 = (ug.c0) r0
                cf.n5.y(r7)
                goto Lab
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1e:
                java.lang.Object r1 = r6.L$0
                ug.c0 r1 = (ug.c0) r1
                cf.n5.y(r7)
                goto L5d
            L26:
                cf.n5.y(r7)
                java.lang.Object r7 = r6.L$0
                r1 = r7
                ug.c0 r1 = (ug.c0) r1
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r7 = r6.this$0
                com.unity3d.ads.core.data.model.AdObject r7 = com.unity3d.ads.adplayer.FullScreenWebViewDisplay.access$getAdObject(r7)
                if (r7 == 0) goto L3b
                com.unity3d.ads.core.data.model.AdObject$WebViewLessLoadingRequiredData r7 = r7.getWebViewLessLoadingRequiredData()
                goto L3c
            L3b:
                r7 = r4
            L3c:
                if (r7 == 0) goto L8e
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r7 = r6.this$0
                com.unity3d.ads.core.data.model.AdObject r7 = com.unity3d.ads.adplayer.FullScreenWebViewDisplay.access$getAdObject(r7)
                if (r7 == 0) goto L60
                com.unity3d.ads.adplayer.AdPlayer r7 = r7.getAdPlayer()
                if (r7 == 0) goto L60
                xg.g r7 = r7.getOnLoadEvent()
                if (r7 == 0) goto L60
                r6.L$0 = r1
                r6.label = r3
                java.lang.Object r7 = xg.k.w(r7, r6)
                if (r7 != r0) goto L5d
                goto La9
            L5d:
                com.unity3d.ads.adplayer.model.LoadEvent r7 = (com.unity3d.ads.adplayer.model.LoadEvent) r7
                goto L61
            L60:
                r7 = r4
            L61:
                boolean r7 = r7 instanceof com.unity3d.ads.adplayer.model.LoadEvent.Error
                if (r7 == 0) goto L8e
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r7 = r6.this$0
                r3 = 0
                r7.setResult(r3)
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r7 = r6.this$0
                com.unity3d.services.core.domain.ISDKDispatchers r7 = com.unity3d.ads.adplayer.FullScreenWebViewDisplay.access$getDispatchers(r7)
                ug.y r7 = r7.getDefault()
                zg.d r7 = ug.e0.b(r7)
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1$1 r3 = new com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1$1
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r5 = r6.this$0
                r3.<init>(r5, r4)
                r5 = 3
                ug.e0.D(r7, r4, r4, r3, r5)
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r7 = r6.this$0
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay.access$finishBySdk(r7)
                ug.l r7 = r6.$continuation
                r7.h(r4)
            L8e:
                com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$Companion r7 = com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer.Companion
                xg.p0 r7 = r7.getDisplayMessages()
                com.unity3d.ads.adplayer.DisplayMessage$WebViewInstanceRequest r3 = new com.unity3d.ads.adplayer.DisplayMessage$WebViewInstanceRequest
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r4 = r6.this$0
                java.lang.String r4 = com.unity3d.ads.adplayer.FullScreenWebViewDisplay.access$getOpportunityId$p(r4)
                r3.<init>(r4)
                r6.L$0 = r1
                r6.label = r2
                java.lang.Object r7 = r7.emit(r3, r6)
                if (r7 != r0) goto Laa
            La9:
                return r0
            Laa:
                r0 = r1
            Lab:
                ug.e0.p(r0)
                ug.l r7 = r6.$continuation
                vf.r r0 = vf.r.f34459a
                r7.resumeWith(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(FullScreenWebViewDisplay fullScreenWebViewDisplay, l lVar, ag.c cVar) {
        super(2, cVar);
        this.this$0 = fullScreenWebViewDisplay;
        this.$continuation = lVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(this.this$0, this.$continuation, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n5.y(obj);
        e0.D(t0.h(this.this$0), this.this$0.getDispatchers().getDefault(), null, new AnonymousClass1(this.this$0, this.$continuation, null), 2);
        return r.f34459a;
    }

    @Override // kg.e
    public final Object invoke(xg.h hVar, ag.c cVar) {
        return ((FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1) create(hVar, cVar)).invokeSuspend(r.f34459a);
    }
}
