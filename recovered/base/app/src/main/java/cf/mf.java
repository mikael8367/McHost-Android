package cf;

import android.content.Context;
import com.fatfrog.mchost.R;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class mf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f4339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f4340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f4341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f4342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f4343e;

    static {
        Integer numValueOf = Integer.valueOf(R.string.rst_checkpoints_full);
        Integer numValueOf2 = Integer.valueOf(R.string.rst_import_too_large);
        Integer numValueOf3 = Integer.valueOf(R.string.rst_checkpoint_paper_only);
        Integer numValueOf4 = Integer.valueOf(R.string.rst_import_version);
        Integer numValueOf5 = Integer.valueOf(R.string.rst_damaged);
        Integer numValueOf6 = Integer.valueOf(R.string.rst_cannot_auto);
        vf.g gVar = new vf.g("This backup has no recorded server version. Automatic restore is unavailable.", numValueOf6);
        vf.g gVar2 = new vf.g("Restore requires a ready managed Paper server.", numValueOf6);
        vf.g gVar3 = new vf.g("The original Paper version has changed. Automatic restore is unavailable.", numValueOf6);
        vf.g gVar4 = new vf.g("The server version changed. This checkpoint cannot be restored automatically.", numValueOf6);
        vf.g gVar5 = new vf.g("Checkpoints require a ready managed Paper server.", numValueOf6);
        vf.g gVar6 = new vf.g("This server has no recorded Paper build. Automatic checkpoints are unavailable.", numValueOf6);
        Integer numValueOf7 = Integer.valueOf(R.string.rst_folder_busy);
        vf.g gVar7 = new vf.g("Restore destination must be empty", numValueOf7);
        Integer numValueOf8 = Integer.valueOf(R.string.rst_storage);
        Map mapP0 = wf.z.p0(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, new vf.g("Not enough space for a safe backup", numValueOf8), new vf.g("No server slot available.", Integer.valueOf(R.string.t_b9f59727c7)));
        List listA = a();
        int iJ0 = wf.a0.j0(wf.n.T(listA, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        for (Object obj : listA) {
            linkedHashMap.put(obj, numValueOf5);
        }
        f4339a = wf.z.t0(mapP0, linkedHashMap);
        Map mapP1 = wf.z.p0(new vf.g("Choose a server with the same Minecraft, Paper build and Java version as this backup.", numValueOf4), new vf.g("This archive has no recorded Paper version.", numValueOf4), new vf.g("This is not a primary world backup.", numValueOf5), new vf.g("Invalid world archive path.", numValueOf5), new vf.g("Unsafe or duplicate archive entry.", numValueOf5), new vf.g("Too many world files.", numValueOf5), new vf.g("Not enough free storage.", numValueOf8), new vf.g("World archive exceeds the storage limit.", numValueOf2), new vf.g("Not enough space for a safe backup", numValueOf8));
        List listA2 = a();
        int iJ1 = wf.a0.j0(wf.n.T(listA2, 10));
        if (iJ1 < 16) {
            iJ1 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iJ1);
        for (Object obj2 : listA2) {
            linkedHashMap2.put(obj2, numValueOf5);
        }
        f4340b = wf.z.t0(mapP1, linkedHashMap2);
        f4341c = wf.z.p0(new vf.g("Ten checkpoints are stored. Remove an older checkpoint before continuing.", numValueOf), new vf.g("Not enough space for a safe backup", numValueOf8), new vf.g("Checkpoints require a ready managed Paper server.", numValueOf3), new vf.g("This server has no recorded Paper build. Automatic checkpoints are unavailable.", numValueOf3));
        f4342d = wf.a0.k0(new vf.g("Not enough free storage.", numValueOf8));
        f4343e = wf.z.p0(new vf.g(numValueOf6, "This backup cannot be restored automatically. The original server must be a ready Paper server with the same version as when the backup was made."), new vf.g(numValueOf7, "The folder for the new server is not empty, so nothing was restored. Please try again."), new vf.g(numValueOf8, "There is not enough free storage on the phone. Free some space and try again."), new vf.g(numValueOf5, "This backup is incomplete or damaged. Choose another backup."), new vf.g(numValueOf4, "This backup was made with another Minecraft or Paper version. Import it into a server with the same version."), new vf.g(Integer.valueOf(R.string.rst_import_failed), "The world backup could not be imported. Choose a McHost world backup (ZIP) and try again."), new vf.g(numValueOf, "Ten checkpoints are saved already. Remove an older checkpoint first."), new vf.g(numValueOf2, "This world backup is too large to import (over 4 GB)."), new vf.g(numValueOf3, "Recovery checkpoints work only for a ready Paper server."), new vf.g(Integer.valueOf(R.string.rst_restored_name), "%1$s (restored)"), new vf.g(Integer.valueOf(R.string.rst_other_server), "Another server"));
    }

    public static List a() {
        return th.F("Backup directory is missing or unsafe", "This backup has no integrity manifest", "Backup manifest is too large", "Unknown backup format", "Invalid backup file count", "Unsafe backup path", "Backup contains a symbolic link", "Backup file is missing", "Backup integrity check failed", "Unexpected backup data", "Backup contents changed");
    }

    public static String b(Exception exc) {
        return e(exc, f4339a, R.string.t_72786bcc2b, "Restore failed. The original server is unchanged.");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.Map] */
    public static String c(String name) {
        Object objI;
        Object objI2;
        kotlin.jvm.internal.m.f(name, "name");
        Integer numValueOf = Integer.valueOf(R.string.rst_restored_name);
        String fallback = (String) wf.z.m0(numValueOf, f4343e);
        kotlin.jvm.internal.m.f(fallback, "fallback");
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI2 = context.getString(R.string.rst_restored_name);
            } catch (Throwable th2) {
                objI2 = n5.i(th2);
            }
            if (objI2 instanceof vf.h) {
                objI2 = null;
            }
            String str = (String) objI2;
            if (str != null) {
                fallback = str;
            }
        }
        try {
            objI = Integer.valueOf(String.format(fallback, Arrays.copyOf(new Object[]{""}, 1)).length());
        } catch (Throwable th3) {
            objI = n5.i(th3);
        }
        if (objI instanceof vf.h) {
            objI = 12;
        }
        return qf.c.b(new Object[]{sg.k.T0(Math.max(8, 48 - ((Number) objI).intValue()), sg.k.V0(name).toString())}, R.string.rst_restored_name, (String) wf.z.m0(numValueOf, f4343e));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public static String d() {
        Object objI;
        String fallback = (String) wf.z.m0(Integer.valueOf(R.string.rst_storage), f4343e);
        kotlin.jvm.internal.m.f(fallback, "fallback");
        Context context = qf.c.f30553c;
        if (context == null) {
            return fallback;
        }
        try {
            objI = context.getString(R.string.rst_storage);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        String str = (String) objI;
        return str == null ? fallback : str;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.Map] */
    public static String e(Throwable th2, Map map, int i4, String fallback) {
        Object objI;
        Object objI2;
        String message = th2.getMessage();
        if ((th2 instanceof nf) && message != null && !sg.k.s0(message)) {
            return message;
        }
        if ((th2 instanceof be) && message != null && qf.w5.f31103c.keySet().contains(message)) {
            return qf.w5.a(message);
        }
        if ((th2 instanceof ad) && ((ad) th2).f3230a == zc.INSUFFICIENT_STORAGE) {
            return d();
        }
        if (message != null && sg.k.e0(message, "ENOSPC", true)) {
            return d();
        }
        if (message == null || map.get(message) == null) {
            kotlin.jvm.internal.m.f(fallback, "fallback");
            Context context = qf.c.f30553c;
            if (context == null) {
                return fallback;
            }
            try {
                objI = context.getString(i4);
            } catch (Throwable th3) {
                objI = n5.i(th3);
            }
            String str = (String) (objI instanceof vf.h ? null : objI);
            return str == null ? fallback : str;
        }
        int iIntValue = ((Number) wf.z.m0(message, map)).intValue();
        String str2 = (String) f4343e.get(wf.z.m0(message, map));
        if (str2 != null) {
            message = str2;
        }
        Context context2 = qf.c.f30553c;
        if (context2 == null) {
            return message;
        }
        try {
            objI2 = context2.getString(iIntValue);
        } catch (Throwable th4) {
            objI2 = n5.i(th4);
        }
        String str3 = (String) (objI2 instanceof vf.h ? null : objI2);
        return str3 == null ? message : str3;
    }
}
