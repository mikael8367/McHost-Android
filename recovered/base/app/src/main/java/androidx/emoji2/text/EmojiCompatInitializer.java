package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.p;
import b4.j;
import b4.k;
import b4.n;
import b4.v;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import l5.a;
import l5.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // l5.b
    public final Object create(Context context) {
        Object objB;
        v vVar = new v(new n(context, 0));
        vVar.f2001b = 1;
        if (j.f1959k == null) {
            synchronized (j.j) {
                try {
                    if (j.f1959k == null) {
                        j.f1959k = new j(vVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        a aVarC = a.c(context);
        aVarC.getClass();
        synchronized (a.f26540e) {
            try {
                objB = aVarC.f26541a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        p lifecycle = ((androidx.lifecycle.v) objB).getLifecycle();
        lifecycle.a(new k(this, lifecycle));
        return Boolean.TRUE;
    }

    @Override // l5.b
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
