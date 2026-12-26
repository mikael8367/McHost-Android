package com.unity3d.ads.core.extensions;

import ag.c;
import bg.a;
import cf.n5;
import cg.e;
import cg.i;
import kotlin.jvm.internal.m;
import ug.c0;
import vf.r;
import wg.t;
import wg.u;
import xg.g;
import xg.h;
import xg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class FlowExtensionsKt {

    /* JADX INFO: renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1", f = "FlowExtensions.kt", l = {15, 17}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        final /* synthetic */ boolean $active;
        final /* synthetic */ kg.e $block;
        final /* synthetic */ g $this_timeoutAfter;
        final /* synthetic */ long $timeoutMillis;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @e(c = "com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$1", f = "FlowExtensions.kt", l = {10}, m = "invokeSuspend")
        public static final class C00051 extends i implements kg.e {
            final /* synthetic */ u $$this$channelFlow;
            final /* synthetic */ g $this_timeoutAfter;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00051(g gVar, u uVar, c cVar) {
                super(2, cVar);
                this.$this_timeoutAfter = gVar;
                this.$$this$channelFlow = uVar;
            }

            @Override // cg.a
            public final c create(Object obj, c cVar) {
                return new C00051(this.$this_timeoutAfter, this.$$this$channelFlow, cVar);
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                a aVar = a.f2840a;
                int i4 = this.label;
                if (i4 == 0) {
                    n5.y(obj);
                    g gVar = this.$this_timeoutAfter;
                    final u uVar = this.$$this$channelFlow;
                    h hVar = new h() { // from class: com.unity3d.ads.core.extensions.FlowExtensionsKt.timeoutAfter.1.1.1
                        @Override // xg.h
                        public final Object emit(T t10, c cVar) {
                            Object objG = ((t) uVar).f35115d.g(cVar, t10);
                            return objG == a.f2840a ? objG : r.f34459a;
                        }
                    };
                    this.label = 1;
                    if (gVar.collect(hVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                ((t) this.$$this$channelFlow).Y(null);
                return r.f34459a;
            }

            @Override // kg.e
            public final Object invoke(c0 c0Var, c cVar) {
                return ((C00051) create(c0Var, cVar)).invokeSuspend(r.f34459a);
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public /* synthetic */ class AnonymousClass2 extends kotlin.jvm.internal.a implements kg.a {
            public AnonymousClass2(Object obj) {
                super(0, 8, u.class, obj, "close", "close(Ljava/lang/Throwable;)Z");
            }

            @Override // kg.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m159invoke();
                return r.f34459a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m159invoke() {
                ((t) ((u) this.receiver)).Y(null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, boolean z2, kg.e eVar, g gVar, c cVar) {
            super(2, cVar);
            this.$timeoutMillis = j;
            this.$active = z2;
            this.$block = eVar;
            this.$this_timeoutAfter = gVar;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$timeoutMillis, this.$active, this.$block, this.$this_timeoutAfter, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
        
            if (r8.invoke(r4, r7) == r0) goto L17;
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
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L21
                if (r1 == r4) goto L19
                if (r1 != r3) goto L11
                cf.n5.y(r8)
                goto L57
            L11:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L19:
                java.lang.Object r1 = r7.L$0
                wg.u r1 = (wg.u) r1
                cf.n5.y(r8)
                goto L41
            L21:
                cf.n5.y(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                wg.u r1 = (wg.u) r1
                com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$1 r8 = new com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$1
                xg.g r5 = r7.$this_timeoutAfter
                r8.<init>(r5, r1, r2)
                r5 = 3
                ug.e0.D(r1, r2, r2, r8, r5)
                long r5 = r7.$timeoutMillis
                r7.L$0 = r1
                r7.label = r4
                java.lang.Object r8 = ug.e0.n(r5, r7)
                if (r8 != r0) goto L41
                goto L56
            L41:
                boolean r8 = r7.$active
                if (r8 == 0) goto L57
                kg.e r8 = r7.$block
                com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$2 r4 = new com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$2
                r4.<init>(r1)
                r7.L$0 = r2
                r7.label = r3
                java.lang.Object r8 = r8.invoke(r4, r7)
                if (r8 != r0) goto L57
            L56:
                return r0
            L57:
                vf.r r8 = vf.r.f34459a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.extensions.FlowExtensionsKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(u uVar, c cVar) {
            return ((AnonymousClass1) create(uVar, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public static final <T> g timeoutAfter(g gVar, long j, boolean z2, kg.e block) {
        m.f(gVar, "<this>");
        m.f(block, "block");
        return k.j(new AnonymousClass1(j, z2, block, gVar, null));
    }

    public static /* synthetic */ g timeoutAfter$default(g gVar, long j, boolean z2, kg.e eVar, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z2 = true;
        }
        return timeoutAfter(gVar, j, z2, eVar);
    }
}
