package com.unity3d.ads.core.data.repository;

import cf.n5;
import cf.sj;
import cg.e;
import com.unity3d.ads.core.domain.AndroidGetLifecycleFlow;
import com.unity3d.ads.core.domain.LifecycleEvent;
import com.unity3d.ads.core.log.Logger;
import kotlin.jvm.internal.m;
import ug.e0;
import ug.y;
import ug.z;
import vf.r;
import xg.g;
import xg.h;
import xg.k;
import xg.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class FocusRepository {
    private final t0 focusState;
    private final Logger logger;

    public FocusRepository(AndroidGetLifecycleFlow getLifecycleFlow, y defaultDispatcher, Logger logger) {
        t0 t0VarB;
        m.f(getLifecycleFlow, "getLifecycleFlow");
        m.f(defaultDispatcher, "defaultDispatcher");
        m.f(logger, "logger");
        this.logger = logger;
        try {
            final g gVarInvoke = getLifecycleFlow.invoke();
            final g gVar = new g() { // from class: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1

                /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
                public static final class AnonymousClass2<T> implements h {
                    final /* synthetic */ h $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1$2$1, reason: invalid class name */
                    @e(c = "com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1$2", f = "FocusRepository.kt", l = {50}, m = "emit")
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

                    public AnonymousClass2(h hVar) {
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
                            h hVar = this.$this_unsafeFlow;
                            LifecycleEvent lifecycleEvent = (LifecycleEvent) obj;
                            if ((lifecycleEvent instanceof LifecycleEvent.Paused) || (lifecycleEvent instanceof LifecycleEvent.Resumed)) {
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
                    Object objCollect = gVarInvoke.collect(new AnonymousClass2(hVar), cVar);
                    return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
                }
            };
            t0VarB = k.v(new g() { // from class: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1

                /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
                public static final class AnonymousClass2<T> implements h {
                    final /* synthetic */ h $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1$2$1, reason: invalid class name */
                    @e(c = "com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1$2", f = "FocusRepository.kt", l = {50}, m = "emit")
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

                    public AnonymousClass2(h hVar) {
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
                            h hVar = this.$this_unsafeFlow;
                            LifecycleEvent lifecycleEvent = (LifecycleEvent) obj;
                            Object focused = lifecycleEvent instanceof LifecycleEvent.Resumed ? new FocusState.Focused(((LifecycleEvent.Resumed) lifecycleEvent).getActivity()) : new FocusState.Unfocused(lifecycleEvent.getActivity());
                            anonymousClass1.label = 1;
                            if (hVar.emit(focused, anonymousClass1) == aVar) {
                                return aVar;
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
                    Object objCollect = gVar.collect(new AnonymousClass2(hVar), cVar);
                    return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
                }
            }, e0.b(sj.q(e0.e(), defaultDispatcher).plus(new FocusRepository$special$$inlined$CoroutineExceptionHandler$1(z.f33624a, this))), 1);
        } catch (Exception e10) {
            this.logger.error("Could not subscribe to lifecycle flow", e10);
            t0VarB = k.b(0, 0, 7);
        }
        this.focusState = t0VarB;
    }

    public final t0 getFocusState() {
        return this.focusState;
    }
}
