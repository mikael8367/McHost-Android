package sc;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import mc.p;
import mc.s;
import q8.d;
import vc.h;
import wc.j0;
import wc.k0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new d(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f32096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32097c;

    public a(String str, kj.d dVar) {
        this.f32097c = false;
        this.f32095a = str;
        this.f32096b = new h();
    }

    public static k0[] b(List list) {
        if (list.isEmpty()) {
            return null;
        }
        k0[] k0VarArr = new k0[list.size()];
        k0 k0VarA = ((a) list.get(0)).a();
        boolean z2 = false;
        for (int i4 = 1; i4 < list.size(); i4++) {
            k0 k0VarA2 = ((a) list.get(i4)).a();
            if (z2 || !((a) list.get(i4)).f32097c) {
                k0VarArr[i4] = k0VarA2;
            } else {
                k0VarArr[0] = k0VarA2;
                k0VarArr[i4] = k0VarA;
                z2 = true;
            }
        }
        if (!z2) {
            k0VarArr[0] = k0VarA;
        }
        return k0VarArr;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x0090  */
    /* JADX WARN: Code duplicated, block: B:25:0x009a  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    public static a c(String str) {
        boolean z2;
        s sVar;
        vc.d dVar;
        vc.d dVarB;
        double dDoubleValue;
        a aVar = new a(str.replace("-", ""), new kj.d(19));
        mc.a aVarE = mc.a.e();
        if (aVarE.o()) {
            double dRandom = Math.random();
            synchronized (s.class) {
                try {
                    if (s.f28161h == null) {
                        s.f28161h = new s();
                    }
                    sVar = s.f28161h;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            vc.d dVarI = aVarE.i(sVar);
            if (dVarI.b()) {
                dDoubleValue = ((Double) dVarI.a()).doubleValue() / 100.0d;
                if (!mc.a.p(dDoubleValue)) {
                    dVar = aVarE.f28141a.getDouble("fpr_vc_session_sampling_rate");
                    if (dVar.b() || !mc.a.p(((Double) dVar.a()).doubleValue())) {
                        dVarB = aVarE.b(sVar);
                        if (!dVarB.b() && mc.a.p(((Double) dVarB.a()).doubleValue())) {
                            dDoubleValue = ((Double) dVarB.a()).doubleValue();
                        } else if (aVarE.f28141a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else {
                        aVarE.f28143c.e("com.google.firebase.perf.SessionSamplingRate", ((Double) dVar.a()).doubleValue());
                        dDoubleValue = ((Double) dVar.a()).doubleValue();
                    }
                }
            } else {
                dVar = aVarE.f28141a.getDouble("fpr_vc_session_sampling_rate");
                if (dVar.b()) {
                    dVarB = aVarE.b(sVar);
                    if (!dVarB.b()) {
                        if (aVarE.f28141a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else if (aVarE.f28141a.isLastFetchFailed()) {
                        dDoubleValue = 1.0E-5d;
                    } else {
                        dDoubleValue = 0.01d;
                    }
                } else {
                    dVarB = aVarE.b(sVar);
                    if (!dVarB.b()) {
                        if (aVarE.f28141a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else if (aVarE.f28141a.isLastFetchFailed()) {
                        dDoubleValue = 1.0E-5d;
                    } else {
                        dDoubleValue = 0.01d;
                    }
                }
            }
            if (dRandom < dDoubleValue) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        aVar.f32097c = z2;
        return aVar;
    }

    public final k0 a() {
        j0 j0VarL = k0.l();
        j0VarL.i(this.f32095a);
        if (this.f32097c) {
            j0VarL.h();
        }
        return (k0) j0VarL.build();
    }

    public final boolean d() {
        p pVar;
        long jLongValue;
        long minutes = TimeUnit.MICROSECONDS.toMinutes(this.f32096b.b());
        mc.a aVarE = mc.a.e();
        aVarE.getClass();
        synchronized (p.class) {
            try {
                if (p.f28158h == null) {
                    p.f28158h = new p();
                }
                pVar = p.f28158h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        vc.d dVarJ = aVarE.j(pVar);
        if (!dVarJ.b() || ((Long) dVarJ.a()).longValue() <= 0) {
            vc.d dVar = aVarE.f28141a.getLong("fpr_session_max_duration_min");
            if (!dVar.b() || ((Long) dVar.a()).longValue() <= 0) {
                vc.d dVarC = aVarE.c(pVar);
                jLongValue = (!dVarC.b() || ((Long) dVarC.a()).longValue() <= 0) ? 240L : ((Long) dVarC.a()).longValue();
            } else {
                aVarE.f28143c.d(((Long) dVar.a()).longValue(), "com.google.firebase.perf.SessionsMaxDurationMinutes");
                jLongValue = ((Long) dVar.a()).longValue();
            }
        } else {
            jLongValue = ((Long) dVarJ.a()).longValue();
        }
        return minutes > jLongValue;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f32095a);
        parcel.writeByte(this.f32097c ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f32096b, 0);
    }

    public a(Parcel parcel) {
        this.f32097c = false;
        this.f32095a = parcel.readString();
        this.f32097c = parcel.readByte() != 0;
        this.f32096b = (h) parcel.readParcelable(h.class.getClassLoader());
    }
}
