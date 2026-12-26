package com.google.android.gms.internal.ads;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q41 extends kotlin.jvm.internal.k implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q41 f11894a = new q41(2, r41.class, "lockWithoutOwner", "lockWithoutOwner(Lkotlinx/coroutines/sync/Mutex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);

    @Override // kg.e
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((Mutex) obj).I((ag.c) obj2);
    }
}
