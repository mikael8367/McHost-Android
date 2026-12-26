package hb;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.room.h0;
import com.google.android.gms.tasks.Tasks;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f23360g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f23361h = Pattern.quote("/");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ea.r f23362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f23363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cc.d f23365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f23366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f23367f;

    public z(Context context, String str, cc.d dVar, v vVar) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f23363b = context;
        this.f23364c = str;
        this.f23365d = dVar;
        this.f23366e = vVar;
        this.f23362a = new ea.r();
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = f23360g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final y b(boolean z2) {
        String str;
        String str2 = null;
        if (!((Boolean) new h0(0, ib.d.f23720d, ib.c.class, "isNotMainThread", "isNotMainThread()Z", 0, 7).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        cc.d dVar = this.f23365d;
        if (z2) {
            try {
                str = ((cc.a) Tasks.await(((cc.c) dVar).d(), 10000L, TimeUnit.MILLISECONDS)).f3125a;
            } catch (Exception e10) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e10);
                str = null;
            }
        } else {
            str = null;
        }
        try {
            str2 = (String) Tasks.await(((cc.c) dVar).c(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e11) {
            Log.w("FirebaseCrashlytics", "Error getting Firebase installation id.", e11);
        }
        return new y(str2, str);
    }

    public final synchronized b c() {
        String str;
        b bVar = this.f23367f;
        if (bVar != null && (bVar.f23253b != null || !this.f23366e.a())) {
            return this.f23367f;
        }
        eb.d dVar = eb.d.f20844a;
        dVar.e("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.f23363b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        dVar.e("Cached Firebase Installation ID: " + string);
        if (this.f23366e.a()) {
            y yVarB = b(false);
            dVar.e("Fetched Firebase Installation ID: " + yVarB.f23358a);
            if (yVarB.f23358a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                yVarB = new y(str, null);
            }
            if (Objects.equals(yVarB.f23358a, string)) {
                this.f23367f = new b(sharedPreferences.getString("crashlytics.installation.id", null), yVarB.f23358a, yVarB.f23359b);
            } else {
                this.f23367f = new b(a(sharedPreferences, yVarB.f23358a), yVarB.f23358a, yVarB.f23359b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f23367f = new b(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f23367f = new b(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        dVar.e("Install IDs: " + this.f23367f);
        return this.f23367f;
    }

    public final String d() {
        String str;
        ea.r rVar = this.f23362a;
        Context context = this.f23363b;
        synchronized (rVar) {
            try {
                if (rVar.f20808b == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    rVar.f20808b = installerPackageName;
                }
                str = "".equals(rVar.f20808b) ? null : rVar.f20808b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
