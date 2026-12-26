package n6;

import a8.m;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.r0;
import cf.x5;
import com.google.android.gms.ads.internal.client.hsdp.HsdpDeepLinkServiceWrapper;
import com.google.android.gms.common.api.internal.k;
import com.google.android.gms.internal.ads.q10;
import com.google.android.gms.internal.ads.u00;
import com.google.android.gms.internal.ads.xs;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.unity3d.ads.metadata.MediationMetaData;
import e5.i;
import e5.j;
import e5.l;
import java.io.File;
import java.io.FileInputStream;
import java.io.InvalidClassException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import s.h0;
import sh.a0;
import sh.b0;
import sh.c0;
import sh.c1;
import sh.d0;
import sh.d1;
import sh.e0;
import sh.e1;
import sh.f0;
import sh.f1;
import sh.h1;
import sh.j0;
import sh.k0;
import sh.l0;
import sh.m0;
import sh.o;
import sh.p;
import sh.p0;
import sh.q;
import sh.q0;
import sh.s;
import sh.s0;
import sh.v;
import sh.x;
import sh.y;
import t.g1;
import w8.n;
import x9.a1;
import x9.j1;
import x9.k2;
import x9.s1;
import x9.t0;
import x9.v1;
import x9.z0;
import x9.z3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements h, org.chromium.net.c, g1, k, ea.a, q10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f28395b;

    public /* synthetic */ a(int i4, boolean z2) {
        this.f28394a = i4;
    }

    public static void l(boolean z2) {
        if (!z2) {
            throw new IllegalStateException((String) null);
        }
    }

    public static void n(i5.c cVar) {
        cVar.n("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.n("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        cVar.n("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        cVar.n("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        cVar.n("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        cVar.n("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        cVar.n("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.n("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        cVar.n("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.n("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.n("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        cVar.n("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.n("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        cVar.n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cVar.n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
    }

    public static r0 s(i5.c cVar) {
        HashMap map = new HashMap(2);
        map.put("work_spec_id", new i(1, 1, "work_spec_id", "TEXT", null, true));
        map.put("prerequisite_id", new i(2, 1, "prerequisite_id", "TEXT", null, true));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new j("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSet.add(new j("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new e5.k("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new e5.k("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        l lVar = new l("Dependency", map, hashSet, hashSet2);
        l lVarA = l.a(cVar, "Dependency");
        if (!lVar.equals(lVarA)) {
            return new r0(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + lVar + "\n Found:\n" + lVarA);
        }
        HashMap map2 = new HashMap(32);
        map2.put("id", new i(1, 1, "id", "TEXT", null, true));
        map2.put("state", new i(0, 1, "state", "INTEGER", null, true));
        map2.put("worker_class_name", new i(0, 1, "worker_class_name", "TEXT", null, true));
        map2.put("input_merger_class_name", new i(0, 1, "input_merger_class_name", "TEXT", null, true));
        map2.put("input", new i(0, 1, "input", "BLOB", null, true));
        map2.put("output", new i(0, 1, "output", "BLOB", null, true));
        map2.put("initial_delay", new i(0, 1, "initial_delay", "INTEGER", null, true));
        map2.put("interval_duration", new i(0, 1, "interval_duration", "INTEGER", null, true));
        map2.put("flex_duration", new i(0, 1, "flex_duration", "INTEGER", null, true));
        map2.put("run_attempt_count", new i(0, 1, "run_attempt_count", "INTEGER", null, true));
        map2.put("backoff_policy", new i(0, 1, "backoff_policy", "INTEGER", null, true));
        map2.put("backoff_delay_duration", new i(0, 1, "backoff_delay_duration", "INTEGER", null, true));
        map2.put("last_enqueue_time", new i(0, 1, "last_enqueue_time", "INTEGER", "-1", true));
        map2.put("minimum_retention_duration", new i(0, 1, "minimum_retention_duration", "INTEGER", null, true));
        map2.put("schedule_requested_at", new i(0, 1, "schedule_requested_at", "INTEGER", null, true));
        map2.put("run_in_foreground", new i(0, 1, "run_in_foreground", "INTEGER", null, true));
        map2.put("out_of_quota_policy", new i(0, 1, "out_of_quota_policy", "INTEGER", null, true));
        map2.put("period_count", new i(0, 1, "period_count", "INTEGER", "0", true));
        map2.put("generation", new i(0, 1, "generation", "INTEGER", "0", true));
        map2.put("next_schedule_time_override", new i(0, 1, "next_schedule_time_override", "INTEGER", "9223372036854775807", true));
        map2.put("next_schedule_time_override_generation", new i(0, 1, "next_schedule_time_override_generation", "INTEGER", "0", true));
        map2.put("stop_reason", new i(0, 1, "stop_reason", "INTEGER", "-256", true));
        map2.put("trace_tag", new i(0, 1, "trace_tag", "TEXT", null, false));
        map2.put("required_network_type", new i(0, 1, "required_network_type", "INTEGER", null, true));
        map2.put("required_network_request", new i(0, 1, "required_network_request", "BLOB", "x''", true));
        map2.put("requires_charging", new i(0, 1, "requires_charging", "INTEGER", null, true));
        map2.put("requires_device_idle", new i(0, 1, "requires_device_idle", "INTEGER", null, true));
        map2.put("requires_battery_not_low", new i(0, 1, "requires_battery_not_low", "INTEGER", null, true));
        map2.put("requires_storage_not_low", new i(0, 1, "requires_storage_not_low", "INTEGER", null, true));
        map2.put("trigger_content_update_delay", new i(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
        map2.put("trigger_max_content_delay", new i(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
        map2.put("content_uri_triggers", new i(0, 1, "content_uri_triggers", "BLOB", null, true));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new e5.k("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new e5.k("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        l lVar2 = new l("WorkSpec", map2, hashSet3, hashSet4);
        l lVarA2 = l.a(cVar, "WorkSpec");
        if (!lVar2.equals(lVarA2)) {
            return new r0(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + lVar2 + "\n Found:\n" + lVarA2);
        }
        HashMap map3 = new HashMap(2);
        map3.put("tag", new i(1, 1, "tag", "TEXT", null, true));
        map3.put("work_spec_id", new i(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new j("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new e5.k("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        l lVar3 = new l("WorkTag", map3, hashSet5, hashSet6);
        l lVarA3 = l.a(cVar, "WorkTag");
        if (!lVar3.equals(lVarA3)) {
            return new r0(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + lVar3 + "\n Found:\n" + lVarA3);
        }
        HashMap map4 = new HashMap(3);
        map4.put("work_spec_id", new i(1, 1, "work_spec_id", "TEXT", null, true));
        map4.put("generation", new i(2, 1, "generation", "INTEGER", "0", true));
        map4.put("system_id", new i(0, 1, "system_id", "INTEGER", null, true));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new j("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        l lVar4 = new l("SystemIdInfo", map4, hashSet7, new HashSet(0));
        l lVarA4 = l.a(cVar, "SystemIdInfo");
        if (!lVar4.equals(lVarA4)) {
            return new r0(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + lVar4 + "\n Found:\n" + lVarA4);
        }
        HashMap map5 = new HashMap(2);
        map5.put(MediationMetaData.KEY_NAME, new i(1, 1, MediationMetaData.KEY_NAME, "TEXT", null, true));
        map5.put("work_spec_id", new i(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new j("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new e5.k("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        l lVar5 = new l("WorkName", map5, hashSet8, hashSet9);
        l lVarA5 = l.a(cVar, "WorkName");
        if (!lVar5.equals(lVarA5)) {
            return new r0(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + lVar5 + "\n Found:\n" + lVarA5);
        }
        HashMap map6 = new HashMap(2);
        map6.put("work_spec_id", new i(1, 1, "work_spec_id", "TEXT", null, true));
        map6.put("progress", new i(0, 1, "progress", "BLOB", null, true));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new j("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        l lVar6 = new l("WorkProgress", map6, hashSet10, new HashSet(0));
        l lVarA6 = l.a(cVar, "WorkProgress");
        if (!lVar6.equals(lVarA6)) {
            return new r0(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + lVar6 + "\n Found:\n" + lVarA6);
        }
        HashMap map7 = new HashMap(2);
        map7.put("key", new i(1, 1, "key", "TEXT", null, true));
        map7.put("long_value", new i(0, 1, "long_value", "INTEGER", null, false));
        l lVar7 = new l("Preference", map7, new HashSet(0), new HashSet(0));
        l lVarA7 = l.a(cVar, "Preference");
        if (lVar7.equals(lVarA7)) {
            return new r0(true, (String) null);
        }
        return new r0(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + lVar7 + "\n Found:\n" + lVarA7);
    }

    public static a y(String str) {
        return new a((TextUtils.isEmpty(str) || str.length() > 1) ? s1.UNINITIALIZED : v1.e(str.charAt(0)), 16);
    }

    public boolean A() {
        a1 a1Var = ((j1) this.f28395b).f35598e;
        j1.j(a1Var);
        return a1Var.T.a() > 0;
    }

    @Override // ea.a
    public void C(Bundle bundle) {
        w7.g gVar = (w7.g) this.f28395b;
        if (gVar != null) {
            try {
                gVar.C(bundle);
            } catch (RemoteException e10) {
                m.d("RemoteException in onDismissed", e10);
            }
        }
    }

    @Override // t.g1, t.e1
    public boolean a() {
        ((we.m) this.f28395b).getClass();
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.k
    public void accept(Object obj, Object obj2) {
        switch (this.f28394a) {
            case 12:
                s8.a aVar = (s8.a) this.f28395b;
                t8.d dVar = new t8.d((TaskCompletionSource) obj2);
                t8.a aVar2 = (t8.a) ((t8.c) ((t8.f) obj).m());
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.gms.auth.blockstore.restorecredential.internal.IRestoreCredentialService");
                int i4 = m9.b.f28134a;
                parcelObtain.writeInt(1);
                aVar.writeToParcel(parcelObtain, 0);
                parcelObtain.writeStrongBinder(dVar);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    aVar2.f32877a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return;
                } finally {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                }
            default:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                y8.c cVar = (y8.c) ((y8.e) obj).m();
                n nVar = (n) this.f28395b;
                Parcel parcelObtain3 = Parcel.obtain();
                parcelObtain3.writeInterfaceToken(cVar.f13256c);
                int i10 = n9.a.f28418a;
                if (nVar == null) {
                    parcelObtain3.writeInt(0);
                } else {
                    parcelObtain3.writeInt(1);
                    nVar.writeToParcel(parcelObtain3, 0);
                }
                try {
                    cVar.f13255b.transact(1, parcelObtain3, null, 1);
                    parcelObtain3.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th2) {
                    parcelObtain3.recycle();
                    throw th2;
                }
        }
    }

    @Override // n6.h
    public c b(b bVar) {
        return null;
    }

    @Override // t.e1
    public long c(t.n nVar, t.n nVar2, t.n nVar3) {
        return ((we.m) this.f28395b).c(nVar, nVar2, nVar3);
    }

    @Override // t.e1
    public t.n d(long j, t.n nVar, t.n nVar2, t.n nVar3) {
        return ((we.m) this.f28395b).d(j, nVar, nVar2, nVar3);
    }

    @Override // n6.h
    public void e(b bVar, Bitmap bitmap, Map map) {
        ((a8.g) this.f28395b).i(bVar, bitmap, map, x5.e(bitmap));
    }

    @Override // org.chromium.net.c
    public FileChannel f() {
        return new FileInputStream((File) this.f28395b).getChannel();
    }

    @Override // t.e1
    public t.n g(t.n nVar, t.n nVar2, t.n nVar3) {
        return ((we.m) this.f28395b).g(nVar, nVar2, nVar3);
    }

    @Override // t.e1
    public t.n h(long j, t.n nVar, t.n nVar2, t.n nVar3) {
        return ((we.m) this.f28395b).h(j, nVar, nVar2, nVar3);
    }

    public void m(byte[] bArr, int i4, int i10, int i11, int i12) throws id.c {
        int i13 = i10 + i11;
        int i14 = i12 == 0 ? 1 : 2;
        int[] iArr = new int[i13 / i14];
        for (int i15 = 0; i15 < i13; i15++) {
            if (i12 == 0 || i15 % 2 == i12 - 1) {
                iArr[i15 / i14] = bArr[i15 + i4] & 255;
            }
        }
        try {
            ((a) this.f28395b).o(iArr, i11 / i14);
            for (int i16 = 0; i16 < i10; i16++) {
                if (i12 == 0 || i16 % 2 == i12 - 1) {
                    bArr[i16 + i4] = (byte) iArr[i16 / i14];
                }
            }
        } catch (qd.c unused) {
            throw id.c.a();
        }
    }

    public void o(int[] iArr, int i4) throws qd.c {
        int[] iArr2;
        int[] iArr3;
        int iC;
        int i10;
        qd.a aVar = (qd.a) this.f28395b;
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i11 = 1;
            while (i11 < length && iArr[i11] == 0) {
                i11++;
            }
            if (i11 == length) {
                iArr2 = new int[]{0};
            } else {
                int i12 = length - i11;
                int[] iArr4 = new int[i12];
                System.arraycopy(iArr, i11, iArr4, 0, i12);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i4];
        boolean z2 = true;
        for (int i13 = 0; i13 < i4; i13++) {
            int i14 = aVar.f30474a[aVar.f30480g + i13];
            if (i14 == 0) {
                i10 = iArr2[iArr2.length - 1];
            } else {
                if (i14 == 1) {
                    iC = 0;
                    for (int i15 : iArr2) {
                        qd.a aVar2 = qd.a.f30467h;
                        iC ^= i15;
                    }
                } else {
                    iC = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i16 = 1; i16 < length2; i16++) {
                        iC = aVar.c(i14, iC) ^ iArr2[i16];
                    }
                }
                i10 = iC;
            }
            iArr5[(i4 - 1) - i13] = i10;
            if (i10 != 0) {
                z2 = false;
            }
        }
        if (z2) {
            return;
        }
        qd.b bVar = new qd.b(aVar, iArr5);
        qd.b bVarA = aVar.a(i4, 1);
        qd.b bVar2 = aVar.f30476c;
        if (bVarA.d() >= bVar.d()) {
            bVarA = bVar;
            bVar = bVarA;
        }
        qd.b bVar3 = aVar.f30477d;
        qd.b bVar4 = bVarA;
        qd.b bVarA2 = bVar;
        qd.b bVar5 = bVar4;
        qd.b bVar6 = bVar2;
        while (bVar5.d() >= i4 / 2) {
            if (bVar5.e()) {
                throw new qd.c("r_{i-1} was zero");
            }
            int iB = aVar.b(bVar5.c(bVar5.d()));
            qd.b bVarA3 = bVar2;
            while (bVarA2.d() >= bVar5.d() && !bVarA2.e()) {
                int iD = bVarA2.d() - bVar5.d();
                int iC2 = aVar.c(bVarA2.c(bVarA2.d()), iB);
                bVarA3 = bVarA3.a(aVar.a(iD, iC2));
                bVarA2 = bVarA2.a(bVar5.h(iD, iC2));
            }
            qd.b bVarA4 = bVarA3.g(bVar3).a(bVar6);
            if (bVarA2.d() >= bVar5.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
            }
            qd.b bVar7 = bVarA2;
            bVarA2 = bVar5;
            bVar5 = bVar7;
            bVar6 = bVar3;
            bVar3 = bVarA4;
        }
        int iC3 = bVar3.c(0);
        if (iC3 == 0) {
            throw new qd.c("sigmaTilde(0) was zero");
        }
        int iB2 = aVar.b(iC3);
        qd.b[] bVarArr = {bVar3.f(iB2), bVar5.f(iB2)};
        qd.b bVar8 = bVarArr[0];
        qd.b bVar9 = bVarArr[1];
        int iD2 = bVar8.d();
        if (iD2 == 1) {
            iArr3 = new int[]{bVar8.c(1)};
        } else {
            int[] iArr6 = new int[iD2];
            int i17 = 0;
            for (int i18 = 1; i18 < aVar.f30478e && i17 < iD2; i18++) {
                if (bVar8.b(i18) == 0) {
                    iArr6[i17] = aVar.b(i18);
                    i17++;
                }
            }
            if (i17 != iD2) {
                throw new qd.c("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i19 = 0; i19 < length3; i19++) {
            int iB3 = aVar.b(iArr3[i19]);
            int iC4 = 1;
            for (int i20 = 0; i20 < length3; i20++) {
                if (i19 != i20) {
                    int iC5 = aVar.c(iArr3[i20], iB3);
                    iC4 = aVar.c(iC4, (iC5 & 1) == 0 ? iC5 | 1 : iC5 & (-2));
                }
            }
            int iC6 = aVar.c(bVar9.b(iB3), aVar.b(iC4));
            iArr7[i19] = iC6;
            if (aVar.f30480g != 0) {
                iArr7[i19] = aVar.c(iC6, iB3);
            }
        }
        for (int i21 = 0; i21 < iArr3.length; i21++) {
            int length4 = iArr.length - 1;
            int i22 = iArr3[i21];
            if (i22 == 0) {
                throw new IllegalArgumentException();
            }
            int i23 = length4 - aVar.f30475b[i22];
            if (i23 < 0) {
                throw new qd.c("Bad error location");
            }
            iArr[i23] = iArr[i23] ^ iArr7[i21];
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    /* JADX WARN: Code duplicated, block: B:45:0x0116  */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Cloneable, sh.r0[]] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Cloneable, sh.q0[]] */
    public sh.a p(char[] cArr) {
        boolean z2;
        String str;
        v xVar;
        sh.g1 sVar;
        sh.g1 s0Var;
        int i4;
        int[] iArr = new int[cArr.length];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < cArr.length) {
            int i13 = i11 + 1;
            char c10 = cArr[i11];
            if ((32768 & c10) == 0) {
                iArr[i12] = c10;
                i12++;
                i11 = i13;
            } else {
                i11 += 2;
                char c11 = cArr[i13];
                if (c10 == 65535 && c11 == 65535) {
                    iArr[i12] = -1;
                    i12++;
                } else {
                    iArr[i12] = (c11 & 65535) | ((c10 & 32767) << 16);
                    i12++;
                }
            }
        }
        sh.f fVar = (sh.f) this.f28395b;
        int i14 = iArr[0];
        int i15 = 4;
        if (i14 != 4) {
            throw new UnsupportedOperationException(new InvalidClassException(sh.a.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with version %d (expected %d).", Integer.valueOf(i14), 4)));
        }
        sh.a aVar = new sh.a(t.f.e(2)[iArr[1]], iArr[2], 0);
        ArrayList arrayList = (ArrayList) aVar.f32204c;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        char c12 = 3;
        int i16 = iArr[3];
        int i17 = 0;
        while (i17 < i16) {
            int i18 = i15 + 1;
            char c13 = c12;
            int i19 = iArr[i15];
            sh.h nVar = null;
            if (i19 == 0) {
                arrayList.add(null);
                i15 = i18;
            } else {
                int i20 = i15 + 2;
                int i21 = iArr[i18];
                switch (i19) {
                    case 0:
                        if (i19 != 12) {
                            if (nVar instanceof p) {
                                i4 = i15 + 3;
                                arrayList3.add(new uh.f((p) nVar, Integer.valueOf(iArr[i20])));
                            }
                            if (nVar != null) {
                                nVar.f32248a = aVar;
                                nVar.f32249b = arrayList.size();
                            }
                            arrayList.add(nVar);
                            i15 = i20;
                            continue;
                        } else {
                            i4 = i15 + 3;
                            arrayList2.add(new uh.f((e0) nVar, Integer.valueOf(iArr[i20])));
                        }
                        i20 = i4;
                        if (nVar != null) {
                            nVar.f32248a = aVar;
                            nVar.f32249b = arrayList.size();
                        }
                        arrayList.add(nVar);
                        i15 = i20;
                        continue;
                    case 1:
                        nVar = new sh.n();
                        break;
                    case 2:
                        nVar = new q0();
                        break;
                    case 3:
                        nVar = new sh.m();
                        break;
                    case 4:
                        nVar = new j0();
                        break;
                    case 5:
                        nVar = new c1();
                        break;
                    case 6:
                        nVar = new f1();
                        break;
                    case 7:
                        nVar = new sh.r0();
                        break;
                    case 8:
                        nVar = new o();
                        break;
                    case 9:
                        nVar = new e1();
                        break;
                    case 10:
                        nVar = new d1();
                        break;
                    case 11:
                        nVar = new k0();
                        break;
                    case 12:
                        nVar = new e0();
                        break;
                    default:
                        throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified state type %d is not valid.", Integer.valueOf(i19)));
                }
                nVar.f32250c = i21;
                if (i19 != 12) {
                    i4 = i15 + 3;
                    arrayList2.add(new uh.f((e0) nVar, Integer.valueOf(iArr[i20])));
                } else {
                    if (nVar instanceof p) {
                        i4 = i15 + 3;
                        arrayList3.add(new uh.f((p) nVar, Integer.valueOf(iArr[i20])));
                    }
                    if (nVar != null) {
                        nVar.f32248a = aVar;
                        nVar.f32249b = arrayList.size();
                    }
                    arrayList.add(nVar);
                    i15 = i20;
                    continue;
                }
                i20 = i4;
                if (nVar != null) {
                    nVar.f32248a = aVar;
                    nVar.f32249b = arrayList.size();
                }
                arrayList.add(nVar);
                i15 = i20;
                continue;
            }
            i17++;
            c12 = c13;
        }
        int size = arrayList2.size();
        int i22 = 0;
        while (i22 < size) {
            Object obj = arrayList2.get(i22);
            i22++;
            uh.f fVar2 = (uh.f) obj;
            ((e0) fVar2.f33640a).f32240h = (sh.h) arrayList.get(((Integer) fVar2.f33641b).intValue());
        }
        int size2 = arrayList3.size();
        int i23 = 0;
        while (i23 < size2) {
            Object obj2 = arrayList3.get(i23);
            i23++;
            uh.f fVar3 = (uh.f) obj2;
            ((p) fVar3.f33640a).j = (o) arrayList.get(((Integer) fVar3.f33641b).intValue());
        }
        int i24 = i15 + 1;
        int i25 = iArr[i15];
        int i26 = 0;
        while (i26 < i25) {
            ((q) arrayList.get(iArr[i24])).f32281i = true;
            i26++;
            i24++;
        }
        int i27 = i24 + 1;
        int i28 = iArr[i24];
        int i29 = 0;
        while (i29 < i28) {
            ((q0) arrayList.get(iArr[i27])).f32283i = true;
            i29++;
            i27++;
        }
        int i30 = i27 + 1;
        int i31 = iArr[i27];
        int i32 = aVar.f32202a;
        if (i32 == 1) {
            aVar.f32209h = new int[i31];
        }
        aVar.f32207f = new q0[i31];
        for (int i33 = 0; i33 < i31; i33++) {
            int i34 = i30 + 1;
            ((q0[]) aVar.f32207f)[i33] = (q0) arrayList.get(iArr[i30]);
            if (i32 == 1) {
                i30 += 2;
                ((int[]) aVar.f32209h)[i33] = iArr[i34];
            } else {
                i30 = i34;
            }
        }
        aVar.f32208g = new sh.r0[i31];
        int size3 = arrayList.size();
        int i35 = 0;
        while (i35 < size3) {
            Object obj3 = arrayList.get(i35);
            i35++;
            sh.h hVar = (sh.h) obj3;
            if (hVar instanceof sh.r0) {
                sh.r0 r0Var = (sh.r0) hVar;
                sh.r0[] r0VarArr = (sh.r0[]) aVar.f32208g;
                int i36 = hVar.f32250c;
                r0VarArr[i36] = r0Var;
                ((q0[]) aVar.f32207f)[i36].f32282h = r0Var;
            }
        }
        int i37 = i30 + 1;
        int i38 = iArr[i30];
        int i39 = 0;
        while (i39 < i38) {
            ((ArrayList) aVar.f32206e).add((f1) arrayList.get(iArr[i37]));
            i39++;
            i37++;
        }
        ArrayList arrayList4 = new ArrayList();
        int i40 = i37 + 1;
        int i41 = iArr[i37];
        int i42 = 0;
        while (i42 < i41) {
            int i43 = iArr[i40];
            int i44 = i40 + 1;
            uh.d dVar = new uh.d(new int[i10]);
            arrayList4.add(dVar);
            i40 += 2;
            if (iArr[i44] != 0) {
                dVar.a(-1);
            }
            for (int i45 = i10; i45 < i43; i45++) {
                int i46 = i40 + 1;
                int i47 = iArr[i40];
                i40 += 2;
                dVar.b(i47, iArr[i46]);
            }
            i42++;
            i10 = 0;
        }
        int i48 = i40 + 1;
        int i49 = iArr[i40];
        for (int i50 = 0; i50 < i49; i50++) {
            int i51 = iArr[i48];
            int i52 = iArr[i48 + 1];
            int i53 = iArr[i48 + 2];
            int i54 = iArr[i48 + 3];
            int i55 = iArr[i48 + 4];
            int i56 = iArr[i48 + 5];
            sh.h hVar2 = (sh.h) arrayList.get(i52);
            switch (i53) {
                case 1:
                    sVar = new s(hVar2, -1);
                    ((sh.h) arrayList.get(i51)).a(sVar);
                    i48 += 6;
                    break;
                case 2:
                    sVar = i56 != 0 ? new p0(hVar2, -1, i55) : new p0(hVar2, i54, i55);
                    ((sh.h) arrayList.get(i51)).a(sVar);
                    i48 += 6;
                    break;
                case 3:
                    s0Var = new s0((q0) arrayList.get(i54), i56, hVar2);
                    sVar = s0Var;
                    ((sh.h) arrayList.get(i51)).a(sVar);
                    i48 += 6;
                    break;
                case 4:
                    s0Var = new m0(hVar2, i54, i55, i56 != 0);
                    sVar = s0Var;
                    ((sh.h) arrayList.get(i51)).a(sVar);
                    i48 += 6;
                    break;
                case 5:
                    if (i56 != 0) {
                        sVar = new sh.l(hVar2, -1);
                    } else {
                        sVar = new sh.l(hVar2, i54);
                    }
                    ((sh.h) arrayList.get(i51)).a(sVar);
                    i48 += 6;
                    break;
                case 6:
                    sVar = new sh.j(hVar2, i54, i55);
                    ((sh.h) arrayList.get(i51)).a(sVar);
                    i48 += 6;
                    break;
                case 7:
                    sVar = new sh.a1(hVar2, (uh.d) arrayList4.get(i54));
                    ((sh.h) arrayList.get(i51)).a(sVar);
                    i48 += 6;
                    break;
                case 8:
                    sVar = new f0(hVar2, (uh.d) arrayList4.get(i54));
                    ((sh.h) arrayList.get(i51)).a(sVar);
                    i48 += 6;
                    break;
                case 9:
                    sVar = new h1(hVar2);
                    ((sh.h) arrayList.get(i51)).a(sVar);
                    i48 += 6;
                    break;
                case 10:
                    sVar = new l0(hVar2, i54);
                    ((sh.h) arrayList.get(i51)).a(sVar);
                    i48 += 6;
                    break;
                default:
                    throw new IllegalArgumentException("The specified transition type is not valid.");
            }
        }
        int size4 = arrayList.size();
        int i57 = 0;
        while (i57 < size4) {
            Object obj4 = arrayList.get(i57);
            i57++;
            sh.h hVar3 = (sh.h) obj4;
            for (int i58 = 0; i58 < hVar3.f32252e.size(); i58++) {
                sh.g1 g1VarC = hVar3.c(i58);
                if (g1VarC instanceof s0) {
                    s0 s0Var2 = (s0) g1VarC;
                    q0[] q0VarArr = (q0[]) aVar.f32207f;
                    int i59 = s0Var2.f32246a.f32250c;
                    if (!q0VarArr[i59].f32283i || s0Var2.f32286c != 0) {
                        i59 = -1;
                    }
                    ((sh.r0[]) aVar.f32208g)[s0Var2.f32246a.f32250c].a(new s(s0Var2.f32287d, i59));
                }
            }
        }
        int size5 = arrayList.size();
        int i60 = 0;
        while (i60 < size5) {
            Object obj5 = arrayList.get(i60);
            i60++;
            sh.h hVar4 = (sh.h) obj5;
            if (hVar4 instanceof p) {
                p pVar = (p) hVar4;
                o oVar = pVar.j;
                if (oVar == null) {
                    throw new IllegalStateException();
                }
                if (oVar.f32273h != null) {
                    throw new IllegalStateException();
                }
                oVar.f32273h = pVar;
            }
            if (hVar4 instanceof k0) {
                k0 k0Var = (k0) hVar4;
                for (int i61 = 0; i61 < k0Var.f32252e.size(); i61++) {
                    sh.h hVar5 = k0Var.c(i61).f32246a;
                    if (hVar5 instanceof j0) {
                        ((j0) hVar5).f32263k = k0Var;
                    }
                }
            } else if (hVar4 instanceof e1) {
                e1 e1Var = (e1) hVar4;
                for (int i62 = 0; i62 < e1Var.f32252e.size(); i62++) {
                    sh.h hVar6 = e1Var.c(i62).f32246a;
                    if (hVar6 instanceof d1) {
                        ((d1) hVar6).j = e1Var;
                    }
                }
            }
        }
        int i63 = i48 + 1;
        int i64 = iArr[i48];
        int i65 = 1;
        while (i65 <= i64) {
            int i66 = i63 + 1;
            q qVar = (q) arrayList.get(iArr[i63]);
            ((ArrayList) aVar.f32205d).add(qVar);
            qVar.f32280h = i65 - 1;
            i65++;
            i63 = i66;
        }
        if (i32 == 1) {
            int i67 = i63 + 1;
            aVar.f32210i = new v[iArr[i63]];
            for (int i68 = 0; i68 < ((v[]) aVar.f32210i).length; i68++) {
                int i69 = t.f.e(8)[iArr[i67]];
                int i70 = i67 + 2;
                int i71 = iArr[i67 + 1];
                i67 += 3;
                int i72 = iArr[i70];
                switch (t.f.d(i69)) {
                    case 0:
                        xVar = new x(i71);
                        break;
                    case 1:
                        xVar = new y(i71, i72);
                        break;
                    case 2:
                        xVar = new a0(i71);
                        break;
                    case 3:
                        xVar = b0.f32218b;
                        break;
                    case 4:
                        xVar = b0.f32219c;
                        break;
                    case 5:
                        xVar = new c0(i71);
                        break;
                    case 6:
                        xVar = b0.f32220d;
                        break;
                    case 7:
                        xVar = new d0(i71);
                        break;
                    default:
                        Locale.getDefault();
                        StringBuilder sb2 = new StringBuilder("The specified lexer action type ");
                        switch (i69) {
                            case 1:
                                str = "CHANNEL";
                                break;
                            case 2:
                                str = "CUSTOM";
                                break;
                            case 3:
                                str = "MODE";
                                break;
                            case 4:
                                str = "MORE";
                                break;
                            case 5:
                                str = "POP_MODE";
                                break;
                            case 6:
                                str = "PUSH_MODE";
                                break;
                            case 7:
                                str = "SKIP";
                                break;
                            case 8:
                                str = "TYPE";
                                break;
                            default:
                                str = "null";
                                break;
                        }
                        sb2.append(str);
                        sb2.append(" is not valid.");
                        throw new IllegalArgumentException(sb2.toString());
                }
                ((v[]) aVar.f32210i)[i68] = xVar;
            }
        }
        int size6 = arrayList.size();
        int i73 = 0;
        while (i73 < size6) {
            Object obj6 = arrayList.get(i73);
            i73++;
            sh.h hVar7 = (sh.h) obj6;
            if ((hVar7 instanceof d1) && ((q0[]) aVar.f32207f)[hVar7.f32250c].f32283i) {
                sh.h hVar8 = hVar7.c(hVar7.f32252e.size() - 1).f32246a;
                if ((hVar8 instanceof e0) && hVar8.f32251d && (hVar8.c(0).f32246a instanceof sh.r0)) {
                    ((d1) hVar7).f32233k = true;
                }
            }
        }
        fVar.getClass();
        int size7 = arrayList.size();
        int i74 = 0;
        while (i74 < size7) {
            Object obj7 = arrayList.get(i74);
            i74++;
            sh.h hVar9 = (sh.h) obj7;
            if (hVar9 != null) {
                ArrayList arrayList5 = hVar9.f32252e;
                l(hVar9.f32251d || arrayList5.size() <= 1);
                if (hVar9 instanceof j0) {
                    l(((j0) hVar9).f32263k != null);
                }
                if (hVar9 instanceof d1) {
                    d1 d1Var = (d1) hVar9;
                    l(d1Var.j != null);
                    l(d1Var.f32252e.size() == 2);
                    if (d1Var.c(0).f32246a instanceof c1) {
                        l(d1Var.c(1).f32246a instanceof e0);
                        l(!d1Var.f32281i);
                    } else {
                        if (!(d1Var.c(0).f32246a instanceof e0)) {
                            throw new IllegalStateException();
                        }
                        l(d1Var.c(1).f32246a instanceof c1);
                        l(d1Var.f32281i);
                    }
                }
                if (hVar9 instanceof e1) {
                    l(arrayList5.size() == 1);
                    z2 = false;
                    l(hVar9.c(0).f32246a instanceof d1);
                } else {
                    z2 = false;
                }
                if (hVar9 instanceof e0) {
                    l(((e0) hVar9).f32240h != null ? true : z2);
                }
                if (hVar9 instanceof q0) {
                    l(((q0) hVar9).f32282h != null ? true : z2);
                }
                if (hVar9 instanceof p) {
                    l(((p) hVar9).j != null ? true : z2);
                }
                if (hVar9 instanceof o) {
                    l(((o) hVar9).f32273h != null ? true : z2);
                }
                if (hVar9 instanceof q) {
                    q qVar2 = (q) hVar9;
                    l((qVar2.f32252e.size() <= 1 || qVar2.f32280h >= 0) ? true : z2);
                } else {
                    l((arrayList5.size() <= 1 || (hVar9 instanceof sh.r0)) ? true : z2);
                }
            }
        }
        return aVar;
    }

    @Override // com.google.android.gms.internal.ads.q10
    public /* synthetic */ void q(String str, int i4, String str2, boolean z2) {
        u00 u00Var = ((y7.d) this.f28395b).f36529d;
        if (u00Var != null) {
            u00Var.c0();
        }
    }

    @Override // ea.a
    public void r(Bundle bundle) {
        w7.g gVar = (w7.g) this.f28395b;
        if (gVar != null) {
            try {
                gVar.r(bundle);
            } catch (RemoteException e10) {
                m.d("RemoteException in onError", e10);
            }
        }
    }

    @Override // ea.a
    public void t(Bundle bundle) {
        w7.g gVar = (w7.g) this.f28395b;
        if (gVar != null) {
            try {
                gVar.t(bundle);
            } catch (RemoteException e10) {
                m.d("RemoteException in onShown", e10);
            }
        }
    }

    public pb.a u(JSONObject jSONObject) {
        pb.b dVar;
        int i4 = jSONObject.getInt("settings_version");
        if (i4 != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i4 + ". Using default settings values.", null);
            dVar = new kj.e(9);
        } else {
            dVar = new kj.d(10);
        }
        return dVar.e((oc.b) this.f28395b, jSONObject);
    }

    public void v(int i4, String str, List list, boolean z2, boolean z8) {
        xs xsVar;
        x9.d1 d1Var = (x9.d1) this.f28395b;
        int i10 = i4 - 1;
        if (i10 == 0) {
            t0 t0Var = ((j1) d1Var.f20791a).f35599f;
            j1.l(t0Var);
            xsVar = t0Var.I;
        } else if (i10 != 1) {
            if (i10 == 3) {
                t0 t0Var2 = ((j1) d1Var.f20791a).f35599f;
                j1.l(t0Var2);
                xsVar = t0Var2.J;
            } else if (i10 != 4) {
                t0 t0Var3 = ((j1) d1Var.f20791a).f35599f;
                j1.l(t0Var3);
                xsVar = t0Var3.H;
            } else if (z2) {
                t0 t0Var4 = ((j1) d1Var.f20791a).f35599f;
                j1.l(t0Var4);
                xsVar = t0Var4.F;
            } else if (z8) {
                t0 t0Var5 = ((j1) d1Var.f20791a).f35599f;
                j1.l(t0Var5);
                xsVar = t0Var5.E;
            } else {
                t0 t0Var6 = ((j1) d1Var.f20791a).f35599f;
                j1.l(t0Var6);
                xsVar = t0Var6.G;
            }
        } else if (z2) {
            t0 t0Var7 = ((j1) d1Var.f20791a).f35599f;
            j1.l(t0Var7);
            xsVar = t0Var7.C;
        } else if (z8) {
            t0 t0Var8 = ((j1) d1Var.f20791a).f35599f;
            j1.l(t0Var8);
            xsVar = t0Var8.f35750f;
        } else {
            t0 t0Var9 = ((j1) d1Var.f20791a).f35599f;
            j1.l(t0Var9);
            xsVar = t0Var9.D;
        }
        int size = list.size();
        if (size == 1) {
            xsVar.f(list.get(0), str);
            return;
        }
        if (size == 2) {
            xsVar.g(str, list.get(0), list.get(1));
        } else if (size != 3) {
            xsVar.e(str);
        } else {
            xsVar.h(str, list.get(0), list.get(1), list.get(2));
        }
    }

    public void w(String str, Bundle bundle, String str2) {
        switch (this.f28394a) {
            case 18:
                k2 k2Var = (k2) this.f28395b;
                if (TextUtils.isEmpty(str)) {
                    k2Var.B("auto", bundle, "_err");
                    return;
                } else {
                    k2Var.getClass();
                    throw new IllegalStateException("Unexpected call on client side");
                }
            default:
                z3 z3Var = (z3) this.f28395b;
                if (!TextUtils.isEmpty(str)) {
                    z3Var.h().H(new b8.c(this, str, str2, bundle));
                    return;
                }
                j1 j1Var = z3Var.H;
                if (j1Var != null) {
                    t0 t0Var = j1Var.f35599f;
                    j1.l(t0Var);
                    t0Var.f35750f.f(str2, "AppId not known when logging event");
                    return;
                }
                return;
        }
    }

    public void x(Bundle bundle, String str) {
        String string;
        j1 j1Var = (j1) this.f28395b;
        x9.h1 h1Var = j1Var.C;
        a1 a1Var = j1Var.f35598e;
        j1.l(h1Var);
        h1Var.x();
        if (j1Var.a()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        j1.j(a1Var);
        a1Var.S.o(string);
        z0 z0Var = a1Var.T;
        j1Var.G.getClass();
        z0Var.b(System.currentTimeMillis());
    }

    public boolean z() {
        if (!A()) {
            return false;
        }
        j1 j1Var = (j1) this.f28395b;
        j1Var.G.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        a1 a1Var = j1Var.f35598e;
        j1.j(a1Var);
        return jCurrentTimeMillis - a1Var.T.a() > j1Var.f35597d.G(null, x9.e0.f35472i0);
    }

    public /* synthetic */ a(Object obj, int i4) {
        this.f28394a = i4;
        this.f28395b = obj;
    }

    public a(HsdpDeepLinkServiceWrapper hsdpDeepLinkServiceWrapper, w7.g gVar) {
        this.f28394a = 14;
        this.f28395b = gVar;
    }

    public a(m2.b bVar) {
        this.f28394a = 7;
        this.f28395b = new h0(s.m0.f31741a, bVar);
    }

    public a(int i4) {
        this.f28394a = i4;
        switch (i4) {
            case 10:
                this.f28395b = sh.f.f32241a;
                break;
            case 13:
                this.f28395b = new a(qd.a.f30473o, 5);
                break;
            case 24:
                this.f28395b = new ConcurrentHashMap();
                new AtomicInteger(0);
                break;
            default:
                this.f28395b = new oj.a((char) 0, 5);
                break;
        }
    }

    public a(float f10, float f11, t.n nVar) {
        t.o gVar;
        this.f28394a = 11;
        if (nVar != null) {
            gVar = new h1.g(f10, f11, nVar);
        } else {
            d dVar = new d();
            dVar.f28400a = new t.y(f10, f11, 0.01f);
            gVar = dVar;
        }
        this.f28395b = new we.m(gVar);
    }

    @Override // n6.h
    public void j(int i4) {
    }
}
