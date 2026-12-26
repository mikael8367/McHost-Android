package qf;

import android.content.Context;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f31101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f31102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f31103c;

    static {
        wf.z.p0(new vf.g("Initializing system...", Integer.valueOf(R.string.bs_init)), new vf.g("Preparing JRE...", Integer.valueOf(R.string.bs_jre_prepare)), new vf.g("Starting JRE...", Integer.valueOf(R.string.bs_jre_start)), new vf.g("Starting Minecraft...", Integer.valueOf(R.string.bs_mc_start)), new vf.g("Downloading Paper setup files...", Integer.valueOf(R.string.bs_paper_download)), new vf.g("Paper Bootstrap...", Integer.valueOf(R.string.bs_paper_setup)), new vf.g("Remapping...", Integer.valueOf(R.string.bs_files)), new vf.g("Loading mods...", Integer.valueOf(R.string.bs_mods)), new vf.g("Preparing world...", Integer.valueOf(R.string.bs_world)), new vf.g("Opening port...", Integer.valueOf(R.string.bs_port)), new vf.g("Repairing the modpack...", Integer.valueOf(R.string.bs_repair)), new vf.g("Server failed", Integer.valueOf(R.string.bs_failed)), new vf.g("Startup failed", Integer.valueOf(R.string.bs_start_failed)), new vf.g("Incompatible mods", Integer.valueOf(R.string.bs_incompatible)));
        f31101a = wf.z.p0(new vf.g("Uploaded reports deleted", Integer.valueOf(R.string.dn_deleted)), new vf.g("Sign in to enable automatic reports.", Integer.valueOf(R.string.dn_sign_in_auto)), new vf.g("Sign in to send a report. New reports will belong to your signed-in account.", Integer.valueOf(R.string.dn_sign_in_send)), new vf.g("Automatic delivery was interrupted. Delete this report or enable automatic reporting to retry it.", Integer.valueOf(R.string.dn_interrupted)), new vf.g("Report queued", Integer.valueOf(R.string.dn_queued)), new vf.g("Sign in to delete your reports.", Integer.valueOf(R.string.dn_sign_in_delete)), new vf.g("Deletion queued. Stay signed in until it completes.", Integer.valueOf(R.string.dn_delete_queued)));
        f31102b = wf.z.p0(new vf.g("Ads are not available right now.", Integer.valueOf(R.string.ad_unavailable)), new vf.g("The ad could not load. Please try again later.", Integer.valueOf(R.string.ad_load_failed)), new vf.g("Ads are not available right now. Check your privacy choices and try again.", Integer.valueOf(R.string.ad_privacy)), new vf.g("The ad is taking longer to load. Please try again shortly.", Integer.valueOf(R.string.ad_slow)), new vf.g("The ad could not be shown. Please try again.", Integer.valueOf(R.string.ad_show_failed)), new vf.g("Ad closed before the end.", Integer.valueOf(R.string.ad_closed_early)));
        vf.g gVar = new vf.g("Modrinth connection interrupted. Please retry.", Integer.valueOf(R.string.pf_connection));
        vf.g gVar2 = new vf.g("Stop the server before creating a checkpoint or updating plugins.", Integer.valueOf(R.string.pf_stop_first));
        vf.g gVar3 = new vf.g("Wait for the server to finish starting before changing plugins.", Integer.valueOf(R.string.pf_wait_start));
        vf.g gVar4 = new vf.g("Another plugin operation is in progress for this server. Please retry.", Integer.valueOf(R.string.pf_busy));
        Integer numValueOf = Integer.valueOf(R.string.pf_storage);
        f31103c = wf.z.p0(gVar, gVar2, gVar3, gVar4, new vf.g("Not enough storage to install these plugins.", numValueOf), new vf.g("Not enough storage for plugin dependencies.", numValueOf), new vf.g("No newer compatible release is available.", Integer.valueOf(R.string.pf_no_update)), new vf.g("Cannot create the plugins folder. Free up some storage and try again.", Integer.valueOf(R.string.pf_folder)), new vf.g("Plugins require an installed Paper server with a known Minecraft version.", Integer.valueOf(R.string.pf_needs_paper)), new vf.g("A required external dependency cannot be installed automatically.", Integer.valueOf(R.string.pf_external_dep)), new vf.g("Manual plugins are present. Check their dependencies and manage removal through Files to avoid breaking them.", Integer.valueOf(R.string.pf_manual_present)), new vf.g("Plugin metadata changed. Please retry.", Integer.valueOf(R.string.pf_metadata_changed)));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public static String a(String str) {
        Object objI;
        Integer num = (Integer) f31103c.get(str);
        if (num == null) {
            return str;
        }
        int iIntValue = num.intValue();
        Context context = c.f30553c;
        if (context == null) {
            return str;
        }
        try {
            objI = context.getString(iIntValue);
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        String str2 = (String) objI;
        return str2 == null ? str : str2;
    }

    public static String b(xe.l route) {
        Object objI;
        Object objI2;
        kotlin.jvm.internal.m.f(route, "route");
        String str = route.f36006a;
        if (str.equals("auto")) {
            Context context = c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.rt_auto);
                } catch (Throwable th2) {
                    objI2 = cf.n5.i(th2);
                }
                String str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str2 != null) {
                    return str2;
                }
            }
            return "Auto";
        }
        if (!str.equals("local_wifi")) {
            return route.f36007b;
        }
        Context context2 = c.f30553c;
        if (context2 != null) {
            try {
                objI = context2.getString(R.string.play_mode_home);
            } catch (Throwable th3) {
                objI = cf.n5.i(th3);
            }
            String str3 = (String) (objI instanceof vf.h ? null : objI);
            if (str3 != null) {
                return str3;
            }
        }
        return "Home Wi-Fi";
    }
}
