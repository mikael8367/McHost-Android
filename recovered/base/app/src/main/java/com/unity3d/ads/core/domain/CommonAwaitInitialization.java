package com.unity3d.ads.core.domain;

import cf.n5;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.repository.SessionRepository;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import vf.r;
import xg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonAwaitInitialization implements AwaitInitialization {
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2", f = "CommonAwaitInitialization.kt", l = {15}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.e {
        int label;

        public AnonymousClass2(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return CommonAwaitInitialization.this.new AnonymousClass2(cVar);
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
            final xg.g observeInitializationState = CommonAwaitInitialization.this.sessionRepository.getObserveInitializationState();
            xg.g gVar = new xg.g() { // from class: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
                public static final class AnonymousClass2<T> implements xg.h {
                    final /* synthetic */ xg.h $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @cg.e(c = "com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1$2", f = "CommonAwaitInitialization.kt", l = {50}, m = "emit")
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

                    public AnonymousClass2(xg.h hVar) {
                        this.$this_unsafeFlow = hVar;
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
                            xg.h hVar = this.$this_unsafeFlow;
                            InitializationState initializationState = (InitializationState) obj;
                            if (initializationState == InitializationState.INITIALIZED || initializationState == InitializationState.FAILED) {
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
                public Object collect(xg.h hVar, ag.c cVar) {
                    Object objCollect = observeInitializationState.collect(new AnonymousClass2(hVar), cVar);
                    return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
                }
            };
            this.label = 1;
            Object objO = k.o(gVar, this);
            return objO == aVar ? aVar : objO;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public CommonAwaitInitialization(SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        this.sessionRepository = sessionRepository;
    }

    @Override // com.unity3d.ads.core.domain.AwaitInitialization
    public Object invoke(long j, ag.c cVar) {
        return e0.R(j, new AnonymousClass2(null), cVar);
    }
}
