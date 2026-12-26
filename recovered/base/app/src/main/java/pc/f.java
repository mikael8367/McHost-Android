package pc;

import b4.l;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import io.github.ladysnake.pal.AbilitySource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;
import rc.h;
import wc.c0;
import wc.k0;
import wc.w;
import wc.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends lc.d implements sc.b {
    public static final oc.a D = oc.a.d();
    public boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f29922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GaugeManager f29923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final uc.f f29924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f29925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f29926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f29927f;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(uc.f fVar) {
        lc.c cVarA = lc.c.a();
        GaugeManager gaugeManager = GaugeManager.getInstance();
        super(cVarA);
        this.f29925d = c0.M();
        this.f29926e = new WeakReference(this);
        this.f29924c = fVar;
        this.f29923b = gaugeManager;
        this.f29922a = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }

    @Override // sc.b
    public final void a(sc.a aVar) {
        if (aVar == null) {
            D.f("Unable to add new SessionId to the Network Trace. Continuing without it.");
            return;
        }
        w wVar = this.f29925d;
        if (!wVar.l() || wVar.n()) {
            return;
        }
        this.f29922a.add(aVar);
    }

    public final void b() {
        List listUnmodifiableList;
        SessionManager.getInstance().unregisterForSessionUpdates(this.f29926e);
        unregisterForAppState();
        synchronized (this.f29922a) {
            try {
                ArrayList arrayList = new ArrayList();
                for (sc.a aVar : this.f29922a) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        k0[] k0VarArrB = sc.a.b(listUnmodifiableList);
        if (k0VarArrB != null) {
            this.f29925d.h(Arrays.asList(k0VarArrB));
        }
        c0 c0Var = (c0) this.f29925d.build();
        String str = this.f29927f;
        if (str == null) {
            Pattern pattern = h.f31580a;
        } else if (h.f31580a.matcher(str).matches()) {
            D.a("Dropping network request from a 'User-Agent' that is not allowed");
            return;
        }
        if (this.C) {
            return;
        }
        uc.f fVar = this.f29924c;
        fVar.E.execute(new l(13, fVar, c0Var, getAppState()));
        this.C = true;
    }

    public final void c(String str) {
        z zVar;
        if (str != null) {
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "OPTIONS":
                    zVar = z.OPTIONS;
                    break;
                case "GET":
                    zVar = z.GET;
                    break;
                case "PUT":
                    zVar = z.PUT;
                    break;
                case "HEAD":
                    zVar = z.HEAD;
                    break;
                case "POST":
                    zVar = z.POST;
                    break;
                case "PATCH":
                    zVar = z.PATCH;
                    break;
                case "TRACE":
                    zVar = z.TRACE;
                    break;
                case "CONNECT":
                    zVar = z.CONNECT;
                    break;
                case "DELETE":
                    zVar = z.DELETE;
                    break;
                default:
                    zVar = z.HTTP_METHOD_UNKNOWN;
                    break;
            }
            this.f29925d.p(zVar);
        }
    }

    public final void d(int i4) {
        this.f29925d.q(i4);
    }

    public final void e(long j) {
        this.f29925d.s(j);
    }

    public final void f(long j) {
        sc.a aVarPerfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f29926e);
        this.f29925d.o(j);
        a(aVarPerfSession);
        if (aVarPerfSession.f32097c) {
            this.f29923b.collectGaugeMetricOnce(aVarPerfSession.f32096b);
        }
    }

    public final void g(String str) {
        w wVar = this.f29925d;
        if (str == null) {
            wVar.i();
            return;
        }
        if (str.length() <= 128) {
            for (int i4 = 0; i4 < str.length(); i4++) {
                char cCharAt = str.charAt(i4);
                if (cCharAt > 31 && cCharAt <= 127) {
                }
            }
            wVar.t(str);
            return;
        }
        D.f("The content type of the response is not a valid content-type:".concat(str));
    }

    public final void h(long j) {
        this.f29925d.u(j);
    }

    public final void i(long j) {
        this.f29925d.w(j);
        if (SessionManager.getInstance().perfSession().f32097c) {
            this.f29923b.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().f32096b);
        }
    }

    public final void j(String str) {
        HttpUrl httpUrlE;
        int iLastIndexOf;
        if (str != null) {
            HttpUrl.Companion companion = HttpUrl.f28952k;
            companion.getClass();
            HttpUrl httpUrlE2 = HttpUrl.Companion.e(str);
            if (httpUrlE2 != null) {
                HttpUrl.Builder builderF = httpUrlE2.f();
                builderF.f28965b = HttpUrl.Companion.a(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
                builderF.f28966c = HttpUrl.Companion.a(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
                builderF.f28970g = null;
                builderF.f28971h = null;
                str = builderF.toString();
            }
            if (str.length() > 2000) {
                str = (str.charAt(AbilitySource.FREE) != '/' && (httpUrlE = HttpUrl.Companion.e(str)) != null && httpUrlE.b().lastIndexOf(47) >= 0 && (iLastIndexOf = str.lastIndexOf(47, 1999)) >= 0) ? str.substring(0, iLastIndexOf) : str.substring(0, AbilitySource.FREE);
            }
            this.f29925d.y(str);
        }
    }
}
