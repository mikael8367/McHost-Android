package x9;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.se0;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.measurement.f5;
import com.google.android.gms.internal.measurement.i5;
import com.google.android.gms.internal.measurement.j4;
import com.google.android.gms.internal.measurement.l5;
import com.google.android.gms.internal.measurement.n4;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.gms.internal.measurement.s5;
import com.google.android.gms.internal.measurement.t4;
import com.google.android.gms.internal.measurement.w4;
import com.google.android.gms.internal.measurement.z4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements w, z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ b0 f35383b = new b0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b0 f35384c = new b0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b0 f35385d = new b0(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ b0 f35386e = new b0(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b0 f35387f = new b0(4);
    public static final /* synthetic */ b0 C = new b0(5);
    public static final /* synthetic */ b0 D = new b0(6);
    public static final /* synthetic */ b0 E = new b0(7);
    public static final /* synthetic */ b0 F = new b0(8);
    public static final /* synthetic */ b0 G = new b0(9);
    public static final /* synthetic */ b0 H = new b0(10);
    public static final /* synthetic */ b0 I = new b0(11);
    public static final /* synthetic */ b0 J = new b0(12);
    public static final /* synthetic */ b0 K = new b0(13);
    public static final /* synthetic */ b0 L = new b0(14);
    public static final /* synthetic */ b0 M = new b0(15);
    public static final /* synthetic */ b0 N = new b0(16);
    public static final /* synthetic */ b0 O = new b0(17);
    public static final /* synthetic */ b0 P = new b0(18);
    public static final /* synthetic */ b0 Q = new b0(19);
    public static final /* synthetic */ b0 R = new b0(20);

    public /* synthetic */ b0(int i4) {
        this.f35388a = i4;
    }

    public static ze.i0 a(String str) {
        Object next;
        dg.b bVar = ze.i0.O;
        bVar.getClass();
        kotlin.jvm.internal.b bVar2 = new kotlin.jvm.internal.b(bVar, 3);
        while (bVar2.hasNext()) {
            next = bVar2.next();
            if (kotlin.jvm.internal.m.a(((ze.i0) next).name(), str)) {
                return (ze.i0) next;
            }
        }
        next = null;
        return (ze.i0) next;
    }

    public static final boolean d(Context context, Intent intent, y7.c cVar, y7.a aVar, boolean z2, se0 se0Var, String str, Bundle bundle) {
        int iJ;
        if (z2) {
            try {
                iJ = u7.k.C.f33309c.J(context, intent.getData(), bundle);
                if (cVar != null) {
                    cVar.zzl();
                }
            } catch (ActivityNotFoundException e10) {
                String message = e10.getMessage();
                int i4 = z7.z.f37050b;
                a8.m.f(message);
                iJ = 6;
            }
            if (aVar != null) {
                aVar.f(iJ);
            }
            return iJ == 5;
        }
        try {
            String uri = intent.toURI();
            StringBuilder sb2 = new StringBuilder(String.valueOf(uri).length() + 21);
            sb2.append("Launching an intent: ");
            sb2.append(uri);
            z7.z.k(sb2.toString());
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15009gf)).booleanValue()) {
                z7.d0 d0Var = u7.k.C.f33309c;
                z7.d0.v(context, intent, se0Var, str);
            } else {
                z7.d0 d0Var2 = u7.k.C.f33309c;
                z7.d0.s(context, intent);
            }
            if (cVar != null) {
                cVar.zzl();
            }
            if (aVar != null) {
                aVar.M(true);
            }
            return true;
        } catch (ActivityNotFoundException e11) {
            String message2 = e11.getMessage();
            int i10 = z7.z.f37050b;
            a8.m.f(message2);
            if (aVar != null) {
                aVar.M(false);
            }
            return false;
        }
    }

    public static final boolean e(Context context, y7.e eVar, y7.c cVar, y7.a aVar, se0 se0Var, String str) {
        int i4 = 0;
        if (eVar == null) {
            int i10 = z7.z.f37050b;
            a8.m.f("No intent data for launcher overlay.");
            return false;
        }
        yl.a(context);
        Intent intent = eVar.D;
        if (intent != null) {
            return d(context, intent, cVar, aVar, eVar.F, se0Var, str, eVar.G);
        }
        Intent intent2 = new Intent();
        String str2 = eVar.f36533b;
        if (TextUtils.isEmpty(str2)) {
            int i11 = z7.z.f37050b;
            a8.m.f("Open GMSG did not contain a URL.");
            return false;
        }
        String str3 = eVar.f36534c;
        if (TextUtils.isEmpty(str3)) {
            intent2.setData(Uri.parse(str2));
        } else {
            intent2.setDataAndType(Uri.parse(str2), str3);
        }
        intent2.setAction("android.intent.action.VIEW");
        String str4 = eVar.f36535d;
        if (!TextUtils.isEmpty(str4)) {
            intent2.setPackage(str4);
        }
        String str5 = eVar.f36536e;
        if (!TextUtils.isEmpty(str5)) {
            String[] strArrSplit = str5.split("/", 2);
            if (strArrSplit.length < 2) {
                int i12 = z7.z.f37050b;
                a8.m.f("Could not parse component name from open GMSG: ".concat(str5));
                return false;
            }
            intent2.setClassName(strArrSplit[0], strArrSplit[1]);
        }
        String str6 = eVar.f36537f;
        if (!TextUtils.isEmpty(str6)) {
            try {
                i4 = Integer.parseInt(str6);
            } catch (NumberFormatException unused) {
                int i13 = z7.z.f37050b;
                a8.m.f("Could not parse intent flags.");
            }
            intent2.addFlags(i4);
        }
        ul ulVar = yl.M5;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            intent2.addFlags(268435456);
            intent2.putExtra("android.support.customtabs.extra.user_opt_out", true);
        } else {
            if (((Boolean) rVar.f34169c.a(yl.L5)).booleanValue()) {
                z7.d0 d0Var = u7.k.C.f33309c;
                z7.d0.L(context, intent2);
            }
        }
        return d(context, intent2, cVar, aVar, eVar.F, se0Var, str, eVar.G);
    }

    @Override // x9.w
    public Object zza() {
        switch (this.f35388a) {
            case 0:
                List list = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.rb.attribution.query_parameters_to_remove", 59, "").get();
            case 1:
                List list2 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.rb.attribution.max_queue_time", 864000000L, 57).get();
            case 2:
                List list3 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.rb.attribution.client.min_time_after_boot_seconds", 90L, 55).get()).longValue());
            case 3:
                List list4 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.rb.max_trigger_registrations_per_day", 1000L, 24).get()).longValue());
            case 4:
                List list5 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Boolean) com.google.android.gms.internal.measurement.e3.f17140a.b("measurement.config.notify_trigger_uris_on_backgrounded", true, 31).get();
            case 5:
                List list6 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Boolean) com.google.android.gms.internal.measurement.e3.f17140a.b("measurement.config.default_flag_values", true, 10).get();
            case 6:
                List list7 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.max_bundle_size", 65536L, 66).get()).longValue());
            case 7:
                List list8 = e0.f35449a;
                return (Boolean) com.google.android.gms.internal.measurement.a4.f17039a.get();
            case 8:
                List list9 = e0.f35449a;
                return (Boolean) j4.f17357a.get();
            case 9:
                List list10 = e0.f35449a;
                return (Boolean) s5.f17636a.get();
            case 10:
                List list11 = e0.f35449a;
                return (Boolean) com.google.android.gms.internal.measurement.x3.f17783a.get();
            case 11:
                List list12 = e0.f35449a;
                return (Boolean) f5.f17166a.get();
            case 12:
                List list13 = e0.f35449a;
                return (Boolean) l5.f17406a.get();
            case 13:
                List list14 = e0.f35449a;
                r4.f17599b.get();
                return (Boolean) t4.f17655a.b("measurement.rb.attribution.client2", true, 1).get();
            case 14:
                List list15 = e0.f35449a;
                r4.f17599b.get();
                return (Boolean) t4.f17655a.b("measurement.rb.attribution.enable_trigger_redaction", true, 7).get();
            case 15:
                List list16 = e0.f35449a;
                return (Boolean) w4.f17746a.get();
            case 16:
                List list17 = e0.f35449a;
                return (Boolean) z4.f17851b.get();
            case 17:
                List list18 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.max_events_per_day", 100000L, 71).get()).longValue());
            case 18:
                return new Boolean(((Boolean) com.google.android.gms.internal.measurement.g4.f17214a.get()).booleanValue());
            case 19:
                return new Boolean(((Boolean) n4.f17475a.get()).booleanValue());
            default:
                return new Boolean(((Boolean) i5.f17317a.get()).booleanValue());
        }
    }

    @Override // z4.b
    public void b() {
    }

    @Override // z4.b
    public void c(int i4, Object obj) {
    }
}
