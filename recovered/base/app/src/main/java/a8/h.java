package a8;

import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import android.util.JsonWriter;
import android.util.Log;
import com.google.android.gms.internal.ads.s80;
import java.io.IOException;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f297a;

    public h(String str, int i4) {
        switch (i4) {
            case 1:
                this.f297a = com.google.android.recaptcha.internal.a.i(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat(str);
                break;
            default:
                this.f297a = str;
                break;
        }
    }

    public static String f(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e10) {
                Log.e("PlayCore", "Unable to format ".concat(String.valueOf(str2)), e10);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return l.c.i(str, " : ", str2);
    }

    public String a(Map map) {
        Uri.Builder builderBuildUpon = Uri.parse(this.f297a).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return builderBuildUpon.build().toString();
    }

    public void b(String str) {
        if (Log.isLoggable("PlayCore", 5)) {
            Log.w("PlayCore", this.f297a + " : " + str);
        }
    }

    public void c(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", f(this.f297a, str, objArr));
        }
    }

    public void d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            Log.w("PlayCore", f(this.f297a, str, objArr));
        }
    }

    @Override // a8.i
    public /* synthetic */ void e(JsonWriter jsonWriter) throws IOException {
        Object obj = j.f298b;
        jsonWriter.name("params").beginObject();
        String str = this.f297a;
        if (str != null) {
            jsonWriter.name("error_description").value(str);
        }
        jsonWriter.endObject();
    }

    public h(int i4) {
        switch (i4) {
            case 4:
                this.f297a = com.google.android.recaptcha.internal.a.i(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat("PhoneskyVerificationUtils");
                break;
            default:
                this.f297a = (String) s80.f12721c.o();
                break;
        }
    }
}
