package com.unity3d.services.core.extensions;

import bg.a;
import cf.n5;
import cg.e;
import cg.i;
import dh.b;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kg.c;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.sync.Mutex;
import ug.c0;
import ug.e0;
import ug.h0;
import vf.h;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CoroutineExtensionsKt {
    private static final LinkedHashMap<Object, h0> deferreds = new LinkedHashMap<Object, h0>() { // from class: com.unity3d.services.core.extensions.CoroutineExtensionsKt$deferreds$1
        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof h0) {
                return containsValue((h0) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<Object, h0>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<Object, h0>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Object> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<h0> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Object> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (obj != null && (obj2 instanceof h0)) {
                return remove(obj, (h0) obj2);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Object, h0> eldest) {
            m.f(eldest, "eldest");
            return size() > 100;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<h0> values() {
            return getValues();
        }

        public /* bridge */ boolean containsValue(h0 h0Var) {
            return super.containsValue((Object) h0Var);
        }

        public /* bridge */ boolean remove(Object obj, h0 h0Var) {
            return super.remove(obj, (Object) h0Var);
        }
    };
    private static final Mutex mutex = new b();

    /* JADX INFO: renamed from: com.unity3d.services.core.extensions.CoroutineExtensionsKt$memoize$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt$memoize$2", f = "CoroutineExtensions.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE, 45}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        final /* synthetic */ c $action;
        final /* synthetic */ Object $key;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object obj, c cVar, ag.c cVar2) {
            super(2, cVar2);
            this.$key = obj;
            this.$action = cVar;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$key, this.$action, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            c0 c0Var;
            Mutex mutex;
            c cVar;
            Object obj2;
            a aVar = a.f2840a;
            int i4 = this.label;
            try {
                if (i4 == 0) {
                    n5.y(obj);
                    c0Var = (c0) this.L$0;
                    mutex = CoroutineExtensionsKt.getMutex();
                    Object obj3 = this.$key;
                    cVar = this.$action;
                    this.L$0 = c0Var;
                    this.L$1 = mutex;
                    this.L$2 = obj3;
                    this.L$3 = cVar;
                    this.label = 1;
                    if (mutex.I(this) != aVar) {
                        obj2 = obj3;
                    }
                }
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                cVar = (c) this.L$3;
                obj2 = this.L$2;
                mutex = (Mutex) this.L$1;
                c0Var = (c0) this.L$0;
                n5.y(obj);
                LinkedHashMap<Object, h0> deferreds = CoroutineExtensionsKt.getDeferreds();
                h0 h0VarG = deferreds.get(obj2);
                if (h0VarG == null) {
                    h0VarG = e0.g(c0Var, null, new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(cVar, null), 3);
                    deferreds.put(obj2, h0VarG);
                }
                h0 h0Var = h0VarG;
                mutex.Q(null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                Object objAwait = h0Var.await(this);
                return objAwait == aVar ? aVar : objAwait;
            } catch (Throwable th2) {
                mutex.Q(null);
                throw th2;
            }
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            c0 c0Var = (c0) this.L$0;
            Mutex mutex = CoroutineExtensionsKt.getMutex();
            Object obj2 = this.$key;
            c cVar = this.$action;
            mutex.I(this);
            try {
                LinkedHashMap<Object, h0> deferreds = CoroutineExtensionsKt.getDeferreds();
                h0 h0VarG = deferreds.get(obj2);
                if (h0VarG == null) {
                    h0VarG = e0.g(c0Var, null, new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(cVar, null), 3);
                    deferreds.put(obj2, h0VarG);
                }
                return h0VarG.await(this);
            } finally {
                mutex.Q(null);
            }
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.extensions.CoroutineExtensionsKt$runReturnSuspendCatching$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt", f = "CoroutineExtensions.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE}, m = "runReturnSuspendCatching")
    public static final class AnonymousClass1<R> extends cg.c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objRunReturnSuspendCatching = CoroutineExtensionsKt.runReturnSuspendCatching(null, this);
            return objRunReturnSuspendCatching == a.f2840a ? objRunReturnSuspendCatching : new vf.i(objRunReturnSuspendCatching);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.extensions.CoroutineExtensionsKt$runSuspendCatching$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt", f = "CoroutineExtensions.kt", l = {15}, m = "runSuspendCatching")
    public static final class C01341<R> extends cg.c {
        int label;
        /* synthetic */ Object result;

        public C01341(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objRunSuspendCatching = CoroutineExtensionsKt.runSuspendCatching(null, this);
            return objRunSuspendCatching == a.f2840a ? objRunSuspendCatching : new vf.i(objRunSuspendCatching);
        }
    }

    public static final LinkedHashMap<Object, h0> getDeferreds() {
        return deferreds;
    }

    public static final Mutex getMutex() {
        return mutex;
    }

    public static final <T> Object memoize(Object obj, c cVar, ag.c cVar2) {
        return e0.m(new AnonymousClass2(obj, cVar, null), cVar2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <R> Object runReturnSuspendCatching(c cVar, ag.c cVar2) {
        AnonymousClass1 anonymousClass1;
        Throwable thB;
        if (cVar2 instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar2;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar2);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar2);
        }
        Object objI = anonymousClass1.result;
        Object obj = a.f2840a;
        int i10 = anonymousClass1.label;
        try {
            if (i10 == 0) {
                n5.y(objI);
                anonymousClass1.label = 1;
                objI = cVar.invoke(anonymousClass1);
                if (objI == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objI);
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        return ((objI instanceof h) && (thB = vf.i.b(objI)) != null) ? n5.i(thB) : objI;
    }

    private static final <R> Object runReturnSuspendCatching$$forInline(c cVar, ag.c cVar2) {
        Object objI;
        Throwable thB;
        try {
            objI = cVar.invoke(cVar2);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        return ((objI instanceof h) && (thB = vf.i.b(objI)) != null) ? n5.i(thB) : objI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <R> Object runSuspendCatching(c cVar, ag.c cVar2) {
        C01341 c01341;
        if (cVar2 instanceof C01341) {
            c01341 = (C01341) cVar2;
            int i4 = c01341.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c01341.label = i4 - Integer.MIN_VALUE;
            } else {
                c01341 = new C01341(cVar2);
            }
        } else {
            c01341 = new C01341(cVar2);
        }
        Object obj = c01341.result;
        Object obj2 = a.f2840a;
        int i10 = c01341.label;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return obj;
            }
            n5.y(obj);
            c01341.label = 1;
            Object objInvoke = cVar.invoke(c01341);
            return objInvoke == obj2 ? obj2 : objInvoke;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th2) {
            return n5.i(th2);
        }
    }

    private static final <R> Object runSuspendCatching$$forInline(c cVar, ag.c cVar2) {
        try {
            return cVar.invoke(cVar2);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th2) {
            return n5.i(th2);
        }
    }
}
