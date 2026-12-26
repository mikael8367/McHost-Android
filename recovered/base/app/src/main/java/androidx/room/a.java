package androidx.room;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h5.b f1539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0 f1540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f1541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f0 f1543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f1544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f1545i;
    public final Intent j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f1547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Set f1548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f1549n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final File f1550o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Callable f1551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f1552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f1553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f1554s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final g5.b f1555t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ag.h f1556u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1557v;

    public a(Context context, String str, h5.b bVar, g0 migrationContainer, List list, boolean z2, f0 f0Var, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z8, boolean z10, Set set, String str2, File file, Callable callable, List typeConverters, List autoMigrationSpecs, boolean z11, g5.b bVar2, ag.h hVar) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(migrationContainer, "migrationContainer");
        kotlin.jvm.internal.m.f(queryExecutor, "queryExecutor");
        kotlin.jvm.internal.m.f(transactionExecutor, "transactionExecutor");
        kotlin.jvm.internal.m.f(typeConverters, "typeConverters");
        kotlin.jvm.internal.m.f(autoMigrationSpecs, "autoMigrationSpecs");
        this.f1537a = context;
        this.f1538b = str;
        this.f1539c = bVar;
        this.f1540d = migrationContainer;
        this.f1541e = list;
        this.f1542f = z2;
        this.f1543g = f0Var;
        this.f1544h = queryExecutor;
        this.f1545i = transactionExecutor;
        this.j = intent;
        this.f1546k = z8;
        this.f1547l = z10;
        this.f1548m = set;
        this.f1549n = str2;
        this.f1550o = file;
        this.f1551p = callable;
        this.f1552q = typeConverters;
        this.f1553r = autoMigrationSpecs;
        this.f1554s = z11;
        this.f1555t = bVar2;
        this.f1556u = hVar;
        this.f1557v = true;
    }
}
