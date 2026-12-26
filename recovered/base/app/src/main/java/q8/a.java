package q8;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.h0;
import com.google.android.gms.common.api.internal.l;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import kj.e;
import r8.g;
import r8.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends i {
    public static int H = 1;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Task d() {
        BasePendingResult basePendingResult;
        boolean z2 = e() == 3;
        h.f31510a.f("Signing out", new Object[0]);
        h.b(this.f5954a);
        s sVar = this.E;
        if (z2) {
            l lVar = new l(sVar);
            lVar.s(Status.f5936e);
            basePendingResult = lVar;
        } else {
            g gVar = new g(sVar, 0);
            sVar.a(gVar);
            basePendingResult = gVar;
        }
        e eVar = new e(19);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.o(new h0(basePendingResult, taskCompletionSource, eVar));
        return taskCompletionSource.getTask();
    }

    public final synchronized int e() {
        int i4;
        try {
            i4 = H;
            if (i4 == 1) {
                Context context = this.f5954a;
                v8.e eVar = v8.e.f34207e;
                int iD = eVar.d(context, 12451000);
                if (iD == 0) {
                    i4 = 4;
                    H = 4;
                } else if (eVar.b(iD, context, null) != null || f9.d.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                    i4 = 2;
                    H = 2;
                } else {
                    i4 = 3;
                    H = 3;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return i4;
    }
}
