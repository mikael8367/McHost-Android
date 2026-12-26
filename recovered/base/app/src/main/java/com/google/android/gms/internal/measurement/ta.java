package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.ka1;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ta extends h6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17658a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17659b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(va vaVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks");
        this.f17659b = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean m(int i4, Parcel parcel, Parcel parcel2) {
        switch (this.f17658a) {
            case 0:
                if (i4 != 2) {
                    return false;
                }
                Status status = (Status) i6.a(parcel, Status.CREATOR);
                byte[] bArrCreateByteArray = parcel.createByteArray();
                i6.d(parcel);
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f17659b;
                if (status.e()) {
                    try {
                        x0 x0Var = x0.f17779a;
                        int i10 = n0.f17470a;
                        cf.pc.t(status, pc.v(bArrCreateByteArray, x0.f17780b), taskCompletionSource);
                    } catch (r1 e10) {
                        taskCompletionSource.setException(e10);
                    }
                } else {
                    cf.pc.t(status, null, taskCompletionSource);
                }
                return true;
            case 1:
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f17659b;
                switch (i4) {
                    case 1:
                        Status status2 = (Status) i6.a(parcel, Status.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status2, null, taskCompletionSource2);
                        break;
                    case 2:
                        Status status3 = (Status) i6.a(parcel, Status.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status3, null, taskCompletionSource2);
                        break;
                    case 3:
                        Status status4 = (Status) i6.a(parcel, Status.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status4, null, taskCompletionSource2);
                        break;
                    case 4:
                        Status status5 = (Status) i6.a(parcel, Status.CREATOR);
                        la laVar = (la) i6.a(parcel, la.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status5, laVar, taskCompletionSource2);
                        break;
                    case 5:
                        Status status6 = (Status) i6.a(parcel, Status.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status6, null, taskCompletionSource2);
                        break;
                    case 6:
                        Status status7 = (Status) i6.a(parcel, Status.CREATOR);
                        na naVar = (na) i6.a(parcel, na.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status7, naVar, taskCompletionSource2);
                        break;
                    case 7:
                        Status status8 = (Status) i6.a(parcel, Status.CREATOR);
                        ma maVar = (ma) i6.a(parcel, ma.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status8, maVar, taskCompletionSource2);
                        break;
                    case 8:
                        Status status9 = (Status) i6.a(parcel, Status.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status9, null, taskCompletionSource2);
                        break;
                    case 9:
                        Status status10 = (Status) i6.a(parcel, Status.CREATOR);
                        oa oaVar = (oa) i6.a(parcel, oa.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status10, oaVar, taskCompletionSource2);
                        break;
                    case 10:
                        Status status11 = (Status) i6.a(parcel, Status.CREATOR);
                        la laVar2 = (la) i6.a(parcel, la.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status11, laVar2, taskCompletionSource2);
                        break;
                    case 11:
                        Status status12 = (Status) i6.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        i6.d(parcel);
                        cf.pc.t(status12, null, taskCompletionSource2);
                        break;
                    case 12:
                        Status status13 = (Status) i6.a(parcel, Status.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status13, null, taskCompletionSource2);
                        break;
                    case 13:
                        Status status14 = (Status) i6.a(parcel, Status.CREATOR);
                        qa qaVar = (qa) i6.a(parcel, qa.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status14, qaVar, taskCompletionSource2);
                        break;
                    case 14:
                        Status status15 = (Status) i6.a(parcel, Status.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status15, null, taskCompletionSource2);
                        break;
                    case 15:
                        Status status16 = (Status) i6.a(parcel, Status.CREATOR);
                        i6.d(parcel);
                        cf.pc.t(status16, null, taskCompletionSource2);
                        break;
                    case 16:
                        Status status17 = (Status) i6.a(parcel, Status.CREATOR);
                        long j = parcel.readLong();
                        i6.d(parcel);
                        cf.pc.t(status17, Long.valueOf(j), taskCompletionSource2);
                        break;
                    default:
                        return false;
                }
                return true;
            default:
                if (i4 != 2) {
                    return false;
                }
                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                i6.d(parcel);
                m6 m6Var = new m6(this, bArrCreateByteArray2);
                v8.j jVar = (v8.j) this.f17659b;
                ((c6.b) jVar.f34217a).execute(new ka1(4, jVar, m6Var));
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(va vaVar, v8.j jVar) {
        super("com.google.android.gms.phenotype.internal.IFlagUpdateListener");
        this.f17659b = jVar;
    }

    public ta(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.phenotype.internal.IPhenotypeCallbacks");
        this.f17659b = taskCompletionSource;
    }
}
