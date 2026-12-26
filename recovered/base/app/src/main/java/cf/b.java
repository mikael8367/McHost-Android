package cf;

import java.io.File;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3265a;

    public /* synthetic */ b(int i4) {
        this.f3265a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3265a) {
            case 0:
                return jg.i((Long) ((vf.g) obj2).f34446b, (Long) ((vf.g) obj).f34446b);
            case 1:
                return jg.i(Instant.parse(((JSONObject) obj2).getString("date_published")), Instant.parse(((JSONObject) obj).getString("date_published")));
            case 2:
                return jg.i(((File) obj).getName(), ((File) obj2).getName());
            case 3:
                return jg.i(((File) obj).getName(), ((File) obj2).getName());
            case 4:
                return jg.i(((r0) obj).f4725a.getName(), ((r0) obj2).f4725a.getName());
            case 5:
                return jg.i(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            case 6:
                return jg.i(((dc) obj2).f3527h, ((dc) obj).f3527h);
            case 7:
                return jg.i(((File) obj).getName(), ((File) obj2).getName());
            case 8:
                return jg.i(((File) obj).getName(), ((File) obj2).getName());
            case 9:
                String name = ((File) obj).getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                Locale US = Locale.US;
                String strC = x8.b.c(US, "US", name, US, "toLowerCase(...)");
                String name2 = ((File) obj2).getName();
                kotlin.jvm.internal.m.e(name2, "getName(...)");
                kotlin.jvm.internal.m.e(US, "US");
                String lowerCase = name2.toLowerCase(US);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                return jg.i(strC, lowerCase);
            case 10:
                return jg.i(Long.valueOf(((yj) obj2).f5390e), Long.valueOf(((yj) obj).f5390e));
            case 11:
                String name3 = ((File) obj).getName();
                kotlin.jvm.internal.m.e(name3, "getName(...)");
                Locale US2 = Locale.US;
                String strC2 = x8.b.c(US2, "US", name3, US2, "toLowerCase(...)");
                String name4 = ((File) obj2).getName();
                kotlin.jvm.internal.m.e(name4, "getName(...)");
                kotlin.jvm.internal.m.e(US2, "US");
                String lowerCase2 = name4.toLowerCase(US2);
                kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
                return jg.i(strC2, lowerCase2);
            case 12:
                return jg.i(((File) obj).getName(), ((File) obj2).getName());
            case 13:
                return jg.i(((dc) obj2).f3527h, ((dc) obj).f3527h);
            case 14:
                wd wdVar = ((ge) obj2).f3807i;
                wd wdVar2 = wd.f5198a;
                return jg.i(Boolean.valueOf(wdVar == wdVar2), Boolean.valueOf(((ge) obj).f3807i == wdVar2));
            case 15:
                return jg.i(((File) obj2).getName(), ((File) obj).getName());
            case 16:
                return jg.i(Long.valueOf(((JSONObject) obj2).optLong("downloads")), Long.valueOf(((JSONObject) obj).optLong("downloads")));
            case 17:
                return jg.i(Instant.parse(((JSONObject) obj2).getString("date_published")), Instant.parse(((JSONObject) obj).getString("date_published")));
            case 18:
                return jg.i(Long.valueOf(((JSONObject) obj2).optLong("followers")), Long.valueOf(((JSONObject) obj).optLong("followers")));
            case 19:
                return jg.i(((JSONObject) obj2).optString("published"), ((JSONObject) obj).optString("published"));
            case 20:
                return jg.i(((JSONObject) obj2).optString("updated"), ((JSONObject) obj).optString("updated"));
            case 21:
                return jg.i(Long.valueOf(((JSONObject) obj2).optLong("downloads")), Long.valueOf(((JSONObject) obj).optLong("downloads")));
            case 22:
                return jg.i(((ci) obj2).f3441n, ((ci) obj).f3441n);
            case 23:
                return jg.i(((ci) obj2).f3442o, ((ci) obj).f3442o);
            case 24:
                return jg.i(Long.valueOf(((ci) obj2).f3440m), Long.valueOf(((ci) obj).f3440m));
            case 25:
                return jg.i(Long.valueOf(((ci) obj2).f3440m), Long.valueOf(((ci) obj).f3440m));
            case 26:
                List list = ui.f5034a;
                return jg.i(Integer.valueOf(ui.a(((si) obj2).f4864a)), Integer.valueOf(ui.a(((si) obj).f4864a)));
            case 27:
                return jg.i(Long.valueOf(((zj) obj).f5455b), Long.valueOf(((zj) obj2).f5455b));
            default:
                return jg.i(Boolean.valueOf(((cc) obj2).j), Boolean.valueOf(((cc) obj).j));
        }
    }
}
