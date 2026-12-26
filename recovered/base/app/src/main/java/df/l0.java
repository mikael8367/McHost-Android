package df;

import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.system.OsConstants;
import cf.n5;
import com.unity3d.services.UnityAdsConstants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19988a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f19989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f19993f;

    public /* synthetic */ l0(kg.c cVar, AtomicBoolean atomicBoolean, boolean z2, int i4, ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream) {
        u0 u0Var = u0.f20196a;
        this.f19989b = cVar;
        this.f19992e = atomicBoolean;
        this.f19990c = z2;
        this.f19991d = i4;
        this.f19993f = autoCloseOutputStream;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        Object next;
        switch (this.f19988a) {
            case 0:
                kg.c cVar = this.f19989b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f19992e;
                u0 u0Var = u0.f20196a;
                boolean z2 = this.f19990c;
                int i4 = this.f19991d;
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = (ParcelFileDescriptor.AutoCloseOutputStream) this.f19993f;
                String line = (String) obj;
                kotlin.jvm.internal.m.f(line, "line");
                u0.f20202g.invoke(line);
                if (cVar != null && !atomicBoolean.get() && ((Boolean) cVar.invoke(line)).booleanValue()) {
                    atomicBoolean.set(true);
                    try {
                        Os.kill(i4, OsConstants.SIGKILL);
                    } catch (Throwable th2) {
                        n5.i(th2);
                    }
                }
                if (z2 && !atomicBoolean.get() && sg.k.e0(line, "Done (", false) && sg.k.e0(line, "For help", false)) {
                    atomicBoolean.set(true);
                    try {
                        byte[] bytes = "stop\n".getBytes(sg.a.f32172a);
                        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                        autoCloseOutputStream.write(bytes);
                        autoCloseOutputStream.flush();
                    } catch (Throwable th3) {
                        n5.i(th3);
                    }
                }
                break;
            default:
                kg.c cVar2 = this.f19989b;
                boolean z8 = this.f19990c;
                List list = (List) this.f19992e;
                int iIntValue = this.f19991d;
                xf.e eVar = (xf.e) this.f19993f;
                float fM = cf.l3.m(((Float) obj).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z8 ? 1.0f : 0.5f);
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        Float f10 = (Float) eVar.get(Integer.valueOf(((Number) next).intValue()));
                        float fAbs = Math.abs((f10 != null ? f10.floatValue() : 0.0f) - fM);
                        do {
                            Object next2 = it.next();
                            Float f11 = (Float) eVar.get(Integer.valueOf(((Number) next2).intValue()));
                            float fAbs2 = Math.abs((f11 != null ? f11.floatValue() : 0.0f) - fM);
                            if (Float.compare(fAbs, fAbs2) > 0) {
                                next = next2;
                                fAbs = fAbs2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Integer num = (Integer) next;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                cVar2.invoke(Float.valueOf(iIntValue));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ l0(kg.c cVar, boolean z2, List list, int i4, xf.e eVar) {
        this.f19989b = cVar;
        this.f19990c = z2;
        this.f19992e = list;
        this.f19991d = i4;
        this.f19993f = eVar;
    }
}
