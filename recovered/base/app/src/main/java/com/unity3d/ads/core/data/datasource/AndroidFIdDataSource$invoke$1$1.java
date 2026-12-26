package com.unity3d.ads.core.data.datasource;

import ag.c;
import ag.j;
import cf.hj;
import cf.n5;
import cg.e;
import cg.i;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.internal.m;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1", f = "AndroidFIdDataSource.kt", l = {19}, m = "invokeSuspend")
public final class AndroidFIdDataSource$invoke$1$1 extends i implements kg.e {
    final /* synthetic */ Task<String> $task;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidFIdDataSource$invoke$1$1(Task<String> task, c cVar) {
        super(2, cVar);
        this.$task = task;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new AndroidFIdDataSource$invoke$1$1(this.$task, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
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
        Task<String> task = this.$task;
        this.L$0 = task;
        this.label = 1;
        final j jVar = new j(hj.l(this));
        final kg.c cVar = new kg.c() { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1$1$1
            @Override // kg.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((String) obj2);
                return r.f34459a;
            }

            public final void invoke(String str) {
                jVar.resumeWith(str);
            }
        };
        task.addOnSuccessListener(new OnSuccessListener(cVar) { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$sam$com_google_android_gms_tasks_OnSuccessListener$0
            private final /* synthetic */ kg.c function;

            {
                m.f(cVar, "function");
                this.function = cVar;
            }

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final /* synthetic */ void onSuccess(Object obj2) {
                this.function.invoke(obj2);
            }
        });
        task.addOnFailureListener(new OnFailureListener() { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1$1$2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception it) {
                m.f(it, "it");
                jVar.resumeWith(n5.i(it));
            }
        });
        Object objA = jVar.a();
        return objA == aVar ? aVar : objA;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, c cVar) {
        return ((AndroidFIdDataSource$invoke$1$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
