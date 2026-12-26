package v8;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.unity3d.services.UnityAdsConstants;
import g4.c0;
import s.f0;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f34206d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f34207e = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y8.d f34208c;

    public static AlertDialog g(Activity activity, int i4, w8.r rVar, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i4 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(w8.q.b(activity, i4));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i4 == 1) {
            string = resources.getString(com.fatfrog.mchost.R.string.common_google_play_services_install_button);
        } else if (i4 != 2) {
            string = i4 != 3 ? resources.getString(R.string.ok) : resources.getString(com.fatfrog.mchost.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.fatfrog.mchost.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, rVar);
        }
        String strA = w8.q.a(activity, i4);
        if (strA != null) {
            builder.setTitle(strA);
        }
        Log.w("GoogleApiAvailability", l.c.e(i4, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void j(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof g4.p) {
                c0 c0VarH = ((g4.p) activity).h();
                k kVar = new k();
                z.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                kVar.C0 = alertDialog;
                if (onCancelListener != null) {
                    kVar.D0 = onCancelListener;
                }
                kVar.f21996z0 = false;
                kVar.A0 = true;
                c0VarH.getClass();
                g4.a aVar = new g4.a(c0VarH);
                aVar.f21911o = true;
                aVar.e(0, kVar, str);
                aVar.d(false);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        c cVar = new c();
        z.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        cVar.f34199a = alertDialog;
        if (onCancelListener != null) {
            cVar.f34200b = onCancelListener;
        }
        cVar.show(fragmentManager, str);
    }

    @Override // v8.f
    public final int c(Context context) {
        return d(context, f.f34209a);
    }

    public final void f(GoogleApiActivity googleApiActivity, int i4, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogG = g(googleApiActivity, i4, new w8.r(super.b(i4, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogG == null) {
            return;
        }
        j(googleApiActivity, alertDialogG, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void h(Activity activity, com.google.android.gms.common.api.internal.h hVar, int i4, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogG = g(activity, i4, new w8.r(super.b(i4, activity, "d"), hVar, 1), onCancelListener);
        if (alertDialogG == null) {
            return;
        }
        j(activity, alertDialogG, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void i(Context context, int i4, PendingIntent pendingIntent) {
        int i10;
        Log.w("GoogleApiAvailability", f0.n("GMS core API Availability. ConnectionResult=", i4, ", tag=null"), new IllegalArgumentException());
        if (i4 == 18) {
            new l(this, context).sendEmptyMessageDelayed(1, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
            return;
        }
        if (pendingIntent == null) {
            if (i4 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = i4 == 6 ? w8.q.e(context, "common_google_play_services_resolution_required_title") : w8.q.a(context, i4);
        if (strE == null) {
            strE = context.getResources().getString(com.fatfrog.mchost.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i4 == 6 || i4 == 19) ? w8.q.d(context, "common_google_play_services_resolution_required_text", w8.q.c(context)) : w8.q.b(context, i4);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        z.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        t2.n nVar = new t2.n(context, null);
        nVar.f32784m = true;
        nVar.c(16, true);
        nVar.f32777e = t2.n.b(strE);
        t2.l lVar = new t2.l();
        lVar.f32772b = t2.n.b(strD);
        nVar.e(lVar);
        PackageManager packageManager = context.getPackageManager();
        if (b9.b.f2200c == null) {
            b9.b.f2200c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        boolean zBooleanValue = b9.b.f2200c.booleanValue();
        int i11 = R.drawable.stat_sys_warning;
        if (zBooleanValue) {
            int i12 = context.getApplicationInfo().icon;
            if (i12 != 0) {
                i11 = i12;
            }
            nVar.f32790s.icon = i11;
            nVar.j = 2;
            if (b9.b.l(context)) {
                nVar.f32774b.add(new t2.h(2131230813, resources.getString(com.fatfrog.mchost.R.string.common_open_on_phone), pendingIntent));
            } else {
                nVar.f32779g = pendingIntent;
            }
        } else {
            nVar.f32790s.icon = R.drawable.stat_sys_warning;
            nVar.f32790s.tickerText = t2.n.b(resources.getString(com.fatfrog.mchost.R.string.common_google_play_services_notification_ticker));
            nVar.f32790s.when = System.currentTimeMillis();
            nVar.f32779g = pendingIntent;
            nVar.f32778f = t2.n.b(strD);
        }
        synchronized (f34206d) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.fatfrog.mchost.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        nVar.f32788q = "com.google.android.gms.availability";
        Notification notificationA = nVar.a();
        if (i4 == 1 || i4 == 2 || i4 == 3) {
            i.f34211a.set(false);
            i10 = 10436;
        } else {
            i10 = 39789;
        }
        notificationManager.notify(i10, notificationA);
    }
}
