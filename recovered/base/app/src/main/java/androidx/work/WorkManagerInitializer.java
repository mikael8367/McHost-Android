package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.m;
import l5.b;
import r5.v;
import r5.w;
import s5.p;
import s5.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1772a = v.g("WrkMgrInitializer");

    @Override // l5.b
    public final Object create(Context context) {
        v.e().a(f1772a, "Initializing WorkManager with default configuration.");
        r5.b bVar = new r5.b(new w());
        m.f(context, "context");
        synchronized (p.f32023m) {
            try {
                p pVar = p.f32021k;
                if (pVar != null && p.f32022l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (pVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (p.f32022l == null) {
                        p.f32022l = r.h(applicationContext, bVar);
                    }
                    p.f32021k = p.f32022l;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return p.d(context);
    }

    @Override // l5.b
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
