package com.unity3d.ads.core.data.repository;

import android.app.Activity;
import cf.n5;
import cf.sj;
import cg.e;
import cg.i;
import com.unity3d.ads.core.domain.AndroidGetLifecycleFlow;
import com.unity3d.ads.core.domain.LifecycleEvent;
import com.unity3d.ads.core.log.Logger;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;
import qg.n;
import ug.a0;
import ug.e0;
import ug.y;
import ug.z;
import vf.r;
import xg.f1;
import xg.g;
import xg.h;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class OrientationRepository {
    private final q0 _resumedActivityOrientation;
    private final a0 coroutineExceptionHandler;
    private final y defaultDispatcher;
    private final AndroidGetLifecycleFlow getLifecycleFlow;
    private final q0 isRunning;
    private final Logger logger;
    private final f1 resumedActivityOrientation;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.repository.OrientationRepository$invoke$4", f = "OrientationRepository.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends i implements kg.e {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass4 anonymousClass4 = OrientationRepository.this.new AnonymousClass4(cVar);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            WeakReference weakReference = (WeakReference) this.L$0;
            q0 q0Var = OrientationRepository.this._resumedActivityOrientation;
            Activity activity = (Activity) weakReference.get();
            Integer num = new Integer(activity != null ? activity.getRequestedOrientation() : -1);
            h1 h1Var = (h1) q0Var;
            h1Var.getClass();
            h1Var.k(null, num);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(WeakReference<Activity> weakReference, ag.c cVar) {
            return ((AnonymousClass4) create(weakReference, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public OrientationRepository(AndroidGetLifecycleFlow getLifecycleFlow, y defaultDispatcher, Logger logger) {
        m.f(getLifecycleFlow, "getLifecycleFlow");
        m.f(defaultDispatcher, "defaultDispatcher");
        m.f(logger, "logger");
        this.getLifecycleFlow = getLifecycleFlow;
        this.defaultDispatcher = defaultDispatcher;
        this.logger = logger;
        this.isRunning = k.c(Boolean.FALSE);
        this.coroutineExceptionHandler = new OrientationRepository$special$$inlined$CoroutineExceptionHandler$1(z.f33624a, this);
        h1 h1VarC = k.c(-1);
        this._resumedActivityOrientation = h1VarC;
        this.resumedActivityOrientation = h1VarC;
    }

    public final f1 getResumedActivityOrientation() {
        return this.resumedActivityOrientation;
    }

    public final void invoke() {
        h1 h1Var;
        Object value;
        Boolean bool;
        q0 q0Var = this.isRunning;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!h1Var.i(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        final g gVarInvoke = this.getLifecycleFlow.invoke();
        final g gVar = new g() { // from class: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class AnonymousClass2<T> implements h {
                final /* synthetic */ h $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @e(c = "com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1$2", f = "OrientationRepository.kt", l = {50}, m = "emit")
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
                        if (obj instanceof LifecycleEvent.Resumed) {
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
        final AnonymousClass3 anonymousClass3 = new u() { // from class: com.unity3d.ads.core.data.repository.OrientationRepository.invoke.3
            @Override // kotlin.jvm.internal.u, qg.n
            public Object get(Object obj) {
                return ((LifecycleEvent) obj).getActivity();
            }
        };
        k.s(new androidx.room.m(6, new g() { // from class: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1

            /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class AnonymousClass2<T> implements h {
                final /* synthetic */ h $this_unsafeFlow;
                final /* synthetic */ n receiver$inlined;

                /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1$2$1, reason: invalid class name */
                @e(c = "com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1$2", f = "OrientationRepository.kt", l = {50}, m = "emit")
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

                public AnonymousClass2(h hVar, n nVar) {
                    this.$this_unsafeFlow = hVar;
                    this.receiver$inlined = nVar;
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
                        Object obj3 = this.receiver$inlined.get((LifecycleEvent) obj);
                        anonymousClass1.label = 1;
                        if (hVar.emit(obj3, anonymousClass1) == aVar) {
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
                Object objCollect = gVar.collect(new AnonymousClass2(hVar, anonymousClass3), cVar);
                return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
            }
        }, new AnonymousClass4(null)), e0.b(sj.q(e0.e(), this.defaultDispatcher).plus(this.coroutineExceptionHandler)));
    }
}
