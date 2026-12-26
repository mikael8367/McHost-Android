package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import com.fatfrog.mchost.R;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oi0 extends uh implements iu {
    public static final /* synthetic */ int D = 0;
    public String C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f11332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f11333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final se0 f11334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.p f11335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ji0 f11336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11337f;

    public oi0(Context context, ji0 ji0Var, a8.p pVar, se0 se0Var) {
        super("com.google.android.gms.ads.internal.offline.IOfflineUtils");
        this.f11332a = new HashMap();
        this.f11333b = context;
        this.f11334c = se0Var;
        this.f11335d = pVar;
        this.f11336e = ji0Var;
    }

    public static void j4(Context context, se0 se0Var, ji0 ji0Var, String str, String str2, Map map) {
        String strA;
        u7.k kVar = u7.k.C;
        String str3 = true != kVar.f33314h.i(context) ? "offline" : "online";
        if (se0Var != null) {
            bc0 bc0VarA = se0Var.a();
            bc0VarA.v("gqi", str);
            bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, str2);
            bc0VarA.v("device_connectivity", str3);
            kVar.f33316k.getClass();
            bc0VarA.v("event_timestamp", String.valueOf(System.currentTimeMillis()));
            for (Map.Entry entry : map.entrySet()) {
                bc0VarA.v((String) entry.getKey(), (String) entry.getValue());
            }
            strA = ((se0) bc0VarA.f6536c).f12808a.f14553f.a((ConcurrentHashMap) bc0VarA.f6535b);
        } else {
            strA = "";
        }
        String str4 = strA;
        u7.k.C.f33316k.getClass();
        sb sbVar = new sb(2, System.currentTimeMillis(), str, str4);
        ji0Var.getClass();
        ji0Var.k(new u50(7, (Object) ji0Var, (Object) sbVar, false));
    }

    public static final PendingIntent k4(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str3);
        intent.setData(new Uri.Builder().scheme("offline").authority(str2).build());
        if (Build.VERSION.SDK_INT < 29 || !str.equals("offline_notification_clicked")) {
            intent.setClassName(context, "com.google.android.gms.ads.AdService");
            return PendingIntent.getService(context, 0, b41.a(intent, 1140850688), 1140850688);
        }
        intent.setClassName(context, "com.google.android.gms.ads.NotificationHandlerActivity");
        return PendingIntent.getActivity(context, 0, b41.a(intent, 201326592), 201326592);
    }

    public static String p4(int i4, String str) {
        Resources resourcesC = u7.k.C.f33314h.c();
        if (resourcesC == null) {
            return str;
        }
        try {
            return resourcesC.getString(i4);
        } catch (Resources.NotFoundException unused) {
            return str;
        }
    }

    @Override // com.google.android.gms.internal.ads.iu
    public final void D(e9.a aVar) {
        ii0 ii0Var = (ii0) e9.b.G1(aVar);
        Activity activity = ii0Var.f9066a;
        y7.d dVar = ii0Var.f9067b;
        this.f11337f = ii0Var.f9068c;
        this.C = ii0Var.f9069d;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.X9)).booleanValue()) {
            l4(activity, dVar);
            return;
        }
        o4(this.f11337f, "dialog_impression", w71.f14129d);
        z7.d0 d0Var = u7.k.C.f33309c;
        AlertDialog.Builder builderK = z7.d0.k(activity);
        builderK.setTitle(p4(R.string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(p4(R.string.offline_opt_in_message, "We'll send you a notification with a link to the advertiser site.")).setPositiveButton(p4(R.string.offline_opt_in_confirm, "OK"), new ni0(this, activity, dVar, 1)).setNegativeButton(p4(R.string.offline_opt_in_decline, "No thanks"), new li0(this, dVar, 0)).setOnCancelListener(new mi0(this, dVar, 0));
        builderK.create().show();
    }

    @Override // com.google.android.gms.internal.ads.iu
    public final void I3(String[] strArr, int[] iArr, e9.a aVar) {
        for (int i4 = 0; i4 < strArr.length; i4++) {
            if (strArr[i4].equals("android.permission.POST_NOTIFICATIONS")) {
                ii0 ii0Var = (ii0) e9.b.G1(aVar);
                Activity activity = ii0Var.f9066a;
                y7.d dVar = ii0Var.f9067b;
                HashMap map = new HashMap();
                if (iArr[i4] == 0) {
                    map.put("dialog_action", "confirm");
                    m4();
                    n4(activity, dVar);
                } else {
                    map.put("dialog_action", "dismiss");
                    if (dVar != null) {
                        dVar.c();
                    }
                }
                o4(this.f11337f, "asnpdc", map);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.iu
    public final void T(Intent intent) {
        ji0 ji0Var = this.f11336e;
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra != null) {
            if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
                String stringExtra2 = intent.getStringExtra("gws_query_id");
                String stringExtra3 = intent.getStringExtra("uri");
                ey eyVar = u7.k.C.f33314h;
                Context context = this.f11333b;
                boolean zI = eyVar.i(context);
                HashMap map = new HashMap();
                char c10 = 2;
                if (stringExtra.equals("offline_notification_clicked")) {
                    map.put("offline_notification_action", "offline_notification_clicked");
                    c10 = true == zI ? (char) 1 : (char) 2;
                    map.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                    map.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                    try {
                        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                        if (launchIntentForPackage == null) {
                            launchIntentForPackage = new Intent("android.intent.action.VIEW");
                            launchIntentForPackage.setData(Uri.parse(stringExtra3));
                        }
                        launchIntentForPackage.addFlags(268435456);
                        context.startActivity(launchIntentForPackage);
                        map.put("olaa", "olas");
                    } catch (ActivityNotFoundException unused) {
                        map.put("olaa", "olaf");
                    }
                } else {
                    map.put("offline_notification_action", "offline_notification_dismissed");
                }
                o4(stringExtra2, "offline_notification_action", map);
                try {
                    SQLiteDatabase writableDatabase = ji0Var.getWritableDatabase();
                    if (c10 == 1) {
                        ji0Var.f9402b.execute(new s1(7, writableDatabase, stringExtra2, this.f11335d));
                    } else {
                        writableDatabase.delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{stringExtra2, Integer.toString(0)});
                    }
                } catch (SQLiteException e10) {
                    String strConcat = "Failed to get writable offline buffering database: ".concat(e10.toString());
                    int i4 = z7.z.f37050b;
                    a8.m.c(strConcat);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        switch (i4) {
            case 1:
                Intent intent = (Intent) vh.b(parcel, Intent.CREATOR);
                vh.f(parcel);
                T(intent);
                break;
            case 2:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                String string = parcel.readString();
                String string2 = parcel.readString();
                vh.f(parcel);
                j3(aVarZ1, new x7.a(string, string2, ""));
                break;
            case 3:
                zzg();
                break;
            case 4:
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                D(aVarZ2);
                break;
            case 5:
                String[] strArrCreateStringArray = parcel.createStringArray();
                int[] iArrCreateIntArray = parcel.createIntArray();
                e9.a aVarZ3 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                I3(strArrCreateStringArray, iArrCreateIntArray, aVarZ3);
                break;
            case 6:
                e9.a aVarZ4 = e9.b.z1(parcel.readStrongBinder());
                x7.a aVar = (x7.a) vh.b(parcel, x7.a.CREATOR);
                vh.f(parcel);
                j3(aVarZ4, aVar);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    public final void i4(String str, ib0 ib0Var) {
        go goVar;
        String string = "";
        String strF = ib0Var.f();
        String strA = ib0Var.a();
        if (TextUtils.isEmpty(strF)) {
            strF = strA != null ? strA : "";
        }
        go goVarB = ib0Var.b();
        if (goVarB != null) {
            try {
                string = goVarB.zzb().toString();
            } catch (RemoteException unused) {
            }
        }
        synchronized (ib0Var) {
            goVar = ib0Var.f8999s;
        }
        Drawable drawable = null;
        if (goVar != null) {
            try {
                e9.a aVarZza = goVar.zza();
                if (aVarZza != null) {
                    drawable = (Drawable) e9.b.G1(aVarZza);
                }
            } catch (RemoteException unused2) {
            }
        }
        this.f11332a.put(str, new hi0(strF, string, drawable));
    }

    @Override // com.google.android.gms.internal.ads.iu
    public final void j3(e9.a aVar, x7.a aVar2) {
        Bitmap bitmapDecodeStream;
        String str;
        Context context = (Context) e9.b.G1(aVar);
        String str2 = aVar2.f35340a;
        String str3 = aVar2.f35341b;
        String str4 = aVar2.f35342c;
        hi0 hi0Var = (hi0) this.f11332a.get(this.f11337f);
        String str5 = hi0Var == null ? "" : hi0Var.f8663a;
        u7.k.C.f33312f.getClass();
        ul ulVar = yl.Z9;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        NotificationChannel notificationChannel = new NotificationChannel("offline_notification_channel", "AdMob Offline Notifications", ((Integer) wlVar.a(ulVar)).intValue());
        notificationChannel.setShowBadge(false);
        ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        PendingIntent pendingIntentK4 = k4(context, "offline_notification_clicked", str3, str2);
        PendingIntent pendingIntentK5 = k4(context, "offline_notification_dismissed", str3, str2);
        t2.n nVar = new t2.n(context, "offline_notification_channel");
        if (TextUtils.isEmpty(str5)) {
            nVar.f32777e = t2.n.b(p4(R.string.offline_notification_title, "You are back online! Let's pick up where we left off"));
        } else {
            nVar.f32777e = t2.n.b(String.format(p4(R.string.offline_notification_title_with_advertiser, "You are back online! Continue learning about %s"), str5));
        }
        nVar.c(16, true);
        nVar.f32790s.deleteIntent = pendingIntentK5;
        nVar.f32779g = pendingIntentK4;
        nVar.f32790s.icon = context.getApplicationInfo().icon;
        nVar.j = ((Integer) wlVar2.a(yl.Y9)).intValue();
        if (!((Boolean) wlVar2.a(yl.f14899aa)).booleanValue() || str4.isEmpty()) {
            bitmapDecodeStream = null;
        } else {
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str4).openConnection().getInputStream());
            } catch (IOException unused) {
                bitmapDecodeStream = null;
            }
        }
        if (bitmapDecodeStream != null) {
            try {
                nVar.d(bitmapDecodeStream);
                t2.k kVar = new t2.k();
                IconCompat iconCompat = new IconCompat(1);
                iconCompat.f1234b = bitmapDecodeStream;
                kVar.f32769b = iconCompat;
                kVar.f32770c = null;
                kVar.f32771d = true;
                nVar.e(kVar);
            } catch (Resources.NotFoundException unused2) {
            }
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        HashMap map = new HashMap();
        try {
            notificationManager.notify(str3, 54321, nVar.a());
            str = "offline_notification_impression";
        } catch (IllegalArgumentException e10) {
            map.put("notification_not_shown_reason", e10.getMessage());
            str = "offline_notification_failed";
        }
        o4(str3, str, map);
    }

    public final void l4(Activity activity, y7.d dVar) {
        z7.d0 d0Var = u7.k.C.f33309c;
        if (new t2.t(activity).f32813b.areNotificationsEnabled()) {
            m4();
            n4(activity, dVar);
            return;
        }
        int i4 = Build.VERSION.SDK_INT;
        w71 w71Var = w71.f14129d;
        if (i4 >= 33) {
            activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 12345);
            o4(this.f11337f, "asnpdi", w71Var);
        } else {
            AlertDialog.Builder builderK = z7.d0.k(activity);
            builderK.setTitle(p4(R.string.notifications_permission_title, "Allow app to send you notifications?")).setPositiveButton(p4(R.string.notifications_permission_confirm, "Allow"), new ni0(this, activity, dVar, 0)).setNegativeButton(p4(R.string.notifications_permission_decline, "Don't allow"), new li0(this, dVar, 1)).setOnCancelListener(new mi0(this, dVar, 1));
            builderK.create().show();
            o4(this.f11337f, "rtsdi", w71Var);
        }
    }

    public final void m4() {
        boolean zZzg;
        boolean zZze;
        try {
            z7.d0 d0Var = u7.k.C.f33309c;
            Context context = this.f11333b;
            z7.t tVarB = z7.d0.b(context);
            e9.b bVar = new e9.b(context);
            String str = this.C;
            String str2 = this.f11337f;
            hi0 hi0Var = (hi0) this.f11332a.get(str2);
            zZzg = tVarB.zzg(bVar, new x7.a(str, str2, hi0Var == null ? "" : hi0Var.f8664b));
            if (zZzg) {
                zZze = true;
            } else {
                try {
                    zZze = tVarB.zze(new e9.b(context), this.C, this.f11337f);
                } catch (RemoteException e10) {
                    e = e10;
                    int i4 = z7.z.f37050b;
                    a8.m.d("Failed to schedule offline notification poster.", e);
                    zZze = zZzg;
                }
            }
        } catch (RemoteException e11) {
            e = e11;
            zZzg = false;
        }
        if (zZze) {
            return;
        }
        this.f11336e.I(this.f11337f);
        o4(this.f11337f, "offline_notification_worker_not_scheduled", w71.f14129d);
    }

    public final void n4(Activity activity, y7.d dVar) {
        XmlResourceParser layout;
        AlertDialog alertDialogCreate;
        u7.k kVar = u7.k.C;
        z7.d0 d0Var = kVar.f33309c;
        AlertDialog.Builder onCancelListener = z7.d0.k(activity).setOnCancelListener(new p00(dVar, 2));
        Resources resourcesC = kVar.f33314h.c();
        if (resourcesC == null) {
            layout = null;
        } else {
            try {
                layout = resourcesC.getLayout(R.layout.offline_ads_dialog);
            } catch (Resources.NotFoundException unused) {
                layout = null;
            }
        }
        if (layout == null) {
            onCancelListener.setMessage(p4(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            alertDialogCreate = onCancelListener.create();
        } else {
            try {
                View viewInflate = activity.getLayoutInflater().inflate(layout, (ViewGroup) null);
                onCancelListener.setView(viewInflate);
                String str = this.f11337f;
                HashMap map = this.f11332a;
                hi0 hi0Var = (hi0) map.get(str);
                String str2 = hi0Var == null ? "" : hi0Var.f8663a;
                if (!TextUtils.isEmpty(str2)) {
                    TextView textView = (TextView) viewInflate.findViewById(R.id.offline_dialog_advertiser_name);
                    textView.setVisibility(0);
                    textView.setText(str2);
                }
                hi0 hi0Var2 = (hi0) map.get(this.f11337f);
                Drawable drawable = hi0Var2 != null ? hi0Var2.f8665c : null;
                if (drawable != null) {
                    ((ImageView) viewInflate.findViewById(R.id.offline_dialog_image)).setImageDrawable(drawable);
                }
                alertDialogCreate = onCancelListener.create();
                alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            } catch (Resources.NotFoundException unused2) {
                onCancelListener.setMessage(p4(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
                alertDialogCreate = onCancelListener.create();
            }
        }
        alertDialogCreate.show();
        Timer timer = new Timer();
        timer.schedule(new ki0(this, alertDialogCreate, timer, dVar), 3000L);
    }

    public final void o4(String str, String str2, Map map) {
        j4(this.f11333b, this.f11334c, this.f11336e, str, str2, map);
    }

    @Override // com.google.android.gms.internal.ads.iu
    public final void zzg() {
        this.f11336e.k(new dl0(this.f11335d, 28));
    }
}
