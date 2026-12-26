package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import h9.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import lc.c;
import lc.d;
import oc.a;
import qc.e;
import s.f0;
import sc.b;
import uc.f;
import vc.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class Trace extends d implements Parcelable, b {
    public static final Parcelable.Creator<Trace> CREATOR;
    public static final a I = a.d();
    public final List C;
    public final ArrayList D;
    public final f E;
    public final kj.d F;
    public h G;
    public h H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f18376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Trace f18377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GaugeManager f18378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f18380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f18381f;

    static {
        new ConcurrentHashMap();
        CREATOR = new g(27);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Trace(String str, f fVar, kj.d dVar, c cVar) {
        super(cVar);
        GaugeManager gaugeManager = GaugeManager.getInstance();
        this.f18376a = new WeakReference(this);
        this.f18377b = null;
        this.f18379d = str.trim();
        this.D = new ArrayList();
        this.f18380e = new ConcurrentHashMap();
        this.f18381f = new ConcurrentHashMap();
        this.F = dVar;
        this.E = fVar;
        this.C = Collections.synchronizedList(new ArrayList());
        this.f18378c = gaugeManager;
    }

    @Override // sc.b
    public final void a(sc.a aVar) {
        if (aVar == null) {
            I.f("Unable to add new SessionId to the Trace. Continuing without it.");
        } else {
            if (this.G == null || c()) {
                return;
            }
            this.C.add(aVar);
        }
    }

    public final void b(String str, String str2) {
        if (c()) {
            Locale locale = Locale.ENGLISH;
            throw new IllegalArgumentException(f0.o("Trace '", this.f18379d, "' has been stopped"));
        }
        ConcurrentHashMap concurrentHashMap = this.f18381f;
        if (concurrentHashMap.containsKey(str) || concurrentHashMap.size() < 5) {
            e.b(str, str2);
        } else {
            Locale locale2 = Locale.ENGLISH;
            throw new IllegalArgumentException("Exceeds max limit of number of attributes - 5");
        }
    }

    public final boolean c() {
        return this.H != null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void finalize() throws Throwable {
        try {
            if ((this.G != null) && !c()) {
                I.g("Trace '%s' is started but not stopped when it is destructed!", this.f18379d);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    public String getAttribute(String str) {
        return (String) this.f18381f.get(str);
    }

    public Map<String, String> getAttributes() {
        return new HashMap(this.f18381f);
    }

    public long getLongMetric(String str) {
        pc.d dVar = str != null ? (pc.d) this.f18380e.get(str.trim()) : null;
        if (dVar == null) {
            return 0L;
        }
        return dVar.f29918b.get();
    }

    public void incrementMetric(String str, long j) {
        String strC = e.c(str);
        a aVar = I;
        if (strC != null) {
            aVar.c("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, strC);
            return;
        }
        h hVar = this.G;
        String str2 = this.f18379d;
        if (hVar == null) {
            aVar.g("Cannot increment metric '%s' for trace '%s' because it's not started", str, str2);
            return;
        }
        if (c()) {
            aVar.g("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, str2);
            return;
        }
        String strTrim = str.trim();
        ConcurrentHashMap concurrentHashMap = this.f18380e;
        pc.d dVar = (pc.d) concurrentHashMap.get(strTrim);
        if (dVar == null) {
            dVar = new pc.d(strTrim);
            concurrentHashMap.put(strTrim, dVar);
        }
        AtomicLong atomicLong = dVar.f29918b;
        atomicLong.addAndGet(j);
        if (aVar.f28601b) {
            StringBuilder sbO = com.google.android.recaptcha.internal.a.o("Incrementing metric '", str, "' to ");
            sbO.append(atomicLong.get());
            sbO.append(" on trace '");
            sbO.append(str2);
            sbO.append("'");
            aVar.a(sbO.toString());
        }
    }

    public void putAttribute(String str, String str2) {
        boolean z2;
        a aVar = I;
        try {
            str = str.trim();
            str2 = str2.trim();
            b(str, str2);
            aVar.b("Setting attribute '%s' to '%s' on trace '%s'", str, str2, this.f18379d);
            z2 = true;
        } catch (Exception e10) {
            aVar.c("Can not set attribute '%s' with value '%s' (%s)", str, str2, e10.getMessage());
            z2 = false;
        }
        if (z2) {
            this.f18381f.put(str, str2);
        }
    }

    public void putMetric(String str, long j) {
        String strC = e.c(str);
        a aVar = I;
        if (strC != null) {
            aVar.c("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, strC);
            return;
        }
        h hVar = this.G;
        String str2 = this.f18379d;
        if (hVar == null) {
            aVar.g("Cannot set value for metric '%s' for trace '%s' because it's not started", str, str2);
            return;
        }
        if (c()) {
            aVar.g("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, str2);
            return;
        }
        String strTrim = str.trim();
        ConcurrentHashMap concurrentHashMap = this.f18380e;
        pc.d dVar = (pc.d) concurrentHashMap.get(strTrim);
        if (dVar == null) {
            dVar = new pc.d(strTrim);
            concurrentHashMap.put(strTrim, dVar);
        }
        dVar.f29918b.set(j);
        aVar.b("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j), str2);
    }

    public void removeAttribute(String str) {
        if (!c()) {
            this.f18381f.remove(str);
            return;
        }
        a aVar = I;
        if (aVar.f28601b) {
            aVar.f28600a.getClass();
            Log.e("FirebasePerformance", "Can't remove a attribute from a Trace that's stopped.");
        }
    }

    public void start() {
        String str;
        String str2;
        boolean zO = mc.a.e().o();
        a aVar = I;
        if (!zO) {
            aVar.a("Trace feature is disabled.");
            return;
        }
        Pattern pattern = e.f30465a;
        String str3 = this.f18379d;
        if (str3 == null) {
            str = "Trace name must not be null";
        } else if (str3.length() > 100) {
            Locale locale = Locale.US;
            str = "Trace name must not exceed 100 characters";
        } else if (str3.startsWith("_")) {
            int[] iArrE = t.f.e(6);
            int length = iArrE.length;
            int i4 = 0;
            while (true) {
                if (i4 < length) {
                    switch (iArrE[i4]) {
                        case 1:
                            str2 = "_as";
                            break;
                        case 2:
                            str2 = "_astui";
                            break;
                        case 3:
                            str2 = "_astfd";
                            break;
                        case 4:
                            str2 = "_asti";
                            break;
                        case 5:
                            str2 = "_fs";
                            break;
                        case 6:
                            str2 = "_bs";
                            break;
                        default:
                            throw null;
                    }
                    if (!str2.equals(str3)) {
                        i4++;
                    }
                } else if (!str3.startsWith("_st_")) {
                    str = "Trace name must not start with '_'";
                }
                str = null;
            }
        } else {
            str = null;
        }
        if (str != null) {
            aVar.c("Cannot start trace '%s'. Trace name is invalid.(%s)", str3, str);
            return;
        }
        if (this.G != null) {
            aVar.c("Trace '%s' has already started, should not start again!", str3);
            return;
        }
        this.F.getClass();
        this.G = new h();
        registerForAppState();
        sc.a aVarPerfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f18376a);
        a(aVarPerfSession);
        if (aVarPerfSession.f32097c) {
            this.f18378c.collectGaugeMetricOnce(aVarPerfSession.f32096b);
        }
    }

    public void stop() {
        h hVar = this.G;
        String str = this.f18379d;
        a aVar = I;
        if (hVar == null) {
            aVar.c("Trace '%s' has not been started so unable to stop!", str);
            return;
        }
        if (c()) {
            aVar.c("Trace '%s' has already stopped, should not stop again!", str);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.f18376a);
        unregisterForAppState();
        this.F.getClass();
        h hVar2 = new h();
        this.H = hVar2;
        if (this.f18377b == null) {
            ArrayList arrayList = this.D;
            if (!arrayList.isEmpty()) {
                Trace trace = (Trace) l.c.d(1, arrayList);
                if (trace.H == null) {
                    trace.H = hVar2;
                }
            }
            if (str.isEmpty()) {
                if (aVar.f28601b) {
                    aVar.f28600a.getClass();
                    Log.e("FirebasePerformance", "Trace name is empty, no log is sent to server");
                    return;
                }
                return;
            }
            this.E.c(new n6.d(this).h(), getAppState());
            if (SessionManager.getInstance().perfSession().f32097c) {
                this.f18378c.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().f32096b);
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f18377b, 0);
        parcel.writeString(this.f18379d);
        parcel.writeList(this.D);
        parcel.writeMap(this.f18380e);
        parcel.writeParcelable(this.G, 0);
        parcel.writeParcelable(this.H, 0);
        synchronized (this.C) {
            parcel.writeList(this.C);
        }
    }

    public Trace(Parcel parcel, boolean z2) {
        super(z2 ? null : c.a());
        this.f18376a = new WeakReference(this);
        this.f18377b = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.f18379d = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.D = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f18380e = concurrentHashMap;
        this.f18381f = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, pc.d.class.getClassLoader());
        this.G = (h) parcel.readParcelable(h.class.getClassLoader());
        this.H = (h) parcel.readParcelable(h.class.getClassLoader());
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.C = listSynchronizedList;
        parcel.readList(listSynchronizedList, sc.a.class.getClassLoader());
        if (z2) {
            this.E = null;
            this.F = null;
            this.f18378c = null;
        } else {
            this.E = f.O;
            this.F = new kj.d(19);
            this.f18378c = GaugeManager.getInstance();
        }
    }
}
