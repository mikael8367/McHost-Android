package com.google.firebase.concurrent;

import a6.o;
import bb.b;
import bb.f;
import bb.p;
import bb.u;
import cf.ii;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import xa.a;
import xa.c;
import xa.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f18345a = new p(new f(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f18346b = new p(new f(3));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f18347c = new p(new f(4));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f18348d = new p(new f(5));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        u uVar = new u(a.class, ScheduledExecutorService.class);
        u[] uVarArr = {new u(a.class, ExecutorService.class), new u(a.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(uVar);
        for (u uVar2 : uVarArr) {
            ii.e(uVar2, "Null interface");
        }
        Collections.addAll(hashSet, uVarArr);
        b bVar = new b(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new o(2), hashSet3);
        u uVar3 = new u(xa.b.class, ScheduledExecutorService.class);
        u[] uVarArr2 = {new u(xa.b.class, ExecutorService.class), new u(xa.b.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(uVar3);
        for (u uVar4 : uVarArr2) {
            ii.e(uVar4, "Null interface");
        }
        Collections.addAll(hashSet4, uVarArr2);
        b bVar2 = new b(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new o(3), hashSet6);
        u uVar5 = new u(c.class, ScheduledExecutorService.class);
        u[] uVarArr3 = {new u(c.class, ExecutorService.class), new u(c.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(uVar5);
        for (u uVar6 : uVarArr3) {
            ii.e(uVar6, "Null interface");
        }
        Collections.addAll(hashSet7, uVarArr3);
        b bVar3 = new b(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new o(4), hashSet9);
        bb.a aVarA = b.a(new u(d.class, Executor.class));
        aVarA.C = new o(5);
        return Arrays.asList(bVar, bVar2, bVar3, aVarA.b());
    }
}
