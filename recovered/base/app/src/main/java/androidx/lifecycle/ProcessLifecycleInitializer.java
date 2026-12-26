package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements l5.b {
    @Override // l5.b
    public final Object create(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        l5.a aVarC = l5.a.c(context);
        kotlin.jvm.internal.m.e(aVarC, "getInstance(context)");
        if (!aVarC.f26542b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!s.f1500a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.m.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new r());
        }
        k0 k0Var = k0.E;
        k0Var.getClass();
        k0Var.f1469e = new Handler();
        k0Var.f1470f.f(n.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        kotlin.jvm.internal.m.d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new j0(k0Var));
        return k0Var;
    }

    @Override // l5.b
    public final List dependencies() {
        return wf.t.f35060a;
    }
}
