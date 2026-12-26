package a6;

import android.net.NetworkRequest;
import android.os.Build;
import androidx.room.m0;
import androidx.room.w0;
import cf.hj;
import cf.jg;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends w0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(m0 m0Var, int i4) {
        super(m0Var);
        this.f188d = i4;
    }

    @Override // androidx.room.w0
    public final String b() {
        switch (this.f188d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public final void d(h5.f fVar, Object obj) throws IOException {
        int i4;
        int i10;
        int[] iArrM0;
        int[] iArrM1;
        byte[] byteArray;
        byte[] byteArray2;
        int i11 = 3;
        switch (this.f188d) {
            case 0:
                a aVar = (a) obj;
                fVar.o(1, aVar.f186a);
                fVar.o(2, aVar.f187b);
                return;
            case 1:
                d dVar = (d) obj;
                fVar.o(1, dVar.f189a);
                fVar.e(2, dVar.f190b.longValue());
                return;
            case 2:
                g gVar = (g) obj;
                fVar.o(1, gVar.f191a);
                fVar.e(2, gVar.f192b);
                fVar.e(3, gVar.f193c);
                return;
            case 3:
                k kVar = (k) obj;
                fVar.o(1, kVar.f197a);
                fVar.o(2, kVar.f198b);
                return;
            case 4:
                m mVar = (m) obj;
                fVar.o(1, mVar.f199a);
                r5.i iVar = mVar.f200b;
                r5.i iVar2 = r5.i.f31461b;
                fVar.H(2, hj.u(iVar));
                return;
            case 5:
                r rVar = (r) obj;
                fVar.o(1, rVar.f222a);
                fVar.e(2, jg.B(rVar.f223b));
                fVar.o(3, rVar.f224c);
                fVar.o(4, rVar.f225d);
                r5.i iVar3 = rVar.f226e;
                r5.i iVar4 = r5.i.f31461b;
                fVar.H(5, hj.u(iVar3));
                fVar.H(6, hj.u(rVar.f227f));
                fVar.e(7, rVar.f228g);
                fVar.e(8, rVar.f229h);
                fVar.e(9, rVar.f230i);
                fVar.e(10, rVar.f231k);
                int i12 = rVar.f232l;
                com.google.android.recaptcha.internal.a.r(i12, "backoffPolicy");
                int iD = t.f.d(i12);
                if (iD == 0) {
                    i4 = 0;
                } else {
                    if (iD != 1) {
                        throw new bb.m(false);
                    }
                    i4 = 1;
                }
                fVar.e(11, i4);
                fVar.e(12, rVar.f233m);
                fVar.e(13, rVar.f234n);
                fVar.e(14, rVar.f235o);
                fVar.e(15, rVar.f236p);
                fVar.e(16, rVar.f237q ? 1L : 0L);
                int i13 = rVar.f238r;
                com.google.android.recaptcha.internal.a.r(i13, "policy");
                int iD2 = t.f.d(i13);
                if (iD2 == 0) {
                    i10 = 0;
                } else {
                    if (iD2 != 1) {
                        throw new bb.m(false);
                    }
                    i10 = 1;
                }
                fVar.e(17, i10);
                fVar.e(18, rVar.f239s);
                fVar.e(19, rVar.f240t);
                fVar.e(20, rVar.f241u);
                fVar.e(21, rVar.f242v);
                fVar.e(22, rVar.f243w);
                String str = rVar.f244x;
                if (str == null) {
                    fVar.f(23);
                } else {
                    fVar.o(23, str);
                }
                r5.e eVar = rVar.j;
                int i14 = eVar.f31425a;
                com.google.android.recaptcha.internal.a.r(i14, "networkType");
                int iD3 = t.f.d(i14);
                if (iD3 == 0) {
                    i11 = 0;
                } else if (iD3 == 1) {
                    i11 = 1;
                } else if (iD3 == 2) {
                    i11 = 2;
                } else if (iD3 != 3) {
                    if (iD3 == 4) {
                        i11 = 4;
                    } else {
                        if (Build.VERSION.SDK_INT < 30 || i14 != 6) {
                            throw new IllegalArgumentException("Could not convert " + l.c.A(i14) + " to int");
                        }
                        i11 = 5;
                    }
                }
                fVar.e(24, i11);
                b6.f requestCompat = eVar.f31426b;
                kotlin.jvm.internal.m.f(requestCompat, "requestCompat");
                int i15 = Build.VERSION.SDK_INT;
                if (i15 < 28) {
                    byteArray = new byte[0];
                } else {
                    NetworkRequest networkRequest = (NetworkRequest) requestCompat.f2146a;
                    if (networkRequest == null) {
                        byteArray = new byte[0];
                    } else {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                            try {
                                if (i15 >= 31) {
                                    iArrM0 = networkRequest.getTransportTypes();
                                    kotlin.jvm.internal.m.e(iArrM0, "request.transportTypes");
                                } else {
                                    int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
                                    ArrayList arrayList = new ArrayList();
                                    for (int i16 = 0; i16 < 10; i16++) {
                                        int i17 = iArr[i16];
                                        if (networkRequest.hasTransport(i17)) {
                                            arrayList.add(Integer.valueOf(i17));
                                        }
                                    }
                                    iArrM0 = wf.m.M0(arrayList);
                                }
                                if (Build.VERSION.SDK_INT >= 31) {
                                    iArrM1 = networkRequest.getCapabilities();
                                    kotlin.jvm.internal.m.e(iArrM1, "request.capabilities");
                                } else {
                                    int[] iArr2 = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
                                    ArrayList arrayList2 = new ArrayList();
                                    for (int i18 = 0; i18 < 30; i18++) {
                                        int i19 = iArr2[i18];
                                        if (networkRequest.hasCapability(i19)) {
                                            arrayList2.add(Integer.valueOf(i19));
                                        }
                                    }
                                    iArrM1 = wf.m.M0(arrayList2);
                                }
                                objectOutputStream.writeInt(iArrM0.length);
                                for (int i20 : iArrM0) {
                                    objectOutputStream.writeInt(i20);
                                }
                                objectOutputStream.writeInt(iArrM1.length);
                                for (int i21 : iArrM1) {
                                    objectOutputStream.writeInt(i21);
                                }
                                objectOutputStream.close();
                                byteArrayOutputStream.close();
                                byteArray = byteArrayOutputStream.toByteArray();
                                kotlin.jvm.internal.m.e(byteArray, "outputStream.toByteArray()");
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    v6.a.e(objectOutputStream, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                v6.a.e(byteArrayOutputStream, th4);
                                throw th5;
                            }
                        }
                    }
                }
                fVar.H(25, byteArray);
                fVar.e(26, eVar.f31427c ? 1L : 0L);
                fVar.e(27, eVar.f31428d ? 1L : 0L);
                fVar.e(28, eVar.f31429e ? 1L : 0L);
                fVar.e(29, eVar.f31430f ? 1L : 0L);
                fVar.e(30, eVar.f31431g);
                fVar.e(31, eVar.f31432h);
                Set<r5.d> triggers = eVar.f31433i;
                kotlin.jvm.internal.m.f(triggers, "triggers");
                if (triggers.isEmpty()) {
                    byteArray2 = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream2);
                        try {
                            objectOutputStream2.writeInt(triggers.size());
                            for (r5.d dVar2 : triggers) {
                                objectOutputStream2.writeUTF(dVar2.f31421a.toString());
                                objectOutputStream2.writeBoolean(dVar2.f31422b);
                            }
                            objectOutputStream2.close();
                            byteArrayOutputStream2.close();
                            byteArray2 = byteArrayOutputStream2.toByteArray();
                            kotlin.jvm.internal.m.e(byteArray2, "outputStream.toByteArray()");
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                v6.a.e(objectOutputStream2, th6);
                                throw th7;
                            }
                        }
                    } catch (Throwable th8) {
                        try {
                            throw th8;
                        } catch (Throwable th9) {
                            v6.a.e(byteArrayOutputStream2, th8);
                            throw th9;
                        }
                    }
                }
                fVar.H(32, byteArray2);
                return;
            default:
                w wVar = (w) obj;
                fVar.o(1, wVar.f263a);
                fVar.o(2, wVar.f264b);
                return;
        }
    }

    public final void e(Object obj) {
        h5.f fVarA = a();
        try {
            d(fVarA, obj);
            fVarA.g0();
        } finally {
            c(fVarA);
        }
    }
}
