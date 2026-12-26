package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class kw0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile int f9936e = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f9938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Task f9939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9940d;

    public kw0(Context context, Executor executor, Task task, boolean z2) {
        this.f9937a = context;
        this.f9938b = executor;
        this.f9939c = task;
        this.f9940d = z2;
    }

    public static kw0 a(Context context, Executor executor, boolean z2) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (z2) {
            executor.execute(new jw0(context, taskCompletionSource, 0));
        } else {
            executor.execute(new wr0(taskCompletionSource, 5));
        }
        return new kw0(context, executor, taskCompletionSource.getTask(), z2);
    }

    public void b(int i4, long j) {
        e(i4, j, null, null, null);
    }

    public void c(int i4, long j, Exception exc) {
        e(i4, j, exc, null, null);
    }

    public void d(int i4, String str) {
        e(i4, 0L, null, null, str);
    }

    public final Task e(int i4, long j, Exception exc, String str, String str2) {
        if (!this.f9940d) {
            return this.f9939c.continueWith(this.f9938b, ap0.F);
        }
        Context context = this.f9937a;
        rd rdVarZ = ud.z();
        String packageName = context.getPackageName();
        rdVarZ.c();
        ((ud) rdVarZ.f6964b).A(packageName);
        rdVarZ.c();
        ((ud) rdVarZ.f6964b).B(j);
        int i10 = f9936e;
        rdVarZ.c();
        ((ud) rdVarZ.f6964b).G(i10);
        if (exc != null) {
            Object obj = m51.f10477a;
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            rdVarZ.c();
            ((ud) rdVarZ.f6964b).C(string);
            String name = exc.getClass().getName();
            rdVarZ.c();
            ((ud) rdVarZ.f6964b).D(name);
        }
        if (str2 != null) {
            rdVarZ.c();
            ((ud) rdVarZ.f6964b).E(str2);
        }
        if (str != null) {
            rdVarZ.c();
            ((ud) rdVarZ.f6964b).F(str);
        }
        return this.f9939c.continueWith(this.f9938b, new a8.g(rdVarZ, i4, 9));
    }
}
