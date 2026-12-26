package com.unity3d.ads.core.data.datasource;

import ag.c;
import cf.n5;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import kg.f;
import kotlin.jvm.internal.m;
import vf.r;
import xg.h;
import xg.k;
import xg.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class UniversalRequestDataSource {
    private final UniversalRequestDataStoreProvider universalRequestStoreProvider;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$get$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$get$2", f = "UniversalRequestDataSource.kt", l = {15}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements f {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass2(c cVar) {
            super(3, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                h hVar = (h) this.L$0;
                Throwable th2 = (Throwable) this.L$1;
                if (!(th2 instanceof w3.b)) {
                    throw th2;
                }
                UniversalRequestStoreOuterClass.UniversalRequestStore defaultInstance = UniversalRequestStoreOuterClass.UniversalRequestStore.getDefaultInstance();
                m.e(defaultInstance, "getDefaultInstance(...)");
                this.L$0 = null;
                this.label = 1;
                if (hVar.emit(defaultInstance, this) == aVar) {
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

        @Override // kg.f
        public final Object invoke(h hVar, Throwable th2, c cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar);
            anonymousClass2.L$0 = hVar;
            anonymousClass2.L$1 = th2;
            return anonymousClass2.invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$remove$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$remove$2", f = "UniversalRequestDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class C00412 extends i implements kg.e {
        final /* synthetic */ String $key;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00412(String str, c cVar) {
            super(2, cVar);
            this.$key = str;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            C00412 c00412 = new C00412(this.$key, cVar);
            c00412.L$0 = obj;
            return c00412;
        }

        @Override // kg.e
        public final Object invoke(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, c cVar) {
            return ((C00412) create(universalRequestStore, cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            UniversalRequestStoreOuterClass.UniversalRequestStore.Builder builder = ((UniversalRequestStoreOuterClass.UniversalRequestStore) this.L$0).toBuilder();
            builder.removeUniversalRequestMap(this.$key);
            UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStoreBuild = builder.build();
            m.e(universalRequestStoreBuild, "build(...)");
            return universalRequestStoreBuild;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$set$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$set$2", f = "UniversalRequestDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class C00422 extends i implements kg.e {
        final /* synthetic */ ByteString $data;
        final /* synthetic */ String $key;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00422(String str, ByteString byteString, c cVar) {
            super(2, cVar);
            this.$key = str;
            this.$data = byteString;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            C00422 c00422 = new C00422(this.$key, this.$data, cVar);
            c00422.L$0 = obj;
            return c00422;
        }

        @Override // kg.e
        public final Object invoke(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, c cVar) {
            return ((C00422) create(universalRequestStore, cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            UniversalRequestStoreOuterClass.UniversalRequestStore.Builder builder = ((UniversalRequestStoreOuterClass.UniversalRequestStore) this.L$0).toBuilder();
            builder.putUniversalRequestMap(this.$key, this.$data);
            UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStoreBuild = builder.build();
            m.e(universalRequestStoreBuild, "build(...)");
            return universalRequestStoreBuild;
        }
    }

    public UniversalRequestDataSource(UniversalRequestDataStoreProvider universalRequestStoreProvider) {
        m.f(universalRequestStoreProvider, "universalRequestStoreProvider");
        this.universalRequestStoreProvider = universalRequestStoreProvider;
    }

    public final Object get(c cVar) {
        return k.o(new p(this.universalRequestStoreProvider.invoke().getData(), new AnonymousClass2(null)), cVar);
    }

    public final Object remove(String str, c cVar) {
        Object objA = this.universalRequestStoreProvider.invoke().a(new C00412(str, null), cVar);
        return objA == bg.a.f2840a ? objA : r.f34459a;
    }

    public final Object set(String str, ByteString byteString, c cVar) {
        Object objA = this.universalRequestStoreProvider.invoke().a(new C00422(str, byteString, null), cVar);
        return objA == bg.a.f2840a ? objA : r.f34459a;
    }
}
