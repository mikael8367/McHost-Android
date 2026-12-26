package qc;

import java.util.Iterator;
import java.util.Map;
import wc.r0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oc.a f30463d = oc.a.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r0 f30464c;

    public d(r0 r0Var) {
        this.f30464c = r0Var;
    }

    public static boolean d(r0 r0Var, int i4) {
        if (r0Var != null) {
            oc.a aVar = f30463d;
            if (i4 > 1) {
                aVar.f("Exceed MAX_SUBTRACE_DEEP:1");
                return false;
            }
            for (Map.Entry entry : r0Var.s().entrySet()) {
                String str = (String) entry.getKey();
                if (str != null) {
                    String strTrim = str.trim();
                    if (strTrim.isEmpty()) {
                        aVar.f("counterId is empty");
                    } else if (strTrim.length() > 100) {
                        aVar.f("counterId exceeded max length 100");
                    } else if (((Long) entry.getValue()) == null) {
                        aVar.f("invalid CounterValue:" + entry.getValue());
                        return false;
                    }
                }
                aVar.f("invalid CounterId:" + ((String) entry.getKey()));
                return false;
            }
            Iterator<E> it = r0Var.x().iterator();
            while (it.hasNext()) {
                if (!d((r0) it.next(), i4 + 1)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean e(r0 r0Var, int i4) {
        Long l10;
        oc.a aVar = f30463d;
        if (r0Var == null) {
            aVar.f("TraceMetric is null");
            return false;
        }
        if (i4 > 1) {
            aVar.f("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        String name = r0Var.getName();
        if (name != null) {
            String strTrim = name.trim();
            if (!strTrim.isEmpty() && strTrim.length() <= 100) {
                if (r0Var.v() <= 0) {
                    aVar.f("invalid TraceDuration:" + r0Var.v());
                    return false;
                }
                if (!r0Var.y()) {
                    aVar.f("clientStartTimeUs is null.");
                    return false;
                }
                if (r0Var.getName().startsWith("_st_") && ((l10 = (Long) r0Var.s().get("_fr_tot")) == null || l10.compareTo((Long) 0L) <= 0)) {
                    aVar.f("non-positive totalFrames in screen trace " + r0Var.getName());
                    return false;
                }
                Iterator<E> it = r0Var.x().iterator();
                while (it.hasNext()) {
                    if (!e((r0) it.next(), i4 + 1)) {
                        return false;
                    }
                }
                for (Map.Entry entry : r0Var.t().entrySet()) {
                    try {
                        e.b((String) entry.getKey(), (String) entry.getValue());
                    } catch (IllegalArgumentException e10) {
                        aVar.f(e10.getLocalizedMessage());
                        return false;
                    }
                }
                return true;
            }
        }
        aVar.f("invalid TraceId:" + r0Var.getName());
        return false;
    }

    @Override // qc.e
    public final boolean a() {
        r0 r0Var = this.f30464c;
        boolean zE = e(r0Var, 0);
        oc.a aVar = f30463d;
        if (!zE) {
            aVar.f("Invalid Trace:" + r0Var.getName());
            return false;
        }
        if (r0Var.r() <= 0) {
            Iterator<E> it = r0Var.x().iterator();
            while (it.hasNext()) {
                if (((r0) it.next()).r() > 0) {
                }
            }
            return true;
        }
        if (d(r0Var, 0)) {
            return true;
        }
        aVar.f("Invalid Counters for Trace:" + r0Var.getName());
        return false;
    }
}
