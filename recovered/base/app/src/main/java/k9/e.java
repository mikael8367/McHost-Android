package k9;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Process;
import android.os.StrictMode;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.core.graphics.drawable.IconCompat;
import androidx.room.z0;
import b4.a0;
import b4.t;
import b4.w;
import cf.j5;
import cf.l5;
import cf.x5;
import cf.z6;
import com.google.android.gms.common.api.internal.k;
import com.google.android.gms.internal.ads.cr0;
import com.google.android.gms.internal.ads.q3;
import com.google.android.gms.internal.consent_sdk.b7;
import com.google.android.gms.internal.consent_sdk.c7;
import com.google.android.gms.internal.consent_sdk.e0;
import com.google.android.gms.internal.consent_sdk.f0;
import com.google.android.gms.internal.consent_sdk.h0;
import com.google.android.gms.internal.consent_sdk.y5;
import com.google.android.gms.internal.measurement.ce;
import com.google.android.gms.internal.measurement.e1;
import com.google.android.gms.internal.measurement.f1;
import com.google.android.gms.internal.measurement.f2;
import com.google.android.gms.internal.measurement.gb;
import com.google.android.gms.internal.measurement.hc;
import com.google.android.gms.internal.measurement.i6;
import com.google.android.gms.internal.measurement.ib;
import com.google.android.gms.internal.measurement.ic;
import com.google.android.gms.internal.measurement.j0;
import com.google.android.gms.internal.measurement.lc;
import com.google.android.gms.internal.measurement.n0;
import com.google.android.gms.internal.measurement.ne;
import com.google.android.gms.internal.measurement.r0;
import com.google.android.gms.internal.measurement.r1;
import com.google.android.gms.internal.measurement.re;
import com.google.android.gms.internal.measurement.ta;
import com.google.android.gms.internal.measurement.va;
import com.google.android.gms.internal.measurement.vc;
import com.google.android.gms.internal.measurement.wa;
import com.google.android.gms.internal.measurement.x0;
import com.google.android.gms.internal.measurement.xa;
import com.google.android.gms.internal.measurement.za;
import com.google.android.gms.internal.measurement.zd;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.unity3d.ads.BuildConfig;
import d0.a1;
import ic.p;
import ic.q;
import ic.v;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.regex.Pattern;
import kotlin.jvm.internal.m;
import org.json.JSONArray;
import org.json.JSONException;
import q.u;
import r8.i;
import s1.b1;
import t1.a2;
import t1.s;
import t2.l;
import t2.n;
import v8.j;
import w8.z;
import x9.u0;
import x9.z3;
import zc.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements n8.a, c7, k, OnCompleteListener, u0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static e f25503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f25504f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f25506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f25507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f25508d;

    public e(int i4) {
        this.f25505a = i4;
        switch (i4) {
            case 13:
                this.f25507c = new ArrayDeque();
                this.f25508d = null;
                this.f25506b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                break;
        }
    }

    public static boolean e(Editable editable, KeyEvent keyEvent, boolean z2) {
        a0[] a0VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (a0VarArr = (a0[]) editable.getSpans(selectionStart, selectionEnd, a0.class)) != null && a0VarArr.length > 0) {
                for (a0 a0Var : a0VarArr) {
                    int spanStart = editable.getSpanStart(a0Var);
                    int spanEnd = editable.getSpanEnd(a0Var);
                    if ((z2 && spanStart == selectionStart) || ((!z2 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static e n(Context context, AttributeSet attributeSet, int[] iArr, int i4) {
        return new e(context, context.obtainStyledAttributes(attributeSet, iArr, i4, 0));
    }

    public static final SharedPreferences w(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    public static final void x(Context context) throws d {
        if (w(context).edit().putLong("app_set_id_last_used_time", System.currentTimeMillis()).commit()) {
            return;
        }
        String strValueOf = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID last used time for App ".concat(strValueOf) : new String("Failed to store app set ID last used time for App "));
        throw new d("Failed to store the app set ID last used time.");
    }

    @Override // n8.a
    public Task a() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((ExecutorService) this.f25508d).execute(new cr0(20, this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.gms.common.api.internal.k
    public void accept(Object obj, Object obj2) {
        wa waVar = (wa) ((xa) obj).m();
        ta taVar = new ta((va) this.f25506b, (j) this.f25508d);
        String str = (String) this.f25507c;
        Parcel parcelU0 = waVar.u0();
        parcelU0.writeString(str);
        i6.c(parcelU0, taVar);
        waVar.E0(parcelU0, 28);
    }

    public void b() {
        qe.a aVar = (qe.a) ((ArrayDeque) this.f25507c).poll();
        this.f25508d = aVar;
        if (aVar != null) {
            aVar.executeOnExecutor((ThreadPoolExecutor) this.f25506b, new Object[0]);
        }
    }

    public void c() {
        ((ArrayList) this.f25507c).clear();
        this.f25508d = this.f25506b;
        ((androidx.compose.ui.node.a) this.f25506b).J();
    }

    @Override // x9.u0
    public void d(String str, int i4, Throwable th2, byte[] bArr, Map map) {
        ((z3) this.f25508d).z(true, i4, th2, bArr, (String) this.f25506b, (ArrayList) this.f25507c, map);
    }

    public void f(Object obj) {
        ((ArrayList) this.f25507c).add(this.f25508d);
        this.f25508d = obj;
    }

    public ColorStateList g(int i4) {
        int resourceId;
        ColorStateList colorStateListF;
        TypedArray typedArray = (TypedArray) this.f25507c;
        return (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0 || (colorStateListF = x5.f((Context) this.f25506b, resourceId)) == null) ? typedArray.getColorStateList(i4) : colorStateListF;
    }

    public Object h() {
        return this.f25508d;
    }

    public Drawable i(int i4) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f25507c;
        return (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0) ? typedArray.getDrawable(i4) : x5.g((Context) this.f25506b, resourceId);
    }

    public Typeface j(int i4, int i10, bi.b bVar) {
        int resourceId = ((TypedArray) this.f25507c).getResourceId(i4, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f25508d) == null) {
            this.f25508d = new TypedValue();
        }
        Context context = (Context) this.f25506b;
        TypedValue typedValue = (TypedValue) this.f25508d;
        ThreadLocal threadLocal = w2.k.f34519a;
        if (context.isRestricted()) {
            return null;
        }
        return w2.k.a(context, resourceId, typedValue, i10, bVar, true);
    }

    public a1 k() {
        a1 a1Var = (a1) this.f25507c;
        if (a1Var != null) {
            return a1Var;
        }
        m.l("keyboardActions");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:270:0x0203 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x03bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0109 A[PHI: r0
      0x0109: PHI (r0v177 java.lang.String) = (r0v175 java.lang.String), (r0v173 java.lang.String), (r0v18 java.lang.String) binds: [B:55:0x0146, B:50:0x0132, B:44:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:53:0x013b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0148  */
    /* JADX WARN: Code duplicated, block: B:58:0x015c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0164  */
    /* JADX WARN: Code duplicated, block: B:93:0x0225  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v109, types: [int] */
    /* JADX WARN: Type inference failed for: r0v193 */
    /* JADX WARN: Type inference failed for: r0v194 */
    /* JADX WARN: Type inference failed for: r0v195 */
    /* JADX WARN: Type inference failed for: r0v196 */
    public boolean l() {
        p pVar;
        Bundle bundle;
        int i4;
        int identifier;
        Uri defaultUri;
        Intent launchIntentForPackage;
        PendingIntent activity;
        Integer numValueOf;
        Long lValueOf;
        long[] jArr;
        int[] iArr;
        IconCompat iconCompat;
        boolean z2;
        int i10;
        int identifier2;
        String string;
        if (((q) this.f25507c).a("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.f25506b;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        String strE = ((q) this.f25507c).e("gcm.n.image");
        if (TextUtils.isEmpty(strE)) {
            pVar = null;
        } else {
            try {
                pVar = new p(new URL(strE));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + strE);
                pVar = null;
            }
        }
        int i11 = 16;
        if (pVar != null) {
            ExecutorService executorService = (ExecutorService) this.f25508d;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            pVar.f23800b = executorService.submit(new z0(i11, pVar, taskCompletionSource));
            pVar.f23801c = taskCompletionSource.getTask();
        }
        FirebaseMessagingService firebaseMessagingService2 = (FirebaseMessagingService) this.f25506b;
        q qVar = (q) this.f25507c;
        AtomicInteger atomicInteger = ic.d.f23759a;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                bundle = Bundle.EMPTY;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e10);
        }
        Bundle bundle2 = bundle;
        String strE2 = qVar.e("gcm.n.android_channel_id");
        try {
            if (firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 0).targetSdkVersion < 26) {
                strE2 = null;
            } else {
                NotificationManager notificationManager = (NotificationManager) firebaseMessagingService2.getSystemService(NotificationManager.class);
                if (TextUtils.isEmpty(strE2)) {
                    strE2 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strE2)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strE2) != null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strE2 = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = firebaseMessagingService2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                } else if (notificationManager.getNotificationChannel(strE2) == null) {
                    Log.w("FirebaseMessaging", "Notification Channel requested (" + strE2 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                    strE2 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strE2)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strE2) != null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strE2 = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = firebaseMessagingService2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        AtomicInteger atomicInteger2 = ic.d.f23759a;
        String packageName = firebaseMessagingService2.getPackageName();
        Resources resources = firebaseMessagingService2.getResources();
        PackageManager packageManager = firebaseMessagingService2.getPackageManager();
        n nVar = new n(firebaseMessagingService2, strE2);
        String strD = qVar.d(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strD)) {
            nVar.f32777e = n.b(strD);
        }
        String strD2 = qVar.d(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strD2)) {
            nVar.f32778f = n.b(strD2);
            l lVar = new l();
            lVar.f32772b = n.b(strD2);
            nVar.e(lVar);
        }
        String strE3 = qVar.e("gcm.n.icon");
        if (TextUtils.isEmpty(strE3)) {
            i4 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if (i4 != 0 || !ic.d.a(resources, i4)) {
                try {
                } catch (PackageManager.NameNotFoundException e11) {
                    Log.w("FirebaseMessaging", "Couldn't get own application info: " + e11);
                }
            }
            if (i4 == 0 && ic.d.a(resources, i4)) {
                identifier = i4;
            } else {
                identifier = 17301651;
            }
        } else {
            identifier = resources.getIdentifier(strE3, "drawable", packageName);
            if ((identifier == 0 || !ic.d.a(resources, identifier)) && ((identifier = resources.getIdentifier(strE3, "mipmap", packageName)) == 0 || !ic.d.a(resources, identifier))) {
                Log.w("FirebaseMessaging", "Icon resource " + strE3 + " not found. Notification will use default icon.");
                i4 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                i4 = i4 != 0 ? packageManager.getApplicationInfo(packageName, 0).icon : packageManager.getApplicationInfo(packageName, 0).icon;
                if (i4 == 0) {
                    identifier = 17301651;
                } else {
                    identifier = 17301651;
                }
            }
        }
        nVar.f32790s.icon = identifier;
        String strE4 = qVar.e("gcm.n.sound2");
        if (TextUtils.isEmpty(strE4)) {
            strE4 = qVar.e("gcm.n.sound");
        }
        if (TextUtils.isEmpty(strE4)) {
            defaultUri = null;
        } else if (BuildConfig.FLAVOR.equals(strE4) || resources.getIdentifier(strE4, "raw", packageName) == 0) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strE4);
        }
        if (defaultUri != null) {
            Notification notification = nVar.f32790s;
            notification.sound = defaultUri;
            notification.audioStreamType = -1;
            notification.audioAttributes = t2.m.a(t2.m.d(t2.m.c(t2.m.b(), 4), 5));
        }
        String strE5 = qVar.e("gcm.n.click_action");
        if (TextUtils.isEmpty(strE5)) {
            String strE6 = qVar.e("gcm.n.link_android");
            if (TextUtils.isEmpty(strE6)) {
                strE6 = qVar.e("gcm.n.link");
            }
            Uri uri = !TextUtils.isEmpty(strE6) ? Uri.parse(strE6) : null;
            if (uri != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setData(uri);
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
            }
        } else {
            launchIntentForPackage = new Intent(strE5);
            launchIntentForPackage.setPackage(packageName);
            launchIntentForPackage.setFlags(268435456);
        }
        if (launchIntentForPackage == null) {
            activity = null;
        } else {
            launchIntentForPackage.addFlags(67108864);
            Bundle bundle3 = qVar.f23802a;
            Bundle bundle4 = new Bundle(bundle3);
            for (String str : bundle3.keySet()) {
                if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                    bundle4.remove(str);
                }
            }
            launchIntentForPackage.putExtras(bundle4);
            if (qVar.a("google.c.a.e")) {
                launchIntentForPackage.putExtra("gcm.n.analytics_data", qVar.g());
            }
            activity = PendingIntent.getActivity(firebaseMessagingService2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
        }
        nVar.f32779g = activity;
        PendingIntent broadcast = !qVar.a("google.c.a.e") ? null : PendingIntent.getBroadcast(firebaseMessagingService2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(qVar.g())), 1140850688);
        if (broadcast != null) {
            nVar.f32790s.deleteIntent = broadcast;
        }
        String strE7 = qVar.e("gcm.n.color");
        if (TextUtils.isEmpty(strE7)) {
            i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i10 != 0) {
                numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i10));
            } else {
                numValueOf = null;
            }
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strE7));
            } catch (IllegalArgumentException unused3) {
                Log.w("FirebaseMessaging", "Color is invalid: " + strE7 + ". Notification will use default color.");
                i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i10 != 0) {
                    try {
                        numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i10));
                    } catch (Resources.NotFoundException unused4) {
                        Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
            }
        }
        if (numValueOf != null) {
            nVar.f32786o = numValueOf.intValue();
        }
        nVar.c(16, !qVar.a("gcm.n.sticky"));
        nVar.f32784m = qVar.a("gcm.n.local_only");
        String strE8 = qVar.e("gcm.n.ticker");
        if (strE8 != null) {
            nVar.f32790s.tickerText = n.b(strE8);
        }
        Integer numB = qVar.b("gcm.n.notification_priority");
        if (numB == null) {
            numB = null;
        } else if (numB.intValue() < -2 || numB.intValue() > 2) {
            Log.w("FirebaseMessaging", "notificationPriority is invalid " + numB + ". Skipping setting notificationPriority.");
            numB = null;
        }
        if (numB != null) {
            nVar.j = numB.intValue();
        }
        Integer numB2 = qVar.b("gcm.n.visibility");
        if (numB2 == null) {
            numB2 = null;
        } else if (numB2.intValue() < -1 || numB2.intValue() > 1) {
            Log.w("NotificationParams", "visibility is invalid: " + numB2 + ". Skipping setting visibility.");
            numB2 = null;
        }
        if (numB2 != null) {
            nVar.f32787p = numB2.intValue();
        }
        Integer numB3 = qVar.b("gcm.n.notification_count");
        if (numB3 == null) {
            numB3 = null;
        } else if (numB3.intValue() < 0) {
            Log.w("FirebaseMessaging", "notificationCount is invalid: " + numB3 + ". Skipping setting notificationCount.");
            numB3 = null;
        }
        if (numB3 != null) {
            nVar.f32781i = numB3.intValue();
        }
        String strE9 = qVar.e("gcm.n.event_time");
        if (TextUtils.isEmpty(strE9)) {
            lValueOf = null;
        } else {
            try {
                lValueOf = Long.valueOf(Long.parseLong(strE9));
            } catch (NumberFormatException unused5) {
                Log.w("NotificationParams", "Couldn't parse value of " + q.h("gcm.n.event_time") + "(" + strE9 + ") into a long");
                lValueOf = null;
            }
        }
        if (lValueOf != null) {
            nVar.f32782k = true;
            nVar.f32790s.when = lValueOf.longValue();
        }
        JSONArray jSONArrayC = qVar.c("gcm.n.vibrate_timings");
        if (jSONArrayC == null) {
            jArr = null;
        } else {
            try {
                if (jSONArrayC.length() <= 1) {
                    throw new JSONException("vibrateTimings have invalid length");
                }
                int length = jSONArrayC.length();
                jArr = new long[length];
                for (int i12 = 0; i12 < length; i12++) {
                    jArr[i12] = jSONArrayC.optLong(i12);
                }
            } catch (NumberFormatException | JSONException unused6) {
                Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayC + ". Skipping setting vibrateTimings.");
                jArr = null;
            }
        }
        if (jArr != null) {
            nVar.f32790s.vibrate = jArr;
        }
        JSONArray jSONArrayC2 = qVar.c("gcm.n.light_settings");
        if (jSONArrayC2 == null) {
            iArr = null;
        } else {
            iArr = new int[3];
            try {
                if (jSONArrayC2.length() != 3) {
                    throw new JSONException("lightSettings don't have all three fields");
                }
                int color = Color.parseColor(jSONArrayC2.optString(0));
                if (color == -16777216) {
                    throw new IllegalArgumentException("Transparent color is invalid");
                }
                iArr[0] = color;
                iArr[1] = jSONArrayC2.optInt(1);
                iArr[2] = jSONArrayC2.optInt(2);
            } catch (IllegalArgumentException e12) {
                Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayC2 + ". " + e12.getMessage() + ". Skipping setting LightSettings");
                iArr = null;
            } catch (JSONException unused7) {
                Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayC2 + ". Skipping setting LightSettings");
                iArr = null;
            }
        }
        if (iArr != null) {
            int i13 = iArr[0];
            int i14 = iArr[1];
            int i15 = iArr[2];
            Notification notification2 = nVar.f32790s;
            notification2.ledARGB = i13;
            notification2.ledOnMS = i14;
            notification2.ledOffMS = i15;
            notification2.flags = ((i14 == 0 || i15 == 0) ? 0 : 1) | ((-2) & notification2.flags);
        }
        boolean zA = qVar.a("gcm.n.default_sound");
        ?? r7 = zA;
        if (qVar.a("gcm.n.default_vibrate_timings")) {
            r7 = (zA ? 1 : 0) | 2;
        }
        ?? r10 = r7;
        if (qVar.a("gcm.n.default_light_settings")) {
            r10 = (r7 == true ? 1 : 0) | 4;
        }
        Notification notification3 = nVar.f32790s;
        notification3.defaults = r10;
        if ((r10 & 4) != 0) {
            notification3.flags |= 1;
        }
        String strE10 = qVar.e("gcm.n.tag");
        if (TextUtils.isEmpty(strE10)) {
            strE10 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        String str2 = strE10;
        if (pVar != null) {
            try {
                Task task = pVar.f23801c;
                z.h(task);
                Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                nVar.d(bitmap);
                t2.k kVar = new t2.k();
                if (bitmap == null) {
                    iconCompat = null;
                    z2 = true;
                } else {
                    z2 = true;
                    iconCompat = new IconCompat(1);
                    iconCompat.f1234b = bitmap;
                }
                kVar.f32769b = iconCompat;
                kVar.f32770c = null;
                kVar.f32771d = z2;
                nVar.e(kVar);
            } catch (InterruptedException unused8) {
                Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                pVar.close();
                Thread.currentThread().interrupt();
            } catch (ExecutionException e13) {
                Log.w("FirebaseMessaging", "Failed to download image: " + e13.getCause());
            } catch (TimeoutException unused9) {
                Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                pVar.close();
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) ((FirebaseMessagingService) this.f25506b).getSystemService("notification")).notify(str2, 0, nVar.a());
        return true;
    }

    public boolean m(CharSequence charSequence, int i4, int i10, b4.z zVar) {
        if ((zVar.f2012c & 3) == 0) {
            b4.g gVar = (b4.g) this.f25508d;
            c4.a aVarB = zVar.b();
            int iA = aVarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) aVarB.f2966d).getShort(iA + aVarB.f2963a);
            }
            b4.d dVar = (b4.d) gVar;
            dVar.getClass();
            ThreadLocal threadLocal = b4.d.f1953b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb2 = (StringBuilder) threadLocal.get();
            sb2.setLength(0);
            while (i4 < i10) {
                sb2.append(charSequence.charAt(i4));
                i4++;
            }
            TextPaint textPaint = dVar.f1954a;
            String string = sb2.toString();
            int i11 = x2.d.f35318a;
            boolean zHasGlyph = textPaint.hasGlyph(string);
            int i12 = zVar.f2012c & 4;
            zVar.f2012c = zHasGlyph ? i12 | 2 : i12 | 1;
        }
        return (zVar.f2012c & 3) == 2;
    }

    public void o() {
        b1 b1Var = ((androidx.compose.ui.node.a) this.f25506b).E;
        if (b1Var != null) {
            ((s) b1Var).r();
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public /* synthetic */ void onComplete(Task task) {
        u8.c cVar = (u8.c) this.f25506b;
        String str = (String) this.f25507c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f25508d;
        u uVar = cVar.f33341a;
        synchronized (uVar) {
            uVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public Object p(CharSequence charSequence, int i4, int i10, int i11, boolean z2, b4.q qVar) {
        int i12;
        char c10;
        t tVar = new t((w) ((v) this.f25507c).f23815d);
        int iCodePointAt = Character.codePointAt(charSequence, i4);
        int i13 = 0;
        boolean zC = true;
        int iCharCount = i4;
        loop0: while (true) {
            i12 = iCharCount;
            while (true) {
                if (iCharCount < i10 && i13 < i11 && zC) {
                    SparseArray sparseArray = ((w) tVar.f1989f).f2003a;
                    w wVar = sparseArray == null ? null : (w) sparseArray.get(iCodePointAt);
                    if (tVar.f1985b == 2) {
                        if (wVar != null) {
                            tVar.f1989f = wVar;
                            tVar.f1987d++;
                        } else {
                            if (iCodePointAt == 65038) {
                                tVar.a();
                            } else if (iCodePointAt != 65039) {
                                w wVar2 = (w) tVar.f1989f;
                                if (wVar2.f2004b != null) {
                                    if (tVar.f1987d != 1) {
                                        tVar.f1990g = wVar2;
                                        tVar.a();
                                    } else if (tVar.b()) {
                                        tVar.f1990g = (w) tVar.f1989f;
                                        tVar.a();
                                    } else {
                                        tVar.a();
                                    }
                                    c10 = 3;
                                } else {
                                    tVar.a();
                                }
                            }
                            c10 = 1;
                        }
                        c10 = 2;
                    } else if (wVar == null) {
                        tVar.a();
                        c10 = 1;
                    } else {
                        tVar.f1985b = 2;
                        tVar.f1989f = wVar;
                        tVar.f1987d = 1;
                        c10 = 2;
                    }
                    tVar.f1986c = iCodePointAt;
                    if (c10 == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i12)) + i12;
                        if (iCharCount >= i10) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c10 == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i10) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c10 == 3) {
                        if (!z2 && m(charSequence, i12, iCharCount, ((w) tVar.f1990g).f2004b)) {
                            break;
                        }
                        zC = qVar.c(charSequence, i12, iCharCount, ((w) tVar.f1990g).f2004b);
                        i13++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (tVar.f1985b == 2 && ((w) tVar.f1989f).f2004b != null && ((tVar.f1987d > 1 || tVar.b()) && i13 < i11 && zC && (z2 || !m(charSequence, i12, iCharCount, ((w) tVar.f1989f).f2004b)))) {
            qVar.c(charSequence, i12, iCharCount, ((w) tVar.f1989f).f2004b);
        }
        return qVar.b();
    }

    public void q() {
        ((TypedArray) this.f25507c).recycle();
    }

    public void r() {
        ArrayList arrayList = (ArrayList) this.f25507c;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("empty stack");
        }
        this.f25508d = arrayList.remove(arrayList.size() - 1);
    }

    public com.google.android.gms.common.api.internal.j s() {
        String staticPackageName;
        int i4;
        vc vcVar;
        vc vcVar2;
        String str = (String) this.f25508d;
        ib ibVar = (ib) this.f25506b;
        ka.j jVar = ibVar.f17329f;
        int i10 = 4;
        int i11 = 3;
        if (!za.i(ibVar.f17325b)) {
            return new com.google.android.gms.common.api.internal.j(ce.A(), new q3(i11, 17, i10));
        }
        if (f25504f == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f25504f = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objInvoke = Process.class.getMethod("isIsolated", null).invoke(Process.class, null);
                    objInvoke.getClass();
                    f25504f = (Boolean) objInvoke;
                } catch (ReflectiveOperationException unused) {
                    f25504f = Boolean.FALSE;
                }
            }
        }
        if (f25504f.booleanValue()) {
            return new com.google.android.gms.common.api.internal.j(ce.A(), new q3(i11, 18, i10));
        }
        zd zdVarB = ibVar.f17330g.b();
        r0 r0Var = zdVarB.f17866c;
        j0 j0Var = j0.FILE;
        q.e eVar = gb.f17250a;
        int iIndexOf = str.indexOf("#");
        if (iIndexOf >= 0) {
            staticPackageName = str.substring(0, iIndexOf);
        } else {
            if (str.contains("@")) {
                throw new IllegalArgumentException("Invalid package name: ".concat(str));
            }
            staticPackageName = str;
        }
        m.f(staticPackageName, "staticPackageName");
        int i12 = 5;
        if (!zdVarB.f17871h) {
            i4 = 14;
        } else if (!zdVarB.f17864a || !zdVarB.f17865b.contains(j0Var)) {
            i4 = 3;
        } else if (r0Var.b() != 0) {
            List list = zdVarB.f17869f;
            if (list.isEmpty() || list.contains(staticPackageName)) {
                i4 = zdVarB.f17870g.contains(staticPackageName) ? 6 : 0;
            } else {
                i4 = 5;
            }
        } else {
            i4 = 4;
        }
        int i13 = 7;
        if (i4 != 0) {
            vcVar2 = new vc(null, new q3(i4));
        } else {
            try {
                String str2 = zdVarB.f17868e;
                if (str2.isEmpty()) {
                    ka.f fVar = (ka.f) ibVar.f17331h.get();
                    if (fVar.b()) {
                        str2 = ((ApplicationInfo) fVar.a()).dataDir;
                    } else {
                        za.g(Level.WARNING, ibVar.a(), null, "Unable to get GMS application info, using defaults.", new Object[0]);
                        vcVar = new vc(ic.f17333c, new q3(i11, i13, i10));
                        vcVar2 = vcVar;
                    }
                }
                String str3 = File.separator;
                String str4 = zdVarB.f17867d;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
                sb2.append(str2);
                sb2.append(str3);
                sb2.append(str4);
                String string = sb2.toString();
                ze.f fVar2 = new ze.f(r0Var, str);
                Uri.Builder builderScheme = new Uri.Builder().scheme("file");
                String string2 = fVar2.z().toString();
                StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + string.length() + String.valueOf(str3).length() + string2.length());
                sb3.append(str3);
                sb3.append(string);
                sb3.append(str3);
                sb3.append(string2);
                Uri uriBuild = builderScheme.appendEncodedPath(sb3.toString()).build();
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                try {
                    try {
                        vc vcVar3 = new vc((ic) ((ne) jVar.get()).a(uriBuild, new hc(zdVarB.f17873k.t())), new q3(i12, 2, i10));
                        StrictMode.setThreadPolicy(threadPolicy);
                        vcVar2 = vcVar3;
                    } catch (Throwable th2) {
                        StrictMode.setThreadPolicy(threadPolicy);
                        throw th2;
                    }
                } catch (r1 e10) {
                    za.g(Level.SEVERE, ibVar.a(), e10, "Failed to parse snapshot from shared storage for %s", str);
                    vcVar2 = new vc(null, new q3(9));
                    StrictMode.setThreadPolicy(threadPolicy);
                } catch (FileNotFoundException unused2) {
                    za.g(Level.INFO, ibVar.a(), null, "Shared storage file not found for %s", str);
                    vcVar2 = new vc(null, new q3(8));
                    StrictMode.setThreadPolicy(threadPolicy);
                }
            } catch (Exception e11) {
                za.g(Level.WARNING, ibVar.a(), e11, "Failed to read shared file for %s", str);
                vcVar = new vc(ic.f17333c, new q3(i11, 10, i10));
            }
        }
        q3 q3Var = vcVar2.f17721b;
        ic icVar = vcVar2.f17720a;
        if (icVar != null) {
            return new com.google.android.gms.common.api.internal.j(icVar, q3Var);
        }
        int i14 = q3Var.f11888c;
        try {
            ne neVar = (ne) jVar.get();
            Uri uri = (Uri) this.f25507c;
            f2 f2Var = (f2) ce.A().s(7);
            x0 x0Var = x0.f17779a;
            int i15 = n0.f17470a;
            x0 x0Var2 = x0.f17780b;
            InputStream inputStreamD = com.google.android.gms.internal.measurement.b1.d(neVar.b(uri));
            try {
                f1 f1VarA = ((e1) f2Var).a(inputStreamD, x0Var2);
                if (inputStreamD != null) {
                    inputStreamD.close();
                }
                return new com.google.android.gms.common.api.internal.j((ce) f1VarA, new q3(i10, i14, i10));
            } catch (Throwable th3) {
                if (inputStreamD != null) {
                    try {
                        inputStreamD.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (IOException | RuntimeException unused3) {
            za.g(Level.INFO, ibVar.a(), null, "Unable to retrieve flag snapshot for %s, using defaults.", str);
            return u() ? new com.google.android.gms.common.api.internal.j(ic.f17333c, new q3(i11, 16, i10)) : new com.google.android.gms.common.api.internal.j(ce.A(), new q3(i11, 11, i10));
        }
    }

    public void t() {
        Log.i("HsdpLoadingPanel", "try to hideLoading");
        View view = (View) this.f25508d;
        if (view == null) {
            return;
        }
        ((Activity) this.f25506b).runOnUiThread(new cr0(15, this, view));
    }

    public String toString() {
        switch (this.f25505a) {
            case 10:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.f25506b);
                sb2.append('{');
                j7 j7Var = (j7) ((j7) this.f25507c).f16543c;
                String str = "";
                while (j7Var != null) {
                    Object obj = j7Var.f16542b;
                    sb2.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    j7Var = (j7) j7Var.f16543c;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public boolean u() {
        lc lcVarC = ((ib) this.f25506b).f17330g.c();
        return lcVarC.v() && ((AbstractCollection) lcVarC.A()).contains(j0.FILE);
    }

    public boolean v() {
        return (((Activity) this.f25506b).getResources().getConfiguration().uiMode & 48) == 32;
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    public Object zzb() {
        Application application = (Application) ((y5) this.f25507c).f16148b;
        e0 e0Var = f0.f15945b;
        h0.c(e0Var);
        return new com.google.android.gms.internal.consent_sdk.a0(application, e0Var, (com.google.android.gms.internal.consent_sdk.z) ((b7) this.f25508d).zzb(), false);
    }

    public /* synthetic */ e(int i4, Object obj, Object obj2, Object obj3) {
        this.f25505a = i4;
        this.f25506b = obj;
        this.f25507c = obj2;
        this.f25508d = obj3;
    }

    public e(Activity activity) {
        this.f25505a = 7;
        this.f25508d = null;
        this.f25506b = activity;
        this.f25507c = (WindowManager) activity.getSystemService("window");
    }

    public e(Context context) {
        this.f25505a = 0;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f25507c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.f25508d = Executors.newSingleThreadExecutor();
        this.f25506b = context;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new androidx.lifecycle.a0(this, 13), 0L, 86400L, TimeUnit.SECONDS);
    }

    public e(ib ibVar, String str) {
        this.f25505a = 5;
        this.f25506b = ibVar;
        this.f25508d = str;
        Context context = ibVar.f17325b;
        Pattern pattern = re.f17609a;
        v7.n nVar = new v7.n(context);
        nVar.z("phenotype");
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 4);
        sb2.append("/");
        sb2.append(str);
        sb2.append(".pb");
        nVar.C(sb2.toString());
        this.f25507c = nVar.D();
    }

    public e(z3 z3Var, String str, ArrayList arrayList) {
        this.f25505a = 17;
        this.f25506b = str;
        this.f25507c = arrayList;
        this.f25508d = z3Var;
    }

    public e(Context context, z6 z6Var, l5 jre) {
        this.f25505a = 2;
        m.f(context, "context");
        m.f(jre, "jre");
        this.f25506b = context;
        this.f25507c = z6Var;
        this.f25508d = jre;
    }

    public e(a2 a2Var) {
        this.f25505a = 6;
        this.f25506b = a2Var;
    }

    public e(ra.e eVar, cc.d dVar, zc.e eVar2, zc.b bVar, Context context, String str, zc.j jVar, ScheduledExecutorService scheduledExecutorService) {
        this.f25505a = 19;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f25506b = linkedHashSet;
        this.f25508d = new h(eVar, dVar, eVar2, bVar, context, str, linkedHashSet, jVar, scheduledExecutorService);
        this.f25507c = scheduledExecutorService;
    }

    public e(View view) {
        this.f25505a = 8;
        this.f25506b = view;
        this.f25507c = j5.y(vf.e.f34443b, new a2.a(this, 12));
        this.f25508d = new i(view);
    }

    public e(Context context, TypedArray typedArray) {
        this.f25505a = 11;
        this.f25506b = context;
        this.f25507c = typedArray;
    }

    public e(v vVar, oc.b bVar, b4.d dVar, Set set) {
        this.f25505a = 1;
        this.f25506b = bVar;
        this.f25507c = vVar;
        this.f25508d = dVar;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            p(str, 0, str.length(), 1, true, new b4.s(str));
        }
    }

    public e(String str) {
        this.f25505a = 10;
        j7 j7Var = new j7(12, false);
        this.f25507c = j7Var;
        this.f25508d = j7Var;
        this.f25506b = str;
    }

    public e(androidx.compose.ui.node.a aVar) {
        this.f25505a = 14;
        this.f25506b = aVar;
        this.f25507c = new ArrayList();
        this.f25508d = aVar;
    }
}
